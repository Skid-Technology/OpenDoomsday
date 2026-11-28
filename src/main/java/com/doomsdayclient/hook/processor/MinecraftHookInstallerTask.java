package com.doomsdayclient.hook.processor;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.agent.AgentClassVisitor;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.jvm.ClassReflectionUtil;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.ClassDumpWriter;
import com.doomsdayclient.jvm.classfile.CompiledMethodPatcher;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lifecycle.FabricModDetector;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.mapping.MappedField;
import com.doomsdayclient.mc.client.GameVersionProvider;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MinecraftHookInstallerTask extends ClassProcessor {
  private HotSpotVmStructs hotSpotVmStructs;
  private AgentAttachDelayThread agentAttachDelayThread;
  private volatile boolean active;
  private volatile boolean visible;
  private volatile boolean initialized;
  private GameVersionProvider gameVersionProvider;
  private boolean running;
  private boolean loaded;
  private List<Class<?>> list = Collections.synchronizedList(new ArrayList<>());
  private volatile int index;
  private int count;
  private volatile boolean ready;

  @Override
  public final FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = super.bootstrapContext.getFastArrayList();
    FastArrayList fastArrayList2 = super.doomsDay.transformerRegistry.fastArrayList;

    for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
      ClassTransformer classTransformer;
      if (!(classTransformer = (ClassTransformer) fastArrayList2.getObject(index2)).enabled
          && classTransformer.isActive()) {
        String string = classTransformer.mappedClass.string;
        if (classTransformer.mappedClass.string == null || !this.matchesString(string)) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_NOT_PROCESSED_INJECT_FUNCTION_FOR)
                  .appendProtectedCharSeque(classTransformer.mappedClass.getProtectedString()));
          if (!fastArrayList.supportsObject(classTransformer.mappedClass)) {
            fastArrayList.matchesObject(classTransformer.mappedClass);
          }
        }
      }
    }

    return fastArrayList;
  }

  private boolean matchesString(String text) {
    synchronized (this.list) {
      for (Class type : this.list) {
        if (Reflector.constructorInvoker.findString(type).equals(text)) {
          return true;
        }
      }

      return false;
    }
  }

  private synchronized void setClassRef(Class classRef) {
    if (!this.list.contains(classRef)) {
      this.list.add(classRef);
    }
  }

  public MinecraftHookInstallerTask(DoomsDay doomsDay2) {
    super(doomsDay2);
    this.hotSpotVmStructs = doomsDay2.hotSpotVmStructs;
    this.agentAttachDelayThread = new AgentAttachDelayThread(this);
    this.agentAttachDelayThread.tick();
    CompiledMethodPatcher compiledMethodPatc;
    if ((compiledMethodPatc =
            this.hotSpotVmStructs.readCompiledMethodPatc(StringTable.STR_DISABLEEXPLICITGC))
        .readBoolean()) {
      ClientLog.setProtectedCharSeque(StringTable.STR_ENABLING_EXPLICITGC);
      HotSpotVmStructs.enabled = true;
      compiledMethodPatc.setBoolean(false);
    }
  }

  @Override
  public final synchronized void update() {
    super.enabled = true;
    Class[] types = (Class[]) this.hotSpotVmStructs.getObject();

    for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
      Class type;
      AnnotationAttributeWriter annotationAttributeWriter;
      ClassDumpWriter classDumpWriter;
      if (!(type = types[typeIndex]).isArray()
          && type.getClassLoader() != null
          && (classDumpWriter =
                  (annotationAttributeWriter =
                          new AnnotationAttributeWriter(type, this.hotSpotVmStructs))
                      .readClassDumpWriter())
              != null) {
        String text = classDumpWriter.toString();
        super.bootstrapContext.setString(text);
        if (super.bootstrapContext.matchesString(text)) {
          this.applyAnnotationAttribut(annotationAttributeWriter, text);
          ClassTransformer classTransformer;
          if (super.doomsDay.transformerRegistry != null
              && (classTransformer = super.doomsDay.transformerRegistry.getClassTransformer(text))
                  != null
              && !classTransformer.enabled) {
            this.setClassRef(type);
          }
        }
      }
    }

    super.enabled = false;
    this.initialized = true;
    this.index++;
  }

  private byte[] createByteArray(ClassLoader classLoader, byte[] bytes) {
    if (super.doomsDay.clientState.classLoader != null
        && classLoader == super.doomsDay.getClass().getClassLoader()
        && classLoader != super.doomsDay.clientState.classLoader) {
      return bytes;
    } else {
      try {
        AgentClassVisitor agentClassVisitor;
        String string =
            (agentClassVisitor = AgentClassVisitor.getAgentClassVisitor(new ClassReader(bytes)))
                .string;
        super.bootstrapContext.setString(string);
        FabricModDetector fabricModDetector;
        if ((fabricModDetector =
                super.bootstrapContext.createFabricModDetector(
                    ClassReflectionUtil.getFastArrayList(agentClassVisitor), string))
            .active) {
          int intValue =
              super.bootstrapContext.getInt(
                  ClassReflectionUtil.fromAgentClassVisitor(agentClassVisitor));
          int intValue2 =
              super.bootstrapContext.findInt(
                  ClassReflectionUtil.findFastArrayList(agentClassVisitor));
          if (!super.enabled && (fabricModDetector.visible || intValue > 0 || intValue2 > 0)) {
            super.bootstrapContext.update();
          }
        }

        if (super.doomsDay.transformerRegistry != null) {
          return super.doomsDay.transformerRegistry.createByteArray(string, bytes, true);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      return bytes;
    }
  }

  private void applyAnnotationAttribut(
      AnnotationAttributeWriter annotationAttributeWriter, String text) {
    FastArrayList fastArrayList = ClassReflectionUtil.getFastArrayList(annotationAttributeWriter);
    FabricModDetector fabricModDetector;
    if ((fabricModDetector = super.bootstrapContext.createFabricModDetector(fastArrayList, text))
        .active) {
      int intValue =
          super.bootstrapContext.getInt(
              ClassReflectionUtil.findFastArrayList(annotationAttributeWriter));
      int intValue2 =
          super.bootstrapContext.findInt(
              ClassReflectionUtil.fromAnnotationAttribut(annotationAttributeWriter));
      if (fabricModDetector.visible || intValue > 0 || intValue2 > 0) {
        super.bootstrapContext.update();
      }

      ClassLoader classLoader = (ClassLoader) annotationAttributeWriter.getObject();
      if (super.doomsDay.clientState.classLoader == null) {
        ClientLog.setProtectedCharSeque(StringTable.STR_SETCONTEXTCLASSLOADER);
        super.doomsDay.clientState.classLoader = classLoader;
        super.doomsDay.applyClassLoader(classLoader, text);
      } else if (super.doomsDay.clientState.classLoader != classLoader) {
        super.doomsDay.clientState.active = true;
        ClientLog.onProtectedCharSeque(StringTable.STR_WTF_DIFFERENT_MINECRAFT_LOADER_CLA);
      }
    }
  }

  public final void clearState() {
    if (!this.isEnabled()) {
      if (this.active) {
        ClientLog.setProtectedCharSeque(StringTable.STR_REDEFINECLASSESINQUEUE_LOAD_UNPROC);
        this.reset3();
        this.agentAttachDelayThread.update();
        this.active = false;
      } else {
        if (this.gameVersionProvider == null) {
          if (this.getMappedField().fieldMappingResolver != null) {
            MappedField mappedField = null;
            if (super.bootstrapContext.computeMappingRegistry() != null) {
              mappedField = super.bootstrapContext.getFieldMappings_1_12().mappedField39;
            } else if (super.bootstrapContext.getMappingRegistry2() != null) {
              mappedField = super.bootstrapContext.getFieldMappings_1_13().mappedField2;
            } else if (super.bootstrapContext.getMappingRegistry5() != null) {
              mappedField = super.bootstrapContext.getFieldMappings_1_16().mappedField;
            } else if (super.bootstrapContext.getMappingRegistry17() != null) {
              mappedField = super.bootstrapContext.getFieldMappings_1_8_().mappedField85;
            } else if (super.bootstrapContext.getMappingRegistry15() != null) {
              mappedField = super.bootstrapContext.getFieldMappings_26_1().mappedField;
            } else if (super.bootstrapContext.getMappingRegistry8() != null) {
              mappedField = super.bootstrapContext.getFieldMappings_1_21().mappedField15;
            }

            if (mappedField.fieldMappingResolver != null) {
              super.doomsDay.nativeBridge.sleep(50L);
              super.doomsDay.onUpdate();
              this.gameVersionProvider =
                  GameVersionProvider.getGameVersionProvide(
                      super.doomsDay.clientState.minecraftVersion);
              ClientLog.setProtectedCharSeque(StringTable.STR_MINECRAFTPROXY_INITIALIZED);
            }
          }

          if (this.gameVersionProvider == null) {
            if (this.index >= 10) {
              ClientLog.setProtectedCharSeque(StringTable.STR_LIMIT_PROCESSALLLOADEDCOUNT_EXCEED);
              this.agentAttachDelayThread.update();
              return;
            }

            ClientLog.setProtectedCharSeque(StringTable.STR_PROCESSALLLOADEDCLASSES_FROM_THREA);
            this.update();
            ClientLog.setProtectedCharSeque(StringTable.STR_COMPLETE_FROM_THREAD);
            if (this.getMappedField().fieldMappingResolver == null) {
              ClientLog.setProtectedCharSeque(StringTable.STR_MC_PLAYER_NOT_RESOLVED_WAIT_5_SEC);
              super.doomsDay.nativeBridge.sleep(5000L);
            }
          }
        }

        if (this.gameVersionProvider != null) {
          if (this.gameVersionProvider.getObject() != null) {
            this.reset2();
            ClientLog.setProtectedCharSeque(StringTable.STR_REDEFINECLASSESINQUEUE_GETPLAYER);
            this.reset3();
            this.agentAttachDelayThread.update();
            return;
          }

          if (this.gameVersionProvider.createObject() != null) {
            this.loaded = true;
            this.count++;
          }

          if (this.gameVersionProvider.buildObject() != null
              && (this.gameVersionProvider.createObject() == null || this.count > 160)) {
            if (!this.loaded) {
              this.loaded = true;
              super.doomsDay.nativeBridge.sleep(100L);
              return;
            }

            if (!this.running) {
              super.doomsDay.nativeBridge.sleep(1000L);
              this.running = true;
              this.update();
              ClientLog.setProtectedCharSeque(StringTable.STR_REDEFINECLASSESINQUEUE_SCREEN);
              this.reset3();
            }
          }
        }
      }
    }
  }

  @Override
  public final boolean isActive() {
    while (this.visible || super.enabled) {
      super.doomsDay.nativeBridge.sleep(50L);
    }

    ClientLog.setProtectedCharSeque(StringTable.STR_PROCESSALLLOADEDCLASSES_BEFORE_LOA);
    this.update();
    ClientLog.setProtectedCharSeque(StringTable.STR_TRY_LOAD_UNPROCESSED);
    this.reset2();
    this.active = true;
    return true;
  }

  private synchronized void reset2() {
    if (!this.ready) {
      this.ready = true;
      FastArrayList fastArrayList;
      if ((fastArrayList = this.getFastArrayList()).getIndex() != 0) {
        FastArrayList fastArrayList2 = new FastArrayList(5);

        for (int index2 = fastArrayList.getIndex() - 1; index2 >= 0; index2 += -1) {
          try {
            MappedClass mappedClass = (MappedClass) fastArrayList.getObject(index2);
            this.applyMappedClass(mappedClass, fastArrayList2);
          } catch (Throwable exception) {
            ProtectedStringBuilder builder;
            (builder = new ProtectedStringBuilder())
                .appendProtectedCharSeque(StringTable.STR_INDEX);
            builder.appendInt(index2);
            builder.appendChar(' ');
            builder.appendFastArrayList(fastArrayList);
            ClientLog.setProtectedCharSeque(builder);
            ClientLog.applyThrowable(exception);
          }
        }

        if (fastArrayList2.getIndex() > 0) {
          for (int index3 = 0; index3 < fastArrayList2.getIndex(); index3++) {
            this.setClassRef((Class) fastArrayList2.getObject(index3));
          }
        }
      }
    }
  }

  @Override
  public final void setMappedClass(MappedClass mappedClass) {
    this.applyMappedClass(mappedClass, null);
  }

  private void reset3() {
    if (this.list.size() != 0) {
      ArrayList<Class<?>> items;
      synchronized (this) {
        items = new ArrayList<>(this.list);
        this.list.removeAll(items);
      }

      Class type = null;

      for (int index2 = 0; index2 < items.size(); index2++) {
        Class type2 = (Class) items.get(index2);
        if (Reflector.constructorInvoker
            .findString(type2)
            .equals(super.bootstrapContext.getString())) {
          type = (Class) items.remove(index2);
          break;
        }
      }

      if (type != null) {
        items.add(type);
      }

      this.visible = true;
      Class[] array = items.toArray(new Class[items.size()]);
      FastArrayList fastArrayList = new FastArrayList();

      for (int arrayIndex = 0; arrayIndex < array.length; arrayIndex++) {
        AnnotationAttributeWriter annotationAttributeWriter =
            new AnnotationAttributeWriter(array[arrayIndex], this.hotSpotVmStructs);
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_INJECTING)
                .appendClassRef(array[arrayIndex]));
        byte[] bytes = annotationAttributeWriter.readByteArray();
        ClassLoader classLoader = array[arrayIndex].getClassLoader();
        annotationAttributeWriter.readClassDumpWriter();
        byte[] bytes2 = this.createByteArray(classLoader, bytes);
        fastArrayList.matchesObject(bytes2);
        if (bytes != bytes2) {
          UnsafeMemory.setByteArray(bytes);
        }
      }

      byte[][] objectArray =
          (byte[][]) fastArrayList.getObjectArray(new byte[fastArrayList.getIndex()][]);
      this.hotSpotVmStructs.applyObject(array, objectArray);

      for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
        UnsafeMemory.setByteArray(objectArray[objectIndex]);
      }

      this.visible = false;
    }
  }

  private void applyMappedClass(MappedClass mappedClass, FastArrayList fastArrayList) {
    if (mappedClass.protectedStrings != null) {
      Class classRef;
      if ((classRef = this.getClassRef(mappedClass)) == null) {
        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder())
            .appendProtectedCharSeque(StringTable.STR_CLASS_NOT_FOUND);
        builder.appendCallMarker(mappedClass);
        ClientLog.setProtectedCharSeque(builder);
      } else {
        String string = mappedClass.string;
        super.bootstrapContext.setString(string);
        this.applyAnnotationAttribut(
            new AnnotationAttributeWriter(classRef, this.hotSpotVmStructs), string);
        ClassTransformer classTransformer;
        if ((classTransformer = super.doomsDay.transformerRegistry.getClassTransformer(string))
                != null
            && !classTransformer.enabled
            && fastArrayList != null
            && !fastArrayList.supportsObject(classRef)) {
          fastArrayList.matchesObject(classRef);
        }
      }
    }
  }

  @Override
  public final void refresh() {
    this.hotSpotVmStructs.execute();
  }

  @Override
  public final void execute() {
    if (!this.agentAttachDelayThread.isValid()) {
      this.agentAttachDelayThread.update();
    }
  }

  private MappedField getMappedField() {
    MappedField mappedField = null;
    if (super.bootstrapContext.computeMappingRegistry() != null) {
      mappedField = super.bootstrapContext.getFieldMappings_1_12().mappedField;
    } else if (super.bootstrapContext.getMappingRegistry2() != null) {
      mappedField = super.bootstrapContext.getFieldMappings_1_13().mappedField;
    } else if (super.bootstrapContext.getMappingRegistry5() != null) {
      mappedField = super.bootstrapContext.getFieldMappings_1_16().mappedField6;
    } else if (super.bootstrapContext.getMappingRegistry17() != null) {
      mappedField = super.bootstrapContext.getFieldMappings_1_8_().mappedField21;
    }

    return mappedField;
  }
}

package com.doomsdayclient.hook.processor;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.agent.ClassBatchQueue;
import com.doomsdayclient.agent.ClassLoaderHookInstaller;
import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.jvm.ClassReflectionUtil;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.MethodResetAction;
import com.doomsdayclient.lifecycle.FabricModDetector;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Iterator;
import java.util.List;

public final class AllLoadedClassesProcessor extends ClassProcessor {
  private ClassLoaderHookInstaller classLoaderHookInstaller;
  private ClassBatchQueue classBatchQueue = new ClassBatchQueue();
  private Object object;
  private boolean active = true;
  private long address = 0L;

  public AllLoadedClassesProcessor(DoomsDay doomsDay2) {
    super(doomsDay2);
    doomsDay2.nativeBridge.readLong();
    NativeBridge nativeBridge = super.doomsDay.nativeBridge;
    Object[] request = new Object[2];
    long[] longValues = new long[] {43L};
    request[0] = longValues;
    request[1] = new long[] {1L};
    nativeBridge.doomsDay.getObject(request);
    int intValue = (int) longValues[0];
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendProtectedCharSeque(StringTable.STR_RED_CAP);
    builder.appendInt(intValue);
    ClientLog.setProtectedCharSeque(builder);
    if (doomsDay2.ticks != DoomsDay.size) {
      this.classLoaderHookInstaller = new ClassLoaderHookInstaller(doomsDay2);
      doomsDay2.nativeBridge.findInt(this.classLoaderHookInstaller);
    }
  }

  @Override
  public final void update() {
    if (!super.doomsDay.clientConfig.isSilent() && !super.doomsDay.clientConfig.isInverted()) {
      super.enabled = true;
      FastArrayList fastArrayList = new FastArrayList();
      MappedClass mappedClass48 = null;
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        mappedClass48 = super.doomsDay.bootstrapContext.getClassMappings_1_12().mappedClass48;
      } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        mappedClass48 = super.doomsDay.bootstrapContext.getClassMappings_1_13().mappedClass49;
      } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        mappedClass48 = super.doomsDay.bootstrapContext.getClassMappings_1_14().mappedClass20;
      }

      MappedClass mappedClass = null;
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        mappedClass = super.doomsDay.bootstrapContext.getClassMappings_1_12().mappedClass;
      } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        mappedClass = super.doomsDay.bootstrapContext.getClassMappings_1_13().mappedClass;
      } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        mappedClass = super.doomsDay.bootstrapContext.getClassMappings_1_16().mappedClass;
      } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        mappedClass = super.doomsDay.bootstrapContext.getClassMappings_1_8_().mappedClass;
      }

      try {
        long longValue;
        Object[] values;
        Class[] loadedClasses = null;
        {
          ClientLog.setProtectedCharSeque(StringTable.STR_TRY_GET_GETALLLOADEDCLASSES);
          longValue = super.doomsDay.readLong();
          values = new Object[1];
          if (super.doomsDay.ticks == DoomsDay.index) {
            FastArrayList fastArrayList2 = new FastArrayList();
            Iterator iterator = Thread.getAllStackTraces().keySet().iterator();

            while (iterator.hasNext()) {
              for (ClassLoader index = ((Thread) iterator.next()).getContextClassLoader();
                  index != null;
                  index = index.getParent()) {
                if (!fastArrayList2.supportsObject(index)) {
                  fastArrayList2.matchesObject(index);
                  ClientLog.onObject(index);
                }
              }
            }

            FastArrayList fastArrayList3 = new FastArrayList();
            MemberDescriptorPair memberDescriptorPa;
            if ((memberDescriptorPa =
                    Reflector.createMemberDescriptorPa(ClassLoader.class, "classes"))
                != null) {
              JvmMemberAccessor jvmMemberAccessor =
                  Reflector.getJvmMemberAccessor(memberDescriptorPa);

              for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
                List items = (List) jvmMemberAccessor.readObject(fastArrayList2.getObject(index2));
                fastArrayList3.matchesObjectArray(items.toArray(new Class[items.size()]));
              }
            }

            if (fastArrayList3.getIndex() > 0) {
              loadedClasses =
                  (Class[]) fastArrayList3.getObjectArray(new Class[fastArrayList3.getIndex()]);
            }
          }

          if (loadedClasses == null) {
            NativeBridge nativeBridge = super.doomsDay.nativeBridge;
            Object[] request = new Object[2];
            long[] longValues = new long[] {210L};
            request[0] = longValues;
            Class[] loadedClasses2 = (Class[]) nativeBridge.doomsDay.getObject(request);
            byte[] bytes = (byte[]) request[1];
            values[0] = bytes;
            loadedClasses = loadedClasses2;
          }
        }

        Class[] loadedClasses3;
        if ((loadedClasses3 = loadedClasses) == null) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_GETTED_CLASSES_IS_NULL));
        } else {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_GETTED)
                  .appendInt(loadedClasses3.length)
                  .appendProtectedCharSeque(StringTable.STR_COMMA_SPACE)
                  .withLong(super.doomsDay.readLong() - longValue)
                  .appendProtectedCharSeque(StringTable.STR_MS));
        }

        byte[] bytes2 = (byte[]) values[0];
        byte[] bytes3 = bytes2;
        Class[] types = loadedClasses3;
        AllLoadedClassesProcessor allLoadedClassesProcessor = this;
        FastHashMap fastHashMap = new FastHashMap();
        NativeBridge nativeBridge2 = super.doomsDay.nativeBridge;
        ClassLoader classLoader = super.doomsDay.getClass().getClassLoader();
        int total = 0;
        FastArrayList fastArrayList4 = new FastArrayList(512);

        for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
          Class type = types[typeIndex];
          String text = null;
          if (bytes3 != null) {
            int byteIndex = total;
            byte[] bytes4 = bytes3;

            int count;
            for (count = 0; byteIndex < bytes4.length && bytes4[byteIndex] != 0; byteIndex++) {
              count++;
            }

            int count2 = count;
            ClassLoader classLoader2;
            if ((classLoader2 = type.getClassLoader()) != null) {
              text = new String(bytes3, total, count, UnsafeMemory.charset);
            }

            for (int byteIndex2 = total; byteIndex2 < count2; byteIndex2++) {
              bytes3[byteIndex2] = 0;
            }

            total += count2 + 1;
            if (classLoader2 == null
                || classLoader2 == classLoader
                || text.startsWith("jdk/")
                || text.startsWith("java/")) {
              continue;
            }
          } else {
            ClassLoader classLoader3;
            if ((classLoader3 = type.getClassLoader()) == null || classLoader3 == classLoader) {
              continue;
            }

            byte[] bytes5 = (byte[]) nativeBridge2.getObject(type);
            text = new String(bytes5, 1, bytes5.length - 2, UnsafeMemory.charset);
            UnsafeMemory.setByteArray(bytes5);
          }

          allLoadedClassesProcessor.bootstrapContext.setString(text);
          if (allLoadedClassesProcessor.bootstrapContext.matchesString(text)) {
            fastArrayList4.matchesObject(new ClassTransformFilter(type, text));
            Integer intValue;
            if ((intValue = (Integer) fastHashMap.getObject(type.getClassLoader())) == null) {
              intValue = 0;
            }

            intValue = intValue + 1;
            fastHashMap.createObject(type.getClassLoader(), intValue);
          }
        }

        ClientLog.setProtectedCharSeque(StringTable.STR_LOADER_STATS);
        int object2 = 0;
        Object classLoader4 = null;
        Iterator iterator2 = fastHashMap.iterator();

        while (iterator2.hasNext()) {
          CollectionPredicate item;
          if ((Integer) (item = (CollectionPredicate) iterator2.next()).object2 > object2) {
            object2 = (Integer) item.object2;
            classLoader4 = item.object;
          }

          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder()
                  .withObject(item.object)
                  .appendChar(' ')
                  .withObject(item.object2));
        }

        if (fastHashMap.getInt() > 1) {
          allLoadedClassesProcessor.doomsDay.clientState.active = true;
        }

        if (fastHashMap.getInt() > 0) {
          allLoadedClassesProcessor.doomsDay.clientState.classLoader = (ClassLoader) classLoader4;
          allLoadedClassesProcessor.doomsDay.applyClassLoader(
              allLoadedClassesProcessor.doomsDay.clientState.classLoader, "stat");
        }

        FastArrayList fastArrayList5 = fastArrayList4;
        UnsafeMemory.setByteArray(bytes2);
        int count3 = 0;

        for (int index3 = fastArrayList4.getIndex(); count3 < index3; count3++) {
          Class classRef = ((ClassTransformFilter) fastArrayList5.getObject(count3)).classRef;
          String string = ((ClassTransformFilter) fastArrayList5.getObject(count3)).string;
          byte byteValue = 0;
          int intValue2;
          if (mappedClass48 != null
              && mappedClass48.matchesString(string)
              && ((intValue2 = super.doomsDay.nativeBridge.parseInt(classRef)) & 4) != 4) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_LIVINGRENDERER_STATUS)
                    .appendChar(' ')
                    .appendInt(intValue2));
            byteValue = 1;
          }

          boolean shouldTransform = true;
          if (super.doomsDay.ticks != DoomsDay.index && byteValue == 0) {
            this.applyClassRef(classRef, string);
          } else {
            FastArrayList fastArrayList6 = ClassReflectionUtil.getFastArrayList(classRef);
            FabricModDetector fabricModDetector =
                super.bootstrapContext.createFabricModDetector(fastArrayList6, string);
            shouldTransform = false;
            if (fabricModDetector.active) {
              int intValue3 = super.doomsDay.nativeBridge.parseInt(classRef);
              if ((intValue3 & 4) == 4) {
                ClientLog.setProtectedCharSeque(
                    new ProtectedStringBuilder(StringTable.STR_STATUS)
                        .appendInt(intValue3)
                        .appendChar(' ')
                        .appendString(string));
                FastArrayList fastArrayList7 = ClassReflectionUtil.findFastArrayList(classRef);
                super.bootstrapContext.createFabricModDetector(fastArrayList7, string);
                FastArrayList fastArrayList8 = ClassReflectionUtil.fromClassRef(classRef);
                int intValue4 = super.bootstrapContext.getInt(fastArrayList8);
                int intValue5 =
                    super.bootstrapContext.findInt(
                        ClassReflectionUtil.parseFastArrayList(classRef));
                if (fabricModDetector.visible || intValue4 > 0 || intValue5 > 0) {
                  super.bootstrapContext.update();
                }
                shouldTransform = true;
              } else if (fabricModDetector.visible) {
                super.bootstrapContext.update();
              }
            }
          }

          ClassTransformer classTransformer;
          if (super.doomsDay.transformerRegistry != null
              && shouldTransform
              && (classTransformer = super.doomsDay.transformerRegistry.getClassTransformer(string))
                  != null
              && !classTransformer.enabled) {
            if (!fastArrayList.supportsObject(classRef)) {
              fastArrayList.matchesObject(classRef);
            } else {
              ProtectedStringBuilder builder;
              (builder = new ProtectedStringBuilder())
                  .appendProtectedCharSeque(StringTable.STR_RETRANSFORM_CLASS);
              builder.appendClassRef(classRef);
              builder.appendProtectedCharSeque(StringTable.STR_ALREADY_EXISTS_IN);
              builder.appendFastArrayList(fastArrayList);
              ClientLog.setProtectedCharSeque(builder);
            }
          }
        }

        long longValue2 = super.doomsDay.readLong();
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_PROCESSED)
                .withLong(longValue2 - longValue)
                .appendProtectedCharSeque(StringTable.STR_MS));
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_FUNC)
                .appendDouble(this.address / 1000000.0)
                .appendProtectedCharSeque(StringTable.STR_MS));
        if (mappedClass.string == null) {
          ClientLog.setProtectedCharSeque(StringTable.STR_WTF_MINECRAFT_CLASS_NOT_RESOLVED);
          new MinecraftPollTask(super.doomsDay).tick();
        }

        super.enabled = false;
        super.doomsDay.readLong();
        Class[] objectArray;
        if ((objectArray =
                    (Class[]) fastArrayList.getObjectArray(new Class[fastArrayList.getIndex()]))
                .length
            == 0) {
          ClientLog.setProtectedCharSeque(StringTable.STR_NOTHING_TO_RETRANSFORM_WEIRD);
        } else {
          int intValue6;
          if ((intValue6 = this.readInt(objectArray)) == 0) {
            super.doomsDay.readLong();
          } else {
            ProtectedStringBuilder builder2;
            (builder2 = new ProtectedStringBuilder())
                .appendProtectedCharSeque(StringTable.STR_UNSUCCESSFUL_RETRANSFORM_ERR);
            builder2.appendInt(intValue6);
            builder2.appendProtectedCharSeque(StringTable.STR_TRY_EACH_ONE);
            ClientLog.setProtectedCharSeque(builder2);

            for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
              Class type2 = objectArray[objectIndex];
              int intValue7 = this.readInt(new Class[] {type2});
              ProtectedStringBuilder builder3;
              (builder3 = new ProtectedStringBuilder())
                  .appendProtectedCharSeque(StringTable.STR_TRANSFORM);
              builder3.appendClassRef(type2);
              builder3.appendProtectedCharSeque(StringTable.STR_SPACE);
              builder3.appendInt(intValue7);
              ClientLog.setProtectedCharSeque(builder3);
            }
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    } else {
      ClientLog.setProtectedCharSeque(StringTable.STR_DONT_GET_ALL_CLASSES);
    }
  }

  @Override
  public final boolean isActive() {
    FastArrayList fastArrayList;
    if ((fastArrayList = this.getFastArrayList()).getIndex() == 0) {
      return true;
    } else {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(StringTable.STR_NCLASSES_WITH_NULL_ACTIVENAME);
      builder.appendChar('\n');

      for (int index = 0; index < fastArrayList.getIndex(); index++) {
        if (((MappedClass) fastArrayList.getObject(index)).string == null) {
          builder.appendCallMarker((CallMarker) fastArrayList.getObject(index));
          builder.appendChar('\n');
        }
      }

      builder.appendChar('\n');
      builder.appendProtectedCharSeque(StringTable.STR_CLASSES_WITH_NOT_NULL_ACTIVENAME);
      builder.appendChar('\n');

      for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
        if (((MappedClass) fastArrayList.getObject(index2)).string != null) {
          builder.appendCallMarker((CallMarker) fastArrayList.getObject(index2));
          builder.appendChar('\n');
        }
      }

      ClientLog.setProtectedCharSeque(builder);
      FastArrayList fastArrayList2 = new FastArrayList(5);

      for (int index3 = fastArrayList.getIndex() - 1; index3 >= 0; index3 += -1) {
        try {
          MappedClass mappedClass = (MappedClass) fastArrayList.getObject(index3);
          this.applyMappedClass(mappedClass, fastArrayList2);
        } catch (Throwable exception) {
          ProtectedStringBuilder builder2;
          (builder2 = new ProtectedStringBuilder()).appendProtectedCharSeque(StringTable.STR_INDEX);
          builder2.appendInt(index3);
          builder2.appendChar(' ');
          builder2.appendFastArrayList(fastArrayList);
          ClientLog.setProtectedCharSeque(builder2);
          ClientLog.applyThrowable(exception);
        }
      }

      if (fastArrayList2.getIndex() > 0) {
        Class[] objectArray =
            (Class[]) fastArrayList2.getObjectArray(new Class[fastArrayList2.getIndex()]);
        this.readInt(objectArray);
      }

      return true;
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
        mappedClass.string = null;
      } else {
        FastArrayList fastArrayList2 = new FastArrayList();
        FastArrayList fastArrayList3 = new FastArrayList();
        FastArrayList fastArrayList4 = new FastArrayList();
        ClassReflectionUtil.applyClassRef(classRef, fastArrayList2, fastArrayList3, fastArrayList4);
        String string = mappedClass.string;
        super.bootstrapContext.setString(string);
        this.applyClassRef(classRef, string);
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

  private void applyClassRef(Class type, String text) {
    ClientState clientState = super.doomsDay.clientState;
    ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
    ClassLoader classLoader = type.getClassLoader();
    if (!ClientConfig.enabled10
        || classLoader == null
        || clientState.classLoader == null
        || classLoader == clientState.classLoader) {
      if (contextClassLoader != classLoader) {
        Thread.currentThread().setContextClassLoader(classLoader);
      }

      try {
        FastArrayList fastArrayList = ClassReflectionUtil.getFastArrayList(type);
        FabricModDetector fabricModDetector;
        if ((fabricModDetector =
                super.bootstrapContext.createFabricModDetector(fastArrayList, text))
            .active) {
          long longValue = DoomsDay.buildLong();
          fastArrayList.update();
          FastArrayList fastArrayList2 = new FastArrayList();
          FastArrayList fastArrayList3 = new FastArrayList();
          ClassReflectionUtil.applyClassRef(type, fastArrayList, fastArrayList2, fastArrayList3);
          super.bootstrapContext.createFabricModDetector(fastArrayList, text);
          this.address = this.address + (DoomsDay.buildLong() - longValue);
          int intValue = super.bootstrapContext.getInt(fastArrayList2);
          int intValue2 = super.bootstrapContext.findInt(fastArrayList3);
          if (fabricModDetector.visible || intValue > 0 || intValue2 > 0) {
            super.bootstrapContext.update();
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      if (contextClassLoader != classLoader) {
        Thread.currentThread().setContextClassLoader(contextClassLoader);
      }
    }
  }

  @Override
  public final void refresh() {
    this.active = false;
    this.classLoaderHookInstaller.equals(Boolean.FALSE);
    FastArrayList fastArrayList = new FastArrayList();
    FastArrayList fastArrayList2 = new FastArrayList();
    FastArrayList fastArrayList3 = super.doomsDay.transformerRegistry.fastArrayList;
    ClassLoader classLoader = super.doomsDay.clientState.classLoader;

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ClassTransformer classTransformer;
      MappedClass mappedClass;
      if ((mappedClass =
                  (classTransformer = (ClassTransformer) fastArrayList3.getObject(index))
                      .mappedClass)
              .string
          != null) {
        if (classTransformer.getByteArray() == null) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_SKIP_UNR)
                  .appendString(mappedClass.string));
        }

        try {
          Class type = classLoader.loadClass(mappedClass.string.replace('/', '.'));
          byte[] bytes = classTransformer.getByteArray();
          if (type != null && bytes != null) {
            fastArrayList.matchesObject(type);
            fastArrayList2.matchesObject(bytes);
          }
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }
      }
    }

    Class[] objectArray =
        (Class[]) fastArrayList.getObjectArray(new Class[fastArrayList.getIndex()]);
    byte[][] objectArray2 =
        (byte[][]) fastArrayList2.getObjectArray(new byte[fastArrayList2.getIndex()][]);
    this.classLoaderHookInstaller.active = true;
    this.classLoaderHookInstaller.fastHashMap = new FastHashMap();
    int intValue = super.doomsDay.nativeBridge.computeInt(objectArray, objectArray2);
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_RED_DONE).appendInt(intValue));
    this.classLoaderHookInstaller.active = false;

    for (int objectIndex = 0; objectIndex < objectArray2.length; objectIndex++) {
      UnsafeMemory.setByteArray(objectArray2[objectIndex]);
    }
  }

  private int readInt(Class[] types) {
    if (super.doomsDay.clientConfig.isFocused()) {
      ClientLog.setProtectedCharSeque(StringTable.STR_RED_DIS);
      return 0;
    } else {
      long address2 = 0L;
      if (super.doomsDay.clientConfig.isStrict()) {
        long longValue = super.doomsDay.nativeBridge.readLong();
        HotSpotVmStructs hotSpotVmStructs = super.doomsDay.hotSpotVmStructs;
        int intValue = super.doomsDay.hotSpotVmStructs.findInt(longValue);
        long id = hotSpotVmStructs.getId();
        address2 = HotSpotVmStructs.UNSAFE.getAddress(id + intValue);
        super.doomsDay.hotSpotVmStructs.putMemory(longValue);
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_HEAD)
                .withLong(address2)
                .appendProtectedCharSeque(StringTable.STR_TO)
                .withLong(longValue));
      }

      long longValue2 = super.doomsDay.readLong();
      FastArrayList fastArrayList = new FastArrayList();
      FastArrayList fastArrayList2 = new FastArrayList();
      HotSpotVmStructs hotSpotVmStructs2;
      if (ClientConfig.cached
          && (hotSpotVmStructs2 = super.doomsDay.getHotSpotVmStructs()) != null) {
        for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
          if (types[typeIndex] != null && super.doomsDay.getInt(types[typeIndex]) != 0) {
            AnnotationAttributeWriter annotationAttribut;
            MethodResetAction methodResetAction;
            if ((methodResetAction =
                    (annotationAttribut =
                            hotSpotVmStructs2
                                .getClassFileReconstru(types[typeIndex])
                                .getAnnotationAttribut())
                        .readMethodResetAction())
                != null) {
              ClientLog.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_RESET_CACHED_FOR)
                      .withObject(annotationAttribut.readClassDumpWriter()));
              annotationAttribut.tick();
              methodResetAction.readValue();
            }

            if (annotationAttribut.readAnnotationAttribut() != null) {
              ClientLog.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_RESET_PREVIOUS_FOR)
                      .withObject(annotationAttribut.readClassDumpWriter()));
              annotationAttribut.execute();
            }
          }
        }
      }

      this.classLoaderHookInstaller.fastHashMap2 = new FastHashMap();

      for (int typeIndex2 = 0; typeIndex2 < types.length; typeIndex2++) {
        this.classLoaderHookInstaller.fastHashMap2.createObject(
            types[typeIndex2], types[typeIndex2]);
      }

      super.doomsDay.nativeBridge.getInt(types);
      long longValue3 = super.doomsDay.readLong();
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_GET_BTCS)
              .withLong(longValue3 - longValue2)
              .appendProtectedCharSeque(StringTable.STR_MS));
      FastArrayList fastArrayList3 = new FastArrayList();
      int intValue2 = super.doomsDay.nativeBridge.createInt();
      byte count = 2;
      if (intValue2 > 3) {
        count = 5;
      } else if (intValue2 > 10) {
        count = 6;
      }

      if (count == 1) {
        for (int typeIndex3 = 0; typeIndex3 < types.length; typeIndex3++) {
          int typeIndex4 = typeIndex3;
          byte[] bytes = null;

          try {
            Class type = types[typeIndex4];
            Object bytes2;
            if (!((bytes2 = this.classLoaderHookInstaller.fastHashMap2.getObject(type))
                instanceof byte[])) {
              continue;
            }

            bytes = (byte[]) bytes2;
            String text = Reflector.constructorInvoker.findString(type);
            boolean active2 = this.active;
            byte[] bytes3 =
                super.doomsDay.transformerRegistry.createByteArray(text, bytes, active2);
            fastArrayList2.matchesObject(bytes3);
            fastArrayList.matchesObject(type);
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }

          UnsafeMemory.setByteArray(bytes);
        }
      } else {
        for (int index = 0; index < count; index++) {
          LoadedClassFilterTask loadedClassFilterTask =
              new LoadedClassFilterTask(
                  fastArrayList, fastArrayList2, this.classLoaderHookInstaller, super.doomsDay);
          fastArrayList3.matchesObject(loadedClassFilterTask);
        }

        for (int typeIndex5 = 0; typeIndex5 < types.length; typeIndex5++) {
          int remainder = typeIndex5 % count;
          ((LoadedClassFilterTask) fastArrayList3.getObject(remainder))
              .fastArrayList3.matchesObject(types[typeIndex5]);
        }

        for (int index2 = 0; index2 < count; index2++) {
          ((LoadedClassFilterTask) fastArrayList3.getObject(index2)).tick();
        }
      }

      for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
        ((LoadedClassFilterTask) fastArrayList3.getObject(index3)).dispatch();
      }

      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_INJECT_TIME)
              .withLong(super.doomsDay.readLong() - longValue3)
              .appendProtectedCharSeque(StringTable.STR_MS));
      Iterator iterator = this.classLoaderHookInstaller.fastHashMap2.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        if ((item = (CollectionPredicate) iterator.next()).object2 instanceof byte[]) {
          UnsafeMemory.setByteArray((byte[]) item.object2);
        }
      }

      this.classLoaderHookInstaller.fastHashMap2.execute();
      this.classLoaderHookInstaller.fastHashMap2 = null;
      this.classLoaderHookInstaller.active = true;
      this.classLoaderHookInstaller.fastHashMap = new FastHashMap();
      Class[] objectArray;
      byte[][] objectArray2;
      synchronized (LoadedClassFilterTask.PROTECTED_APPENDABLE) {
        objectArray = (Class[]) fastArrayList.getObjectArray(new Class[fastArrayList.getIndex()]);
        objectArray2 =
            (byte[][]) fastArrayList2.getObjectArray(new byte[fastArrayList2.getIndex()][]);
      }

      for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
        this.classLoaderHookInstaller.fastHashMap.createObject(
            objectArray[objectIndex], objectArray2[objectIndex]);
      }

      ClientLog.setProtectedCharSeque(StringTable.STR_TRYING);
      intValue2 = super.doomsDay.nativeBridge.computeInt(objectArray, objectArray2);
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_RED_DONE).appendInt(intValue2));

      for (int objectIndex2 = 0; objectIndex2 < objectArray.length; objectIndex2++) {
        this.classLoaderHookInstaller.fastHashMap.findObject(objectArray[objectIndex2]);
      }

      this.classLoaderHookInstaller.active = false;

      for (int objectIndex3 = 0; objectIndex3 < objectArray2.length; objectIndex3++) {
        UnsafeMemory.setByteArray(objectArray2[objectIndex3]);
      }

      if (super.doomsDay.clientConfig.isStrict()) {
        super.doomsDay.hotSpotVmStructs.putMemory(address2);
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_RESET_HEAD).withLong(address2));
      }

      return intValue2;
    }
  }

  @Override
  public final void setMappedClass(MappedClass mappedClass) {
    this.applyMappedClass(mappedClass, null);
  }

  public final void applyMappedClass(MappedClass mappedClass) {
    FastArrayList fastArrayList = new FastArrayList(5);
    this.applyMappedClass(mappedClass, fastArrayList);
    if (fastArrayList.getIndex() > 0) {
      Class[] objectArray =
          (Class[]) fastArrayList.getObjectArray(new Class[fastArrayList.getIndex()]);
      int intValue = this.readInt(objectArray);
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(StringTable.STR_ONE_RETRANSFORM);
      builder.appendInt(intValue);
      ClientLog.setProtectedCharSeque(builder);
    } else {
      ClientLog.setProtectedCharSeque(StringTable.STR_PROCESSED_AND_RESTRANSFORM_NONE);
    }
  }

  @Override
  public final void execute() {
    if (this.classLoaderHookInstaller != null) {
      super.doomsDay.nativeBridge.getInt();
    }
  }
}

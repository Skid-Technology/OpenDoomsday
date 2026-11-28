package com.doomsdayclient.agent;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.processor.ClassProcessor;
import com.doomsdayclient.jvm.AgentReloadLock;
import com.doomsdayclient.jvm.ClassReflectionUtil;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lifecycle.FabricModDetector;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.CharSink;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.ClassLoaderMap;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.CompactArrayList;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;

public class ClassLoaderHookInstaller {
  public FastArrayList fastArrayList;
  public ClientState clientState;
  public BootstrapContext bootstrapContext;
  public DoomsDay doomsDay;
  public boolean enabled = true;
  public AgentReloadLock agentReloadLock = new AgentReloadLock();
  public ClassLoaderThreadLocal classLoaderThreadLocal = new ClassLoaderThreadLocal();
  public BytecodePatchBuffer bytecodePatchBuffer;
  public byte[] bytes;
  public volatile boolean active;
  private static CharSink charSink = new ProtectedAppendable();
  public FastHashMap fastHashMap = new ClassLoaderMap();
  public FastHashMap fastHashMap2;
  public final CompactArrayList compactArrayList = new CompactArrayList();
  public static long address;
  public static long handle;

  public ClassLoaderHookInstaller(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.bootstrapContext = doomsDay2.bootstrapContext;
    this.clientState = doomsDay2.clientState;
    if (doomsDay2.ticks == DoomsDay.count
        || doomsDay2.ticks == DoomsDay.size
        || doomsDay2.ticks == DoomsDay.index) {
      this.bytecodePatchBuffer = new BytecodePatchBuffer();
      DoomsDay.bytecodePatchBuffer = this.bytecodePatchBuffer;
    }
  }

  private static boolean matchesByteArray(byte[] bytes2, byte[] bytes3) {
    if (bytes2 == bytes3) {
      return true;
    } else if (bytes2 != null && bytes3 != null) {
      int count = bytes2.length;
      if (bytes3.length != count) {
        return false;
      } else {
        for (int byteIndex = 0; byteIndex < count; byteIndex++) {
          if (bytes2[byteIndex] != bytes3[byteIndex]) {
            return false;
          }
        }

        return true;
      }
    } else {
      return false;
    }
  }

  public Object getObject(Object input) {
    Object[] args = (Object[]) input;
    boolean[] flags = (boolean[]) this.classLoaderThreadLocal.get();
    ClassLoader classLoader = (ClassLoader) args[0];
    String string = (String) args[1];
    Object value = args[2];
    byte[] classBytes = (byte[]) args[4];
    if (value != null) {
      if (this.fastHashMap2 != null && this.fastHashMap2.getObject(value) != null) {
        this.fastHashMap2.createObject(value, classBytes.clone());
      }

      if (this.active) {
        byte[] bytes2;
        if ((bytes2 = (byte[]) this.fastHashMap.getObject(value)) != null
            && !matchesByteArray(bytes2, classBytes)) {
          return bytes2;
        }

        return null;
      }
    }

    if (flags[0]) {
      return null;
    } else {
      if ((this.doomsDay.ticks == DoomsDay.offset || this.doomsDay.ticks == DoomsDay.size)
          && string != null
          && !this.clientState.enabled
          && StringTable.STR_CPW_MODS_MODLAUNCHER_TRANSFORMINGC.checkString(string)) {
        this.clientState.enabled = true;
        this.clientState.string = string.replace('/', '.');
        ClientLog.setProtectedCharSeque(StringTable.STR_TRANSFORM_CLASS_LOADER_FOUND);
      }

      flags[0] = true;
      long longValue = this.doomsDay.createLong();

      try {
        if (classLoader == this.doomsDay.getClass().getClassLoader()) {
          return null;
        } else {
          if (string != null) {
            if (string.startsWith("java/")) {
              return null;
            }

            if (string.startsWith("jdk/")) {
              return null;
            }
          }

          try {
            ClassReader classReader = new ClassReader(classBytes);
            long longValue2 = this.doomsDay.createLong();
            AgentClassVisitor agentClassVisitor =
                AgentClassVisitor.getAgentClassVisitor(classReader);
            long longValue3 = this.doomsDay.createLong();
            handle += longValue3 - longValue2;
            string = agentClassVisitor.string;
            if (this.bytecodePatchBuffer != null) {
              this.bytecodePatchBuffer.applyString(
                  agentClassVisitor.string, agentClassVisitor.string2, agentClassVisitor.strings);
            }

            this.bootstrapContext.setString(string);
            FastArrayList fastArrayList2 = ClassReflectionUtil.getFastArrayList(agentClassVisitor);
            if (!this.bootstrapContext.matchesFastArrayList(fastArrayList2)) {
              return null;
            } else {
              if ((this.doomsDay.ticks == DoomsDay.offset || this.doomsDay.ticks == DoomsDay.size)
                  && this.clientState.enabled) {
                if (this.clientState.classLoader != null
                    && classLoader != this.clientState.classLoader) {
                  ClientLog.onProtectedCharSeque(
                      new ProtectedStringBuilder(StringTable.STR_SKIP_LOADER_1)
                          .withObject(classLoader)
                          .appendChar(' ')
                          .withObject(this.clientState.classLoader));
                  return null;
                }

                if (this.clientState.string != null
                    && classLoader != null
                    && !classLoader.getClass().getName().equals(this.clientState.string)) {
                  ClientLog.onProtectedCharSeque(
                      new ProtectedStringBuilder(StringTable.STR_SKIP_LOADER_2)
                          .withObject(classLoader));
                  return null;
                }
              }

              FabricModDetector fabricModDetector;
              if ((fabricModDetector =
                      this.bootstrapContext.createFabricModDetector(fastArrayList2, string))
                  .active) {
                int intValue =
                    this.bootstrapContext.getInt(
                        ClassReflectionUtil.fromAgentClassVisitor(agentClassVisitor));
                int intValue2 =
                    this.bootstrapContext.findInt(
                        ClassReflectionUtil.findFastArrayList(agentClassVisitor));
                if (fabricModDetector.enabled) {
                  if (this.clientState.classLoader == null) {
                    this.clientState.classLoader = classLoader;
                    this.doomsDay.applyClassLoader(classLoader, string);
                  } else if (this.clientState.classLoader != classLoader) {
                    this.clientState.active = true;
                    ClientLog.onProtectedCharSeque(
                        new ProtectedStringBuilder(
                                StringTable.STR_WTF_DIFFERENT_MINECRAFT_LOADER_CLA2)
                            .appendString(string));
                    ClientLog.onProtectedCharSeque(
                        new ProtectedStringBuilder()
                            .withObject(this.clientState.classLoader)
                            .appendProtectedCharSeque(StringTable.STR_SPACE)
                            .withObject(classLoader)
                            .appendChar(' ')
                            .appendClassRef(classLoader.getClass()));
                  }
                }

                ClassProcessor classProcessor = this.doomsDay.classProcessor;
                if ((this.doomsDay.classProcessor == null || !classProcessor.isEnabled())
                    && (fabricModDetector.visible || intValue > 0 || intValue2 > 0)) {
                  this.bootstrapContext.update();
                }
              }

              if (value != null
                  && this.fastHashMap2 != null
                  && this.fastHashMap2.getObject(value) != null) {
                return null;
              } else if (this.doomsDay.transformerRegistry == null) {
                return null;
              } else {
                boolean enabled2 = this.enabled;
                byte[] bytes3 =
                    this.doomsDay.transformerRegistry.createByteArray(string, classBytes, enabled2);
                if (this.doomsDay.clientConfig.isInitialized()
                    || this.doomsDay.clientConfig.isInverted()
                    || WindowsEnvironmentKeys.isSupported()
                        && (this.doomsDay.ticks == DoomsDay.index
                            || this.doomsDay.ticks == DoomsDay.offset)) {
                  return bytes3;
                } else if (bytes3 == null) {
                  return null;
                } else {
                  CollectionPredicate collectionPredicate =
                      new CollectionPredicate(classLoader, string);
                  DirectClassRedefiner directClassRedefiner =
                      new DirectClassRedefiner(
                          this, string, classLoader, bytes3, collectionPredicate, classBytes);
                  if (this.compactArrayList.getInt(collectionPredicate) < 3) {
                    directClassRedefiner.tick();
                  }

                  return null;
                }
              }
            }
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
            return null;
          }
        }
      } finally {
        address = address + (this.doomsDay.createLong() - longValue);
        flags[0] = false;
      }
    }
  }

  @Override
  public boolean equals(Object enabled2) {
    if (enabled2 != null && enabled2.getClass() == Boolean.class) {
      this.enabled = (Boolean) enabled2;
      return true;
    } else {
      return false;
    }
  }

  public String getString(byte[] bytes2) {
    int[] intValues;
    (intValues = new int[21])[3] = 4;
    intValues[4] = 4;
    intValues[5] = 8;
    intValues[6] = 8;
    intValues[7] = 2;
    intValues[8] = 2;
    intValues[9] = 4;
    intValues[10] = 4;
    intValues[11] = 4;
    intValues[12] = 4;
    intValues[15] = 3;
    intValues[16] = 2;
    intValues[17] = 4;
    intValues[18] = 4;
    intValues[19] = 2;
    intValues[20] = 2;
    int count = createInt(bytes2, 8);
    int byteIndex = 10;
    int[] integers = (int[]) this.agentReloadLock.get();

    for (int integerIndex = 1; integerIndex < count; integerIndex++) {
      int index = bytes2[byteIndex];
      byteIndex++;
      if (index == 1) {
        integers[integerIndex] = byteIndex;
        index = createInt(bytes2, byteIndex);
        byteIndex += 2;
        byteIndex += index;
      } else {
        if (index == 7) {
          integers[integerIndex] = byteIndex;
        } else if (index == 6 || index == 5) {
          byteIndex += intValues[index];
          integerIndex++;
          continue;
        }

        byteIndex += intValues[index];
      }
    }

    byteIndex += 2;
    int integerIndex2 = createInt(bytes2, byteIndex);
    int integerIndex3 = integers[integerIndex2];
    integerIndex3 = createInt(bytes2, integerIndex3);
    byteIndex = integers[integerIndex3];
    int intValue = createInt(bytes2, byteIndex);
    byteIndex += 2;
    return new String(bytes2, byteIndex, intValue);
  }

  private static int createInt(byte[] bytes2, int byteIndex) {
    int intValue = bytes2[byteIndex] & 255;
    int intValue2 = bytes2[byteIndex + 1] & 255;
    return (intValue << 8) + intValue2;
  }

  public static CharSink getCharSink() {
    return charSink;
  }
}

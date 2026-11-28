package com.doomsdayclient.platform.mod;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.json.JsonParser;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.client.GameVersionProvider;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.platform.probe.ZipEntryProbe;
import com.doomsdayclient.platform.probe.ZipInputProbe;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.ByteBufferWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class FabricModMenuHider {
  private static Class classRef;
  private static boolean enabled;
  private static Map<Object, Object> map;
  private static Map<Object, Object> map2;
  private static Map<Object, Object> map3 = new HashMap();
  private static Map<Object, Object> map4 = new HashMap();
  private static Map<Object, Object> map5 = new HashMap();
  private static JvmMemberAccessor jvmMemberAccessor;

  static {
    new HashMap();
  }

  private static void initialize() {
    try {
      if (!enabled) {
        enabled = true;
        JvmMemberAccessor jvmMemberAccessor2 =
            Reflector.createJvmMemberAccessor(
                classRef =
                    ClientState.clientState.classLoader.loadClass(
                        StringTable.STR_COM_TERRAFORMERSMC_MODMENU_MODMENU.readString()),
                StringTable.STR_MODS.readString());
        JvmMemberAccessor jvmMemberAccessor3 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_ROOT_MODS.readString());
        Reflector.createJvmMemberAccessor(classRef, StringTable.STR_PARENT_MAP.readString());
        jvmMemberAccessor =
            Reflector.createJvmMemberAccessor(
                classRef, StringTable.STR_CACHEDDISPLAYEDMODCOUNT.readString());
        map = (Map) jvmMemberAccessor2.readObject(classRef);
        map2 = (Map) jvmMemberAccessor3.readObject(classRef);
        map3.putAll(map);
        map4.putAll(map2);
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public static boolean matchesString(String text) {
    initialize();
    return (map3.get(text) != null);
  }

  public static boolean supportsString(String text) {
    return (map5.get(text) != null);
  }

  public static boolean containsString(String text) {
    try {
      initialize();
      Object value;
      if ((value = map3.get(text)) == null) {
        return false;
      }

      if (!supportsString(text)) {
        map5.put(text, value);
        map.remove(text);
        map2.remove(text);
        jvmMemberAccessor.writeObject(classRef, -1);
        return true;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return false;
    }

    return false;
  }

  public static int getInt() {
    try {
      initialize();
      int length = map5.size();
      map5.clear();
      map.clear();
      map.putAll(map3);
      map2.clear();
      map2.putAll(map4);
      jvmMemberAccessor.writeObject(classRef, -1);
      return length;
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return 0;
    }
  }

  public static boolean checkString(String text) {
    try {
      initialize();
      if (!supportsString(text)) {
        return false;
      } else {
        map5.remove(text);
        if (map3.get(text) != null) {
          map.put(text, map3.get(text));
        }

        if (map4.get(text) != null) {
          map2.put(text, map4.get(text));
        }

        jvmMemberAccessor.writeObject(classRef, -1);
        return true;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return false;
    }
  }

  public static FastArrayList getFastArrayList() {
    if (!ClientState.supported) {
      return readFastArrayList();
    } else {
      try {
        initialize();
        FastArrayList fastArrayList = new FastArrayList(map.size());

        for (Entry entry : map.entrySet()) {
          fastArrayList.matchesObject((String) entry.getKey());
        }

        return fastArrayList;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        return null;
      }
    }
  }

  private static FastArrayList readFastArrayList() {
    try {
      FileSystemProbe fileSystemProbe;
      if (!(fileSystemProbe =
              new FileSystemProbe(
                  GameVersionProvider.getGameVersionProvide().computeObject(),
                  StringTable.STR_MODS2.readString()))
          .isActive()) {
        return null;
      } else {
        FastArrayList fastArrayList = new FastArrayList();
        FileSystemProbe[] fileSystemProbeArray = fileSystemProbe.getFileSystemProbeArray();

        for (int fileSystemProbeIndex = 0;
            fileSystemProbeIndex < fileSystemProbeArray.length;
            fileSystemProbeIndex++) {
          FileSystemProbe fileSystemProbe2;
          if (!(fileSystemProbe2 = fileSystemProbeArray[fileSystemProbeIndex]).isValid()) {
            try {
              ZipInputProbe zipInputProbe = new ZipInputProbe(fileSystemProbe2);
              ByteBufferWriter byteBufferWriter = new ByteBufferWriter();
              byte[] byteValues = new byte[2048];

              ZipEntryProbe zipEntryProbe;
              while ((zipEntryProbe = zipInputProbe.getZipEntryProbe()) != null) {
                try {
                  if (StringTable.STR_FABRIC_MOD_JSON.matchesProtectedCharSeque(
                      zipEntryProbe.getProtectedString())) {
                    byteBufferWriter.update();

                    int bytesRead;
                    while ((bytesRead = zipInputProbe.getInt(byteValues)) != -1) {
                      byteBufferWriter.applyByteArray(byteValues, 0, bytesRead);
                    }

                    byte[] bytes = byteBufferWriter.getByteArray();
                    ProtectedString text = new ProtectedString(bytes);
                    ProtectedString text2;
                    if ((text2 =
                            (ProtectedString)
                                ((JsonObject) new JsonParser().getObject(text))
                                    .getObject(StringTable.STR_ID))
                        != null) {
                      fastArrayList.matchesObject(text2.readString());
                    }
                  }
                } catch (Throwable exception) {
                  ClientLog.applyThrowable(exception);
                }
              }

              zipInputProbe.execute();
            } catch (Throwable exception2) {
              ClientLog.applyThrowable(exception2);
            }
          }
        }

        return fastArrayList.getIndex() == 0 ? null : fastArrayList;
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
      return null;
    }
  }

  public static ProtectedString getProtectedString(String text) {
    try {
      FileSystemProbe fileSystemProbe;
      if (!(fileSystemProbe =
              new FileSystemProbe(
                  GameVersionProvider.getGameVersionProvide().computeObject(),
                  StringTable.STR_MODS2.readString()))
          .isActive()) {
        return null;
      } else {
        FileSystemProbe[] fileSystemProbeArray = fileSystemProbe.getFileSystemProbeArray();

        for (int fileSystemProbeIndex = 0;
            fileSystemProbeIndex < fileSystemProbeArray.length;
            fileSystemProbeIndex++) {
          FileSystemProbe fileSystemProbe2;
          if (!(fileSystemProbe2 = fileSystemProbeArray[fileSystemProbeIndex]).isValid()) {
            try {
              ZipInputProbe zipInputProbe = new ZipInputProbe(fileSystemProbe2);
              ByteBufferWriter byteBufferWriter = new ByteBufferWriter();
              byte[] byteValues = new byte[2048];

              ZipEntryProbe zipEntryProbe;
              while ((zipEntryProbe = zipInputProbe.getZipEntryProbe()) != null) {
                try {
                  if (StringTable.STR_FABRIC_MOD_JSON.matchesProtectedCharSeque(
                      zipEntryProbe.getProtectedString())) {
                    byteBufferWriter.update();

                    int bytesRead;
                    while ((bytesRead = zipInputProbe.getInt(byteValues)) != -1) {
                      byteBufferWriter.applyByteArray(byteValues, 0, bytesRead);
                    }

                    byte[] bytes = byteBufferWriter.getByteArray();
                    ProtectedString text2 = new ProtectedString(bytes);
                    ProtectedString text3;
                    if ((text3 =
                                (ProtectedString)
                                    ((JsonObject) new JsonParser().getObject(text2))
                                        .getObject(StringTable.STR_ID))
                            != null
                        && text3.checkString(text)) {
                      zipInputProbe.execute();
                      return new ProtectedString(fileSystemProbe2.getProtectedString());
                    }
                  }
                } catch (Throwable exception) {
                  ClientLog.applyThrowable(exception);
                }
              }

              zipInputProbe.execute();
            } catch (Throwable exception2) {
              ClientLog.applyThrowable(exception2);
            }
          }
        }

        return null;
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
      return null;
    }
  }
}

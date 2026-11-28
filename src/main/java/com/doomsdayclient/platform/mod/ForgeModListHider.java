package com.doomsdayclient.platform.mod;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class ForgeModListHider {
  private static Class classRef;
  private static Class classRef2;
  private static JvmMemberAccessor jvmMemberAccessor;
  private static JvmMemberAccessor jvmMemberAccessor2;
  private static JvmMemberAccessor jvmMemberAccessor3;
  private static JvmMemberAccessor jvmMemberAccessor4;
  private static JvmMemberAccessor jvmMemberAccessor5;
  private static JvmMemberAccessor jvmMemberAccessor6;
  private static JvmMemberAccessor jvmMemberAccessor7;
  private static JvmMethodInvoker jvmMethodInvoker;
  private static JvmMethodInvoker jvmMethodInvoker2;
  private static JvmMemberAccessor jvmMemberAccessor8;
  private static Object object;
  private static Class classRef3;
  private static JvmMemberAccessor jvmMemberAccessor9;
  private static Map<Object, Object> map = new HashMap();
  private static Map<Object, Object> map2 = new HashMap();
  private static Map<Object, Object> map3 = new HashMap();
  private static List list;
  private static Map<Object, Object> map4;
  private static List list2;
  private static Map<Object, Object> map5;
  private static List list3;
  private static List list4;
  private static boolean enabled;

  private static void initialize() {
    try {
      if (!enabled) {
        jvmMemberAccessor =
            Reflector.createJvmMemberAccessor(
                classRef =
                    ClientState.clientState.classLoader.loadClass(
                        StringTable.STR_NET_MINECRAFTFORGE_FML_MODLIST.readString()),
                StringTable.STR_INSTANCE.readString());
        jvmMemberAccessor3 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_SORTEDLIST.readString());
        jvmMemberAccessor2 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_MODFILES.readString());
        jvmMemberAccessor4 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_FILEBYID.readString());
        jvmMemberAccessor5 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_MODS2.readString());
        jvmMemberAccessor6 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_INDEXEDMODS.readString());
        jvmMemberAccessor7 =
            Reflector.createJvmMemberAccessor(
                classRef, StringTable.STR_SORTEDCONTAINERS.readString());
        object = jvmMemberAccessor.readObject(classRef);
        jvmMemberAccessor9 =
            Reflector.createJvmMemberAccessor(
                classRef3 =
                    ClientState.clientState.classLoader.loadClass(
                        StringTable.STR_NET_MINECRAFTFORGE_FML_LOADING_MOD3.readString()),
                StringTable.STR_MODID.readString());
        Reflector.createJvmMemberAccessor(classRef3, StringTable.STR_DISPLAYNAME.readString());
        List list5 = (List) jvmMemberAccessor3.readObject(object);
        if (list == null) {
          list = list5;
        }

        Map<Object, Object> map42 = (Map) jvmMemberAccessor4.readObject(object);
        if (map4 == null) {
          map4 = map42;
        }

        list5 = (List) jvmMemberAccessor2.readObject(object);
        if (list2 == null) {
          list2 = list5;
        }

        Map<Object, Object> map52 = (Map) jvmMemberAccessor6.readObject(object);
        if (map5 == null) {
          map5 = map52;
        }

        list5 = (List) jvmMemberAccessor5.readObject(object);
        if (list3 == null) {
          list3 = list5;
        }

        if (jvmMemberAccessor7 != null) {
          list5 = (List) jvmMemberAccessor7.readObject(object);
          if (list4 == null) {
            list4 = list5;
          }
        }

        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_18_2)) {
          try {
            classRef2 =
                ClientState.clientState.classLoader.loadClass(
                    StringTable.STR_NET_MINECRAFTFORGE_INTERNAL_BRANDI.readString());
          } catch (Throwable exception) {
            classRef2 =
                ClientState.clientState.classLoader.loadClass(
                    StringTable.STR_NET_MINECRAFTFORGE_FML_BRANDINGCON.readString());
          }
        } else {
          try {
            classRef2 =
                ClientState.clientState.classLoader.loadClass(
                    StringTable.STR_NET_MINECRAFTFORGE_FML_BRANDINGCON.readString());
          } catch (Throwable exception2) {
            classRef2 =
                ClientState.clientState.classLoader.loadClass(
                    StringTable.STR_NET_MINECRAFTFORGE_INTERNAL_BRANDI.readString());
          }
        }

        jvmMemberAccessor8 =
            Reflector.createJvmMemberAccessor(classRef2, StringTable.STR_BRANDINGS.readString());
        jvmMethodInvoker =
            Reflector.getJvmMethodInvoker(
                Reflector.createReflectionBinding(
                    ClientState.clientState.classLoader.loadClass(
                        StringTable.STR_NET_MINECRAFTFORGE_FML_LOADING_MOD2.readString()),
                    StringTable.STR_GETFILE,
                    StringTable.STR_LNET_MINECRAFTFORGE_FML_LOADING_MO,
                    false));
        jvmMethodInvoker2 =
            Reflector.getJvmMethodInvoker(
                Reflector.createReflectionBinding(
                    ClientState.clientState.classLoader.loadClass(
                        StringTable.STR_NET_MINECRAFTFORGE_FML_LOADING_MOD.readString()),
                    StringTable.STR_GETFILEPATH,
                    StringTable.STR_LJAVA_NIO_FILE_PATH));
        enabled = true;
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  private static final Object getObject(String text) {
    for (int listIndex = 0; listIndex < list.size(); listIndex++) {
      Object value = list.get(listIndex);
      if (((String) jvmMemberAccessor9.readObject(value)).equals(text)) {
        return value;
      }
    }

    return null;
  }

  private static void resetState() {
    ArrayList items = new ArrayList();

    for (int listIndex = 0; listIndex < list.size(); listIndex++) {
      if (!map.containsValue(list.get(listIndex))) {
        items.add(list.get(listIndex));
      }
    }

    jvmMemberAccessor3.writeObject(object, items);
    HashMap entries = new HashMap();

    for (Entry entry : map4.entrySet()) {
      if (!map2.containsValue(entry.getValue())) {
        entries.put(entry.getKey(), entry.getValue());
      }
    }

    jvmMemberAccessor4.writeObject(object, entries);
    items = new ArrayList();

    for (int list2Index = 0; list2Index < list2.size(); list2Index++) {
      if (!map.containsValue(list2.get(list2Index))) {
        items.add(list2.get(list2Index));
      }
    }

    jvmMemberAccessor2.writeObject(object, items);
    HashMap entries2 = new HashMap();

    for (Entry entry2 : map5.entrySet()) {
      if (!map3.containsValue(entry2.getValue())) {
        entries2.put(entry2.getKey(), entry2.getValue());
      }
    }

    jvmMemberAccessor6.writeObject(object, entries2);
    items = new ArrayList();

    for (int list3Index = 0; list3Index < list3.size(); list3Index++) {
      if (!map3.containsValue(list3.get(list3Index))) {
        items.add(list3.get(list3Index));
      }
    }

    jvmMemberAccessor5.writeObject(object, items);
    if (list4 != null) {
      items = new ArrayList();

      for (int list4Index = 0; list4Index < list4.size(); list4Index++) {
        if (!map3.containsValue(list4.get(list4Index))) {
          items.add(list4.get(list4Index));
        }
      }

      jvmMemberAccessor7.writeObject(object, items);
    }

    if (jvmMemberAccessor8 != null) {
      jvmMemberAccessor8.writeObject(classRef2, null);
    }
  }

  public static boolean matchesString(String text) {
    initialize();
    return (getObject(text) != null);
  }

  public static boolean supportsString(String text) {
    return (map.get(text) != null);
  }

  public static boolean containsString(String text) {
    try {
      initialize();
      Object value;
      if ((value = getObject(text)) == null) {
        return false;
      } else if (supportsString(text)) {
        return false;
      } else {
        map.put(text, value);
        value = map4.get(text);
        map2.put(text, value);
        value = map5.get(text);
        map3.put(text, value);
        resetState();
        return true;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return false;
    }
  }

  public static int getInt() {
    try {
      initialize();
      int length = map.size();
      map.clear();
      map2.clear();
      map3.clear();
      resetState();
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
        map.remove(text);
        map2.remove(text);
        map3.remove(text);
        resetState();
        return true;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return false;
    }
  }

  public static FastArrayList getFastArrayList() {
    try {
      initialize();
      Map<Object, Object> entries = (Map) jvmMemberAccessor6.readObject(object);
      FastArrayList fastArrayList = new FastArrayList(map5.size());

      for (Entry entry : entries.entrySet()) {
        fastArrayList.matchesObject((String) entry.getKey());
      }

      return fastArrayList;
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }

  public static ProtectedString getProtectedString(String text) {
    try {
      initialize();
      Object value = map4.get(text);
      value = jvmMethodInvoker.createObject(value);
      Path filePath = (Path) jvmMethodInvoker2.createObject(value);
      return new ProtectedString(filePath.toFile().getAbsolutePath());
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }
}

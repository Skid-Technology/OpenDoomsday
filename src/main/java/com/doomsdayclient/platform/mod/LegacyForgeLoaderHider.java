package com.doomsdayclient.platform.mod;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class LegacyForgeLoaderHider {
  private static boolean enabled;
  private static Class classRef;
  private static Class classRef2;
  private static Class classRef3;
  private static JvmMethodInvoker jvmMethodInvoker;
  private static JvmMethodInvoker jvmMethodInvoker2;
  private static JvmMemberAccessor jvmMemberAccessor;
  private static JvmMemberAccessor jvmMemberAccessor2;
  private static JvmMemberAccessor jvmMemberAccessor3;
  private static Object object;
  private static Map<Object, Object> map;
  private static List list;
  private static List list2;
  private static Map<Object, Object> map2;
  private static Map<Object, Object> map3;
  private static Map<Object, Object> map4 = new HashMap();
  private static JvmMemberAccessor jvmMemberAccessor4;
  private static JvmMemberAccessor jvmMemberAccessor5;
  private static Object object2;
  private static Class classRef4;
  private static JvmMemberAccessor jvmMemberAccessor6;
  private static JvmMemberAccessor jvmMemberAccessor7;
  private static JvmMemberAccessor jvmMemberAccessor8;
  private static JvmMemberAccessor jvmMemberAccessor9;
  private static Object object3;
  private static Object object4;

  private static void initialize() {
    try {
      if (!enabled) {
        classRef =
            ClientState.clientState.classLoader.loadClass(
                StringTable.STR_NET_MINECRAFTFORGE_FML_COMMON_LOAD2.readString());
        classRef2 =
            ClientState.clientState.classLoader.loadClass(
                StringTable.STR_NET_MINECRAFTFORGE_FML_COMMON_LOAD.readString());
        classRef3 =
            ClientState.clientState.classLoader.loadClass(
                StringTable.STR_NET_MINECRAFTFORGE_FML_COMMON_FMLC.readString());
        jvmMethodInvoker =
            Reflector.findJvmMethodInvoker(
                Reflector.createReflectionBinding(
                    classRef,
                    StringTable.STR_INSTANCE2,
                    StringTable.STR_LNET_MINECRAFTFORGE_FML_COMMON_LOA,
                    true));
        jvmMemberAccessor =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_MODS2.readString());
        jvmMemberAccessor2 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_NAMEDMODS.readString());
        jvmMemberAccessor3 =
            Reflector.createJvmMemberAccessor(classRef, StringTable.STR_MODCONTROLLER.readString());
        object = jvmMethodInvoker.createObject(classRef);
        jvmMemberAccessor4 =
            Reflector.createJvmMemberAccessor(
                classRef2, StringTable.STR_ACTIVEMODLIST.readString());
        jvmMemberAccessor5 =
            Reflector.createJvmMemberAccessor(
                classRef2, StringTable.STR_MODOBJECTLIST.readString());
        jvmMethodInvoker2 =
            Reflector.findJvmMethodInvoker(
                Reflector.createReflectionBinding(
                    ClientState.clientState.classLoader.loadClass(
                        StringTable.STR_NET_MINECRAFTFORGE_FML_COMMON_MODC.readString()),
                    StringTable.STR_GETSOURCE,
                    StringTable.STR_LJAVA_IO_FILE));
        map = (Map) jvmMemberAccessor2.readObject(object);
        list = (List) jvmMemberAccessor.readObject(object);
        object2 = jvmMemberAccessor3.readObject(object);
        list2 = (List) jvmMemberAccessor4.readObject(object2);
        map2 = (Map) jvmMemberAccessor5.readObject(object2);
        jvmMemberAccessor6 =
            Reflector.createJvmMemberAccessor(
                classRef4 =
                    ClientState.clientState.classLoader.loadClass(
                        StringTable.STR_NET_MINECRAFTFORGE_FML_COMMON_NETW.readString()),
                StringTable.STR_INSTANCE.readString());
        jvmMemberAccessor7 =
            Reflector.createJvmMemberAccessor(classRef4, StringTable.STR_REGISTRY.readString());
        object3 = jvmMemberAccessor6.readObject(classRef4);
        map3 = (Map) jvmMemberAccessor7.readObject(object3);
        jvmMemberAccessor8 =
            Reflector.createJvmMemberAccessor(classRef3, StringTable.STR_INSTANCE.readString());
        jvmMemberAccessor9 =
            Reflector.createJvmMemberAccessor(classRef3, StringTable.STR_BRANDINGS.readString());
        object4 = jvmMemberAccessor8.readObject(classRef3);
        enabled = true;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  private static final Object getObject(String text) {
    return map.get(text);
  }

  private static void resetState() {
    HashMap entries = new HashMap();

    for (Entry entry : map.entrySet()) {
      if (!map4.containsValue(entry.getValue())) {
        entries.put((String) entry.getKey(), entry.getValue());
      }
    }

    jvmMemberAccessor2.writeObject(object, ImmutableMap.copyOf(entries));
    ArrayList items = new ArrayList();

    for (Object value : list) {
      if (!map4.containsValue(value)) {
        items.add(value);
      }
    }

    jvmMemberAccessor.writeObject(object, ImmutableList.copyOf(items));
    ArrayList items2 = new ArrayList();

    for (Object value2 : list2) {
      if (!map4.containsValue(value2)) {
        items2.add(value2);
      }
    }

    jvmMemberAccessor4.writeObject(object2, items2);
    entries = new HashMap();

    for (Entry entry2 : map2.entrySet()) {
      if (!map4.containsValue(entry2.getValue())) {
        entries.put(entry2.getKey(), entry2.getValue());
      }
    }

    jvmMemberAccessor5.writeObject(object2, entries);
    HashMap entries2 = new HashMap();

    for (Entry entry3 : map3.entrySet()) {
      if (!map4.containsValue(entry3.getValue())) {
        entries2.put(entry3.getKey(), entry3.getValue());
      }
    }

    jvmMemberAccessor7.writeObject(object3, entries2);
    jvmMemberAccessor9.writeObject(object4, null);
  }

  public static boolean matchesString(String text) {
    initialize();
    return (getObject(text) != null);
  }

  public static boolean supportsString(String text) {
    return (map4.get(text) != null);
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
        map4.put(text, value);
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
      int length = map4.size();
      map4.clear();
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
        map4.remove(text);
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
      Map<Object, Object> entries = (Map) jvmMemberAccessor2.readObject(object);
      FastArrayList fastArrayList = new FastArrayList(entries.size());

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
      Object value = map.get(text);
      File sourceFile = (File) jvmMethodInvoker2.createObject(value);
      return new ProtectedString(sourceFile.getAbsolutePath());
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }
}

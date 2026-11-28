package com.doomsdayclient.mc.registry;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public abstract class RegistryAccessor {
  public static final byte KIND = 1;
  public static final byte TAG = 2;
  public static final byte OPCODE = 3;
  public static final byte FLAGS = 4;
  public static final byte STATE = 5;
  public static final byte MODE = 6;
  public static final byte PRIORITY = 7;
  public static final byte LEVEL = 8;
  public static final byte TYPE_CODE = 9;
  public static final byte KIND2 = 10;
  public static final byte KIND3 = 11;
  public static final byte KIND4 = 12;
  public static final byte KIND5 = 13;
  public static final byte KIND6 = 14;
  public static final byte KIND7 = 15;
  public static final byte KIND8 = 16;
  public static final byte KIND9 = 17;
  public static final byte KIND10 = 18;
  public static final byte KIND11 = 19;
  public static final byte KIND12 = 20;
  public static final byte KIND13 = 21;
  public static final byte KIND14 = 22;
  public static final byte KIND15 = 23;
  public static final byte KIND16 = 24;
  public static final byte KIND17 = 25;
  public static final byte KIND18 = 26;
  public static final byte KIND19 = 27;
  public static final byte KIND20 = 28;
  public static final byte KIND21 = 29;
  public static final byte KIND22 = 30;
  public static final byte KIND23 = 31;
  public static final byte KIND24 = 32;
  public static final byte KIND25 = 33;
  public static final byte KIND26 = 34;
  public static final byte KIND27 = 35;
  public static final byte KIND28 = 36;
  public static final byte KIND29 = 37;
  public static final byte KIND30 = 38;
  public static final byte KIND31 = 39;
  public static final byte KIND32 = 40;
  private static RegistryAccessor registryAccessor;

  private static RegistryAccessor getRegistryAccessor() {
    if (registryAccessor == null) {
      registryAccessor = readRegistryAccessor();
    }

    return registryAccessor;
  }

  public static ProtectedString findProtectedString(int intValue) {
    return getRegistryAccessor().getProtectedString(intValue);
  }

  public static Object fromInt(int intValue) {
    return getRegistryAccessor().findObject(intValue);
  }

  public static int parseInt(Object value) {
    return getRegistryAccessor().getInt(value);
  }

  public static Object computeObject(int intValue, int intValue2, int intValue3) {
    return getRegistryAccessor().createObject(intValue, intValue2, intValue3);
  }

  public static boolean supportsInt(int intValue, Object value) {
    return getRegistryAccessor().matchesInt(intValue, value);
  }

  public static boolean containsObject(Object value, int intValue) {
    return getRegistryAccessor().matchesObject(value, intValue);
  }

  public static boolean checkObject(Object value, int intValue) {
    return getRegistryAccessor().supportsObject(value, intValue);
  }

  public static Object computeObject(Object value, int intValue) {
    return getRegistryAccessor().createObject(value, intValue);
  }

  public static void updateObject(Object value, Object value2) {
    getRegistryAccessor().applyObject(value, value2);
  }

  public static int createInt(Object value) {
    return getRegistryAccessor().findInt(value);
  }

  public static Object parseObject(Object value) {
    return getRegistryAccessor().findObject(value);
  }

  public static Object parseObject(int intValue) {
    return getRegistryAccessor().getObject(intValue);
  }

  public static Object createObject(Object value) {
    return getRegistryAccessor().getObject(value);
  }

  public static void processObject(Object value, FastArrayList fastArrayList) {
    getRegistryAccessor().applyObject(value, fastArrayList);
  }

  public static void dispatch(Object value, FastArrayList fastArrayList) {
    getRegistryAccessor().updateObject(value, fastArrayList);
  }

  public static void applyObject2(Object value, FastArrayList fastArrayList) {
    getRegistryAccessor().writeObject(value, fastArrayList);
  }

  public static int lookupInt(Object value) {
    return getRegistryAccessor().fromObject(value);
  }

  public static boolean supportsObject(Object value) {
    return getRegistryAccessor().matchesObject(value);
  }

  public static int getInt() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
      return 23;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
      return 27;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return 30;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_18_2)) {
      return 32;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19, MinecraftVersion.V1_20_6)) {
      return 33;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21, MinecraftVersion.V1_21_10)) {
      return 39;
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_11, MinecraftVersion.V26_3)
          ? 40
          : -1;
    }
  }

  public abstract ProtectedString getProtectedString(int intValue);

  public abstract Object findObject(int intValue);

  public abstract int getInt(Object value);

  public abstract Object createObject(int intValue, int intValue2, int intValue3);

  public abstract Object getObject(int intValue);

  public abstract Object getObject(Object value);

  public abstract void applyObject(Object value, FastArrayList fastArrayList);

  public abstract void updateObject(Object value, FastArrayList fastArrayList);

  public abstract FastArrayList getFastArrayList();

  public boolean matchesInt(int intValue, Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean matchesObject(Object value, int intValue) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean supportsObject(Object value, int intValue) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object createObject(Object value, int intValue) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void applyObject(Object value, Object value2) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public int findInt(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object findObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void writeObject(Object number, FastArrayList fastArrayList) {
    if (number instanceof Number) {
      fastArrayList.matchesObject(((Number) number).intValue());
    }
  }

  public int fromObject(Object value) {
    return 0;
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  public static RegistryAccessor readRegistryAccessor() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      RegistryAccessor registryAccessor2 = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(LegacyRegistryLookup1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(LegacyRegistryLookup1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(Registry1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(Registry1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_18_2)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(ModernRegistryLookup1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_19_2)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(ModernRegistryLookup1_19.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        registryAccessor2 =
            (RegistryAccessor) Reflector.getObject(RegistryHolderAccess1_19_3.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V1_19_4)) {
        registryAccessor2 =
            (RegistryAccessor) Reflector.getObject(RegistryHolderAccess1_19_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_20_1)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryPredicate1_20.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, minecraftVersion, MinecraftVersion.V1_20_2)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryPredicate1_20_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3, minecraftVersion, MinecraftVersion.V1_20_4)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryPredicate1_20_3.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, minecraftVersion, MinecraftVersion.V1_20_6)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryPredicate1_20_5.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, minecraftVersion, MinecraftVersion.V1_21_1)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryEntries1_21.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryEntries1_21_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryEntries1_21_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V1_21_5)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryEntries1_21_5.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, minecraftVersion, MinecraftVersion.V1_21_8)) {
        registryAccessor2 = (RegistryAccessor) Reflector.getObject(RegistryEntries1_21_6.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_10)) {
        registryAccessor2 =
            (RegistryAccessor) Reflector.getObject(StaticRegistryLookup1_21_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, minecraftVersion, MinecraftVersion.V26_3)) {
        registryAccessor2 =
            (RegistryAccessor) Reflector.getObject(StaticRegistryLookup1_21_11.class);
      }

      registryAccessor = registryAccessor2;
      return registryAccessor2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(RegistryAccessor.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }
}

package com.doomsdayclient.platform;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;

public final class WindowsEnvironmentKeys {
  private static int index;
  private static int count;
  private static ProtectedString protectedString;
  private static ProtectedString protectedString2;
  private static ProtectedString protectedString3;
  private static ProtectedString protectedString4;
  private static ProtectedString protectedString5;
  private static ProtectedString protectedString6;
  private static ProtectedString protectedString7;
  private static ProtectedString protectedString8;
  private static ProtectedString protectedString9;
  private static ProtectedString protectedString10;
  private static ProtectedString protectedString11;
  private static ProtectedString protectedString12;
  private static ProtectedString protectedString13;
  private static ProtectedString protectedString14;
  private static ProtectedString protectedString15;
  private static ProtectedString protectedString16;
  private static ProtectedString protectedString17;
  private static FastHashMap fastHashMap = new FastHashMap();
  private static FastHashMap fastHashMap2 = new FastHashMap();

  public static void setObject(Object object) {
    fastHashMap.execute();
    Object[] arguments = (Object[]) ((Object[]) object)[0];
    Object[] arguments2 = (Object[]) ((Object[]) object)[1];

    for (int argumentIndex = 0; argumentIndex < arguments2.length; argumentIndex++) {
      if (arguments[argumentIndex] instanceof String
          && arguments2[argumentIndex] instanceof String) {
        fastHashMap.createObject(
            new ProtectedString((String) arguments[argumentIndex]),
            new ProtectedString((String) arguments2[argumentIndex]));
      }
    }

    protectedString9 = (ProtectedString) fastHashMap.getObject(StringTable.STR_COMPUTERNAME);
    protectedString10 = (ProtectedString) fastHashMap.getObject(StringTable.STR_OS);
    protectedString11 = (ProtectedString) fastHashMap.getObject(StringTable.STR_SYSTEMROOT);
    protectedString12 = (ProtectedString) fastHashMap.getObject(StringTable.STR_HOMEDRIVE);
    protectedString13 = (ProtectedString) fastHashMap.getObject(StringTable.STR_PROCESSOR_LEVEL);
    protectedString14 = (ProtectedString) fastHashMap.getObject(StringTable.STR_PROCESSOR_REVISION);
    protectedString15 =
        (ProtectedString) fastHashMap.getObject(StringTable.STR_PROCESSOR_IDENTIFIER);
    protectedString16 =
        (ProtectedString) fastHashMap.getObject(StringTable.STR_PROCESSOR_ARCHITECTURE);
    protectedString17 =
        (ProtectedString) fastHashMap.getObject(StringTable.STR_NUMBER_OF_PROCESSORS);
  }

  public static void applyObject(Object entries2) {
    fastHashMap2.execute();
    Object[] entries = (Object[]) entries2;
    Object[] keys = (Object[]) entries[0];
    Object[] values = (Object[]) entries[1];
    for (int entryIndex = 0; entryIndex < values.length; entryIndex++) {
      if (keys[entryIndex] instanceof String key && values[entryIndex] instanceof String value) {
        fastHashMap2.createObject(new ProtectedString(key), new ProtectedString(value));
      }
    }

    protectedString7 =
        (ProtectedString) fastHashMap2.getObject(StringTable.STR_USER_COUNTRY_FORMAT);
    protectedString4 = (ProtectedString) fastHashMap2.getObject(StringTable.STR_USER_COUNTRY);
    protectedString5 = (ProtectedString) fastHashMap2.getObject(StringTable.STR_USER_LANGUAGE);
    protectedString = (ProtectedString) fastHashMap2.getObject(StringTable.STR_OS_NAME);
    protectedString2 = (ProtectedString) fastHashMap2.getObject(StringTable.STR_OS_VERSION);
    protectedString3 = (ProtectedString) fastHashMap2.getObject(StringTable.STR_OS_ARCH);
    protectedString6 = (ProtectedString) fastHashMap2.getObject(StringTable.STR_JAVA_CLASS_VERSION);
    protectedString8 = (ProtectedString) fastHashMap2.getObject(StringTable.STR_USER_NAME);
    ProtectedString aarch32 = StringTable.STR_ANDROID;
    ProtectedString win = StringTable.STR_WIN;
    ProtectedString protectedString126 = StringTable.protectedString126;
    ProtectedString armv7 = StringTable.STR_MAC;
    ProtectedString arm64 = StringTable.STR_OSX;
    if (protectedString2 != null && protectedString2.append().isValidProtectedString(aarch32)) {
      count = 3;
    } else if (protectedString.append().isValidProtectedString(win)) {
      count = 0;
    } else if (protectedString.append().isValidProtectedString(protectedString126)) {
      count = 1;
    } else if (!protectedString.append().isValidProtectedString(armv7)
        && !protectedString.append().isValidProtectedString(arm64)) {
      count = -1;
    } else {
      count = 2;
    }

    ProtectedString arm = StringTable.STR_ARM;
    ProtectedString arm32 = StringTable.STR_ARM32;
    aarch32 = StringTable.STR_AARCH32;
    armv7 = StringTable.STR_ARMV7;
    arm64 = StringTable.STR_ARM64;
    ProtectedString aarch64 = StringTable.STR_AARCH64;
    ProtectedString x8664 = StringTable.STR_X86_64;
    ProtectedString ia64 = StringTable.STR_IA64;
    ProtectedString amd64 = StringTable.STR_AMD64;
    ProtectedString x86 = StringTable.STR_X86;
    ProtectedString x8632 = StringTable.STR_X86_32;
    ProtectedString i386 = StringTable.STR_I386;
    ProtectedString i486 = StringTable.STR_I486;
    ProtectedString i586 = StringTable.STR_I586;
    ProtectedString i686 = StringTable.STR_I686;
    ProtectedString text;
    if ((text = protectedString3.append()).matchesProtectedCharSeque(arm)
        || text.matchesProtectedCharSeque(arm32)
        || text.matchesProtectedCharSeque(aarch32)
        || text.isValidProtectedString(armv7)) {
      index = 3;
    } else if (text.matchesProtectedCharSeque(arm64) || text.matchesProtectedCharSeque(aarch64)) {
      index = 2;
    } else if (text.matchesProtectedCharSeque(x8664)
        || text.matchesProtectedCharSeque(amd64)
        || text.matchesProtectedCharSeque(ia64)) {
      index = 0;
    } else if (!text.matchesProtectedCharSeque(x86)
        && !text.matchesProtectedCharSeque(x8632)
        && !text.matchesProtectedCharSeque(i386)
        && !text.matchesProtectedCharSeque(i486)
        && !text.matchesProtectedCharSeque(i586)
        && !text.matchesProtectedCharSeque(i686)) {
      index = -1;
    } else {
      index = 1;
    }
  }

  public static FastHashMap getFastHashMap() {
    return fastHashMap;
  }

  public static ProtectedString getProtectedString(ProtectedString text) {
    return (ProtectedString) fastHashMap2.getObject(text);
  }

  public static FastHashMap getFastHashMap2() {
    return fastHashMap2;
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  public static byte[] getByteArray(byte[] bytes) {
    byte[] byteValues = new byte[bytes.length];
    applyByteArray(bytes, 0, byteValues, 0, bytes.length);
    return byteValues;
  }

  public static Object[] createObjectArray(Object[] arguments, int length) {
    Object[] objectArray = new Object[length];
    int intValue = createInt(arguments.length, length);
    applyObjectArray(arguments, 0, objectArray, 0, intValue);
    return objectArray;
  }

  public static char[] createCharArray(char[] characters, int length) {
    char[] characters2 = new char[length];
    int count2 = createInt(characters.length, length);
    char[] characters3 = characters2;

    if (characters != characters2) {
      for (int characterIndex = 0; characterIndex < count2; characterIndex++) {
        characters3[characterIndex] = characters[characterIndex];
      }
    }

    return characters2;
  }

  public static int[] createIntArray(int[] integers, int length) {
    int[] intArray = new int[length];
    int intValue = createInt(integers.length, length);
    applyIntArray(integers, 0, intArray, 0, intValue);
    return intArray;
  }

  public static void applyIntArray(int[] integers, int integerIndex, int intValue) {
    while (integerIndex < intValue) {
      integers[integerIndex] = 0;
      integerIndex++;
    }
  }

  public static void setIntArray(int[] intArray) {
    for (int intIndex = 0; intIndex < intArray.length; intIndex++) {
      intArray[intIndex] = -1;
    }
  }

  public static void setDoubleArray(double[] doubleArray) {
    for (int doubleIndex = 0; doubleIndex < doubleArray.length; doubleIndex++) {
      doubleArray[doubleIndex] = -1.0;
    }
  }

  public static void setLongArray(long[] longArray) {
    for (int longIndex = 0; longIndex < longArray.length; longIndex++) {
      longArray[longIndex] = 0L;
    }
  }

  public static void applyByteArray(byte[] bytes, int byteValue) {
    byte byteValue2 = (byte) byteValue;

    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      bytes[byteIndex] = byteValue2;
    }
  }

  public static void setBooleanArray(boolean[] booleanArray) {
    for (int booleanIndex = 0; booleanIndex < booleanArray.length; booleanIndex++) {
      booleanArray[booleanIndex] = false;
    }
  }

  public static byte[] createByteArray(byte[] bytes, int length) {
    byte[] byteValues = new byte[length];
    applyByteArray(bytes, 0, byteValues, 0, createInt(bytes.length, length));
    return byteValues;
  }

  public static byte[] createByteArray(byte[] bytes, int intValue, int intValue2) {
    int intValue3;
    byte[] byteValues = new byte[intValue3 = intValue2 - intValue];
    applyByteArray(bytes, intValue, byteValues, 0, createInt(bytes.length - intValue, intValue3));
    return byteValues;
  }

  public static int[] createIntArray(int[] integers, int intValue, int intValue2) {
    int intValue3;
    int[] intArray = new int[intValue3 = intValue2 - intValue];
    int intValue4 = createInt(integers.length - intValue, intValue3);
    applyIntArray(integers, intValue, intArray, 0, intValue4);
    return intArray;
  }

  public static void applyByteArray(
      byte[] bytes, int intValue, byte[] bytes2, int intValue2, int count2) {
    if (bytes == bytes2) {
      if (intValue == intValue2) {
        return;
      }

      if (intValue2 > intValue) {
        for (int index2 = count2 - 1; index2 >= 0; index2 += -1) {
          bytes2[intValue2 + index2] = bytes[intValue + index2];
        }

        return;
      }
    }

    for (int index3 = 0; index3 < count2; index3++) {
      bytes2[intValue2 + index3] = bytes[intValue + index3];
    }
  }

  public static final boolean matchesByteArray(byte[] bytes, byte[] bytes2) {
    if (bytes == bytes2) {
      return true;
    } else if (bytes != null && bytes2 != null) {
      int count2 = bytes.length;
      if (bytes2.length != count2) {
        return false;
      } else {
        for (int byteIndex = 0; byteIndex < count2; byteIndex++) {
          if (bytes[byteIndex] != bytes2[byteIndex]) {
            return false;
          }
        }

        return true;
      }
    } else {
      return false;
    }
  }

  public static void applyIntArray(
      int[] integers, int intValue, int[] integers2, int intValue2, int count2) {
    if (integers == integers2) {
      if (intValue == intValue2) {
        return;
      }

      if (intValue2 > intValue) {
        for (int index2 = count2 - 1; index2 >= 0; index2 += -1) {
          integers2[intValue2 + index2] = integers[intValue + index2];
        }

        return;
      }
    }

    for (int index3 = 0; index3 < count2; index3++) {
      integers2[intValue2 + index3] = integers[intValue + index3];
    }
  }

  public static void applyObjectArray(
      Object[] arguments, int intValue, Object[] arguments2, int intValue2, int count2) {
    if (arguments == arguments2) {
      if (intValue == intValue2) {
        return;
      }

      if (intValue2 > intValue) {
        for (int index2 = count2 - 1; index2 >= 0; index2 += -1) {
          arguments2[intValue2 + index2] = arguments[intValue + index2];
        }

        return;
      }
    }

    for (int index3 = 0; index3 < count2; index3++) {
      arguments2[intValue2 + index3] = arguments[intValue + index3];
    }
  }

  public static boolean isActive() {
    return (index == 2);
  }

  public static boolean isValid() {
    return (index == 1);
  }

  public static boolean isReady() {
    return (index == 0);
  }

  public static boolean isSupported() {
    return (count == 0);
  }

  public static boolean canRun() {
    return (count == 2);
  }

  public static boolean isActive2() {
    return (count == 1);
  }

  public static boolean isActive3() {
    return (count == 3);
  }

  public static boolean isActive4() {
    return (!(count != 1 && count != 3));
  }

  public static ProtectedString getProtectedString() {
    return protectedString;
  }

  public static ProtectedString getProtectedString3() {
    return protectedString3;
  }

  public static ProtectedString getProtectedString2() {
    return protectedString2;
  }

  public static ProtectedString getProtectedString5() {
    return protectedString5;
  }

  public static ProtectedString getProtectedString4() {
    return protectedString4;
  }

  public static ProtectedString getProtectedString6() {
    return protectedString6;
  }

  public static ProtectedString getProtectedString8() {
    return protectedString8;
  }

  public static ProtectedString getProtectedString7() {
    return protectedString7;
  }

  public static ProtectedString getProtectedString9() {
    return protectedString9;
  }

  public static ProtectedString getProtectedString10() {
    return protectedString10;
  }

  public static ProtectedString getProtectedString11() {
    return protectedString11;
  }

  public static ProtectedString getProtectedString12() {
    return protectedString12;
  }

  public static ProtectedString getProtectedString13() {
    return protectedString13;
  }

  public static ProtectedString getProtectedString14() {
    return protectedString14;
  }

  public static ProtectedString getProtectedString15() {
    return protectedString15;
  }

  public static ProtectedString getProtectedString16() {
    return protectedString16;
  }

  public static ProtectedString getProtectedString17() {
    return protectedString17;
  }
}

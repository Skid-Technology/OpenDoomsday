package com.doomsdayclient.mapping;

import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.DigestInputStreamHelper;

public class NamePatternCodec {
  private static final int INDEX = 8192;
  private static final int COUNT = 4096;
  private static final ProtectedString PROTECTED_STRING = NamePatternCodec.PROTECTED_STRING2;
  private static final ProtectedString PROTECTED_STRING2 =
      StringTable.STR_ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGH;
  private static final ProtectedString PROTECTED_STRING3 = StringTable.STR_NET_MINECRAFT_SRC_C;
  private static final ProtectedString PROTECTED_STRING4 = StringTable.STR_C;
  private static final ProtectedString PROTECTED_STRING5 = StringTable.STR_NET_MINECRAFT_CLASS;
  private static final ProtectedString PROTECTED_STRING6 = StringTable.STR_CLASS;
  private static final ProtectedString PROTECTED_STRING7 = StringTable.STR_FIELD;
  private static final ProtectedString PROTECTED_STRING8 = StringTable.STR_FUNC2;
  private static final ProtectedString PROTECTED_STRING9 = StringTable.STR_F27;
  private static final ProtectedString PROTECTED_STRING10 = StringTable.STR_M10;
  private static final ProtectedString PROTECTED_STRING11 = StringTable.STR_METHOD3;

  public static ProtectedString getProtectedString(byte[] bytes) {
    return createProtectedString(bytes, 0);
  }

  public static ProtectedString createProtectedString(byte[] bytes, int count) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(PROTECTED_STRING3);
    int count2 = bytes[count++] & 255;
    int intValue = (bytes[count++] & 255) << 16;
    int intValue2 = (bytes[count++] & 255) << 8;
    int intValue3 = bytes[count++] & 255;
    intValue = intValue | intValue2 | intValue3;
    builder.appendInt(intValue);
    builder.appendChar('_');

    for (int index = 1; index < count2; index++) {
      builder.appendProtectedCharSeque(PROTECTED_STRING4);
      intValue = (bytes[count++] & 255) << 16;
      intValue2 = (bytes[count++] & 255) << 8;
      intValue3 = bytes[count++] & 255;
      intValue = intValue | intValue2 | intValue3;
      builder.appendInt(intValue);
      builder.appendChar('_');
    }

    return builder.getProtectedString();
  }

  public static ProtectedString createProtectedString(ByteSlice byteSlice, int count) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(PROTECTED_STRING3);
    int count2 = byteSlice.getByte(count++) & 255;
    int intValue = (byteSlice.getByte(count++) & 255) << 16;
    int intValue2 = (byteSlice.getByte(count++) & 255) << 8;
    int intValue3 = byteSlice.getByte(count++) & 255;
    intValue = intValue | intValue2 | intValue3;
    builder.appendInt(intValue);
    builder.appendChar('_');

    for (int index = 1; index < count2; index++) {
      builder.appendProtectedCharSeque(PROTECTED_STRING4);
      intValue = (byteSlice.getByte(count++) & 255) << 16;
      intValue2 = (byteSlice.getByte(count++) & 255) << 8;
      intValue3 = byteSlice.getByte(count++) & 255;
      intValue = intValue | intValue2 | intValue3;
      builder.appendInt(intValue);
      builder.appendChar('_');
    }

    return builder.getProtectedString();
  }

  public static ProtectedString findProtectedString(byte[] bytes) {
    return computeProtectedString(bytes, 0);
  }

  public static ProtectedString computeProtectedString(byte[] bytes, int count) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(PROTECTED_STRING5);
    int count2 = bytes[count++] & 255;
    int intValue = (bytes[count++] & 255) << 8;
    int intValue2 = bytes[count++] & 255;
    intValue |= intValue2;
    builder.appendInt(intValue);

    for (int index = 1; index < count2; index++) {
      builder.appendProtectedCharSeque(PROTECTED_STRING6);
      intValue = (bytes[count++] & 255) << 8;
      intValue2 = bytes[count++] & 255;
      intValue |= intValue2;
      builder.appendInt(intValue);
    }

    return builder.getProtectedString();
  }

  public static ProtectedString computeProtectedString(ByteSlice byteSlice, int count) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(PROTECTED_STRING5);
    int count2 = byteSlice.getByte(count++) & 255;
    int intValue = (byteSlice.getByte(count++) & 255) << 8;
    int intValue2 = byteSlice.getByte(count++) & 255;
    intValue |= intValue2;
    builder.appendInt(intValue);

    for (int index = 1; index < count2; index++) {
      builder.appendProtectedCharSeque(PROTECTED_STRING6);
      intValue = (byteSlice.getByte(count++) & 255) << 8;
      intValue2 = byteSlice.getByte(count++) & 255;
      intValue |= intValue2;
      builder.appendInt(intValue);
    }

    return builder.getProtectedString();
  }

  public static ProtectedString getProtectedString(int intValue) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(PROTECTED_STRING7);
    int intValue2 = intValue >>> 14;
    builder.appendInt(intValue2);
    builder.appendChar('_');
    if ((intValue & 8192) == 0) {
      intValue2 = intValue >>> 6 & 63;
      builder.appendChar(PROTECTED_STRING.getChar(intValue2));
    } else {
      intValue2 = intValue >>> 6 & 63;
      int intValue3 = intValue & 63;
      builder.appendChar(PROTECTED_STRING.getChar(intValue2));
      builder.appendChar(PROTECTED_STRING.getChar(intValue3));
      if ((intValue & 4096) == 4096) {
        builder.appendChar('_');
      }
    }

    return builder.getProtectedString();
  }

  public static ProtectedString findProtectedString(int intValue) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(PROTECTED_STRING8);
    int intValue2 = intValue >>> 14;
    builder.appendInt(intValue2);
    builder.appendChar('_');
    if ((intValue & 8192) == 0) {
      intValue2 = intValue >>> 6 & 63;
      builder.appendChar(PROTECTED_STRING.getChar(intValue2));
    } else {
      intValue2 = intValue >>> 6 & 63;
      int intValue3 = intValue & 63;
      builder.appendChar(PROTECTED_STRING.getChar(intValue2));
      builder.appendChar(PROTECTED_STRING.getChar(intValue3));
      if ((intValue & 4096) == 4096) {
        builder.appendChar('_');
      }
    }

    return builder.getProtectedString();
  }

  public static ProtectedString findProtectedString(byte[] bytes, int intValue) {
    return findProtectedString(DigestInputStreamHelper.computeInt(bytes, intValue));
  }

  public static ProtectedString findProtectedString(ByteSlice byteSlice, int intValue) {
    return findProtectedString(byteSlice.findInt(intValue));
  }

  public static ProtectedString readProtectedString(byte[] bytes, int intValue) {
    return getProtectedString(DigestInputStreamHelper.computeInt(bytes, intValue));
  }

  public static ProtectedString readProtectedString(ByteSlice byteSlice, int intValue) {
    return getProtectedString(byteSlice.findInt(intValue));
  }

  public static ProtectedString fromInt(int intValue) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder(PROTECTED_STRING9)).appendInt(intValue);
    builder.appendChar('_');
    return builder.getProtectedString();
  }

  public static ProtectedString getProtectedString(byte[] bytes, int intValue) {
    return fromInt(DigestInputStreamHelper.createInt(bytes, intValue));
  }

  public static ProtectedString getProtectedString(ByteSlice byteSlice, int intValue) {
    return fromInt(byteSlice.fromInt(intValue));
  }

  public static ProtectedString parseProtectedString(int intValue) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder(PROTECTED_STRING10)).appendInt(intValue);
    builder.appendChar('_');
    return builder.getProtectedString();
  }

  public static ProtectedString buildProtectedString(byte[] bytes, int intValue) {
    return parseProtectedString(DigestInputStreamHelper.createInt(bytes, intValue));
  }

  public static ProtectedString buildProtectedString(ByteSlice byteSlice, int intValue) {
    return parseProtectedString(byteSlice.fromInt(intValue));
  }

  public static ProtectedString createProtectedString(int intValue) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder(PROTECTED_STRING7)).appendInt(intValue);
    return builder.getProtectedString();
  }

  public static ProtectedString createProtectedString2(byte[] bytes, int intValue) {
    return createProtectedString(DigestInputStreamHelper.createInt(bytes, intValue));
  }

  public static ProtectedString createProtectedString2(ByteSlice byteSlice, int intValue) {
    return createProtectedString(byteSlice.fromInt(intValue));
  }

  public static ProtectedString lookupProtectedString(int intValue) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder(PROTECTED_STRING11)).appendInt(intValue);
    return builder.getProtectedString();
  }

  public static ProtectedString createProtectedString3(byte[] bytes, int intValue) {
    return lookupProtectedString(DigestInputStreamHelper.createInt(bytes, intValue));
  }

  public static ProtectedString createProtectedString3(ByteSlice byteSlice, int intValue) {
    return lookupProtectedString(byteSlice.fromInt(intValue));
  }
}

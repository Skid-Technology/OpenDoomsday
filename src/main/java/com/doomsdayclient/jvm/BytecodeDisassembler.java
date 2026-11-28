package com.doomsdayclient.jvm;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class BytecodeDisassembler {
  private static int index;
  private static int count;
  private static int size;
  private static int length;
  private static int capacity;
  private static int offset;
  private static int delay;
  private static int ticks;
  private static int color;
  private static int width;
  private static int height;
  private static int x;
  private static int y;
  private static int z;
  private static int keyCode;
  private static int button;
  private static int slot;
  private static int mode;
  private static int state;
  private static int flags;
  private static int limit;
  private static ProtectedString[] protectedStrings;
  private static ProtectedString[] protectedStrings2;
  private static ProtectedString[] protectedStrings3;
  private static int[] ints;
  private static byte[] bytes;
  private static byte[] bytes2;
  private static int[] ints2;
  private static char[] chars;

  static {
    byte byteValue = 0;
    String text;
    int intValue;
    if ((text =
                ((ProtectedString)
                        WindowsEnvironmentKeys.getFastHashMap2()
                            .getObject(StringTable.STR_JAVA_VERSION))
                    .readString())
            != null
        && (intValue = text.indexOf(95)) > 0) {
      text = text.substring(intValue + 1);

      try {
        if (Integer.parseInt(text) < 120) {
          byteValue = 1;
        }
      } catch (Throwable exception) {
      }
    }

    if (byteValue != 0) {
      index = 0;
      count = 213;
      size = 214;
      length = 215;
      capacity = 216;
      offset = 217;
      delay = 218;
      ticks = 219;
      color = 220;
      width = 221;
      height = 222;
      x = 223;
      y = 224;
      z = 225;
      keyCode = 226;
      button = 227;
      slot = 228;
      mode = 229;
      state = 230;
      flags = 231;
      limit = 232;
    } else {
      index = 213;
      count = 214;
      size = 215;
      length = 216;
      capacity = 217;
      offset = 218;
      delay = 219;
      ticks = 220;
      color = 221;
      width = 222;
      height = 223;
      x = 224;
      y = 225;
      z = 226;
      keyCode = 227;
      button = 228;
      slot = 229;
      mode = 230;
      state = 231;
      flags = 232;
      limit = 233;
    }

    protectedStrings = new ProtectedString[239];
    protectedStrings2 = new ProtectedString[239];
    protectedStrings3 = new ProtectedString[239];
    ints = new int[239];
    bytes = new byte[239];
    bytes2 = new byte[239];
    ints2 = new int[239];
    chars = new char[512];
    initialize();
  }

  private static int createInt(byte[] bytes3, int byteIndex) {
    return 0
        + ((bytes3[byteIndex] & 0xFF) << 24)
        + ((bytes3[byteIndex + 1] & 0xFF) << 16)
        + ((bytes3[byteIndex + 2] & 0xFF) << 8)
        + (bytes3[byteIndex + 3] & 0xFF);
  }

  public static int getInt(int bytes2Index) {
    return bytes2[bytes2Index] & 15;
  }

  public static int findInt(int ints2Index) {
    return ints2[ints2Index];
  }

  public static int computeInt(byte[] bytes3, int byteIndex) {
    int selector;
    if ((selector = getInt(bytes3[byteIndex] & 255)) > 0) {
      return selector;
    } else {
      if ((selector = bytes3[byteIndex] & 255) == button || selector == slot) {
        selector = 171;
      }

      switch (selector) {
        case 170:
          selector = byteIndex + 1 + 3 & -4;
          int intValue = createInt(bytes3, selector + 4);
          int intValue2 = createInt(bytes3, selector + 8);
          return selector - byteIndex + (intValue2 + 3 - intValue + 1 << 2);
        case 171:
          selector = byteIndex + 1 + 3 & -4;
          int intValue3 = createInt(bytes3, selector + 4);
          return selector - byteIndex + (2 + 2 * intValue3 << 2);
        case 196:
          int bytes2Index = bytes3[byteIndex + 1] & 255;
          return bytes2[bytes2Index] >> 4;
        default:
          throw new ClientRuntimeException(
              new ProtectedStringBuilder(StringTable.STR_SHOULD_NOT_REACH_HERE_STRINGS_I_O)
                  .appendInt(selector));
      }
    }
  }

  private static char createChar(ProtectedString text, int character) {
    if (text == null) {
      return '\u0000';
    } else {
      int count2 = 0;
      if (text.getInt() == 0) {
        character |= 2048;
      } else {
        switch (text.getChar(0)) {
          case 'b':
            character |= 1024;
            count2 = 1;
            break;
          case 'w':
            character |= 3072;
            count2 = 2;
        }
      }

      byte byteValue = 0;

      while (count2 < text.getInt()) {
        int selector = 0;
        char character2;
        switch (character2 = text.getChar(count2++)) {
          case 'C':
            selector = 4;
            byteValue = 1;
            break;
          case 'I':
            selector = 32;
            byteValue = 1;
            break;
          case 'J':
            selector = 8;
            byteValue = 1;
            break;
          case 'K':
            selector = 16;
            byteValue = 1;
            break;
          case 'O':
            selector = 64;
            byteValue = 1;
            break;
          case '_':
            continue;
          case 'c':
            selector = 4;
            break;
          case 'i':
            selector = 32;
            break;
          case 'j':
            selector = 8;
            break;
          case 'k':
            selector = 16;
            break;
          case 'o':
            selector = 64;
        }

        character |= selector;
        if (byteValue != 0) {
          character |= 128;
        }

        if (count2 < text.getInt() && text.getChar(count2) == character2) {
          selector = 2;

          while (count2 + 1 < text.getInt() && text.getChar(++count2) == character2) {
            selector++;
          }

          switch (selector) {
            case 2:
              character |= 256;
            case 3:
            default:
              break;
            case 4:
              character |= 512;
          }
        }
      }

      return (char) character;
    }
  }

  private static void initialize() {
    applyInt(
        0, StringTable.STR_NOP, StringTable.STR_B4, null, CompressedOopDecoder.getInt5(), 0, false);
    applyInt(
        1,
        StringTable.STR_ACONST_NULL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        false);
    applyInt(
        2,
        StringTable.STR_ICONST_M1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        3,
        StringTable.STR_ICONST_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        4,
        StringTable.STR_ICONST_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        5,
        StringTable.STR_ICONST_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        6,
        StringTable.STR_ICONST_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        7,
        StringTable.STR_ICONST_4,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        8,
        StringTable.STR_ICONST_5,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        9,
        StringTable.protectedString67,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        2,
        false);
    applyInt(
        10,
        StringTable.protectedString68,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        2,
        false);
    applyInt(
        11,
        StringTable.STR_FCONST_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        12,
        StringTable.STR_FCONST_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        13,
        StringTable.STR_FCONST_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        14,
        StringTable.STR_DCONST_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        2,
        false);
    applyInt(
        15,
        StringTable.STR_DCONST_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        2,
        false);
    applyInt(
        16,
        StringTable.STR_BIPUSH,
        StringTable.STR_BC,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        17,
        StringTable.STR_SIPUSH,
        StringTable.STR_BCC,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        18,
        StringTable.protectedString69,
        StringTable.STR_BK,
        null,
        CompressedOopDecoder.getInt6(),
        1,
        true);
    applyInt(
        19,
        StringTable.protectedString71,
        StringTable.STR_BKK,
        null,
        CompressedOopDecoder.getInt6(),
        1,
        true);
    applyInt(
        20,
        StringTable.protectedString70,
        StringTable.STR_BKK,
        null,
        CompressedOopDecoder.getInt6(),
        2,
        true);
    applyInt(
        21,
        StringTable.STR_ILOAD,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        22,
        StringTable.STR_LLOAD,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt3(),
        2,
        false);
    applyInt(
        23,
        StringTable.STR_FLOAD,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        24,
        StringTable.STR_DLOAD,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.buildInt(),
        2,
        false);
    applyInt(
        25,
        StringTable.STR_ALOAD,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt4(),
        1,
        false);
    applyInt(
        26,
        StringTable.STR_ILOAD_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        27,
        StringTable.STR_ILOAD_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        28,
        StringTable.STR_ILOAD_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        29,
        StringTable.STR_ILOAD_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false);
    applyInt(
        30,
        StringTable.STR_LLOAD_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        2,
        false);
    applyInt(
        31,
        StringTable.STR_LLOAD_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        2,
        false);
    applyInt(
        32,
        StringTable.STR_LLOAD_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        2,
        false);
    applyInt(
        33,
        StringTable.STR_LLOAD_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        2,
        false);
    applyInt(
        34,
        StringTable.STR_FLOAD_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        35,
        StringTable.STR_FLOAD_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        36,
        StringTable.STR_FLOAD_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        37,
        StringTable.protectedString54,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        1,
        false);
    applyInt(
        38,
        StringTable.STR_DLOAD_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        2,
        false);
    applyInt(
        39,
        StringTable.STR_DLOAD_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        2,
        false);
    applyInt(
        40,
        StringTable.STR_DLOAD_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        2,
        false);
    applyInt(
        41,
        StringTable.STR_DLOAD_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        2,
        false);
    applyInt(
        42,
        StringTable.STR_ALOAD_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true);
    applyInt(
        43,
        StringTable.STR_ALOAD_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        false);
    applyInt(
        44,
        StringTable.STR_ALOAD_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        false);
    applyInt(
        45,
        StringTable.STR_ALOAD_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        false);
    applyInt(
        46,
        StringTable.STR_IALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        true);
    applyInt(
        47,
        StringTable.STR_LALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        0,
        true);
    applyInt(
        48,
        StringTable.STR_FALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        true);
    applyInt(
        49,
        StringTable.STR_DALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        0,
        true);
    applyInt(
        50,
        StringTable.STR_AALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        -1,
        true);
    applyInt(
        51,
        StringTable.STR_BALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        true);
    applyInt(
        52,
        StringTable.STR_CALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        true);
    applyInt(
        53,
        StringTable.STR_SALOAD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        true);
    applyInt(
        54,
        StringTable.STR_ISTORE,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        55,
        StringTable.STR_LSTORE,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        56,
        StringTable.STR_FSTORE,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        57,
        StringTable.STR_DSTORE,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        58,
        StringTable.STR_ASTORE,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        59,
        StringTable.STR_ISTORE_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        60,
        StringTable.STR_ISTORE_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        61,
        StringTable.STR_ISTORE_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        62,
        StringTable.STR_ISTORE_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        63,
        StringTable.STR_LSTORE_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        64,
        StringTable.STR_LSTORE_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        65,
        StringTable.STR_LSTORE_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        66,
        StringTable.STR_LSTORE_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        67,
        StringTable.STR_FSTORE_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        68,
        StringTable.STR_FSTORE_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        69,
        StringTable.STR_FSTORE_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        70,
        StringTable.STR_FSTORE_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        71,
        StringTable.STR_DSTORE_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        72,
        StringTable.STR_DSTORE_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        73,
        StringTable.STR_DSTORE_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        74,
        StringTable.STR_DSTORE_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        75,
        StringTable.STR_ASTORE_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        76,
        StringTable.STR_ASTORE_1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        77,
        StringTable.STR_ASTORE_2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        78,
        StringTable.STR_ASTORE_3,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        79,
        StringTable.STR_IASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        true);
    applyInt(
        80,
        StringTable.STR_LASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -4,
        true);
    applyInt(
        81,
        StringTable.STR_FASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        true);
    applyInt(
        82,
        StringTable.STR_DASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -4,
        true);
    applyInt(
        83,
        StringTable.STR_AASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        true);
    applyInt(
        84,
        StringTable.STR_BASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        true);
    applyInt(
        85,
        StringTable.STR_CASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        true);
    applyInt(
        86,
        StringTable.STR_SASTORE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        true);
    applyInt(
        87,
        StringTable.STR_POP,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        88,
        StringTable.STR_POP2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        89,
        StringTable.STR_DUP,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        1,
        false);
    applyInt(
        90,
        StringTable.STR_DUP_X1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        1,
        false);
    applyInt(
        91,
        StringTable.STR_DUP_X2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        1,
        false);
    applyInt(
        92,
        StringTable.STR_DUP2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        2,
        false);
    applyInt(
        93,
        StringTable.STR_DUP2_X1,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        2,
        false);
    applyInt(
        94,
        StringTable.STR_DUP2_X2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        2,
        false);
    applyInt(
        95,
        StringTable.STR_SWAP2,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        false);
    applyInt(
        96,
        StringTable.STR_IADD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        97,
        StringTable.STR_LADD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        false);
    applyInt(
        98,
        StringTable.STR_FADD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        false);
    applyInt(
        99,
        StringTable.STR_DADD,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        -2,
        false);
    applyInt(
        100,
        StringTable.STR_ISUB,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        101,
        StringTable.STR_LSUB,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        false);
    applyInt(
        102,
        StringTable.STR_FSUB,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        false);
    applyInt(
        103,
        StringTable.STR_DSUB,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        -2,
        false);
    applyInt(
        104,
        StringTable.STR_IMUL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        105,
        StringTable.STR_LMUL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        false);
    applyInt(
        106,
        StringTable.STR_FMUL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        false);
    applyInt(
        107,
        StringTable.STR_DMUL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        -2,
        false);
    applyInt(
        108,
        StringTable.STR_IDIV,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        true);
    applyInt(
        109,
        StringTable.protectedString72,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        true);
    applyInt(
        110,
        StringTable.STR_FDIV,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        false);
    applyInt(
        111,
        StringTable.STR_DDIV,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        -2,
        false);
    applyInt(
        112,
        StringTable.STR_IREM,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        true);
    applyInt(
        113,
        StringTable.STR_LREM,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        true);
    applyInt(
        114,
        StringTable.STR_FREM,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        false);
    applyInt(
        115,
        StringTable.STR_DREM,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        -2,
        false);
    applyInt(
        116,
        StringTable.STR_INEG,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        false);
    applyInt(
        117,
        StringTable.STR_LNEG,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        0,
        false);
    applyInt(
        118,
        StringTable.STR_FNEG,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        0,
        false);
    applyInt(
        119,
        StringTable.STR_DNEG,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        0,
        false);
    applyInt(
        120,
        StringTable.STR_ISHL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        121,
        StringTable.STR_LSHL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -1,
        false);
    applyInt(
        122,
        StringTable.STR_ISHR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        123,
        StringTable.STR_LSHR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -1,
        false);
    applyInt(
        124,
        StringTable.STR_IUSHR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        125,
        StringTable.STR_LUSHR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -1,
        false);
    applyInt(
        126,
        StringTable.STR_IAND,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        127,
        StringTable.STR_LAND,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        false);
    applyInt(
        128,
        StringTable.STR_IOR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        129,
        StringTable.STR_LOR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        false);
    applyInt(
        130,
        StringTable.STR_IXOR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        131,
        StringTable.STR_LXOR,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        false);
    applyInt(
        132,
        StringTable.STR_IINC,
        StringTable.STR_BIC,
        StringTable.STR_WBIICC,
        CompressedOopDecoder.getInt5(),
        0,
        false);
    applyInt(
        133,
        StringTable.STR_I2L,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        1,
        false);
    applyInt(
        134,
        StringTable.STR_I2F,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        0,
        false);
    applyInt(
        135,
        StringTable.STR_I2D,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        1,
        false);
    applyInt(
        136,
        StringTable.STR_L2I,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        137,
        StringTable.STR_L2F,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        false);
    applyInt(
        138,
        StringTable.STR_L2D,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        0,
        false);
    applyInt(
        139,
        StringTable.STR_F2I,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        false);
    applyInt(
        140,
        StringTable.protectedString53,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        1,
        false);
    applyInt(
        141,
        StringTable.STR_F2D,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        1,
        false);
    applyInt(
        142,
        StringTable.STR_D2I,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        false);
    applyInt(
        143,
        StringTable.STR_D2L,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        0,
        false);
    applyInt(
        144,
        StringTable.STR_D2F,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        false);
    applyInt(
        145,
        StringTable.STR_I2B,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.createInt(),
        0,
        false);
    applyInt(
        146,
        StringTable.STR_I2C,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt(),
        0,
        false);
    applyInt(
        147,
        StringTable.STR_I2S,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.computeInt(),
        0,
        false);
    applyInt(
        148,
        StringTable.protectedString66,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        false);
    applyInt(
        149,
        StringTable.STR_FCMPL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        150,
        StringTable.STR_FCMPG,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        151,
        StringTable.STR_DCMPL,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        false);
    applyInt(
        152,
        StringTable.STR_DCMPG,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -3,
        false);
    applyInt(
        153,
        StringTable.STR_IFEQ,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        154,
        StringTable.STR_IFNE,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        155,
        StringTable.protectedString57,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        156,
        StringTable.STR_IFGE,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        157,
        StringTable.STR_IFGT,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        158,
        StringTable.STR_IFLE,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        159,
        StringTable.STR_IF_ICMPEQ,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        160,
        StringTable.STR_IF_ICMPNE,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        161,
        StringTable.STR_IF_ICMPLT,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        162,
        StringTable.STR_IF_ICMPGE,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        163,
        StringTable.STR_IF_ICMPGT,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        164,
        StringTable.STR_IF_ICMPLE,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        165,
        StringTable.STR_IF_ACMPEQ,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        166,
        StringTable.STR_IF_ACMPNE,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -2,
        false);
    applyInt(
        167,
        StringTable.STR_GOTO,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        false);
    applyInt(
        168,
        StringTable.STR_JSR,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        false);
    applyInt(
        169,
        StringTable.STR_RET,
        StringTable.STR_BI,
        StringTable.STR_WBII,
        CompressedOopDecoder.getInt5(),
        0,
        false);
    applyInt(
        170,
        StringTable.STR_TABLESWITCH,
        StringTable.STR_EMPTY4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        171,
        StringTable.STR_LOOKUPSWITCH,
        StringTable.STR_EMPTY4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        172,
        StringTable.STR_IRETURN,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt2(),
        -1,
        true);
    applyInt(
        173,
        StringTable.STR_LRETURN,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt3(),
        -2,
        true);
    applyInt(
        174,
        StringTable.STR_FRETURN,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.readInt(),
        -1,
        true);
    applyInt(
        175,
        StringTable.STR_DRETURN,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.buildInt(),
        -2,
        true);
    applyInt(
        176,
        StringTable.STR_ARETURN,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        -1,
        true);
    applyInt(
        177,
        StringTable.STR_RETURN,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        true);
    applyInt(
        178,
        StringTable.STR_GETSTATIC,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        1,
        true);
    applyInt(
        179,
        StringTable.STR_PUTSTATIC,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        -1,
        true);
    applyInt(
        180,
        StringTable.STR_GETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        0,
        true);
    applyInt(
        181,
        StringTable.STR_PUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        -2,
        true);
    applyInt(
        182,
        StringTable.STR_INVOKEVIRTUAL,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        -1,
        true);
    applyInt(
        183,
        StringTable.STR_INVOKESPECIAL,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        -1,
        true);
    applyInt(
        184,
        StringTable.STR_INVOKESTATIC,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        0,
        true);
    applyInt(
        185,
        StringTable.STR_INVOKEINTERFACE,
        StringTable.STR_BJJ2,
        null,
        CompressedOopDecoder.getInt6(),
        -1,
        true);
    applyInt(
        186,
        StringTable.STR_INVOKEDYNAMIC,
        StringTable.STR_BJJJJ,
        null,
        CompressedOopDecoder.getInt6(),
        0,
        true);
    applyInt(
        187,
        StringTable.STR_NEW2,
        StringTable.STR_BKK,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true);
    applyInt(
        188,
        StringTable.STR_NEWARRAY,
        StringTable.STR_BC,
        null,
        CompressedOopDecoder.getInt4(),
        0,
        true);
    applyInt(
        189,
        StringTable.STR_ANEWARRAY,
        StringTable.STR_BKK,
        null,
        CompressedOopDecoder.getInt4(),
        0,
        true);
    applyInt(
        190,
        StringTable.STR_ARRAYLENGTH,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        true);
    applyInt(
        191,
        StringTable.STR_ATHROW,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        true);
    applyInt(
        192,
        StringTable.STR_CHECKCAST,
        StringTable.STR_BKK,
        null,
        CompressedOopDecoder.getInt4(),
        0,
        true);
    applyInt(
        193,
        StringTable.STR_INSTANCEOF,
        StringTable.STR_BKK,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        true);
    applyInt(
        194,
        StringTable.STR_MONITORENTER,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        true);
    applyInt(
        195,
        StringTable.STR_MONITOREXIT,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        true);
    applyInt(
        196,
        StringTable.STR_WIDE,
        StringTable.STR_EMPTY4,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        false);
    applyInt(
        197,
        StringTable.STR_MULTIANEWARRAY,
        StringTable.STR_BKKC,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true);
    applyInt(
        198,
        StringTable.STR_IFNULL,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        199,
        StringTable.STR_IFNONNULL,
        StringTable.STR_BOO,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false);
    applyInt(
        200,
        StringTable.STR_GOTO_W,
        StringTable.STR_BOOOO,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        false);
    applyInt(
        201,
        StringTable.STR_JSR_W,
        StringTable.STR_BOOOO,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        false);
    applyInt(
        202,
        StringTable.STR_BREAKPOINT,
        StringTable.STR_EMPTY4,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        true);
    applyInt(
        203,
        StringTable.STR_FAST_AGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt4(),
        0,
        true,
        180);
    applyInt(
        204,
        StringTable.STR_FAST_BGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        true,
        180);
    applyInt(
        205,
        StringTable.STR_FAST_CGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt(),
        0,
        true,
        180);
    applyInt(
        206,
        StringTable.STR_FAST_DGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.buildInt(),
        0,
        true,
        180);
    applyInt(
        207,
        StringTable.STR_FAST_FGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.readInt(),
        0,
        true,
        180);
    applyInt(
        208,
        StringTable.STR_FAST_IGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        true,
        180);
    applyInt(
        209,
        StringTable.STR_FAST_LGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt3(),
        0,
        true,
        180);
    applyInt(
        210,
        StringTable.STR_FAST_SGETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.computeInt(),
        0,
        true,
        180);
    applyInt(
        211,
        StringTable.STR_FAST_APUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt4(),
        0,
        true,
        181);
    applyInt(
        212,
        StringTable.STR_FAST_BPUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        true,
        181);
    if (index != 0) {
      applyInt(
          index,
          StringTable.STR_FAST_ZPUTFIELD,
          StringTable.STR_BJJ,
          null,
          CompressedOopDecoder.getInt2(),
          0,
          true,
          181);
    }

    applyInt(
        count,
        StringTable.STR_FAST_CPUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt(),
        0,
        true,
        181);
    applyInt(
        size,
        StringTable.STR_FAST_DPUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.buildInt(),
        0,
        true,
        181);
    applyInt(
        length,
        StringTable.STR_FAST_FPUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.readInt(),
        0,
        true,
        181);
    applyInt(
        capacity,
        StringTable.STR_FAST_IPUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        true,
        181);
    applyInt(
        offset,
        StringTable.STR_FAST_LPUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt3(),
        0,
        true,
        181);
    applyInt(
        delay,
        StringTable.STR_FAST_SPUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.computeInt(),
        0,
        true,
        181);
    applyInt(
        ticks,
        StringTable.STR_FAST_ALOAD_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true,
        42);
    applyInt(
        color,
        StringTable.STR_FAST_IACCESS_0,
        StringTable.STR_B_JJ,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        true,
        42);
    applyInt(
        width,
        StringTable.STR_FAST_AACCESS_0,
        StringTable.STR_B_JJ,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true,
        42);
    applyInt(
        height,
        StringTable.STR_FAST_FACCESS_0,
        StringTable.STR_B_JJ,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true,
        42);
    applyInt(
        x,
        StringTable.STR_FAST_ILOAD,
        StringTable.STR_BI,
        null,
        CompressedOopDecoder.getInt2(),
        1,
        false,
        21);
    applyInt(
        y,
        StringTable.STR_FAST_ILOAD2,
        StringTable.STR_BI_I,
        null,
        CompressedOopDecoder.getInt2(),
        2,
        false,
        21);
    applyInt(
        z,
        StringTable.STR_FAST_ICALOAD,
        StringTable.STR_BI2,
        null,
        CompressedOopDecoder.getInt2(),
        0,
        false,
        21);
    applyInt(
        keyCode,
        StringTable.STR_FAST_INVOKEVFINAL,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        -1,
        true,
        182);
    applyInt(
        button,
        StringTable.STR_FAST_LINEARSWITCH,
        StringTable.STR_EMPTY4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false,
        171);
    applyInt(
        slot,
        StringTable.STR_FAST_BINARYSWITCH,
        StringTable.STR_EMPTY4,
        null,
        CompressedOopDecoder.getInt5(),
        -1,
        false,
        171);
    applyInt(
        mode,
        StringTable.STR_FAST_ALDC,
        StringTable.STR_BJ,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true,
        18);
    applyInt(
        state,
        StringTable.STR_FAST_ALDC_W,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt4(),
        1,
        true,
        19);
    applyInt(
        flags,
        StringTable.STR_RETURN_REGISTER_FINALIZER,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        true,
        177);
    applyInt(
        limit,
        StringTable.STR_INVOKEHANDLE,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        -1,
        true,
        182);
    applyInt(
        234,
        StringTable.STR_NOFAST_GETFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        0,
        true,
        180);
    applyInt(
        235,
        StringTable.STR_NOFAST_PUTFIELD,
        StringTable.STR_BJJ,
        null,
        CompressedOopDecoder.getInt6(),
        -2,
        true,
        181);
    applyInt(
        236,
        StringTable.STR_NOFAST_ALOAD_0,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt6(),
        1,
        true,
        42);
    applyInt(
        237,
        StringTable.STR_NOFAST_ILOAD,
        StringTable.STR_BI,
        null,
        CompressedOopDecoder.getInt6(),
        1,
        false,
        21);
    applyInt(
        238,
        StringTable.STR_SHOULDNOTREACHHERE,
        StringTable.STR_B4,
        null,
        CompressedOopDecoder.getInt5(),
        0,
        false);
  }

  private static void applyInt(
      int intValue,
      ProtectedString text,
      ProtectedString text2,
      ProtectedString text3,
      int intValue2,
      int intValue3,
      boolean flag) {
    applyInt(intValue, text, text2, text3, intValue2, intValue3, flag, intValue);
  }

  private static void applyInt(
      int protectedStringIndex,
      ProtectedString text,
      ProtectedString text2,
      ProtectedString text3,
      int intValue,
      int byteValue,
      boolean flag,
      int intValue2) {
    int intValue3 = text2 != null ? text2.getInt() : 0;
    int intValue4 = text3 != null ? text3.getInt() : 0;
    protectedStrings[protectedStringIndex] = text;
    ints[protectedStringIndex] = intValue;
    bytes[protectedStringIndex] = (byte) byteValue;
    bytes2[protectedStringIndex] = (byte) (intValue4 << 4 | intValue3 & 15);
    ints2[protectedStringIndex] = intValue2;
    protectedStrings2[protectedStringIndex] = text2;
    protectedStrings3[protectedStringIndex] = text3;
    byte byteValue2 = 0;
    if (flag) {
      byteValue2 = 1;
    }

    if (intValue2 != protectedStringIndex) {
      byteValue2 |= 2;
    }

    chars[protectedStringIndex] = createChar(text2, byteValue2);
    chars[protectedStringIndex + 256] = createChar(text3, byteValue2);
  }
}

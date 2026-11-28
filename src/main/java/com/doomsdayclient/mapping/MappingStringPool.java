package com.doomsdayclient.mapping;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.VarIntCodec;
import java.util.HashMap;

public class MappingStringPool {
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public static final int SIZE = 2;
  public static final int LENGTH = 3;
  public static final int CAPACITY = 4;
  public static final int OFFSET = 5;
  public static final int DELAY = 6;
  public static final int TICKS = 7;
  public static final int COLOR = 8;
  public static final int WIDTH = 9;
  public static final int HEIGHT = 10;
  public static final int X = 11;
  public static final int Y = 12;
  public static final int Z = 13;
  public static final int KEY_CODE = 14;
  public static final int BUTTON = 15;
  public static final int SLOT = 1;
  public static final int MODE = 65535;
  public FastArrayList fastArrayList = new FastArrayList();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public int index;
  public int count;
  public int size;
  public int length;
  public int capacity;
  public int offset;
  public int delay;
  public int ticks;
  public int color;
  public int width;
  public int height;
  public int x;
  public int y;
  public int z;
  public int keyCode;
  public int button;
  public int slot;
  public int mode;
  public int state;
  public int flags;
  public int limit;
  public int step;
  public int depth;
  public int level;
  public int priority;
  public int port;
  public int timeout;
  public int version;
  public int index2;
  public int index3;
  public int index4;
  public int index5;
  public int index6;
  public int index7;
  public int index8;
  public int index9;
  public int index10;
  public int index11;
  public int index12;
  public int index13;
  public int index14;
  public int index15;
  public int index16;
  public int index17;
  public int index18;
  public int index19;
  public int index20;
  public int index21;
  public int index22;
  public int index23;
  public int index24;
  public int index25;
  public int index26;
  public int index27;
  public int index28;
  public int index29;
  public int index30;
  public int index31;
  public int index32;
  public int index33;
  public int index34;
  public int index35;
  public int index36;
  public int index37;
  public int index38;
  public ByteSlice byteSlice;
  public ByteSlice byteSlice2;
  public HashMap hashMap = new HashMap();
  public VarIntCodec varIntCodec = new VarIntCodec();
  private static final ProtectedString PROTECTED_STRING = StringTable.STR_STRING_INDEX_NOT_IN_POOL;
  private static final ProtectedString PROTECTED_STRING2 =
      StringTable.STR_BYTE_ARRAY_INDEX_NOT_IN_POOL;
  private static final ProtectedString PROTECTED_STRING3 = StringTable.STR_NET_MINECRAFT2;
  private static final ProtectedString PROTECTED_STRING4 = StringTable.STR_NET_MINECRAFT_CLIENT;
  private static final ProtectedString PROTECTED_STRING5 = StringTable.STR_NET_MINECRAFT_WORLD;
  private static final ProtectedString PROTECTED_STRING6 = StringTable.STR_NET_MINECRAFT_ENTITY;
  private static final ProtectedString PROTECTED_STRING7 = StringTable.STR_NET_MINECRAFT_UTIL;
  private static final ProtectedString PROTECTED_STRING8 = StringTable.STR_COM_MOJANG_BLAZE3D2;
  private static final ProtectedString PROTECTED_STRING9 = StringTable.STR_UNKOWN_TAG;

  private int getInt() {
    return this.byteSlice.createInt();
  }

  private int readInt() {
    return this.byteSlice.getInt2();
  }

  private int buildInt() {
    return this.byteSlice.computeInt();
  }

  public int createInt() {
    return this.index37 + this.index36;
  }

  public MappingStringPool(ByteSlice byteSlice3) {
    this.byteSlice = byteSlice3;
    this.index = this.buildInt();
    int index52 = this.getInt();
    this.count = this.readInt();
    this.size = this.readInt();
    this.length = this.readInt();
    this.capacity = this.readInt();
    this.offset = this.readInt();
    this.delay = this.readInt();
    this.ticks = this.readInt();
    this.color = this.readInt();
    this.width = this.readInt();
    this.height = this.readInt();
    this.x = this.readInt();
    this.y = this.readInt();
    this.z = this.readInt();
    this.keyCode = this.readInt();
    this.button = this.readInt();
    this.slot = this.buildInt();
    this.mode = this.buildInt();
    this.state = this.buildInt();
    this.flags = this.buildInt();
    this.limit = this.buildInt();
    this.step = this.buildInt();
    this.depth = this.buildInt();
    this.level = this.buildInt();
    this.priority = this.buildInt();
    this.port = this.buildInt();
    this.timeout = this.buildInt();
    this.version = this.buildInt();
    this.index2 = this.buildInt();
    this.index3 = this.buildInt();
    this.index4 = this.buildInt();
    this.index35 = this.readInt();
    this.index36 = this.buildInt();
    this.index5 = index52;
    this.index6 = this.index5 + this.slot;
    this.index7 = this.index6 + this.mode;
    this.index8 = this.index7 + this.state;
    this.index9 = this.index8 + this.flags;
    this.index10 = this.index9 + this.limit;
    this.index11 = this.index10 + this.step;
    this.index12 = this.index11 + this.depth;
    this.index13 = this.index12 + this.level;
    this.index14 = this.index13 + this.priority;
    this.index15 = this.index14 + this.port;
    this.index16 = this.index15 + this.timeout;
    this.index17 = this.index16 + this.version;
    this.index18 = this.index17 + this.index2;
    this.index19 = this.index18 + this.index3;
    this.index37 = this.index19 + this.index4;
    this.index20 = 0;
    this.index21 = this.index20 + this.count;
    this.index22 = this.index21 + this.size;
    this.index23 = this.index22 + this.length;
    this.index24 = this.index23 + this.capacity;
    this.index25 = this.index24 + this.offset;
    this.index26 = this.index25 + this.delay;
    this.index27 = this.index26 + this.ticks;
    this.index28 = this.index27 + this.color;
    this.index29 = this.index28 + this.width;
    this.index30 = this.index29 + this.height;
    this.index31 = this.index30 + this.x;
    this.index32 = this.index31 + this.y;
    this.index33 = this.index32 + this.z;
    this.index34 = this.index33 + this.keyCode;
    this.index38 = this.index34 + this.button;
    this.update();
    this.applyInt(this.index5, this.index12, this.index20);
    this.applyInt(this.index37, this.index37 + this.index36, this.index38);
    this.execute();
  }

  private void update() {
    byte[] byteValues;
    byte[] byteValues2 = new byte[(byteValues = new byte[this.index18 - this.index12]).length];
    int intValue = this.byteSlice.getInt();
    this.byteSlice.applyInt(this.index12);
    this.byteSlice.setByteArray(byteValues2);
    this.byteSlice.applyInt(intValue);
    int[] intValues = new int[] {this.color, this.width, this.height, this.x, this.y, this.z};
    int[] intValues2 = new int[] {3, 3, 3, 3, 4, 4};
    int total = 0;

    for (int index39 = 0; index39 < intValues.length; index39++) {
      int count2 = intValues[index39];
      int intValue2 = intValues2[index39];
      int total2 = 0;
      int intValue3 = total;
      int sum = total + count2;
      int sum2 = total + 2 * count2;
      int count3 = total;
      if (intValue2 == 3) {
        for (int index40 = 0; index40 < count2; index40++) {
          total2 +=
              (byteValues2[intValue3 + index40] & 255) << 16
                  | (byteValues2[sum + index40] & 255) << 8
                  | byteValues2[sum2 + index40] & 255;
          byteValues[count3++] = (byte) (total2 >>> 16);
          byteValues[count3++] = (byte) (total2 >>> 8);
          byteValues[count3++] = (byte) total2;
        }
      } else {
        int sum3 = total + 3 * count2;

        for (int index41 = 0; index41 < count2; index41++) {
          total2 +=
              (byteValues2[intValue3 + index41] & 255) << 24
                  | (byteValues2[sum + index41] & 255) << 16
                  | (byteValues2[sum2 + index41] & 255) << 8
                  | byteValues2[sum3 + index41] & 255;
          byteValues[count3++] = (byte) (total2 >>> 24);
          byteValues[count3++] = (byte) (total2 >>> 16);
          byteValues[count3++] = (byte) (total2 >>> 8);
          byteValues[count3++] = (byte) total2;
        }
      }

      total += count2 * intValue2;
    }

    this.byteSlice2 = new ByteSlice(byteValues);
  }

  private void applyInt(int intValue, int intValue2, int intValue3) {
    int total = intValue;
    int total2 = 0;
    int count2 = intValue3;
    ByteSlice byteSlice3 = this.byteSlice;
    int total3 = intValue;

    while (total3 < intValue2) {
      intValue = byteSlice3.parseInt(total3) + 1;
      if (total2 + intValue > 65535) {
        this.fastArrayList2.matchesObject(new MappingPoolChunk(total, intValue3, count2));
        intValue3 = count2;
        total += total2;
        total2 = 0;
      }

      total2 += intValue;
      count2++;
      total3 += intValue;
    }

    this.fastArrayList2.matchesObject(new MappingPoolChunk(total, intValue3, count2));
  }

  private void execute() {
    int total = this.index18;
    int total2 = 0;
    int count2 = this.index33;
    int index332 = this.index33;
    ByteSlice byteSlice3 = this.byteSlice;
    int index372 = this.index37;
    int total3 = this.index18;

    while (total3 < index372) {
      int sum = (byteSlice3.getByte(total3) & 255) + 1;
      if (total2 + sum > 65535) {
        this.fastArrayList.matchesObject(new MappingPoolChunk(total, index332, count2));
        index332 = count2;
        total += total2;
        total2 = 0;
      }

      total2 += sum;
      count2++;
      total3 += sum;
    }

    this.fastArrayList.matchesObject(new MappingPoolChunk(total, index332, count2));
  }

  private ProtectedString getProtectedString(int intValue) {
    intValue = this.getInt(intValue);
    int intValue2 = this.byteSlice.parseInt(intValue);
    return new ProtectedString(this.byteSlice, intValue, intValue2);
  }

  private int getInt(int intValue) {
    for (int index39 = 0; index39 < this.fastArrayList2.getIndex(); index39++) {
      MappingPoolChunk mappingPoolChunk = (MappingPoolChunk) this.fastArrayList2.getObject(index39);
      if (intValue >= mappingPoolChunk.count && intValue < mappingPoolChunk.size) {
        ByteSlice byteSlice3 = this.byteSlice;
        if (mappingPoolChunk.chars == null) {
          int length2 = mappingPoolChunk.getInt();
          mappingPoolChunk.chars = new char[length2];
          int total = mappingPoolChunk.index;

          for (int charIndex = 0; charIndex < length2; charIndex++) {
            int sum = byteSlice3.parseInt(total) + 1;
            int difference = total - mappingPoolChunk.index;
            mappingPoolChunk.chars[charIndex] = (char) difference;
            total += sum;
          }
        }

        return mappingPoolChunk.index + mappingPoolChunk.chars[intValue - mappingPoolChunk.count];
      }
    }

    throw new ClientIllegalArgumentException(
        new ProtectedStringBuilder(PROTECTED_STRING).appendInt(intValue));
  }

  private int findInt(int intValue) {
    for (int index39 = 0; index39 < this.fastArrayList.getIndex(); index39++) {
      MappingPoolChunk mappingPoolChunk = (MappingPoolChunk) this.fastArrayList.getObject(index39);
      if (intValue >= mappingPoolChunk.count && intValue < mappingPoolChunk.size) {
        ByteSlice byteSlice3 = this.byteSlice;
        if (mappingPoolChunk.chars == null) {
          int length2 = mappingPoolChunk.getInt();
          mappingPoolChunk.chars = new char[length2];
          int total = mappingPoolChunk.index;

          for (int charIndex = 0; charIndex < length2; charIndex++) {
            int sum = (byteSlice3.getByte(total) & 255) + 1;
            int difference = total - mappingPoolChunk.index;
            mappingPoolChunk.chars[charIndex] = (char) difference;
            total += sum;
          }
        }

        return mappingPoolChunk.index + mappingPoolChunk.chars[intValue - mappingPoolChunk.count];
      }
    }

    throw new ClientIllegalArgumentException(
        new ProtectedStringBuilder(PROTECTED_STRING2).appendInt(intValue));
  }

  public ProtectedString findProtectedString(int index39) {
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index39;
    ProtectedString text;
    if ((text = (ProtectedString) this.hashMap.get(varIntCodec2)) != null) {
      return text;
    } else {
      ProtectedString protectedString;
      switch (this.fromInt(index39)) {
        case 0:
          protectedString = this.getProtectedString(index39);
          break;
        case 1:
          protectedString =
              new ProtectedStringBuilder(PROTECTED_STRING3)
                  .appendProtectedCharSeque(this.getProtectedString(index39))
                  .getProtectedString();
          break;
        case 2:
          protectedString =
              new ProtectedStringBuilder(PROTECTED_STRING4)
                  .appendProtectedCharSeque(this.getProtectedString(index39))
                  .getProtectedString();
          break;
        case 3:
          protectedString =
              new ProtectedStringBuilder(PROTECTED_STRING5)
                  .appendProtectedCharSeque(this.getProtectedString(index39))
                  .getProtectedString();
          break;
        case 4:
          protectedString =
              new ProtectedStringBuilder(PROTECTED_STRING6)
                  .appendProtectedCharSeque(this.getProtectedString(index39))
                  .getProtectedString();
          break;
        case 5:
          protectedString =
              new ProtectedStringBuilder(PROTECTED_STRING7)
                  .appendProtectedCharSeque(this.getProtectedString(index39))
                  .getProtectedString();
          break;
        case 6:
          protectedString =
              new ProtectedStringBuilder(PROTECTED_STRING8)
                  .appendProtectedCharSeque(this.getProtectedString(index39))
                  .getProtectedString();
          break;
        case 7:
          int difference = index39 - this.index27;
          int sum = this.index12 + difference * 3;
          protectedString =
              NamePatternCodec.getProtectedString(this.byteSlice2, sum - this.index12);
          break;
        case 8:
          int difference2 = index39 - this.index28;
          int sum2 = this.index13 + difference2 * 3;
          protectedString =
              NamePatternCodec.buildProtectedString(this.byteSlice2, sum2 - this.index12);
          break;
        case 9:
          int difference3 = index39 - this.index29;
          int sum3 = this.index14 + difference3 * 3;
          protectedString =
              NamePatternCodec.createProtectedString2(this.byteSlice2, sum3 - this.index12);
          break;
        case 10:
          int difference4 = index39 - this.index30;
          int sum4 = this.index15 + difference4 * 3;
          protectedString =
              NamePatternCodec.createProtectedString3(this.byteSlice2, sum4 - this.index12);
          break;
        case 11:
          int difference5 = index39 - this.index31;
          int sum5 = this.index16 + (difference5 << 2);
          protectedString =
              NamePatternCodec.readProtectedString(this.byteSlice2, sum5 - this.index12);
          break;
        case 12:
          int difference6 = index39 - this.index32;
          int sum6 = this.index17 + (difference6 << 2);
          protectedString =
              NamePatternCodec.findProtectedString(this.byteSlice2, sum6 - this.index12);
          break;
        case 13:
          protectedString =
              NamePatternCodec.createProtectedString(this.byteSlice, this.findInt(index39) + 1);
          break;
        case 14:
          protectedString =
              NamePatternCodec.computeProtectedString(this.byteSlice, this.findInt(index39) + 1);
          break;
        case 15:
          protectedString = this.parseProtectedString(index39);
          break;
        default:
          throw new ClientRuntimeException(PROTECTED_STRING9);
      }

      this.hashMap.put(new VarIntCodec(index39), protectedString);
      return protectedString;
    }
  }

  public int fromInt(int intValue) {
    if (intValue < 0) {
      return -1;
    } else if (intValue < this.index21) {
      return 0;
    } else if (intValue < this.index22) {
      return 1;
    } else if (intValue < this.index23) {
      return 2;
    } else if (intValue < this.index24) {
      return 3;
    } else if (intValue < this.index25) {
      return 4;
    } else if (intValue < this.index26) {
      return 5;
    } else if (intValue < this.index27) {
      return 6;
    } else if (intValue < this.index28) {
      return 7;
    } else if (intValue < this.index29) {
      return 8;
    } else if (intValue < this.index30) {
      return 9;
    } else if (intValue < this.index31) {
      return 10;
    } else if (intValue < this.index32) {
      return 11;
    } else if (intValue < this.index33) {
      return 12;
    } else if (intValue < this.index34) {
      return 13;
    } else if (intValue < this.index38) {
      return 14;
    } else {
      return intValue < this.index ? 15 : -1;
    }
  }

  private ProtectedString parseProtectedString(int intValue) {
    ByteSlice byteSlice3 = this.byteSlice;
    int intValue2;
    int total = intValue2 = this.getInt(intValue);
    ProtectedStringBuilder builder = new ProtectedStringBuilder();

    byte byteValue;
    while ((byteValue = byteSlice3.getByte(total)) != 0) {
      if (byteValue == 1) {
        if (total > intValue2) {
          builder.appendProtectedCharSeque(
              new ProtectedString(byteSlice3, intValue2, total - intValue2));
        }

        intValue =
            ((byteSlice3.getByte(total + 1) & 255) - 1) * 255
                + ((byteSlice3.getByte(total + 2) & 255) - 1);
        builder.appendChar('L');
        builder.appendProtectedCharSeque(this.findProtectedString(intValue));
        builder.appendChar(';');
        total += 3;
        intValue2 = total;
      } else {
        total++;
      }
    }

    if (total > intValue2) {
      builder.appendProtectedCharSeque(
          new ProtectedString(byteSlice3, intValue2, total - intValue2));
    }

    return builder.getProtectedString();
  }
}

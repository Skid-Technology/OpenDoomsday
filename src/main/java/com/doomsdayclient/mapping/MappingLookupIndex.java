package com.doomsdayclient.mapping;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class MappingLookupIndex {
  public static final int INDEX = 15;
  public static final int COUNT = 32;
  public static final int SIZE = 64;
  public static final int LENGTH = 1;
  public static final int CAPACITY = 2;
  public static final int OFFSET = 3;
  private final ByteSlice byteSlice;
  private final int index;
  private int count;
  private int size;
  private int length;

  public MappingLookupIndex(ByteSlice byteSlice2, int count2) {
    this.byteSlice = byteSlice2;
    this.index = byteSlice2.getInt();
    int count3 = 0;
    int total = 0;

    for (int index2 = 0; index2 < count2; index2++) {
      int intValue;
      if (((intValue = byteSlice2.getByte(this.index + index2) & 255) & 64) != 0) {
        count3++;
      }

      total += (intValue & 15) + 3 >> 2;
    }

    this.count = this.index + count2;
    this.size = this.count + (count3 << 2);
    this.length = this.size + total;
  }

  public final int getInt(int intValue) {
    return this.byteSlice.getByte(this.index + intValue) & 0xFF;
  }

  public final int getInt() {
    int intValue = this.byteSlice.findInt(this.count);
    this.count += 4;
    return intValue;
  }

  public final int readInt() {
    int intValue = this.byteSlice.getInt(this.length);
    this.length += 2;
    return intValue;
  }

  public final ProtectedString[] createProtectedStringArray(
      MappingStringPool mappingStringPool, int length2, ProtectedString text) {
    ProtectedString[] protectedStringArray = new ProtectedString[length2];
    int intValue = 0;

    for (int textIndex = 0; textIndex < length2; textIndex++) {
      if ((textIndex & 3) == 0) {
        intValue = this.byteSlice.getByte(this.size++) & 255;
      }

      int intValue2;
      if ((intValue2 = intValue >>> ((textIndex & 3) << 1) & 3) == 1) {
        protectedStringArray[textIndex] = text;
      } else if (intValue2 == 2) {
        protectedStringArray[textIndex] = mappingStringPool.findProtectedString(this.readInt());
      } else {
        if (intValue2 != 3 || textIndex <= 0) {
          throw new ClientIllegalArgumentException(
              new ProtectedStringBuilder(StringTable.STR_WRONG_NAME_CODE).appendInt(intValue2));
        }

        protectedStringArray[textIndex] = protectedStringArray[textIndex - 1];
      }
    }

    return protectedStringArray;
  }

  public final void execute() {
    this.byteSlice.applyInt(this.length);
  }
}

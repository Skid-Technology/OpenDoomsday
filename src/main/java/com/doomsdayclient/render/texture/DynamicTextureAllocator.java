package com.doomsdayclient.render.texture;

import org.lwjgl.system.MemoryUtil;

public final class DynamicTextureAllocator {
  public int index;
  public int count;
  public int size;
  public int length = 4;

  public final boolean matchesInt(int selector, int index2) {
    switch (selector) {
      case 3314:
        this.index = index2;
        return true;
      case 3315:
        this.size = index2;
        return true;
      case 3316:
        this.count = index2;
        return true;
      case 3317:
        this.length = index2;
        return true;
      default:
        return false;
    }
  }

  public final void update() {
    this.index = 0;
    this.count = 0;
    this.size = 0;
    this.length = 4;
  }

  public static boolean supportsInt(int selector, int intValue) {
    if (intValue == 33639) {
      return !(selector != 6408 && selector != 32993);
    } else if (intValue != 5121) {
      return false;
    } else {
      switch (selector) {
        case 6403:
        case 6406:
        case 6407:
        case 6408:
        case 6409:
        case 6410:
        case 32993:
          return true;
        default:
          return false;
      }
    }
  }

  public static int createInt(int selector, int intValue) {
    if (intValue == 33639) {
      return 4;
    } else {
      switch (selector) {
        case 6403:
        case 6406:
        case 6409:
          return 1;
        case 6407:
          return 3;
        case 6408:
        case 32993:
          return 4;
        case 6410:
          return 2;
        default:
          return 0;
      }
    }
  }

  public final void applyLong(
      long longValue,
      int count2,
      int count3,
      int selector,
      int intValue,
      long longValue2,
      long longValue3) {
    intValue = createInt(selector, intValue);
    int longValue4 = this.index > 0 ? this.index : count2;
    int intValue2 = this.length > 0 ? this.length : 4;
    long product = ((long) longValue4 * intValue + intValue2 - 1L) / intValue2 * intValue2;
    long sum = longValue + this.size * product + (long) this.count * intValue;

    for (int index2 = 0; index2 < count3; index2++) {
      long sum2 = sum + index2 * product;
      long sum3 = longValue2 + index2 * longValue3;
      if (intValue == 4 && selector != 32993) {
        MemoryUtil.memCopy(sum2, sum3, (long) count2 << 2);
      } else {
        for (int index3 = 0; index3 < count2; index3++) {
          long sum4 = sum3 + ((long) index3 << 2);
          switch (selector) {
            case 6403:
            case 6406:
              byte byteValue = MemoryUtil.memGetByte(sum2 + index3);
              MemoryUtil.memPutInt(sum4, 16777215 | (byteValue & 255) << 24);
              break;
            case 6407:
              longValue4 = MemoryUtil.memGetByte(sum2 + index3 * 3L) & 255;
              intValue2 = MemoryUtil.memGetByte(sum2 + index3 * 3L + 1L) & 255;
              int intValue3 = MemoryUtil.memGetByte(sum2 + index3 * 3L + 2L) & 255;
              MemoryUtil.memPutInt(
                  sum4, 0xFF000000 | intValue3 << 16 | intValue2 << 8 | longValue4);
              break;
            case 6409:
              longValue4 = MemoryUtil.memGetByte(sum2 + index3) & 255;
              MemoryUtil.memPutInt(
                  sum4, 0xFF000000 | longValue4 << 16 | longValue4 << 8 | longValue4);
              break;
            case 6410:
              longValue4 = MemoryUtil.memGetByte(sum2 + ((long) index3 << 1)) & 255;
              intValue2 = MemoryUtil.memGetByte(sum2 + ((long) index3 << 1) + 1L) & 255;
              MemoryUtil.memPutInt(
                  sum4, intValue2 << 24 | longValue4 << 16 | longValue4 << 8 | longValue4);
              break;
            case 32993:
              longValue4 = MemoryUtil.memGetByte(sum2 + ((long) index3 << 2)) & 255;
              intValue2 = MemoryUtil.memGetByte(sum2 + ((long) index3 << 2) + 1L) & 255;
              int intValue4 = MemoryUtil.memGetByte(sum2 + ((long) index3 << 2) + 2L) & 255;
              int intValue5 = MemoryUtil.memGetByte(sum2 + ((long) index3 << 2) + 3L) & 255;
              MemoryUtil.memPutInt(
                  sum4, intValue5 << 24 | longValue4 << 16 | intValue2 << 8 | intValue4);
          }
        }
      }
    }
  }
}

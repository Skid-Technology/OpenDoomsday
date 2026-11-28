package com.doomsdayclient.crypto;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.DigestInputStreamHelper;

public final class KeccakDigest {
  private int index;
  private int count;
  private long[] longs = new long[25];
  private int size;
  private boolean enabled;
  private static final long[] LONGS =
      new long[] {
        1L,
        32898L,
        -9223372036854742902L,
        -9223372034707259392L,
        32907L,
        2147483649L,
        -9223372034707259263L,
        -9223372036854743031L,
        138L,
        136L,
        2147516425L,
        2147483658L,
        2147516555L,
        -9223372036854775669L,
        -9223372036854742903L,
        -9223372036854743037L,
        -9223372036854743038L,
        -9223372036854775680L,
        32778L,
        -9223372034707292150L,
        -9223372034707259263L,
        -9223372036854742912L,
        2147483649L,
        -9223372034707259384L
      };

  public KeccakDigest(int digestSizeBits) {
    int rateBits =
        switch (digestSizeBits) {
          case 128 -> 1344;
          case 224 -> 1152;
          case 256 -> 1088;
          case 288 -> 1024;
          case 384 -> 832;
          case 512 -> 576;
          default ->
              throw new ClientIllegalArgumentException(
                  new ProtectedStringBuilder(StringTable.STR_INVALID_DIGESTSIZEBITS)
                      .appendInt(digestSizeBits)
                      .appendProtectedCharSeque(StringTable.STR_128_224_256_288_384_512)
                      .getProtectedString());
        };

    this.applyInt(rateBits, digestSizeBits);
  }

  public final void execute() {
    this.applyInt(this.index, this.count);
  }

  private void applyInt(int rateBits, int digestSizeBits) {
    if (rateBits + (digestSizeBits << 1) != 1600) {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder(StringTable.STR_INVALID_RATESIZEBITS_DIGESTSIZEBIT))
          .appendInt(rateBits);
      builder.appendProtectedCharSeque(StringTable.STR_SYMBOL_7D75);
      builder.appendInt(digestSizeBits);
      builder.appendProtectedCharSeque(StringTable.STR_2);
      builder.appendInt(1600);
      throw new ClientIllegalArgumentException(builder);
    } else if (rateBits > 0 && (rateBits & 63) <= 0) {
      for (int longIndex = 0; longIndex < 25; longIndex++) {
        this.longs[longIndex] = 0L;
      }

      this.size = 0;
      this.index = rateBits;
      this.count = digestSizeBits;
      this.enabled = false;
    } else {
      ProtectedStringBuilder builder2;
      (builder2 = new ProtectedStringBuilder(StringTable.STR_INVALID_RATESIZEBITS))
          .appendInt(rateBits);
      throw new ClientIllegalArgumentException(builder2);
    }
  }

  public final void setByteArray(byte[] byteArray) {
    int length = byteArray.length;
    int byteIndex = 0;
    byte[] bytes = byteArray;
    if (length > 0) {
      if (this.enabled) {
        throw new ClientIllegalStateException(StringTable.STR_CANNOT_UPDATE_WHILE_PADDED);
      }

      int total = this.size;
      if ((this.size & 7) > 0) {
        throw new ClientIllegalStateException(StringTable.STR_CANNOT_UPDATE_WHILE_IN_BIT_MODE);
      }

      long[] longs2 = this.longs;
      int byteIndex2;
      if ((byteIndex2 = (total = total >>> 3) & 7) > 0) {
        int intValue;
        if ((intValue = 8 - byteIndex2) > length) {
          intValue = length;
        }

        int longIndex = total >>> 3;
        long longValue = longs2[longIndex];
        total += intValue;
        length -= intValue;
        int shift;
        intValue = (shift = byteIndex2 << 3) + (intValue << 3);

        do {
          byte byteValue = bytes[byteIndex++];
          longValue ^= (long) (byteValue & 255) << shift;
          shift += 8;
        } while (shift < intValue);

        longs2[longIndex] = longValue;
        if (length <= 0) {
          this.size = total << 3;
          return;
        }
      }

      int longIndex2 = total >>> 3;
      int intValue2 = this.index >>> 6;
      int intValue3;
      if ((intValue3 = length >>> 3) > 0) {
        do {
          if (longIndex2 >= intValue2) {
            setLongArray(longs2);
            longIndex2 = 0;
          }

          int total2;
          if ((total2 = intValue2 - longIndex2) > intValue3) {
            total2 = intValue3;
          }

          intValue3 -= total2;
          total2 += longIndex2;

          do {
            long longValue2 = longs2[longIndex2];
            byteIndex2 = byteIndex + 1;
            longs2[longIndex2] =
                longValue2
                    ^ (0L
                        | bytes[byteIndex] & 255L
                        | (bytes[byteIndex2++] & 255L) << 8
                        | (bytes[byteIndex2++] & 255L) << 16
                        | (bytes[byteIndex2++] & 255L) << 24
                        | (bytes[byteIndex2++] & 255L) << 32
                        | (bytes[byteIndex2++] & 255L) << 40
                        | (bytes[byteIndex2++] & 255L) << 48
                        | (bytes[byteIndex2] & 255L) << 56);
            byteIndex += 8;
          } while (++longIndex2 < total2);
        } while (intValue3 > 0);

        if ((length &= 7) <= 0) {
          this.size = longIndex2 << 6;
          return;
        }
      }

      if (longIndex2 >= intValue2) {
        setLongArray(longs2);
        longIndex2 = 0;
      }

      long longValue3 = longs2[longIndex2];
      length <<= 3;
      byte shift2 = 0;

      do {
        longValue3 ^= (long) (bytes[byteIndex++] & 255) << shift2;
        shift2 += 8;
      } while (shift2 < length);

      longs2[longIndex2] = longValue3;
      this.size = longIndex2 << 6 | length;
    }
  }

  private void applyLong(long longValue, int intValue) {
    if (this.enabled) {
      throw new ClientIllegalStateException(StringTable.STR_CANNOT_UPDATE_WHILE_PADDED);
    } else {
      long[] longs2 = this.longs;
      int size2 = this.size;
      int shift;
      if ((shift = this.size & 63) > 0) {
        int shift2;
        if ((shift2 = 64 - shift) > 1) {
          shift2 = 1;
        }

        longs2[size2 >>> 6] = longs2[size2 >>> 6] ^ (1L & -1L >>> -shift2) << shift;
        size2 += shift2;
        if ((intValue = 1 - shift2) <= 0) {
          this.size = size2;
          return;
        }

        longValue = 1L >>> shift2;
      }

      if (size2 >= this.index) {
        setLongArray(longs2);
        size2 = 0;
      }

      longs2[size2 >>> 6] = longs2[size2 >>> 6] ^ longValue & -1L >>> -intValue;
      this.size = size2 + intValue;
    }
  }

  public final void applyByteArray(byte[] bytes) {
    this.applyByteArray(bytes, 0, bytes.length);
  }

  public final void applyByteArray(byte[] bytes, int total, int intValue) {
    if (intValue > 0) {
      long[] longs2 = this.longs;
      int total2 = this.size;
      if (!this.enabled) {
        this.update();
        this.enabled = true;
        total2 = 0;
      } else {
        if ((total2 & 7) > 0) {
          throw new ClientIllegalStateException(StringTable.STR_CANNOT_DIGEST_WHILE_IN_BIT_MODE);
        }

        int shift;
        if ((shift = (total2 = total2 >>> 3) & 7) > 0) {
          int intValue2;
          if ((intValue2 = 8 - shift) > intValue) {
            intValue2 = intValue;
          }

          long longValue = longs2[total2 >>> 3];
          intValue -= intValue2;
          total2 += intValue2;
          shift <<= 3;
          intValue2 = (intValue2 << 3) + shift;

          do {
            bytes[total++] = (byte) (longValue >>> shift);
            shift += 8;
          } while (shift < intValue2);

          if (intValue <= 0) {
            this.size = total2 << 3;
            return;
          }
        }
      }

      int intValue3 = this.index >>> 6;
      int longIndex = total2 >>> 3;
      int intValue4;
      if ((intValue4 = intValue >>> 3) > 0) {
        do {
          if (longIndex >= intValue3) {
            setLongArray(this.longs);
            longIndex = 0;
          }

          int total3;
          if ((total3 = intValue3 - longIndex) > intValue4) {
            total3 = intValue4;
          }

          intValue4 -= total3;
          total3 += longIndex;

          do {
            DigestInputStreamHelper.applyByteArray(bytes, longs2[longIndex], total);
            total += 8;
          } while (++longIndex < total3);
        } while (intValue4 > 0);

        if ((intValue &= 7) <= 0) {
          this.size = longIndex << 6;
          return;
        }
      }

      if (longIndex >= intValue3) {
        setLongArray(this.longs);
        longIndex = 0;
      }

      long longValue2 = longs2[longIndex];
      intValue <<= 3;
      byte shift2 = 0;

      do {
        bytes[total++] = (byte) (longValue2 >>> shift2);
        shift2 += 8;
      } while (shift2 < intValue);

      this.size = longIndex << 6 | intValue;
    }
  }

  private void update() {
    this.applyLong(1L, 1);
    if (this.size >= this.index) {
      setLongArray(this.longs);
      this.size = 0;
    }

    this.size = this.index - 1;
    this.applyLong(1L, 1);
    setLongArray(this.longs);
  }

  private static void setLongArray(long[] longArray) {
    long[] longs2 = LONGS;
    int lONGSIndex = 0;

    do {
      long longValue = longArray[0] ^ longArray[5] ^ longArray[10] ^ longArray[15] ^ longArray[20];
      long longValue2 = longArray[1] ^ longArray[6] ^ longArray[11] ^ longArray[16] ^ longArray[21];
      long longValue3 = longArray[2] ^ longArray[7] ^ longArray[12] ^ longArray[17] ^ longArray[22];
      long longValue4 = longArray[3] ^ longArray[8] ^ longArray[13] ^ longArray[18] ^ longArray[23];
      long longValue5 = longArray[4] ^ longArray[9] ^ longArray[14] ^ longArray[19] ^ longArray[24];
      long longValue6 = longValue << 1 ^ longValue >>> 63 ^ longValue4;
      long longValue7 = longValue2 << 1 ^ longValue2 >>> 63 ^ longValue5;
      long longValue8 = longValue3 << 1 ^ longValue3 >>> 63 ^ longValue;
      long longValue9 = longValue4 << 1 ^ longValue4 >>> 63 ^ longValue2;
      long longValue10 = longValue5 << 1 ^ longValue5 >>> 63 ^ longValue3;
      longArray[0] ^= longValue7;
      long longValue11;
      long longValue12 = (longValue11 = longArray[1] ^ longValue8) << 1 | longValue11 >>> 63;
      longValue11 = longArray[6] ^ longValue8;
      longArray[1] = longValue11 << 44 | longValue11 >>> 20;
      longValue11 = longArray[9] ^ longValue6;
      longArray[6] = longValue11 << 20 | longValue11 >>> 44;
      longValue11 = longArray[22] ^ longValue9;
      longArray[9] = longValue11 << 61 | longValue11 >>> 3;
      longValue11 = longArray[14] ^ longValue6;
      longArray[22] = longValue11 << 39 | longValue11 >>> 25;
      longValue11 = longArray[20] ^ longValue7;
      longArray[14] = longValue11 << 18 | longValue11 >>> 46;
      longValue11 = longArray[2] ^ longValue9;
      longArray[20] = longValue11 << 62 | longValue11 >>> 2;
      longValue11 = longArray[12] ^ longValue9;
      longArray[2] = longValue11 << 43 | longValue11 >>> 21;
      longValue11 = longArray[13] ^ longValue10;
      longArray[12] = longValue11 << 25 | longValue11 >>> 39;
      longValue11 = longArray[19] ^ longValue6;
      longArray[13] = longValue11 << 8 | longValue11 >>> 56;
      longValue11 = longArray[23] ^ longValue10;
      longArray[19] = longValue11 << 56 | longValue11 >>> 8;
      longValue11 = longArray[15] ^ longValue7;
      longArray[23] = longValue11 << 41 | longValue11 >>> 23;
      longValue11 = longArray[4] ^ longValue6;
      longArray[15] = longValue11 << 27 | longValue11 >>> 37;
      longValue11 = longArray[24] ^ longValue6;
      longArray[4] = longValue11 << 14 | longValue11 >>> 50;
      longValue11 = longArray[21] ^ longValue8;
      longArray[24] = longValue11 << 2 | longValue11 >>> 62;
      longValue11 = longArray[8] ^ longValue10;
      longArray[21] = longValue11 << 55 | longValue11 >>> 9;
      longValue11 = longArray[16] ^ longValue8;
      longArray[8] = longValue11 << 45 | longValue11 >>> 19;
      longValue11 = longArray[5] ^ longValue7;
      longArray[16] = longValue11 << 36 | longValue11 >>> 28;
      longValue11 = longArray[3] ^ longValue10;
      longArray[5] = longValue11 << 28 | longValue11 >>> 36;
      longValue11 = longArray[18] ^ longValue10;
      longArray[3] = longValue11 << 21 | longValue11 >>> 43;
      longValue11 = longArray[17] ^ longValue9;
      longArray[18] = longValue11 << 15 | longValue11 >>> 49;
      longValue11 = longArray[11] ^ longValue8;
      longArray[17] = longValue11 << 10 | longValue11 >>> 54;
      longValue11 = longArray[7] ^ longValue9;
      longArray[11] = longValue11 << 6 | longValue11 >>> 58;
      longValue11 = longArray[10] ^ longValue7;
      longArray[7] = longValue11 << 3 | longValue11 >>> 61;
      longArray[10] = longValue12;
      byte longIndex = 0;

      do {
        long longValue13 = longArray[longIndex];
        long longValue14 = longArray[longIndex + 1];
        long longValue15 = longArray[longIndex + 2];
        long longValue16 = longArray[longIndex + 3];
        long longValue17 = longArray[longIndex + 4];
        longArray[longIndex] = longValue13 ^ ~longValue14 & longValue15;
        longArray[longIndex + 1] = longValue14 ^ ~longValue15 & longValue16;
        longArray[longIndex + 2] = longValue15 ^ ~longValue16 & longValue17;
        longArray[longIndex + 3] = longValue16 ^ ~longValue17 & longValue13;
        longArray[longIndex + 4] = longValue17 ^ ~longValue13 & longValue14;
        longIndex += 5;
      } while (longIndex < 25);

      longArray[0] ^= longs2[lONGSIndex];
    } while (++lONGSIndex < 24);
  }
}

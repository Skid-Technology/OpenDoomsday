package com.doomsdayclient.crypto;

import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class Curve25519Field {
  private int index;
  public final int[] ints;
  @Deprecated private int count;
  @Deprecated private int size;
  @Deprecated private int length;
  private static long[] longs =
      new long[] {
        0L, 0L, 1024L, 1624L, 2048L, 2378L, 2648L, 2875L, 3072L, 3247L, 3402L, 3543L, 3672L, 3790L,
        3899L, 4001L, 4096L, 4186L, 4271L, 4350L, 4426L, 4498L, 4567L, 4633L, 4696L, 4756L, 4814L,
        4870L, 4923L, 4975L, 5025L, 5074L, 5120L, 5166L, 5210L, 5253L, 5295L
      };
  private static final Curve25519Field CURVE25519FIELD = getCurve25519Field(152125131763605L);
  private static Curve25519Field[] curve25519Fields = new Curve25519Field[17];
  private static Curve25519Field[] curve25519Fields2 = new Curve25519Field[17];
  private static volatile Curve25519Field[][] curve25519Fields3;
  private static final double[] DOUBLES;
  public static final Curve25519Field CURVE25519FIELD2;
  private static Curve25519Field curve25519Field;
  private static final Curve25519Field CURVE25519FIELD3;
  private static int[] ints2;
  private static int[] ints3;
  private static int[] ints4;

  static {
    for (int curve25519FieldIndex = 1; curve25519FieldIndex <= 16; curve25519FieldIndex++) {
      int[] intValues;
      (intValues = new int[1])[0] = curve25519FieldIndex;
      curve25519Fields[curve25519FieldIndex] = new Curve25519Field(intValues, 1);
      curve25519Fields2[curve25519FieldIndex] = new Curve25519Field(intValues, -1);
    }

    curve25519Fields3 = new Curve25519Field[37][];
    (DOUBLES = new double[37])[2] = 0.6931471805599453;
    DOUBLES[3] = 1.0986122886681098;
    DOUBLES[4] = 1.3862943611198906;
    DOUBLES[5] = 1.6094379124341003;
    DOUBLES[6] = 1.791759469228055;
    DOUBLES[7] = 1.9459101490553132;
    DOUBLES[8] = 2.0794415416798357;
    DOUBLES[9] = 2.1972245773362196;
    DOUBLES[10] = 2.302585092994046;
    DOUBLES[11] = 2.3978952727983707;
    DOUBLES[12] = 2.4849066497880004;
    DOUBLES[13] = 2.5649493574615367;
    DOUBLES[14] = 2.6390573296152584;
    DOUBLES[15] = 2.70805020110221;
    DOUBLES[16] = 2.772588722239781;
    DOUBLES[17] = 2.833213344056216;
    DOUBLES[18] = 2.8903717578961645;
    DOUBLES[19] = 2.9444389791664403;
    DOUBLES[20] = 2.995732273553991;
    DOUBLES[21] = 3.044522437723423;
    DOUBLES[22] = 3.091042453358316;
    DOUBLES[23] = 3.1354942159291497;
    DOUBLES[24] = 3.1780538303479458;
    DOUBLES[25] = 3.2188758248682006;
    DOUBLES[26] = 3.258096538021482;
    DOUBLES[27] = 3.295836866004329;
    DOUBLES[28] = 3.332204510175204;
    DOUBLES[29] = 3.367295829986474;
    DOUBLES[30] = 3.4011973816621555;
    DOUBLES[31] = 3.4339872044851463;
    DOUBLES[32] = 3.4657359027997265;
    DOUBLES[33] = 3.4965075614664802;
    DOUBLES[34] = 3.5263605246161616;
    DOUBLES[35] = 3.5553480614894135;
    DOUBLES[36] = 3.58351893845611;

    for (int curve25519Fields3Index = 2; curve25519Fields3Index <= 36; curve25519Fields3Index++) {
      curve25519Fields3[curve25519Fields3Index] =
          new Curve25519Field[] {getCurve25519Field(curve25519Fields3Index)};
    }

    CURVE25519FIELD2 = new Curve25519Field(new int[0], 0);
    curve25519Field = getCurve25519Field(1L);
    CURVE25519FIELD3 = getCurve25519Field(2L);
    getCurve25519Field(-1L);
    getCurve25519Field(10L);
    ints2 = new int[] {7, 25, 81, 241, 673, 1793, Integer.MAX_VALUE};
    int[] intValues2 =
        new int[] {
          0, 0, 62, 39, 31, 27, 24, 22, 20, 19, 18, 18, 17, 17, 16, 16, 15, 15, 15, 14, 14, 14, 14,
          13, 13, 13, 13, 13, 13, 12, 12, 12, 12, 12, 12, 12, 12
        };
    Curve25519Field[] curve25519Fields4 =
        new Curve25519Field[] {
          null,
          null,
          getCurve25519Field(4611686018427387904L),
          getCurve25519Field(4052555153018976267L),
          getCurve25519Field(4611686018427387904L),
          getCurve25519Field(7450580596923828125L),
          getCurve25519Field(4738381338321616896L),
          getCurve25519Field(3909821048582988049L),
          getCurve25519Field(1152921504606846976L),
          getCurve25519Field(1350851717672992089L),
          getCurve25519Field(1000000000000000000L),
          getCurve25519Field(5559917313492231481L),
          getCurve25519Field(2218611106740436992L),
          getCurve25519Field(8650415919381337933L),
          getCurve25519Field(2177953337809371136L),
          getCurve25519Field(6568408355712890625L),
          getCurve25519Field(1152921504606846976L),
          getCurve25519Field(2862423051509815793L),
          getCurve25519Field(6746640616477458432L),
          getCurve25519Field(799006685782884121L),
          getCurve25519Field(1638400000000000000L),
          getCurve25519Field(3243919932521508681L),
          getCurve25519Field(6221821273427820544L),
          getCurve25519Field(504036361936467383L),
          getCurve25519Field(876488338465357824L),
          getCurve25519Field(1490116119384765625L),
          getCurve25519Field(2481152873203736576L),
          getCurve25519Field(4052555153018976267L),
          getCurve25519Field(6502111422497947648L),
          getCurve25519Field(353814783205469041L),
          getCurve25519Field(531441000000000000L),
          getCurve25519Field(787662783788549761L),
          getCurve25519Field(1152921504606846976L),
          getCurve25519Field(1667889514952984961L),
          getCurve25519Field(2386420683693101056L),
          getCurve25519Field(3379220508056640625L),
          getCurve25519Field(4738381338321616896L)
        };
    ints3 =
        new int[] {
          0, 0, 30, 19, 15, 13, 11, 11, 10, 9, 9, 8, 8, 8, 8, 7, 7, 7, 7, 7, 7, 7, 6, 6, 6, 6, 6, 6,
          6, 6, 6, 6, 6, 6, 6, 6, 5
        };
    ints4 =
        new int[] {
          0,
          0,
          1073741824,
          1162261467,
          1073741824,
          1220703125,
          362797056,
          1977326743,
          1073741824,
          387420489,
          1000000000,
          214358881,
          429981696,
          815730721,
          1475789056,
          170859375,
          268435456,
          410338673,
          612220032,
          893871739,
          1280000000,
          1801088541,
          113379904,
          148035889,
          191102976,
          244140625,
          308915776,
          387420489,
          481890304,
          594823321,
          729000000,
          887503681,
          1073741824,
          1291467969,
          1544804416,
          1838265625,
          60466176
        };
  }

  public Curve25519Field(byte[] bytes) {
    Curve25519Field curve25519Field2;
    int index2;
    if (bytes[0] < 0) {
      int count2 = bytes.length;
      int byteIndex = 0;

      while (byteIndex < count2 && bytes[byteIndex] == -1) {
        byteIndex++;
      }

      int byteIndex2 = byteIndex;

      while (byteIndex2 < count2 && bytes[byteIndex2] == 0) {
        byteIndex2++;
      }

      byteIndex2 = byteIndex2 == count2 ? 1 : 0;
      int intValue;
      int[] ints5 = new int[intValue = count2 - byteIndex + byteIndex2 + 3 >>> 2];
      count2--;

      for (int index3 = intValue + -1; index3 >= 0; index3--) {
        int byteIndex3 = count2;
        count2--;
        ints5[index3] = bytes[byteIndex3] & 255;
        int intValue2;
        if ((intValue2 = createInt(3, count2 - byteIndex + 1)) < 0) {
          intValue2 = 0;
        }

        for (int index4 = 8; index4 <= intValue2 << 3; index4 += 8) {
          int intValue3 = ints5[index3];
          int byteIndex4 = count2;
          count2--;
          ints5[index3] = intValue3 | (bytes[byteIndex4] & 255) << index4;
        }

        int intValue4 = -1 >>> 8 * (3 - intValue2);
        ints5[index3] = ~ints5[index3] & intValue4;
      }

      for (int index5 = ints5.length - 1; index5 >= 0; index5--) {
        ints5[index5] = (int) ((ints5[index5] & 4294967295L) + 1L);
        if (ints5[index5] != 0) {
          break;
        }
      }

      this.ints = ints5;
      curve25519Field2 = this;
      index2 = -1;
    } else {
      this.ints = getIntArray(bytes);
      curve25519Field2 = this;
      index2 = this.ints.length == 0 ? 0 : 1;
    }

    curve25519Field2.index = index2;
    int intsLength = this.ints.length;
  }

  private Curve25519Field(int[] integers) {
    Curve25519Field curve25519Field2;
    int index2;
    if (integers[0] < 0) {
      int integerIndex = 0;

      while (integerIndex < integers.length && integers[integerIndex] == -1) {
        integerIndex++;
      }

      int integerIndex2 = integerIndex;

      while (integerIndex2 < integers.length && integers[integerIndex2] == 0) {
        integerIndex2++;
      }

      integerIndex2 = integerIndex2 == integers.length ? 1 : 0;
      int[] ints5 = new int[integers.length - integerIndex + integerIndex2];

      for (int integerIndex3 = integerIndex; integerIndex3 < integers.length; integerIndex3++) {
        ints5[integerIndex3 - integerIndex + integerIndex2] = ~integers[integerIndex3];
      }

      int index3 = ints5.length - 1;

      while (++ints5[index3] == 0) {
        index3--;
      }

      this.ints = ints5;
      curve25519Field2 = this;
      index2 = -1;
    } else {
      this.ints = findIntArray(integers);
      curve25519Field2 = this;
      index2 = this.ints.length == 0 ? 0 : 1;
    }

    curve25519Field2.index = index2;
    int intsLength = this.ints.length;
  }

  public Curve25519Field(int index2, byte[] bytes) {
    this.ints = getIntArray(bytes);
    if (this.ints.length == 0) {
      this.index = 0;
    } else {
      this.index = index2;
    }

    int intsLength = this.ints.length;
  }

  private Curve25519Field(int index2, int[] integers) {
    int length2 = integers.length;
    int integerIndex = 0;

    while (integerIndex < length2 && integers[integerIndex] == 0) {
      integerIndex++;
    }

    this.ints = computeIntArray(integers, integerIndex, length2);
    if (this.ints.length == 0) {
      this.index = 0;
    } else {
      this.index = index2;
    }

    int intsLength = this.ints.length;
  }

  private static int getInt(char character) {
    return character >= 48 && character <= 57 ? character - 48 : -1;
  }

  public Curve25519Field(ProtectedString text) {
    int count2 = 0;
    int intValue = text.getInt();
    int index2 = 1;
    int intValue2 = text.parseInt(45);
    int intValue3 = text.parseInt(43);
    if (intValue2 >= 0) {
      index2 = -1;
      count2 = 1;
    } else if (intValue3 >= 0) {
      count2 = 1;
    }

    while (count2 < intValue && getInt(text.getChar(count2)) == 0) {
      count2++;
    }

    if (count2 == intValue) {
      this.index = 0;
      this.ints = CURVE25519FIELD2.ints;
    } else {
      intValue2 = intValue - count2;
      this.index = index2;
      int[] intValues = new int[index2 = (int) ((intValue2 * longs[10] >>> 10) + 1L + 31L) >>> 5];
      if ((intValue2 = intValue2 % ints3[10]) == 0) {
        intValue2 = ints3[10];
      }

      int total;
      ProtectedString text2 = text.append(count2, total = count2 + intValue2);
      intValues[index2 - 1] = NumberParser.getInt(text2);
      index2 = ints4[10];

      while (total < intValue) {
        intValue2 = NumberParser.getInt(text.append(total, total += ints3[10]));
        applyIntArray(intValues, index2, intValue2);
      }

      this.ints = findIntArray(intValues);
      int intsLength = this.ints.length;
    }
  }

  public Curve25519Field(char[] characters, int index2, int intValue) {
    int characterIndex = 0;

    while (characterIndex < intValue && getInt(characters[characterIndex]) == 0) {
      characterIndex++;
    }

    if (characterIndex == intValue) {
      this.index = 0;
      this.ints = CURVE25519FIELD2.ints;
    } else {
      int difference = intValue - characterIndex;
      this.index = index2;
      if (intValue < 10) {
        index2 = 1;
      } else {
        index2 = (int) ((difference * longs[10] >>> 10) + 1L + 31L) >>> 5;
      }

      int[] intValues = new int[index2];
      if ((difference = difference % ints3[10]) == 0) {
        difference = ints3[10];
      }

      int total;
      intValues[index2 - 1] =
          this.createInt(characters, characterIndex, total = characterIndex + difference);

      while (total < intValue) {
        index2 = this.createInt(characters, total, total += ints3[10]);
        applyIntArray(intValues, ints4[10], index2);
      }

      this.ints = findIntArray(intValues);
      int intsLength = this.ints.length;
    }
  }

  private int createInt(char[] characters, int characterIndex, int intValue) {
    int intValue2;
    for (intValue2 = getInt(characters[characterIndex++]);
        characterIndex < intValue;
        characterIndex++) {
      int intValue3 = getInt(characters[characterIndex]);
      intValue2 = intValue2 * 10 + intValue3;
    }

    return intValue2;
  }

  private static void applyIntArray(int[] integers, int length2, int intValue) {
    long longValue = length2 & 4294967295L;
    long longValue2 = intValue & 4294967295L;
    length2 = integers.length;
    long longValue3 = 0L;

    for (int integerIndex = length2 - 1; integerIndex >= 0; integerIndex--) {
      long sum = longValue * (integers[integerIndex] & 4294967295L) + longValue3;
      integers[integerIndex] = (int) sum;
      longValue3 = sum >>> 32;
    }

    long sum2 = (integers[length2 - 1] & 4294967295L) + longValue2;
    integers[length2 - 1] = (int) sum2;
    longValue3 = sum2 >>> 32;

    for (int integerIndex2 = length2 + -2; integerIndex2 >= 0; integerIndex2--) {
      sum2 = (integers[integerIndex2] & 4294967295L) + longValue3;
      integers[integerIndex2] = (int) sum2;
      longValue3 = sum2 >>> 32;
    }
  }

  public Curve25519Field(int bitLength, ProbeUtil random) {
    this(1, randomMagnitude(bitLength, random));
  }

  private static byte[] randomMagnitude(int bitLength, ProbeUtil random) {
    int byteCount = (int) ((bitLength + 7L) / 8L);
    byte[] magnitude = new byte[byteCount];
    if (byteCount > 0) {
      random.setByteArray(magnitude);
      int unusedBits = (byteCount << 3) - bitLength;
      magnitude[0] &= (byte) ((1 << (8 - unusedBits)) - 1);
    }
    return magnitude;
  }

  public Curve25519Field(int intValue, int intValue2, ProbeUtil probeUtil) {
    Curve25519Field curve25519Field2;
    if (intValue < 95) {
      int count2;
      int[] intValues = new int[count2 = intValue + 31 >>> 5];
      int intValue3;
      int difference = ((intValue3 = 1 << (intValue + 31 & 31)) << 1) - 1;

      while (true) {
        long longValue;
        Curve25519Field curve25519Field3;
        do {
          for (int index2 = 0; index2 < count2; index2++) {
            intValues[index2] = probeUtil.getInt();
          }

          intValues[0] = intValues[0] & difference | intValue3;
          if (intValue > 2) {
            intValues[count2 - 1] = intValues[count2 - 1] | 1;
          }

          curve25519Field3 = new Curve25519Field(intValues, 1);
          if (intValue <= 6) {
            break;
          }

          Curve25519Field curve25519Field4 =
              curve25519Field3.appendCurve25519Field3(CURVE25519FIELD);
          longValue = 0L;

          for (int index3 = 1; index3 >= 0; index3--) {
            longValue = (longValue << 32) + (curve25519Field4.createInt(index3) & 4294967295L);
          }
        } while (longValue % 3L == 0L
            || longValue % 5L == 0L
            || longValue % 7L == 0L
            || longValue % 11L == 0L
            || longValue % 13L == 0L
            || longValue % 17L == 0L
            || longValue % 19L == 0L
            || longValue % 23L == 0L
            || longValue % 29L == 0L
            || longValue % 31L == 0L
            || longValue % 37L == 0L
            || longValue % 41L == 0L);

        if (intValue < 4) {
          curve25519Field2 = curve25519Field3;
          break;
        }

        if (curve25519Field3.matchesInt(intValue2, probeUtil)) {
          curve25519Field2 = curve25519Field3;
          break;
        }
      }
    } else {
      Curve25519Field curve25519Field5;
      int[] ints5 =
          (curve25519Field5 = new Curve25519Field(intValue, probeUtil).appendInt6(intValue - 1))
              .ints;
      ints5[curve25519Field5.ints.length - 1] = ints5[curve25519Field5.ints.length - 1] & -2;
      int intValue4 = intValue / 20 << 6;

      Curve25519Field curve25519Field6;
      for (curve25519Field6 =
              new Curve25519Scalar(curve25519Field5, intValue4)
                  .createCurve25519Field(curve25519Field5, intValue2, probeUtil);
          curve25519Field6 == null || curve25519Field6.readInt() != intValue;
          curve25519Field6 =
              new Curve25519Scalar(curve25519Field5, intValue4)
                  .createCurve25519Field(curve25519Field5, intValue2, probeUtil)) {
        if ((curve25519Field5 =
                    curve25519Field5.appendCurve25519Field(getCurve25519Field(2 * intValue4)))
                .readInt()
            != intValue) {
          curve25519Field5 = new Curve25519Field(intValue, probeUtil).appendInt6(intValue - 1);
        }

        curve25519Field5.ints[curve25519Field5.ints.length - 1] =
            curve25519Field5.ints[curve25519Field5.ints.length - 1] & -2;
      }

      curve25519Field2 = curve25519Field6;
    }

    this.index = 1;
    this.ints = curve25519Field2.ints;
  }

  public final boolean matchesInt(int intValue, ProbeUtil probeUtil) {
    int quotient = (createInt(intValue, 2147483646) + 1) / 2;
    if ((intValue = this.readInt()) < 100) {
      intValue = quotient < 50 ? quotient : 50;
      return this.supportsInt(intValue, probeUtil);
    } else {
      int intValue2;
      if (intValue < 256) {
        intValue2 = 27;
      } else if (intValue < 512) {
        intValue2 = 15;
      } else if (intValue < 768) {
        intValue2 = 8;
      } else if (intValue < 1024) {
        intValue2 = 4;
      } else {
        intValue2 = 2;
      }

      intValue2 = quotient < intValue2 ? quotient : intValue2;
      return (this.supportsInt(intValue2, probeUtil) && this.isActive());
    }
  }

  private boolean isActive() {
    Curve25519Field curve25519Field2 = this.appendCurve25519Field(curve25519Field);
    int discriminant = 5;
    while (createInt(discriminant, this) != -1) {
      discriminant = discriminant < 0 ? lookupInt(discriminant) + 2 : -(discriminant + 2);
    }
    return createCurve25519Field(discriminant, curve25519Field2, this)
        .appendCurve25519Field5(this)
        .equals(CURVE25519FIELD2);
  }

  private static int createInt(int intValue, Curve25519Field curve25519Field2) {
    if (intValue == 0) {
      return 0;
    } else {
      int intValue2 = 1;
      int intValue3 = curve25519Field2.ints[curve25519Field2.ints.length - 1];
      if (intValue < 0) {
        intValue = -intValue;
        int intValue4;
        if ((intValue4 = intValue3 & 7) == 3 || intValue4 == 7) {
          intValue2 = -1;
        }
      }

      while ((intValue & 3) == 0) {
        intValue >>= 2;
      }

      if ((intValue & 1) == 0) {
        intValue >>= 1;
        if (((intValue3 ^ intValue3 >> 1) & 2) != 0) {
          intValue2 = -intValue2;
        }
      }

      if (intValue == 1) {
        return intValue2;
      } else {
        if ((intValue & intValue3 & 2) != 0) {
          intValue2 = -intValue2;
        }

        intValue3 =
            curve25519Field2.appendCurve25519Field5(getCurve25519Field(intValue)).createInt(0);

        while (intValue3 != 0) {
          while ((intValue3 & 3) == 0) {
            intValue3 >>= 2;
          }

          if ((intValue3 & 1) == 0) {
            intValue3 >>= 1;
            if (((intValue ^ intValue >> 1) & 2) != 0) {
              intValue2 = -intValue2;
            }
          }

          if (intValue3 == 1) {
            return intValue2;
          }

          assert intValue3 < intValue;

          int intValue5 = intValue;
          intValue = intValue3;
          if ((intValue5 & intValue3 & 2) != 0) {
            intValue2 = -intValue2;
          }

          intValue3 = intValue5 % intValue3;
        }

        return 0;
      }
    }
  }

  private static Curve25519Field createCurve25519Field(
      int intValue, Curve25519Field curve25519Field2, Curve25519Field curve25519Field3) {
    Curve25519Field curve25519Field4 = getCurve25519Field(intValue);
    Curve25519Field curve25519Field5 = curve25519Field;
    Curve25519Field curve25519Field6 = curve25519Field;

    for (int index2 = curve25519Field2.readInt() - 2; index2 >= 0; index2--) {
      Curve25519Field curve25519Field7 =
          curve25519Field5
              .appendCurve25519Field2(curve25519Field6)
              .appendCurve25519Field5(curve25519Field3);
      if ((curve25519Field6 =
              curve25519Field6
                  .configure()
                  .appendCurve25519Field(
                      curve25519Field4.appendCurve25519Field2(curve25519Field5.configure()))
                  .appendCurve25519Field5(curve25519Field3))
          .matchesInt(0)) {
        curve25519Field6 = curve25519Field6.withCurve25519Field(curve25519Field3);
      }

      curve25519Field6 = curve25519Field6.appendInt4(1);
      curve25519Field5 = curve25519Field7;
      if (curve25519Field2.matchesInt(index2)) {
        if ((curve25519Field7 =
                curve25519Field7
                    .appendCurve25519Field(curve25519Field6)
                    .appendCurve25519Field5(curve25519Field3))
            .matchesInt(0)) {
          curve25519Field7 = curve25519Field7.withCurve25519Field(curve25519Field3);
        }

        curve25519Field7 = curve25519Field7.appendInt4(1);
        if ((curve25519Field6 =
                curve25519Field6
                    .appendCurve25519Field(
                        curve25519Field4.appendCurve25519Field2(curve25519Field7))
                    .appendCurve25519Field5(curve25519Field3))
            .matchesInt(0)) {
          curve25519Field6 = curve25519Field6.withCurve25519Field(curve25519Field3);
        }

        curve25519Field6 = curve25519Field6.appendInt4(1);
        curve25519Field5 = curve25519Field7;
      }
    }

    return curve25519Field5;
  }

  private boolean supportsInt(int count2, ProbeUtil probeUtil) {
    Curve25519Field curve25519Field2;
    Curve25519Field curve25519Field3;
    int intValue =
        (curve25519Field3 = curve25519Field2 = this.withCurve25519Field(curve25519Field)).getInt();
    curve25519Field3 = curve25519Field3.appendInt4(intValue);
    if (probeUtil == null) {
      probeUtil = new ProbeUtil();
    }

    for (int index2 = 0; index2 < count2; index2++) {
      Curve25519Field curve25519Field4;
      do {
        while ((curve25519Field4 = new Curve25519Field(this.readInt(), probeUtil))
                .getInt(curve25519Field)
            <= 0) {}
      } while (curve25519Field4.getInt(this) >= 0);

      int count3 = 0;

      for (Curve25519Field index3 = curve25519Field4.append(curve25519Field3, this, null);
          (count3 != 0 || !index3.equals(curve25519Field)) && !index3.equals(curve25519Field2);
          index3 = index3.append(CURVE25519FIELD3, this, null)) {
        if (count3 > 0 && index3.equals(curve25519Field) || ++count3 == intValue) {
          return false;
        }
      }
    }

    return true;
  }

  public Curve25519Field(int[] ints5, int intValue) {
    this.index = ints5.length == 0 ? 0 : intValue;
    this.ints = ints5;
    int intsLength = this.ints.length;
  }

  private Curve25519Field(byte[] bytes, int intValue) {
    this.index = bytes.length == 0 ? 0 : intValue;
    this.ints = getIntArray(bytes);
    int intsLength = this.ints.length;
  }

  public static Curve25519Field getCurve25519Field(long curve25519FieldIndex) {
    if (curve25519FieldIndex == 0L) {
      return CURVE25519FIELD2;
    } else if (curve25519FieldIndex > 0L && curve25519FieldIndex <= 16L) {
      return curve25519Fields[(int) curve25519FieldIndex];
    } else {
      return curve25519FieldIndex < 0L && curve25519FieldIndex >= -16L
          ? curve25519Fields2[(int) (-curve25519FieldIndex)]
          : new Curve25519Field(curve25519FieldIndex);
    }
  }

  private Curve25519Field(long intValue) {
    if (intValue < 0L) {
      intValue = -intValue;
      this.index = -1;
    } else {
      this.index = 1;
    }

    int intValue2;
    if ((intValue2 = (int) (intValue >>> 32)) == 0) {
      this.ints = new int[1];
      this.ints[0] = (int) intValue;
    } else {
      this.ints = new int[2];
      this.ints[0] = intValue2;
      this.ints[1] = (int) intValue;
    }
  }

  private static Curve25519Field getCurve25519Field(int[] integers) {
    return integers[0] > 0 ? new Curve25519Field(integers, 1) : new Curve25519Field(integers);
  }

  public final Curve25519Field appendCurve25519Field(Curve25519Field curve25519Field2) {
    if (curve25519Field2.index == 0) {
      return this;
    } else if (this.index == 0) {
      return curve25519Field2;
    } else if (curve25519Field2.index == this.index) {
      return new Curve25519Field(createIntArray(this.ints, curve25519Field2.ints), this.index);
    } else {
      int intValue;
      if ((intValue = this.findInt(curve25519Field2)) == 0) {
        return CURVE25519FIELD2;
      } else {
        int[] intArray =
            findIntArray(
                intValue > 0
                    ? computeIntArray(this.ints, curve25519Field2.ints)
                    : computeIntArray(curve25519Field2.ints, this.ints));
        return new Curve25519Field(intArray, intValue == this.index ? 1 : -1);
      }
    }
  }

  private static int[] createIntArray(int[] intArray, int[] integers) {
    if (intArray.length < integers.length) {
      int[] integers2 = intArray;
      intArray = integers;
      integers = integers2;
    }

    int integerIndex = intArray.length;
    int integerIndex2 = integers.length;
    int[] intArray2 = new int[integerIndex];
    long intValue = 0L;
    if (integerIndex2 == 1) {
      integerIndex--;
      intValue = (intArray[integerIndex] & 4294967295L) + (integers[0] & 4294967295L);
      intArray2[integerIndex] = (int) intValue;
    } else {
      while (integerIndex2 > 0) {
        integerIndex--;
        long longValue = intArray[integerIndex] & 4294967295L;
        integerIndex2--;
        intValue = longValue + (integers[integerIndex2] & 4294967295L) + (intValue >>> 32);
        intArray2[integerIndex] = (int) intValue;
      }
    }

    int intValue2;
    for (intValue2 = intValue >>> 32 != 0L ? 1 : 0;
        integerIndex > 0 && intValue2 != 0;
        intValue2 = (intArray2[integerIndex] = intArray[integerIndex] + 1) == 0 ? 1 : 0) {
      integerIndex--;
    }

    while (integerIndex > 0) {
      integerIndex--;
      intArray2[integerIndex] = intArray[integerIndex];
    }

    if (intValue2 != 0) {
      intArray = new int[intArray2.length + 1];
      int length2 = intArray2.length;
      WindowsEnvironmentKeys.applyIntArray(intArray2, 0, intArray, 1, length2);
      intArray[0] = 1;
      return intArray;
    } else {
      return intArray2;
    }
  }

  private Curve25519Field withCurve25519Field(Curve25519Field curve25519Field2) {
    if (curve25519Field2.index == 0) {
      return this;
    } else if (this.index == 0) {
      return curve25519Field2.append4();
    } else if (curve25519Field2.index != this.index) {
      return new Curve25519Field(createIntArray(this.ints, curve25519Field2.ints), this.index);
    } else {
      int intValue;
      if ((intValue = this.findInt(curve25519Field2)) == 0) {
        return CURVE25519FIELD2;
      } else {
        int[] intArray =
            findIntArray(
                intValue > 0
                    ? computeIntArray(this.ints, curve25519Field2.ints)
                    : computeIntArray(curve25519Field2.ints, this.ints));
        return new Curve25519Field(intArray, intValue == this.index ? 1 : -1);
      }
    }
  }

  private static int[] computeIntArray(int[] integers, int[] integers2) {
    int index2;
    int[] intArray = new int[index2 = integers.length];
    int integerIndex = integers2.length;

    long intValue;
    for (intValue = 0L; integerIndex > 0; intArray[index2] = (int) intValue) {
      index2--;
      long longValue = integers[index2] & 4294967295L;
      integerIndex--;
      intValue = longValue - (integers2[integerIndex] & 4294967295L) + (intValue >> 32);
    }

    for (int index3 = intValue >> 32 != 0L ? 1 : 0;
        index2 > 0 && index3 != 0;
        index3 = (intArray[index2] = integers[index2] - 1) == -1 ? 1 : 0) {
      index2--;
    }

    while (index2 > 0) {
      index2--;
      intArray[index2] = integers[index2];
    }

    return intArray;
  }

  public final Curve25519Field appendCurve25519Field2(Curve25519Field curve25519Field2) {
    if (curve25519Field2.index != 0 && this.index != 0) {
      int intsLength = this.ints.length;
      if (curve25519Field2 == this && intsLength > 20) {
        return this.configure();
      } else {
        int intsLength2 = curve25519Field2.ints.length;
        if (intsLength < 80 || intsLength2 < 80) {
          int intValue = this.index == curve25519Field2.index ? 1 : -1;
          if (curve25519Field2.ints.length == 1) {
            return createCurve25519Field(this.ints, curve25519Field2.ints[0], intValue);
          } else if (this.ints.length == 1) {
            return createCurve25519Field(curve25519Field2.ints, this.ints[0], intValue);
          } else {
            int[] intArray =
                findIntArray(
                    this.createIntArray(
                        this.ints, intsLength, curve25519Field2.ints, intsLength2, null));
            return new Curve25519Field(intArray, intValue);
          }
        } else {
          return intsLength < 240 && intsLength2 < 240
              ? createCurve25519Field(this, curve25519Field2)
              : computeCurve25519Field(this, curve25519Field2);
        }
      }
    } else {
      return CURVE25519FIELD2;
    }
  }

  private static int getInt(int intValue) {
    int intValue2;
    int intValue3 = (intValue2 = intValue - (intValue >>> 1 & 1431655765)) & 858993459;
    return (intValue3
                    + (intValue2 >>> 2 & 858993459)
                    + (intValue3 + (intValue2 >>> 2 & 858993459) >>> 4)
                & 252645135)
            + ((intValue3
                        + (intValue2 >>> 2 & 858993459)
                        + (intValue3 + (intValue2 >>> 2 & 858993459) >>> 4)
                    & 252645135)
                >>> 8)
            + ((intValue3
                            + (intValue2 >>> 2 & 858993459)
                            + (intValue3 + (intValue2 >>> 2 & 858993459) >>> 4)
                        & 252645135)
                    + ((intValue3
                                + (intValue2 >>> 2 & 858993459)
                                + (intValue3 + (intValue2 >>> 2 & 858993459) >>> 4)
                            & 252645135)
                        >>> 8)
                >>> 16)
        & 63;
  }

  public static int findInt(int intValue) {
    if (intValue == 0) {
      return 32;
    } else {
      byte total = 31;
      int intValue2;
      if ((intValue2 = intValue << 16) != 0) {
        total = 15;
        intValue = intValue2;
      }

      if ((intValue2 = intValue << 8) != 0) {
        total += -8;
        intValue = intValue2;
      }

      if ((intValue2 = intValue << 4) != 0) {
        total += -4;
        intValue = intValue2;
      }

      if ((intValue2 = intValue << 2) != 0) {
        total += -2;
        intValue = intValue2;
      }

      return total - (intValue << 1 >>> 31);
    }
  }

  private static Curve25519Field createCurve25519Field(int[] integers, int intIndex, int intValue) {
    if (getInt(intIndex) == 1) {
      return new Curve25519Field(createIntArray(integers, findInt(intIndex)), intValue);
    } else {
      int length2;
      int[] intArray = new int[(length2 = integers.length) + 1];
      long intValue2 = 0L;
      long longValue = intIndex & 4294967295L;
      intIndex = intArray.length - 1;

      for (int integerIndex = length2 + -1; integerIndex >= 0; integerIndex--) {
        long sum = (integers[integerIndex] & 4294967295L) * longValue + intValue2;
        int index2 = intIndex;
        intIndex--;
        intArray[index2] = (int) sum;
        intValue2 = sum >>> 32;
      }

      if (intValue2 == 0L) {
        intArray = computeIntArray(intArray, 1, intArray.length);
      } else {
        intArray[intIndex] = (int) intValue2;
      }

      return new Curve25519Field(intArray, intValue);
    }
  }

  private int[] createIntArray(
      int[] integers, int integerIndex, int[] integers2, int integerIndex2, int[] intArray) {
    int integerIndex3 = integerIndex - 1;
    int difference = integerIndex2 - 1;
    if (intArray == null || intArray.length < integerIndex + integerIndex2) {
      intArray = new int[integerIndex + integerIndex2];
    }

    long intValue = 0L;
    integerIndex = difference;

    for (int index2 = difference + 1 + integerIndex3; integerIndex >= 0; index2--) {
      long sum =
          (integers2[integerIndex] & 4294967295L) * (integers[integerIndex3] & 4294967295L)
              + intValue;
      intArray[index2] = (int) sum;
      intValue = sum >>> 32;
      integerIndex--;
    }

    intArray[integerIndex3] = (int) intValue;

    for (int index3 = integerIndex3 - 1; index3 >= 0; index3--) {
      intValue = 0L;
      integerIndex2 = difference;

      for (int index4 = difference + 1 + index3; integerIndex2 >= 0; index4--) {
        long sum2 =
            (integers2[integerIndex2] & 4294967295L) * (integers[index3] & 4294967295L)
                + (intArray[index4] & 4294967295L)
                + intValue;
        intArray[index4] = (int) sum2;
        intValue = sum2 >>> 32;
        integerIndex2--;
      }

      intArray[index3] = (int) intValue;
    }

    return intArray;
  }

  private static Curve25519Field createCurve25519Field(
      Curve25519Field curve25519Field2, Curve25519Field curve25519Field3) {
    int intsLength = curve25519Field2.ints.length;
    int intsLength2 = curve25519Field3.ints.length;
    intsLength = (computeInt(intsLength, intsLength2) + 1) / 2;
    Curve25519Field curve25519Field4 = curve25519Field2.appendInt(intsLength);
    Curve25519Field curve25519Field5 = curve25519Field2.withInt(intsLength);
    Curve25519Field curve25519Field6 = curve25519Field3.appendInt(intsLength);
    Curve25519Field curve25519Field7 = curve25519Field3.withInt(intsLength);
    Curve25519Field curve25519Field8 = curve25519Field5.appendCurve25519Field2(curve25519Field7);
    Curve25519Field curve25519Field9 = curve25519Field4.appendCurve25519Field2(curve25519Field6);
    Curve25519Field curve25519Field10 =
        curve25519Field5
            .appendCurve25519Field(curve25519Field4)
            .appendCurve25519Field2(curve25519Field7.appendCurve25519Field(curve25519Field6));
    Curve25519Field curve25519Field11 =
        curve25519Field8
            .appendInt3(intsLength << 5)
            .appendCurve25519Field(
                curve25519Field10
                    .withCurve25519Field(curve25519Field8)
                    .withCurve25519Field(curve25519Field9))
            .appendInt3(intsLength << 5)
            .appendCurve25519Field(curve25519Field9);
    return curve25519Field2.index != curve25519Field3.index
        ? curve25519Field11.append4()
        : curve25519Field11;
  }

  private static Curve25519Field computeCurve25519Field(
      Curve25519Field curve25519Field2, Curve25519Field curve25519Field3) {
    int intsLength = curve25519Field2.ints.length;
    int intsLength2 = curve25519Field3.ints.length;
    int intValue;
    intsLength2 = ((intValue = computeInt(intsLength, intsLength2)) + 2) / 3;
    int difference = intValue - 2 * intsLength2;
    Curve25519Field curve25519Field4 =
        curve25519Field2.append(intsLength2, difference, 0, intValue);
    Curve25519Field curve25519Field5 =
        curve25519Field2.append(intsLength2, difference, 1, intValue);
    Curve25519Field curve25519Field6 =
        curve25519Field2.append(intsLength2, difference, 2, intValue);
    Curve25519Field curve25519Field7 =
        curve25519Field3.append(intsLength2, difference, 0, intValue);
    Curve25519Field curve25519Field8 =
        curve25519Field3.append(intsLength2, difference, 1, intValue);
    Curve25519Field curve25519Field9 =
        curve25519Field3.append(intsLength2, difference, 2, intValue);
    Curve25519Field curve25519Field10 = curve25519Field6.appendCurve25519Field2(curve25519Field9);
    Curve25519Field curve25519Field11 = curve25519Field4.appendCurve25519Field(curve25519Field6);
    Curve25519Field curve25519Field12 = curve25519Field7.appendCurve25519Field(curve25519Field9);
    Curve25519Field curve25519Field13 =
        curve25519Field11
            .withCurve25519Field(curve25519Field5)
            .appendCurve25519Field2(curve25519Field12.withCurve25519Field(curve25519Field8));
    curve25519Field11 = curve25519Field11.appendCurve25519Field(curve25519Field5);
    curve25519Field12 = curve25519Field12.appendCurve25519Field(curve25519Field8);
    curve25519Field5 = curve25519Field11.appendCurve25519Field2(curve25519Field12);
    Curve25519Field curve25519Field14 =
        curve25519Field11
            .appendCurve25519Field(curve25519Field4)
            .appendInt3(1)
            .withCurve25519Field(curve25519Field6)
            .appendCurve25519Field2(
                curve25519Field12
                    .appendCurve25519Field(curve25519Field7)
                    .appendInt3(1)
                    .withCurve25519Field(curve25519Field9));
    curve25519Field6 = curve25519Field4.appendCurve25519Field2(curve25519Field7);
    curve25519Field4 = curve25519Field14.withCurve25519Field(curve25519Field13).append();
    curve25519Field8 = curve25519Field5.withCurve25519Field(curve25519Field13).appendInt4(1);
    Curve25519Field curve25519Field15 = curve25519Field5.withCurve25519Field(curve25519Field10);
    curve25519Field4 = curve25519Field4.withCurve25519Field(curve25519Field15).appendInt4(1);
    Curve25519Field curve25519Field16 =
        curve25519Field15
            .withCurve25519Field(curve25519Field8)
            .withCurve25519Field(curve25519Field6);
    curve25519Field4 = curve25519Field4.withCurve25519Field(curve25519Field6.appendInt3(1));
    curve25519Field8 = curve25519Field8.withCurve25519Field(curve25519Field4);
    intsLength2 <<= 5;
    Curve25519Field curve25519Field17 =
        curve25519Field6
            .appendInt3(intsLength2)
            .appendCurve25519Field(curve25519Field4)
            .appendInt3(intsLength2)
            .appendCurve25519Field(curve25519Field16)
            .appendInt3(intsLength2)
            .appendCurve25519Field(curve25519Field8)
            .appendInt3(intsLength2)
            .appendCurve25519Field(curve25519Field10);
    return curve25519Field2.index != curve25519Field3.index
        ? curve25519Field17.append4()
        : curve25519Field17;
  }

  private Curve25519Field append(int length2, int intValue, int intValue2, int intValue3) {
    int intsLength = this.ints.length;
    intValue3 -= intsLength;
    if (intValue2 == 0) {
      intValue2 = 0 - intValue3;
      length2 = intValue - 1 - intValue3;
    } else {
      length2 = (intValue2 = intValue + (intValue2 - 1) * length2 - intValue3) + length2 - 1;
    }

    if (intValue2 < 0) {
      intValue2 = 0;
    }

    if (length2 < 0) {
      return CURVE25519FIELD2;
    } else if ((length2 = length2 - intValue2 + 1) <= 0) {
      return CURVE25519FIELD2;
    } else if (intValue2 == 0 && length2 >= intsLength) {
      return this.append3();
    } else {
      int[] intValues = new int[length2];
      int[] ints5 = this.ints;
      WindowsEnvironmentKeys.applyIntArray(ints5, intValue2, intValues, 0, length2);
      return new Curve25519Field(findIntArray(intValues), 1);
    }
  }

  private Curve25519Field append() {
    int intIndex;
    int[] intArray = new int[intIndex = this.ints.length];
    long count2 = 0L;

    while (--intIndex >= 0) {

      long longValue;
      long difference = (longValue = this.ints[intIndex] & 4294967295L) - count2;
      if (count2 > longValue) {
        count2 = 1L;
      } else {
        count2 = 0L;
      }

      long intValue = difference * 2863311531L & 4294967295L;
      intArray[intIndex] = (int) intValue;
      if (intValue >= 1431655766L) {
        count2++;
        if (intValue >= 2863311531L) {
          count2++;
        }
      }
    }
    intArray = findIntArray(intArray);
    return new Curve25519Field(intArray, this.index);
  }

  private Curve25519Field appendInt(int length2) {
    int intsLength;
    if ((intsLength = this.ints.length) <= length2) {
      return this.append3();
    } else {
      int[] intValues = new int[length2];
      int difference = intsLength - length2;
      int[] ints5 = this.ints;
      WindowsEnvironmentKeys.applyIntArray(ints5, difference, intValues, 0, length2);
      return new Curve25519Field(findIntArray(intValues), 1);
    }
  }

  private Curve25519Field withInt(int intValue) {
    int intsLength;
    if ((intsLength = this.ints.length) <= intValue) {
      return CURVE25519FIELD2;
    } else {
      int intValue2;
      int[] intValues = new int[intValue2 = intsLength - intValue];
      int[] ints5 = this.ints;
      WindowsEnvironmentKeys.applyIntArray(ints5, 0, intValues, 0, intValue2);
      return new Curve25519Field(findIntArray(intValues), 1);
    }
  }

  private Curve25519Field configure() {
    if (this.index == 0) {
      return CURVE25519FIELD2;
    } else {
      int intsLength;
      if ((intsLength = this.ints.length) < 128) {
        int[] intArray = createIntArray(this.ints, intsLength, null);
        return new Curve25519Field(findIntArray(intArray), 1);
      } else {
        return intsLength < 216 ? this.build() : this.append2();
      }
    }
  }

  private static final int[] createIntArray(int[] integers, int intValue, int[] intArray) {
    int length2 = intValue << 1;
    if (intArray == null || intArray.length < length2) {
      intArray = new int[length2];
    }

    int intValue2 = 0;
    int integerIndex = 0;

    for (int index2 = 0; integerIndex < intValue; integerIndex++) {
      long product =
          (integers[integerIndex] & 4294967295L) * (integers[integerIndex] & 4294967295L);
      intArray[index2++] = intValue2 << 31 | (int) (product >>> 33);
      intArray[index2++] = (int) (product >>> 1);
      intValue2 = (int) product;
    }

    integerIndex = intValue;

    for (int index3 = 1; integerIndex > 0; index3 += 2) {
      intValue2 = integers[integerIndex - 1];
      intValue2 = createInt(intArray, integers, index3, integerIndex - 1, intValue2);
      createInt(intArray, index3 - 1, integerIndex, intValue2);
      integerIndex--;
    }

    updateIntArray(intArray, length2, 1);
    intArray[length2 - 1] = intArray[length2 - 1] | integers[intValue - 1] & 1;
    return intArray;
  }

  private Curve25519Field build() {
    int quotient = (this.ints.length + 1) / 2;
    Curve25519Field curve25519Field2 = this.appendInt(quotient);
    Curve25519Field curve25519Field3;
    Curve25519Field curve25519Field4 = (curve25519Field3 = this.withInt(quotient)).configure();
    Curve25519Field curve25519Field5 = curve25519Field2.configure();
    return curve25519Field4
        .appendInt3(quotient << 5)
        .appendCurve25519Field(
            curve25519Field2
                .appendCurve25519Field(curve25519Field3)
                .configure()
                .withCurve25519Field(curve25519Field4.appendCurve25519Field(curve25519Field5)))
        .appendInt3(quotient << 5)
        .appendCurve25519Field(curve25519Field5);
  }

  private Curve25519Field append2() {
    int intsLength;
    int quotient = ((intsLength = this.ints.length) + 2) / 3;
    int difference = intsLength - 2 * quotient;
    Curve25519Field curve25519Field2 = this.append(quotient, difference, 0, intsLength);
    Curve25519Field curve25519Field3 = this.append(quotient, difference, 1, intsLength);
    Curve25519Field curve25519Field4;
    Curve25519Field curve25519Field5 =
        (curve25519Field4 = this.append(quotient, difference, 2, intsLength)).configure();
    Curve25519Field curve25519Field6;
    Curve25519Field curve25519Field7 =
        (curve25519Field6 = curve25519Field2.appendCurve25519Field(curve25519Field4))
            .withCurve25519Field(curve25519Field3)
            .configure();
    Curve25519Field curve25519Field8;
    curve25519Field3 =
        (curve25519Field8 = curve25519Field6.appendCurve25519Field(curve25519Field3)).configure();
    Curve25519Field curve25519Field9 = curve25519Field2.configure();
    curve25519Field2 =
        curve25519Field8
            .appendCurve25519Field(curve25519Field2)
            .appendInt3(1)
            .withCurve25519Field(curve25519Field4)
            .configure()
            .withCurve25519Field(curve25519Field7)
            .append();
    curve25519Field7 = curve25519Field3.withCurve25519Field(curve25519Field7).appendInt4(1);
    Curve25519Field curve25519Field10 = curve25519Field3.withCurve25519Field(curve25519Field5);
    curve25519Field2 = curve25519Field2.withCurve25519Field(curve25519Field10).appendInt4(1);
    Curve25519Field curve25519Field11 =
        curve25519Field10
            .withCurve25519Field(curve25519Field7)
            .withCurve25519Field(curve25519Field9);
    curve25519Field2 = curve25519Field2.withCurve25519Field(curve25519Field9.appendInt3(1));
    curve25519Field7 = curve25519Field7.withCurve25519Field(curve25519Field2);
    quotient <<= 5;
    return curve25519Field9
        .appendInt3(quotient)
        .appendCurve25519Field(curve25519Field2)
        .appendInt3(quotient)
        .appendCurve25519Field(curve25519Field11)
        .appendInt3(quotient)
        .appendCurve25519Field(curve25519Field7)
        .appendInt3(quotient)
        .appendCurve25519Field(curve25519Field5);
  }

  private Curve25519Field appendCurve25519Field3(Curve25519Field curve25519Field2) {
    return curve25519Field2.ints.length >= 80
            && this.ints.length - curve25519Field2.ints.length >= 40
        ? this.getCurve25519FieldArray(curve25519Field2)[1]
        : this.appendCurve25519Field4(curve25519Field2);
  }

  private Curve25519Field appendCurve25519Field4(Curve25519Field curve25519Field2) {
    Curve25519Point curve25519Point = new Curve25519Point();
    Curve25519Point curve25519Point2 = new Curve25519Point(this.ints);
    Curve25519Point curve25519Point3 = new Curve25519Point(curve25519Field2.ints);
    return curve25519Point2
        .configure(curve25519Point3, curve25519Point)
        .getCurve25519Field(this.index);
  }

  private Curve25519Field[] getCurve25519FieldArray(Curve25519Field curve25519Field2) {
    Curve25519Point curve25519Point = new Curve25519Point();
    Curve25519Point curve25519Point2 =
        new Curve25519Point(this).append2(new Curve25519Point(curve25519Field2), curve25519Point);
    curve25519Field2 =
        curve25519Point.isValid()
            ? CURVE25519FIELD2
            : curve25519Point.getCurve25519Field(this.index * curve25519Field2.index);
    Curve25519Field curve25519Field3 =
        curve25519Point2.isValid()
            ? CURVE25519FIELD2
            : curve25519Point2.getCurve25519Field(this.index);
    return new Curve25519Field[] {curve25519Field2, curve25519Field3};
  }

  public static int fromInt(int intValue) {
    if (intValue == 0) {
      return 32;
    } else {
      byte total = 1;
      if (intValue >>> 16 == 0) {
        total = 17;
        intValue <<= 16;
      }

      if (intValue >>> 24 == 0) {
        total += 8;
        intValue <<= 8;
      }

      if (intValue >>> 28 == 0) {
        total += 4;
        intValue <<= 4;
      }

      if (intValue >>> 30 == 0) {
        total += 2;
        intValue <<= 2;
      }

      return total - (intValue >>> 31);
    }
  }

  public static int parseInt(int intValue) {
    return 32 - fromInt(intValue);
  }

  private static int[] createIntArray(int[] intArray, int index2, int intValue) {
    int shift = intValue >>> 5;
    int shift2 = intValue & 31;
    int intValue2 = intArray[0];
    intValue2 = 32 - fromInt(intValue2);
    if (intValue <= 32 - intValue2) {
      updateIntArray(intArray, index2, shift2);
      return intArray;
    } else if (shift2 <= 32 - intValue2) {
      int[] intArray2 = new int[shift + index2];
      WindowsEnvironmentKeys.applyIntArray(intArray, 0, intArray2, 0, index2);
      updateIntArray(intArray2, intArray2.length, shift2);
      return intArray2;
    } else {
      int[] intArray3 = new int[shift + index2 + 1];
      WindowsEnvironmentKeys.applyIntArray(intArray, 0, intArray3, 0, index2);
      int length2 = intArray3.length;
      shift = 32 - shift2;
      index2 = length2;
      intArray = intArray3;
      shift2 = 32 - shift;
      index2--;

      for (int index3 = intArray3[index2]; index2 > 0; index2--) {
        int intValue3 = index3;
        index3 = intArray[index2 - 1];
        intArray[index2] = index3 << shift2 | intValue3 >>> shift;
      }

      intArray[0] >>>= shift;
      return intArray3;
    }
  }

  private static void updateIntArray(int[] integers, int intValue, int shift) {
    if (intValue != 0 && shift != 0) {
      int shift2 = 32 - shift;
      int integerIndex = 0;
      int intValue2 = integers[0];

      for (int index2 = intValue - 1; integerIndex < index2; integerIndex++) {
        int intValue3 = intValue2;
        intValue2 = integers[integerIndex + 1];
        integers[integerIndex] = intValue3 << shift | intValue2 >>> shift2;
      }

      integers[intValue - 1] = integers[intValue - 1] << shift;
    }
  }

  private static int createInt(int[] integers, int intValue) {
    if (intValue == 0) {
      return 0;
    } else {
      int intValue2 = intValue - 1 << 5;
      int intValue3 = integers[0];
      return intValue2 + (32 - fromInt(intValue3));
    }
  }

  private Curve25519Field append3() {
    return this.index >= 0 ? this : this.append4();
  }

  private Curve25519Field append4() {
    return new Curve25519Field(this.ints, -this.index);
  }

  private Curve25519Field appendCurve25519Field5(Curve25519Field curve25519Field2) {
    Curve25519Field curve25519Field3;
    return (curve25519Field3 = this.appendCurve25519Field3(curve25519Field2)).index >= 0
        ? curve25519Field3
        : curve25519Field3.appendCurve25519Field(curve25519Field2);
  }

  public Curve25519Field append(
      Curve25519Field curve25519Field2,
      Curve25519Field curve25519Field3,
      Curve25519Field curve25519Field4) {
    if (curve25519Field4 != null) {
      return null;
    } else if (curve25519Field2.index == 0) {
      return curve25519Field3.equals(curve25519Field) ? CURVE25519FIELD2 : curve25519Field;
    } else if (this.equals(curve25519Field)) {
      return curve25519Field3.equals(curve25519Field) ? CURVE25519FIELD2 : curve25519Field;
    } else if (this.equals(CURVE25519FIELD2) && curve25519Field2.index >= 0) {
      return CURVE25519FIELD2;
    } else if (!this.equals(curve25519Fields2[1]) || curve25519Field2.matchesInt(0)) {
      int intValue;
      if ((intValue = curve25519Field2.index < 0 ? 1 : 0) != 0) {
        curve25519Field2 = curve25519Field2.append4();
      }

      Curve25519Field curve25519Field5 =
          this.index >= 0 && this.getInt(curve25519Field3) < 0
              ? this
              : this.appendCurve25519Field5(curve25519Field3);
      if (curve25519Field3.matchesInt(0)) {
        curve25519Field2 = curve25519Field5.append(curve25519Field2, curve25519Field3);
      } else {
        int intValue2 = curve25519Field3.getInt();
        Curve25519Field curve25519Field6 = curve25519Field3.appendInt4(intValue2);
        Curve25519Field curve25519Field7 = curve25519Field.appendInt3(intValue2);
        Curve25519Field curve25519Field8 =
            this.index >= 0 && this.getInt(curve25519Field6) < 0
                ? this
                : this.appendCurve25519Field5(curve25519Field6);
        curve25519Field8 =
            curve25519Field6.equals(curve25519Field)
                ? CURVE25519FIELD2
                : curve25519Field8.append(curve25519Field2, curve25519Field6);
        Curve25519Field curve25519Field9 = curve25519Field2;
        Curve25519Field curve25519Field10 = curve25519Field;
        Curve25519Field curve25519Field11 = curve25519Field5.appendInt2(intValue2);
        int count2 = 0;
        int intValue3 = curve25519Field2.readInt();
        if (curve25519Field5.matchesInt(0)) {
          intValue3 = intValue2 - 1 < intValue3 ? intValue2 - 1 : intValue3;
        }

        while (count2 < intValue3) {
          if (curve25519Field9.matchesInt(count2)) {
            curve25519Field10 =
                curve25519Field10.appendCurve25519Field2(curve25519Field11).appendInt2(intValue2);
          }

          if (++count2 < intValue3) {
            curve25519Field11 = curve25519Field11.configure().appendInt2(intValue2);
          }
        }

        curve25519Field5 = curve25519Field7.appendCurve25519Field6(curve25519Field6);
        Curve25519Field curve25519Field12 =
            curve25519Field6.appendCurve25519Field6(curve25519Field7);
        if (curve25519Field3.ints.length < 33554432) {
          curve25519Field2 =
              curve25519Field8
                  .appendCurve25519Field2(curve25519Field7)
                  .appendCurve25519Field2(curve25519Field5)
                  .appendCurve25519Field(
                      curve25519Field10
                          .appendCurve25519Field2(curve25519Field6)
                          .appendCurve25519Field2(curve25519Field12))
                  .appendCurve25519Field5(curve25519Field3);
        } else {
          Curve25519Point curve25519Point = new Curve25519Point();
          new Curve25519Point(curve25519Field8.appendCurve25519Field2(curve25519Field7))
              .applyCurve25519Point(new Curve25519Point(curve25519Field5), curve25519Point);
          Curve25519Point curve25519Point2 = new Curve25519Point();
          new Curve25519Point(curve25519Field10.appendCurve25519Field2(curve25519Field6))
              .applyCurve25519Point(new Curve25519Point(curve25519Field12), curve25519Point2);
          curve25519Point.setCurve25519Point(curve25519Point2);
          Curve25519Point curve25519Point3 = new Curve25519Point();
          curve25519Field2 =
              curve25519Point
                  .append(new Curve25519Point(curve25519Field3), curve25519Point3)
                  .getCurve25519Field();
        }
      }

      return intValue != 0
          ? curve25519Field2.appendCurve25519Field6(curve25519Field3)
          : curve25519Field2;
    } else {
      return curve25519Field3.equals(curve25519Field) ? CURVE25519FIELD2 : curve25519Field;
    }
  }

  private Curve25519Field append(
      Curve25519Field curve25519Field2, Curve25519Field curve25519Field3) {
    if (curve25519Field2.equals(curve25519Field)) {
      return this;
    } else if (this.index == 0) {
      return CURVE25519FIELD2;
    } else {
      int[] intArray = UnsafeMemory.getIntArray(this.ints);
      int[] ints5 = curve25519Field2.ints;
      int[] ints6;
      int length2 = (ints6 = curve25519Field3.ints).length;
      int ints2Index = 0;
      int count2;
      if ((count2 = createInt(ints5, ints5.length)) != 17 || ints5[0] != 65537) {
        while (count2 > ints2[ints2Index]) {
          ints2Index++;
        }
      }

      int count3;
      int[][] integersArray = new int[count3 = 1 << ints2Index][];

      for (int integersIndex = 0; integersIndex < count3; integersIndex++) {
        integersArray[integersIndex] = new int[length2];
      }

      int intValue = -Curve25519Point.getInt(ints6[length2 - 1]);
      intArray = createIntArray(intArray, intArray.length, length2 << 5);
      Curve25519Point curve25519Point = new Curve25519Point();
      Curve25519Point curve25519Point2 = new Curve25519Point(intArray);
      Curve25519Point curve25519Point3 = new Curve25519Point(ints6);
      curve25519Point = curve25519Point2.append(curve25519Point3, curve25519Point);
      integersArray[0] = curve25519Point.getIntArray();
      if (integersArray[0].length < length2) {
        int difference = length2 - integersArray[0].length;
        int[] intValues = new int[length2];

        for (int index2 = 0; index2 < integersArray[0].length; index2++) {
          intValues[index2 + difference] = integersArray[0][index2];
        }

        integersArray[0] = intValues;
      }

      int[] intArray2;
      int[] intArray3 =
          computeIntArray(
              intArray2 =
                  createIntArray(
                      createIntArray(integersArray[0], length2, null), ints6, length2, intValue),
              length2);

      for (int integersIndex2 = 1; integersIndex2 < count3; integersIndex2++) {
        int[] intArray4 =
            this.createIntArray(
                intArray3, length2, integersArray[integersIndex2 - 1], length2, null);
        integersArray[integersIndex2] = createIntArray(intArray4, ints6, length2, intValue);
      }

      int minValue = 1 << (count2 - 1 & 31);
      int intValue2 = 0;
      int count4 = ints5.length;
      int intIndex = 0;

      for (int index3 = 0; index3 <= ints2Index; index3++) {
        intValue2 = intValue2 << 1 | ((ints5[intIndex] & minValue) != 0 ? 1 : 0);
        if ((minValue >>>= 1) == 0) {
          intIndex++;
          minValue = Integer.MIN_VALUE;
          count4--;
        }
      }

      count2--;
      byte byteValue = 1;

      int count5;
      for (count5 = count2 - ints2Index; (intValue2 & 1) == 0; count5++) {
        intValue2 >>>= 1;
      }

      int[] integers = integersArray[intValue2 >>> 1];
      intValue2 = 0;
      if (count5 == count2) {
        byteValue = 0;
      }

      do {
        count2--;
        intValue2 <<= 1;
        if (count4 != 0) {
          intValue2 |= (ints5[intIndex] & minValue) != 0 ? 1 : 0;
          if ((minValue >>>= 1) == 0) {
            intIndex++;
            minValue = Integer.MIN_VALUE;
            count4--;
          }
        }

        if ((intValue2 & count3) != 0) {
          for (count5 = count2 - ints2Index; (intValue2 & 1) == 0; count5++) {
            intValue2 >>>= 1;
          }

          integers = integersArray[intValue2 >>> 1];
          intValue2 = 0;
        }

        if (count2 == count5) {
          if (byteValue != 0) {
            intArray2 = UnsafeMemory.getIntArray(integers);
            byteValue = 0;
          } else {
            int[] intArray5 =
                createIntArray(
                    this.createIntArray(intArray2, length2, integers, length2, intArray),
                    ints6,
                    length2,
                    intValue);
            intArray = intArray2;
            intArray2 = intArray5;
          }
        }

        if (count2 != 0 && byteValue == 0) {
          int[] intArray7 =
              createIntArray(
                  createIntArray(intArray2, length2, intArray), ints6, length2, intValue);
          intArray = intArray2;
          intArray2 = intArray7;
        }
      } while (count2 != 0);

      int[] reducedWords = new int[2 * length2];
      WindowsEnvironmentKeys.applyIntArray(intArray2, 0, reducedWords, length2, length2);
      int[] resultWords =
          computeIntArray(createIntArray(reducedWords, ints6, length2, intValue), length2);
      return new Curve25519Field(1, resultWords);
    }
  }

  private static int[] createIntArray(int[] intArray, int[] integers, int intValue, int intValue2) {
    int total = 0;
    int count2 = intValue;
    int count3 = 0;

    do {
      int intValue3 = intArray[intArray.length - 1 - count3];
      intValue3 = createInt(intArray, integers, count3, intValue, intValue2 * intValue3);
      total += createInt(intArray, count3, intValue, intValue3);
      count3++;
      count2--;
    } while (count2 > 0);

    while (total > 0) {
      total += computeInt(intArray, integers, intValue);
    }

    while (createInt(intArray, integers, intValue) >= 0) {
      computeInt(intArray, integers, intValue);
    }

    return intArray;
  }

  private static int createInt(int[] integers, int[] integers2, int count2) {
    for (int integerIndex = 0; integerIndex < count2; integerIndex++) {
      long longValue = integers[integerIndex] & 4294967295L;
      long longValue2 = integers2[integerIndex] & 4294967295L;
      if (longValue < longValue2) {
        return -1;
      }

      if (longValue > longValue2) {
        return 1;
      }
    }

    return 0;
  }

  private static int computeInt(int[] integers, int[] integers2, int integerIndex) {
    long intValue = 0L;

    while (--integerIndex >= 0) {

      intValue =
          (integers[integerIndex] & 4294967295L)
              - (integers2[integerIndex] & 4294967295L)
              + (intValue >> 32);
      integers[integerIndex] = (int) intValue;
    }
    return (int) (intValue >> 32);
  }

  private static int createInt(
      int[] integers, int[] integers2, int integerIndex, int intValue, int intValue2) {
    long longValue = intValue2 & 4294967295L;
    long intValue3 = 0L;
    integerIndex = integers.length - integerIndex - 1;

    for (int integerIndex2 = intValue + -1; integerIndex2 >= 0; integerIndex2--) {
      long sum =
          (integers2[integerIndex2] & 4294967295L) * longValue
              + (integers[integerIndex] & 4294967295L)
              + intValue3;
      int integerIndex3 = integerIndex;
      integerIndex--;
      integers[integerIndex3] = (int) sum;
      intValue3 = sum >>> 32;
    }

    return (int) intValue3;
  }

  private static int createInt(int[] integers, int integerIndex, int count2, int intValue) {
    integerIndex = integers.length - 1 - count2 - integerIndex;
    long sum = (integers[integerIndex] & 4294967295L) + (intValue & 4294967295L);
    integers[integerIndex] = (int) sum;
    if (sum >>> 32 == 0L) {
      return 0;
    } else {
      do {
        count2--;
        if (count2 < 0) {
          return 1;
        }

        integerIndex--;
        if (integerIndex < 0) {
          return 1;
        }

        integers[integerIndex]++;
      } while (integers[integerIndex] == 0);

      return 0;
    }
  }

  private Curve25519Field appendInt2(int intValue) {
    if (this.readInt() <= intValue) {
      return this;
    } else {
      int intValue2;
      int[] intValues = new int[intValue2 = intValue + 31 >>> 5];
      int difference = this.ints.length - intValue2;
      int[] ints5 = this.ints;
      WindowsEnvironmentKeys.applyIntArray(ints5, difference, intValues, 0, intValue2);
      intValue = (intValue2 << 5) - intValue;
      intValues[0] = (int) (intValues[0] & (1L << 32 - intValue) - 1L);
      return intValues[0] == 0
          ? new Curve25519Field(1, intValues)
          : new Curve25519Field(intValues, 1);
    }
  }

  private Curve25519Field appendCurve25519Field6(Curve25519Field curve25519Field2) {
    if (curve25519Field2.equals(curve25519Field)) {
      return CURVE25519FIELD2;
    } else {
      Curve25519Field curve25519Field3 = this;
      if (this.index < 0 || this.findInt(curve25519Field2) >= 0) {
        curve25519Field3 = this.appendCurve25519Field5(curve25519Field2);
      }

      if (curve25519Field3.equals(curve25519Field)) {
        return curve25519Field;
      } else {
        Curve25519Point curve25519Point = new Curve25519Point(curve25519Field3);
        Curve25519Point curve25519Point2 = new Curve25519Point(curve25519Field2);
        return curve25519Point.appendCurve25519Point(curve25519Point2).getCurve25519Field(1);
      }
    }
  }

  private Curve25519Field appendInt3(int intValue) {
    if (this.index == 0) {
      return CURVE25519FIELD2;
    } else if (intValue > 0) {
      return new Curve25519Field(createIntArray(this.ints, intValue), this.index);
    } else {
      return intValue == 0 ? this : this.appendInt5(-intValue);
    }
  }

  private static int[] createIntArray(int[] integers, int shift) {
    int intValue = shift >>> 5;
    shift &= 31;
    int length2 = integers.length;
    int[] intArray;
    if (shift == 0) {
      intArray = new int[length2 + intValue];
      WindowsEnvironmentKeys.applyIntArray(integers, 0, intArray, 0, length2);
    } else {
      int index2 = 0;
      int shift2 = 32 - shift;
      int integerIndex;
      if ((integerIndex = integers[0] >>> shift2) != 0) {
        int[] integers2 = intArray = new int[length2 + intValue + 1];
        index2 = 1;
        integers2[0] = integerIndex;
      } else {
        intArray = new int[length2 + intValue];
      }

      integerIndex = 0;

      while (integerIndex < length2 - 1) {
        intArray[index2++] = integers[integerIndex++] << shift | integers[integerIndex] >>> shift2;
      }

      intArray[index2] = integers[integerIndex] << shift;
    }

    return intArray;
  }

  private Curve25519Field appendInt4(int intValue) {
    if (this.index == 0) {
      return CURVE25519FIELD2;
    } else if (intValue > 0) {
      return this.appendInt5(intValue);
    } else {
      return intValue == 0
          ? this
          : new Curve25519Field(createIntArray(this.ints, -intValue), this.index);
    }
  }

  private Curve25519Field appendInt5(int shift) {
    int intValue = shift >>> 5;
    shift &= 31;
    int intsLength = this.ints.length;
    if (intValue >= intsLength) {
      return this.index >= 0 ? CURVE25519FIELD2 : curve25519Fields2[1];
    } else {
      int[] intArray;
      if (shift == 0) {
        int difference = intsLength - intValue;
        intArray = computeIntArray(this.ints, difference);
      } else {
        int count2 = 0;
        int intIndex;
        if ((intIndex = this.ints[0] >>> shift) != 0) {
          int[] integers = intArray = new int[intsLength - intValue];
          count2 = 1;
          integers[0] = intIndex;
        } else {
          intArray = new int[intsLength - intValue - 1];
        }

        int shift2 = 32 - shift;
        intIndex = 0;

        while (intIndex < intsLength - intValue - 1) {
          intArray[count2++] = this.ints[intIndex++] << shift2 | this.ints[intIndex] >>> shift;
        }
      }

      if (this.index < 0) {
        int intValue2 = 0;
        int intIndex2 = intsLength - 1;

        for (int index2 = intsLength - intValue;
            intIndex2 >= index2 && intValue2 == 0;
            intIndex2--) {
          intValue2 = this.ints[intIndex2] != 0 ? 1 : 0;
        }

        if (intValue2 == 0 && shift != 0) {
          intValue2 = this.ints[intsLength - intValue - 1] << 32 - shift != 0 ? 1 : 0;
        }

        if (intValue2 != 0) {
          intArray = this.getIntArray(intArray);
        }
      }

      return new Curve25519Field(intArray, this.index);
    }
  }

  private int[] getIntArray(int[] intArray) {
    int intValue = 0;

    for (int integerIndex = intArray.length - 1;
        integerIndex >= 0 && intValue == 0;
        integerIndex--) {
      intValue = ++intArray[integerIndex];
    }

    if (intValue == 0) {
      (intArray = new int[intArray.length + 1])[0] = 1;
    }

    return intArray;
  }

  private boolean matchesInt(int intValue) {
    return ((this.createInt(intValue >>> 5) & 1 << (intValue & 31)) != 0);
  }

  private Curve25519Field appendInt6(int intValue) {
    int intValue2 = intValue >>> 5;
    int[] intValues = new int[computeInt(this.buildInt(), intValue2 + 2)];

    for (int index2 = 0; index2 < intValues.length; index2++) {
      intValues[intValues.length - index2 - 1] = this.createInt(index2);
    }

    intValues[intValues.length - intValue2 - 1] =
        intValues[intValues.length - intValue2 - 1] | 1 << (intValue & 31);
    return getCurve25519Field(intValues);
  }

  private int getInt() {
    int count2;
    if ((count2 = this.size - 2) == -2) {
      if (this.index == 0) {
        count2 = -1;
      } else {
        count2 = 0;

        int intValue;
        while ((intValue = this.createInt(count2)) == 0) {
          count2++;
        }

        count2 = 0 + (count2 << 5) + findInt(intValue);
      }

      this.size = count2 + 2;
    }

    return count2;
  }

  private int readInt() {
    int count2;
    if ((count2 = this.count - 1) == -1) {
      if ((count2 = this.ints.length) == 0) {
        count2 = 0;
      } else {
        int intValue = count2 - 1 << 5;
        int intValue2 = this.ints[0];
        intValue2 = intValue + (32 - fromInt(intValue2));
        if (this.index >= 0) {
          count2 = intValue2;
        } else {
          int intValue3 = getInt(this.ints[0]) == 1 ? 1 : 0;

          for (int intIndex = 1; intIndex < count2 && intValue3 != 0; intIndex++) {
            intValue3 = this.ints[intIndex] == 0 ? 1 : 0;
          }

          count2 = intValue3 != 0 ? intValue2 - 1 : intValue2;
        }
      }

      this.count = count2 + 1;
    }

    return count2;
  }

  private int getInt(Curve25519Field curve25519Field2) {
    if (this.index == curve25519Field2.index) {
      if (this.index == 1) {
        return this.findInt(curve25519Field2);
      } else {
        return this.index == -1 ? curve25519Field2.findInt(this) : 0;
      }
    } else {
      return this.index > curve25519Field2.index ? 1 : -1;
    }
  }

  private int findInt(Curve25519Field curve25519Field2) {
    int[] ints5 = this.ints;
    int count2 = this.ints.length;
    int[] ints6;
    int length2 = (ints6 = curve25519Field2.ints).length;
    if (count2 < length2) {
      return -1;
    } else if (count2 > length2) {
      return 1;
    } else {
      for (int intIndex = 0; intIndex < count2; intIndex++) {
        int intValue = ints5[intIndex];
        int intValue2 = ints6[intIndex];
        if (intValue != intValue2) {
          if ((intValue & 4294967295L) < (intValue2 & 4294967295L)) {
            return -1;
          }

          return 1;
        }
      }

      return 0;
    }
  }

  @Override
  public boolean equals(Object other2) {
    if (other2 == this) {
      return true;
    } else if (!(other2 instanceof Curve25519Field other)) {
      return false;
    } else if (other.index != this.index) {
      return false;
    } else {
      int[] ints5 = this.ints;
      int count2 = this.ints.length;
      int[] ints6 = other.ints;
      if (count2 != ints6.length) {
        return false;
      } else {
        for (int intIndex = 0; intIndex < count2; intIndex++) {
          if (ints6[intIndex] != ints5[intIndex]) {
            return false;
          }
        }

        return true;
      }
    }
  }

  @Override
  public int hashCode() {
    int intValue = 0;

    for (int intIndex = 0; intIndex < this.ints.length; intIndex++) {
      intValue = (int) (intValue * 31 + (this.ints[intIndex] & 4294967295L));
    }

    return intValue * this.index;
  }

  public byte[] getByteArray() {
    int byteValueIndex;
    byte[] byteValues = new byte[byteValueIndex = this.readInt() / 8 + 1];
    byteValueIndex--;
    int count2 = 4;
    int byteValue = 0;

    for (int index2 = 0; byteValueIndex >= 0; byteValueIndex--) {
      if (count2 == 4) {
        byteValue = this.createInt(index2++);
        count2 = 1;
      } else {
        byteValue >>>= 8;
        count2++;
      }

      byteValues[byteValueIndex] = (byte) byteValue;
    }

    return byteValues;
  }

  private static int[] findIntArray(int[] integers) {
    int length2 = integers.length;
    int integerIndex = 0;

    while (integerIndex < length2 && integers[integerIndex] == 0) {
      integerIndex++;
    }

    return integerIndex == 0 ? integers : computeIntArray(integers, integerIndex, length2);
  }

  private static int[] getIntArray(byte[] bytes) {
    int count2 = bytes.length;
    int byteIndex = 0;

    while (byteIndex < count2 && bytes[byteIndex] == 0) {
      byteIndex++;
    }

    int intValue;
    int[] intArray = new int[intValue = count2 - byteIndex + 3 >>> 2];
    count2--;

    for (int index2 = intValue + -1; index2 >= 0; index2--) {
      int byteIndex2 = count2;
      count2--;
      intArray[index2] = bytes[byteIndex2] & 255;
      int sum = count2 - byteIndex + 1;
      sum = createInt(3, sum);

      for (int index3 = 8; index3 <= sum << 3; index3 += 8) {
        int intValue2 = intArray[index2];
        int byteIndex3 = count2;
        count2--;
        intArray[index2] = intValue2 | (bytes[byteIndex3] & 255) << index3;
      }
    }

    return intArray;
  }

  private int buildInt() {
    return (this.readInt() >>> 5) + 1;
  }

  private int createInt() {
    return this.index < 0 ? -1 : 0;
  }

  private int createInt(int intIndex) {
    if (intIndex < 0) {
      return 0;
    } else if (intIndex >= this.ints.length) {
      return this.createInt();
    } else {
      int intValue = this.ints[this.ints.length - intIndex - 1];
      if (this.index >= 0) {
        return intValue;
      } else {
        return intIndex <= this.computeInt() ? -intValue : ~intValue;
      }
    }
  }

  private int computeInt() {
    int intIndex;
    if ((intIndex = this.length - 2) == -2) {
      int intsLength;
      intIndex = (intsLength = this.ints.length) - 1;

      while (intIndex >= 0 && this.ints[intIndex] == 0) {
        intIndex--;
      }

      intIndex = intsLength - intIndex - 1;
      this.length = intIndex + 2;
    }

    return intIndex;
  }

  private static int[] computeIntArray(int[] integers, int intValue, int count2) {
    int intValue2;
    int[] intArray = new int[intValue2 = count2 - intValue];
    count2 = createInt(integers.length - intValue, intValue2);

    for (int index2 = 0; index2 < count2; index2++) {
      intArray[index2] = integers[intValue + index2];
    }

    return intArray;
  }

  private static int[] computeIntArray(int[] integers, int length2) {
    int[] intArray = new int[length2];
    length2 = createInt(integers.length, length2);

    for (int index2 = 0; index2 < length2; index2++) {
      intArray[index2] = integers[index2];
    }

    return intArray;
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  private static int computeInt(int intValue, int intValue2) {
    return intValue >= intValue2 ? intValue : intValue2;
  }

  private static int lookupInt(int intValue) {
    return intValue < 0 ? -intValue : intValue;
  }
}

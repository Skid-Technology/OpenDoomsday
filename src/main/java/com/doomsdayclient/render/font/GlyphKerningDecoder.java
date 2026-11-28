package com.doomsdayclient.render.font;

import com.doomsdayclient.exception.ClientIllegalArgumentException;

public final class GlyphKerningDecoder {
  private byte[] bytes;
  private int index;
  private int count = 0;
  private int size;
  private byte[] bytes2;
  private int length;
  private int capacity;
  private int offset;
  private byte[] bytes3;
  private int delay;
  private int ticks;
  private int color;
  private int width;
  private short[][] elements;
  private short[] elements2 = new short[192];
  private short[] elements3 = new short[12];
  private short[] elements4 = new short[12];
  private short[] elements5 = new short[12];
  private short[] elements6 = new short[12];
  private short[] elements7 = new short[192];
  private short[][] elements8 = new short[4][];
  private short[] elements9 = new short[114];
  private short[] elements10 = new short[16];
  private short[] elements11 = new short[2];
  private short[][] elements12 = new short[16][];
  private short[][] elements13 = new short[16][];
  private short[] elements14 = new short[256];
  private int height = 0;
  private short[] elements15 = new short[2];
  private short[][] elements16 = new short[16][];
  private short[][] elements17 = new short[16][];
  private short[] elements18 = new short[256];
  private int x = 0;
  private int y = -1;
  private int z = -1;
  private int keyCode;

  private void update() {
    this.refresh();
    this.bytes2 = null;
  }

  private void refresh() {
    int count2;
    if ((count2 = this.index - this.size) != 0) {
      for (int index2 = 0; index2 < count2; index2++) {
        this.bytes2[index2 + this.length] = this.bytes[this.size + index2];
      }

      this.length += count2;
      if (this.index >= this.count) {
        this.index = 0;
      }

      this.size = this.index;
    }
  }

  private byte getByte(int byteIndex) {
    if ((byteIndex = this.index - byteIndex - 1) < 0) {
      byteIndex += this.count;
    }

    return this.bytes[byteIndex];
  }

  private int getInt() {
    return this.bytes3[this.delay++] & 0xFF;
  }

  private int createInt(Object shortValues, int index2) {
    short[] shortValues2;
    short shortValue = (shortValues2 = (short[]) shortValues)[index2];
    int capacity2 = (this.capacity >>> 11) * shortValue;
    if ((this.offset ^ Integer.MIN_VALUE) < (capacity2 ^ Integer.MIN_VALUE)) {
      this.capacity = capacity2;
      shortValues2[index2] = (short) (shortValue + (2048 - shortValue >>> 5));
      if ((this.capacity & 0xFF000000) == 0) {
        this.offset = this.offset << 8 | this.getInt();
        this.capacity <<= 8;
      }

      return 0;
    } else {
      this.capacity -= capacity2;
      this.offset -= capacity2;
      shortValues2[index2] = (short) (shortValue - (shortValue >>> 5));
      if ((this.capacity & 0xFF000000) == 0) {
        this.offset = this.offset << 8 | this.getInt();
        this.capacity <<= 8;
      }

      return 1;
    }
  }

  private void setObject(Object object) {
    short[] shortValues = (short[]) object;

    for (int shortValueIndex = 0; shortValueIndex < shortValues.length; shortValueIndex++) {
      shortValues[shortValueIndex] = 1024;
    }
  }

  public GlyphKerningDecoder() {
    for (int elements8Index = 0; elements8Index < 4; elements8Index++) {
      this.elements8[elements8Index] = new short[64];
    }
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue >= intValue2 ? intValue : intValue2;
  }

  private void applyObject(Object shortValues) {
    short[] shortValues2 = (short[]) shortValues;
    this.setObject(shortValues2);
  }

  private int getInt(Object shortValues) {
    short[] shortValues2 = (short[]) shortValues;
    int shift = 31 - getInt(shortValues2.length);
    int intValue = 1;

    for (int index2 = shift; index2 != 0; index2 += -1) {
      intValue = (intValue << 1) + this.createInt(shortValues2, intValue);
    }

    return intValue - (1 << shift);
  }

  private static int getInt(int intValue) {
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

  private void onObject(Object shortValues) {
    short[] shortValues2 = (short[]) shortValues;

    for (int shortValueIndex = 0; shortValueIndex < shortValues2.length; shortValueIndex++) {
      shortValues2[shortValueIndex] = 0;
    }
  }

  private void writeObject(Object shortValues) {
    short[][] shortValues2 = (short[][]) shortValues;

    for (int shortValueIndex = 0; shortValueIndex < shortValues2.length; shortValueIndex++) {
      if (shortValues2[shortValueIndex] != null) {
        this.onObject(shortValues2[shortValueIndex]);
      }
    }
  }

  private void clearState() {
    byte[] bytes4 = this.bytes;

    for (int byteIndex = 0; byteIndex < bytes4.length; byteIndex++) {
      bytes4[byteIndex] = 0;
    }

    this.index = 0;
    this.count = 0;
    this.size = 0;
    this.bytes2 = null;
    this.capacity = 0;
    this.offset = 0;
    this.bytes3 = null;
    this.ticks = 0;
    this.color = 0;
    this.width = 0;
    this.writeObject(this.elements);
    this.onObject(this.elements2);
    this.onObject(this.elements3);
    this.onObject(this.elements3);
    this.onObject(this.elements4);
    this.onObject(this.elements5);
    this.onObject(this.elements6);
    this.onObject(this.elements7);
    this.writeObject(this.elements8);
    this.onObject(this.elements9);
    this.onObject(this.elements10);
    this.onObject(this.elements11);
    this.writeObject(this.elements12);
    this.writeObject(this.elements13);
    this.onObject(this.elements14);
    this.height = 0;
    this.onObject(this.elements15);
    this.writeObject(this.elements16);
    this.writeObject(this.elements17);
    this.onObject(this.elements18);
    this.x = 0;
    this.y = 0;
    this.z = 0;
    this.keyCode = 0;
  }

  public static byte[] getByteArray(byte[] bytes32) {
    GlyphKerningDecoder glyphKerningDecoder = null;

    {
      byte[] bytes22;
      try {
        bytes22 = new byte[5];

        for (int byteValueIndex = 0; byteValueIndex < 5; byteValueIndex++) {
          bytes22[byteValueIndex] = bytes32[byteValueIndex];
        }

        GlyphKerningDecoder glyphKerningDecoder2 = glyphKerningDecoder = new GlyphKerningDecoder();
        byte[] bytes4 = bytes22;
        int length2 = bytes22.length;
        int color2;
        int ticks2 = (color2 = bytes22[0] & 255) % 9;
        int intValue;
        color2 = (intValue = color2 / 9) % 5;
        int shift = intValue / 5;
        int y2 = 0;

        for (int index2 = 0; index2 < 4; index2++) {
          y2 += (bytes4[index2 + 1] & 255) << (index2 << 3);
        }

        GlyphKerningDecoder glyphKerningDecoder3 = glyphKerningDecoder2;
        byte byteValue;
        if (ticks2 <= 8 && color2 <= 4 && shift <= 4) {
          GlyphKerningDecoder glyphKerningDecoder4 = glyphKerningDecoder2;
          if (glyphKerningDecoder2.elements == null
              || glyphKerningDecoder2.ticks != ticks2
              || glyphKerningDecoder2.color != color2) {
            glyphKerningDecoder2.color = color2;
            glyphKerningDecoder2.width = (1 << color2) - 1;
            glyphKerningDecoder2.ticks = ticks2;
            int length3 = 1 << glyphKerningDecoder2.ticks + glyphKerningDecoder2.color;
            glyphKerningDecoder2.elements = new short[length3][];

            for (int elementIndex = 0; elementIndex < length3; elementIndex++) {
              glyphKerningDecoder4.elements[elementIndex] = new short[768];
            }
          }

          int intValue2 = 1 << shift;

          int height2;
          for (height2 = glyphKerningDecoder2.height; height2 < intValue2; height2++) {
            glyphKerningDecoder3.elements12[height2] = new short[8];
            glyphKerningDecoder3.elements13[height2] = new short[8];
          }

          glyphKerningDecoder3.height = height2;

          int x2;
          for (x2 = glyphKerningDecoder3.x; x2 < intValue2; x2++) {
            glyphKerningDecoder3.elements16[x2] = new short[8];
            glyphKerningDecoder3.elements17[x2] = new short[8];
          }

          glyphKerningDecoder3.x = x2;
          glyphKerningDecoder3.keyCode = intValue2 - 1;
          byteValue = 1;
        } else {
          byteValue = 0;
        }

        byte byteValue2;
        if (byteValue == 0) {
          byteValue2 = 0;
        } else if (y2 < 0) {
          byteValue2 = 0;
        } else {
          if (glyphKerningDecoder2.y != y2) {
            glyphKerningDecoder2.y = y2;
            glyphKerningDecoder2.z = createInt(glyphKerningDecoder2.y, 1);
            int count2 = createInt(glyphKerningDecoder2.z, 4096);
            if (glyphKerningDecoder2.bytes == null || glyphKerningDecoder2.count != count2) {
              glyphKerningDecoder2.bytes = new byte[count2];
            }

            glyphKerningDecoder2.count = count2;
            glyphKerningDecoder2.index = 0;
            glyphKerningDecoder2.size = 0;
          }

          byteValue2 = 1;
        }

        if (byteValue2 == 0) {
          throw new ClientIllegalArgumentException();
        }

        long length4 = 0L;

        for (int index3 = 0; index3 < 8; index3++) {
          color2 = bytes32[index3 + 5] & 255;
          length4 |= (long) color2 << (index3 << 3);
        }

        bytes22 = new byte[(int) length4];
        glyphKerningDecoder2 = glyphKerningDecoder;
        long length5 = bytes22.length;
        glyphKerningDecoder.bytes3 = bytes32;
        glyphKerningDecoder.delay = 13;
        glyphKerningDecoder.update();
        glyphKerningDecoder.bytes2 = bytes22;
        GlyphKerningDecoder glyphKerningDecoder5 = glyphKerningDecoder;
        glyphKerningDecoder.size = 0;
        glyphKerningDecoder.index = 0;
        glyphKerningDecoder.setObject(glyphKerningDecoder.elements2);
        glyphKerningDecoder.setObject(glyphKerningDecoder.elements7);
        glyphKerningDecoder.setObject(glyphKerningDecoder.elements3);
        glyphKerningDecoder.setObject(glyphKerningDecoder.elements4);
        glyphKerningDecoder.setObject(glyphKerningDecoder.elements5);
        glyphKerningDecoder.setObject(glyphKerningDecoder.elements6);
        glyphKerningDecoder.setObject(glyphKerningDecoder.elements9);
        GlyphKerningDecoder glyphKerningDecoder6 = glyphKerningDecoder;
        shift = 1 << glyphKerningDecoder.ticks + glyphKerningDecoder.color;

        for (int elementIndex2 = 0; elementIndex2 < shift; elementIndex2++) {
          short[] shortValues = glyphKerningDecoder6.elements[elementIndex2];
          glyphKerningDecoder6.setObject(shortValues);
        }

        for (int elements8Index = 0; elements8Index < 4; elements8Index++) {
          glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements8[elements8Index]);
        }

        glyphKerningDecoder5.setObject(glyphKerningDecoder5.elements11);

        for (int elements12Index = 0;
            elements12Index < glyphKerningDecoder5.height;
            elements12Index++) {
          glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements12[elements12Index]);
          glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements13[elements12Index]);
        }

        glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements14);
        glyphKerningDecoder5.setObject(glyphKerningDecoder5.elements15);

        for (int elements16Index = 0; elements16Index < glyphKerningDecoder5.x; elements16Index++) {
          glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements16[elements16Index]);
          glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements17[elements16Index]);
        }

        glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements18);
        glyphKerningDecoder5.applyObject(glyphKerningDecoder5.elements10);
        glyphKerningDecoder6 = glyphKerningDecoder5;
        glyphKerningDecoder5.offset = 0;
        glyphKerningDecoder5.capacity = -1;

        for (int index4 = 0; index4 < 5; index4++) {
          glyphKerningDecoder6.offset =
              glyphKerningDecoder6.offset << 8 | glyphKerningDecoder6.getInt();
        }

        color2 = 0;
        shift = 0;
        y2 = 0;
        int intValue3 = 0;
        int intValue4 = 0;
        long total = 0L;
        int byteValue3 = 0;

        {
          while (length5 < 0L || total < length5) {
            int elements16Index2 = (int) total & glyphKerningDecoder2.keyCode;
            if (glyphKerningDecoder2.createInt(
                    glyphKerningDecoder2.elements2, (color2 << 4) + elements16Index2)
                == 0) {
              short[] shortValues2 =
                  glyphKerningDecoder2
                      .elements[
                      (((int) total & glyphKerningDecoder2.width) << glyphKerningDecoder2.ticks)
                          + ((byteValue3 & 0xFF) >>> 8 - glyphKerningDecoder2.ticks)];
              if ((color2 < 7 ? 1 : 0) == 0) {
                byte byteValue4 = glyphKerningDecoder2.getByte(shift);
                int byteValue5 = 1;

                do {
                  int intValue5 = byteValue4 >> 7 & 1;
                  byteValue4 = (byte) (byteValue4 << 1);
                  int intValue6 =
                      glyphKerningDecoder2.createInt(
                          shortValues2, (intValue5 + 1 << 8) + byteValue5);
                  byteValue5 = byteValue5 << 1 | intValue6;
                  if (intValue5 != intValue6) {
                    while (byteValue5 < 256) {
                      byteValue5 =
                          byteValue5 << 1
                              | glyphKerningDecoder2.createInt(shortValues2, byteValue5);
                    }
                    break;
                  }
                } while (byteValue5 < 256);

                byteValue3 = (byte) byteValue5;
              } else {
                int byteValue6 = 1;

                while ((byteValue6 =
                        byteValue6 << 1 | glyphKerningDecoder2.createInt(shortValues2, byteValue6))
                    < 256) {}

                byteValue3 = (byte) byteValue6;
              }

              glyphKerningDecoder2.bytes[glyphKerningDecoder2.index++] = (byte) byteValue3;
              if (glyphKerningDecoder2.index >= glyphKerningDecoder2.count) {
                glyphKerningDecoder2.refresh();
              }

              color2 = color2 < 4 ? 0 : (color2 < 10 ? color2 - 3 : color2 - 6);
              total++;
            } else {
              if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements3, color2) == 1) {
                byteValue3 = 0;
                if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements4, color2) == 0) {
                  if (glyphKerningDecoder2.createInt(
                          glyphKerningDecoder2.elements7, (color2 << 4) + elements16Index2)
                      == 0) {
                    color2 = color2 < 7 ? 9 : 11;
                    byteValue3 = 1;
                  }
                } else {
                  int intValue7;
                  if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements5, color2) == 0) {
                    intValue7 = y2;
                  } else {
                    if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements6, color2)
                        == 0) {
                      intValue7 = intValue3;
                    } else {
                      intValue7 = intValue4;
                      intValue4 = intValue3;
                    }

                    intValue3 = y2;
                  }

                  y2 = shift;
                  shift = intValue7;
                }

                if (byteValue3 == 0) {
                  int intValue8;
                  if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements15, 0) == 0) {
                    intValue8 =
                        glyphKerningDecoder2.getInt(
                            glyphKerningDecoder2.elements16[elements16Index2]);
                  } else if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements15, 1)
                      == 0) {
                    intValue8 =
                        8
                            + glyphKerningDecoder2.getInt(
                                glyphKerningDecoder2.elements17[elements16Index2]);
                  } else {
                    intValue8 =
                        8 + 8 + glyphKerningDecoder2.getInt(glyphKerningDecoder2.elements18);
                  }

                  byteValue3 = intValue8 + 2;
                  color2 = color2 < 7 ? 8 : 11;
                }
              } else {
                intValue4 = intValue3;
                intValue3 = y2;
                y2 = shift;
                int intValue9;
                if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements11, 0) == 0) {
                  intValue9 =
                      glyphKerningDecoder2.getInt(
                          glyphKerningDecoder2.elements12[elements16Index2]);
                } else if (glyphKerningDecoder2.createInt(glyphKerningDecoder2.elements11, 1)
                    == 0) {
                  intValue9 =
                      8
                          + glyphKerningDecoder2.getInt(
                              glyphKerningDecoder2.elements13[elements16Index2]);
                } else {
                  intValue9 = 8 + 8 + glyphKerningDecoder2.getInt(glyphKerningDecoder2.elements14);
                }

                byteValue3 = intValue9 + 2;
                color2 = color2 < 7 ? 7 : 10;
                int sum = byteValue3 + -2;
                int intValue10;
                if ((intValue10 =
                        glyphKerningDecoder2.getInt(
                            glyphKerningDecoder2.elements8[sum < 4 ? sum : 3]))
                    >= 4) {
                  int shift2 = (intValue10 >> 1) - 1;
                  shift = (2 | intValue10 & 1) << shift2;
                  if (intValue10 < 14) {
                    int intValue11 = 1;
                    intValue9 = 0;

                    for (int index5 = 0; index5 < shift2; index5++) {
                      int intValue12 =
                          glyphKerningDecoder2.createInt(
                              glyphKerningDecoder2.elements9, shift - intValue10 - 1 + intValue11);
                      intValue11 = (intValue11 << 1) + intValue12;
                      intValue9 |= intValue12 << index5;
                    }

                    shift += intValue9;
                  } else {
                    int total2 = shift2 - 4;
                    GlyphKerningDecoder glyphKerningDecoder7 = glyphKerningDecoder2;

                    for (intValue9 = 0; total2 != 0; total2 += -1) {
                      glyphKerningDecoder7.capacity >>>= 1;
                      shift = glyphKerningDecoder7.offset - glyphKerningDecoder7.capacity >>> 31;
                      glyphKerningDecoder7.offset =
                          glyphKerningDecoder7.offset - (glyphKerningDecoder7.capacity & shift - 1);
                      intValue9 = intValue9 << 1 | 1 - shift;
                      if ((glyphKerningDecoder7.capacity & 0xFF000000) == 0) {
                        glyphKerningDecoder7.offset =
                            glyphKerningDecoder7.offset << 8 | glyphKerningDecoder7.getInt();
                        glyphKerningDecoder7.capacity <<= 8;
                      }
                    }

                    int sum2 = shift + (intValue9 << 4);
                    short[] elements102 = glyphKerningDecoder2.elements10;
                    GlyphKerningDecoder glyphKerningDecoder8 = glyphKerningDecoder2;
                    int count3 = 31 - getInt(elements102.length);
                    shift = 1;
                    shift2 = 0;

                    for (int index6 = 0; index6 < count3; index6++) {
                      int intValue13 = glyphKerningDecoder8.createInt(elements102, shift);
                      shift = (shift << 1) + intValue13;
                      shift2 |= intValue13 << index6;
                    }

                    if ((shift = sum2 + shift2) < 0) {
                      if (shift != -1) {
                        return null;
                      }
                      break;
                    }
                  }
                } else {
                  shift = intValue10;
                }
              }

              if (shift >= total || shift >= glyphKerningDecoder2.z) {
                return null;
              }

              int total3 = byteValue3;
              GlyphKerningDecoder glyphKerningDecoder9 = glyphKerningDecoder2;
              int total4;
              if ((total4 = glyphKerningDecoder2.index - shift - 1) < 0) {
                total4 += glyphKerningDecoder2.count;
              }

              for (; total3 != 0; total3 += -1) {
                if (total4 >= glyphKerningDecoder9.count) {
                  total4 = 0;
                }

                glyphKerningDecoder9.bytes[glyphKerningDecoder9.index++] =
                    glyphKerningDecoder9.bytes[total4++];
                if (glyphKerningDecoder9.index >= glyphKerningDecoder9.count) {
                  glyphKerningDecoder9.refresh();
                }
              }

              total += byteValue3;
              byteValue3 = glyphKerningDecoder2.getByte(0);
            }
          }

          glyphKerningDecoder2.refresh();
          glyphKerningDecoder2.update();
          glyphKerningDecoder2.bytes3 = null;
        }

      } finally {
        if (glyphKerningDecoder != null) {
          glyphKerningDecoder.clearState();
        }
      }

      return bytes22;
    }
  }
}

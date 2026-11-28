package com.doomsdayclient.lib.png;

import com.doomsdayclient.exception.ClientEofException;
import com.doomsdayclient.exception.ClientException;
import com.doomsdayclient.exception.ClientUnsupportedOperationException;
import com.doomsdayclient.render.font.FontCodePointTables;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.SeekableByteStream;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

public final class PngDecoder {
  private static final byte[] BYTES = new byte[] {-119, 80, 78, 71, 13, 10, 26, 10};
  private final SeekableByteStream seekableByteStream;
  private final CRC32 cRC32;
  private final byte[] bytes;
  private int index;
  private int count;
  private int size;
  private int length;
  private int capacity;
  private int offset;
  private int delay;
  private int ticks;
  private byte[] bytes2;
  private byte[] bytes3;
  private byte[] bytes4;
  private Inflater inflater;

  public PngDecoder(SeekableByteStream seekableByteStream2) {
    this.seekableByteStream = seekableByteStream2;
    this.cRC32 = new CRC32();
    this.bytes = new byte[4096];
    this.updateByteArray(this.bytes, 0, BYTES.length);
    if (!Arrays.equals(this.bytes, 0, BYTES.length, BYTES, 0, BYTES.length)) {
      throw new ClientException(StringTable.STR_NOT_A_VALID_PNG_FILE);
    } else {
      this.setInt(1229472850);
      this.applyInt(13);
      this.createInt(this.bytes, 13);
      this.length = this.computeInt(this.bytes, 0);
      this.capacity = this.computeInt(this.bytes, 4);
      this.offset = this.bytes[8] & 255;
      this.delay = this.bytes[9] & 255;
      switch (this.delay) {
        case 0, 2, 4, 6 -> {
          if (this.offset != 8) {
            throw new ClientException(StringTable.STR_UNSUPPORTED_BIT_DEPTH);
          }
          this.ticks =
              switch (this.delay) {
                case 0 -> 1;
                case 2 -> 3;
                case 4 -> 2;
                default -> 4;
              };
        }
        case 3 -> {
          if (this.offset != 1 && this.offset != 2 && this.offset != 4 && this.offset != 8) {
            throw new ClientException(StringTable.STR_UNSUPPORTED_BIT_DEPTH);
          }
          this.ticks = 1;
        }
        default -> throw new ClientException(StringTable.STR_UNSUPPORTED_COLOR_FORMAT);
      }

      if (this.bytes[10] != 0) {
        throw new ClientException(StringTable.STR_UNSUPPORTED_COMPRESSION_METHOD);
      } else if (this.bytes[11] != 0) {
        throw new ClientException(StringTable.STR_UNSUPPORTED_FILTERING_METHOD);
      } else if (this.bytes[12] != 0) {
        throw new ClientException(StringTable.STR_UNSUPPORTED_INTERLACE_METHOD);
      } else {
        this.update();

        while (true) {
          this.refresh();
          switch (this.count) {
            case 1229209940:
              if (this.delay == 3 && this.bytes2 == null) {
                throw new ClientException(StringTable.STR_MISSING_PLTE_CHUNK);
              }

              return;
            case 1347179589:
              int intValue;
              if ((intValue = this.index / 3) <= 0 || intValue > 256 || this.index % 3 != 0) {
                throw new ClientException(StringTable.STR_PLTE_CHUNK_HAS_WRONG_LENGTH);
              }

              this.bytes2 = new byte[intValue * 3];
              this.createInt(this.bytes2, this.bytes2.length);
              break;
            case 1951551059:
              switch (this.delay) {
                case 0:
                  this.applyInt(2);
                  this.bytes4 = new byte[2];
                  this.createInt(this.bytes4, 2);
                case 1:
                default:
                  break;
                case 2:
                  this.applyInt(6);
                  this.bytes4 = new byte[6];
                  this.createInt(this.bytes4, 6);
                  break;
                case 3:
                  if (this.bytes2 == null) {
                    throw new ClientException(StringTable.STR_TRNS_CHUNK_WITHOUT_PLTE_CHUNK);
                  }

                  this.bytes3 = new byte[this.bytes2.length / 3];
                  Arrays.fill(this.bytes3, (byte) -1);
                  this.createInt(this.bytes3, this.bytes3.length);
              }
          }

          this.update();
        }
      }
    }
  }

  public final int getCapacity() {
    return this.capacity;
  }

  public final int getLength() {
    return this.length;
  }

  public final void applyByteArray(byte[] bytes5, int intValue) {
    int intValue2;
    byte[] byteValues =
        new byte[(intValue2 = (this.length * this.offset + 7) / 8 * this.ticks) + 1];
    byte[] byteValues2 = new byte[intValue2 + 1];
    byte[] byteValues3 = null;
    if (this.offset < 8) {
      byteValues3 = new byte[this.length * this.ticks + 1];
    }

    this.inflater = new Inflater();

    try {
      switch (this.delay) {
        case 0:
          if (this.offset != 8) {
            throw new ClientException(StringTable.STR_UNSUPPORTED_BIT_DEPTH);
          }

          for (int index2 = 0; index2 < this.capacity; index2++) {
            this.applyByteArray(byteValues, 0, byteValues.length);
            this.writeByteArray(byteValues, byteValues2);
            int sum = 0 + index2 * intValue;
            System.arraycopy(byteValues, 1, bytes5, sum, byteValues.length - 1);
            byte[] bytes6 = byteValues;
            byteValues = byteValues2;
            byteValues2 = bytes6;
          }
        case 1:
        case 2:
        default:
          break;
        case 3:
          switch (this.offset) {
            case 2:
              for (int index3 = 0; index3 < this.capacity; index3++) {
                this.applyByteArray(byteValues, 0, byteValues.length);
                this.writeByteArray(byteValues, byteValues2);
                int sum2 = 0 + index3 * intValue;
                this.updateByteArray(byteValues, byteValues3);
                this.applyByteArray(bytes5, sum2, byteValues3);
                byte[] bytes7 = byteValues;
                byteValues = byteValues2;
                byteValues2 = bytes7;
              }
              break;
            case 3:
            default:
              throw new ClientUnsupportedOperationException(
                  StringTable.STR_UNSUPPORTED_BITDEPTH_FOR_THIS_IMAG);
            case 4:
              for (int index4 = 0; index4 < this.capacity; index4++) {
                this.applyByteArray(byteValues, 0, byteValues.length);
                this.writeByteArray(byteValues, byteValues2);
                int sum3 = 0 + index4 * intValue;
                this.applyByteArray(byteValues, byteValues3);
                this.applyByteArray(bytes5, sum3, byteValues3);
                byte[] bytes8 = byteValues;
                byteValues = byteValues2;
                byteValues2 = bytes8;
              }
          }
      }
    } finally {
      this.inflater.end();
    }
  }

  public final void applyByteBuffer(
      ByteBuffer buffer, int intValue, FontCodePointTables fontCodePointTables) {
    int position = buffer.position();
    int intValue2;
    byte[] byteValues =
        new byte[(intValue2 = (this.length * this.offset + 7) / 8 * this.ticks) + 1];
    byte[] byteValues2 = new byte[intValue2 + 1];
    byte[] bytes5 = this.offset < 8 ? new byte[this.length + 1] : null;
    this.inflater = new Inflater();

    try {
      for (int index2 = 0; index2 < this.capacity; index2++) {
        this.applyByteArray(byteValues, 0, byteValues.length);
        this.writeByteArray(byteValues, byteValues2);
        ((Buffer) buffer).position(position + index2 * intValue);
        switch (this.delay) {
          case 0:
            if (fontCodePointTables != FontCodePointTables.FONT_CODE_POINT_TABLES2
                && fontCodePointTables != FontCodePointTables.FONT_CODE_POINT_TABLES) {
              throw new ClientUnsupportedOperationException(
                  StringTable.STR_UNSUPPORTED_FORMAT_FOR_THIS_IMAGE);
            }

            this.applyByteBuffer(buffer, byteValues);
            break;
          case 1:
          case 5:
          default:
            throw new ClientUnsupportedOperationException(StringTable.STR_NOT_YET_IMPLEMENTED);
          case 2:
            if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES7) {
              byte[] bytes6 = byteValues;
              ByteBuffer buffer2 = buffer;
              if (this.bytes4 != null) {
                byte byteValue = this.bytes4[1];
                byte byteValue2 = this.bytes4[3];
                byte byteValue3 = this.bytes4[5];
                int byteIndex = 1;

                for (int index3 = byteValues.length; byteIndex < index3; byteIndex += 3) {
                  byte byteValue4 = bytes6[byteIndex];
                  byte byteValue5 = bytes6[byteIndex + 1];
                  byte byteValue6 = bytes6[byteIndex + 2];
                  byte byteValue7 = -1;
                  if (byteValue4 == byteValue
                      && byteValue5 == byteValue2
                      && byteValue6 == byteValue3) {
                    byteValue7 = 0;
                  }

                  buffer2.put(byteValue7).put(byteValue6).put(byteValue5).put(byteValue4);
                }
              } else {
                int byteIndex2 = 1;

                for (int index4 = byteValues.length; byteIndex2 < index4; byteIndex2 += 3) {
                  buffer2
                      .put((byte) -1)
                      .put(bytes6[byteIndex2 + 2])
                      .put(bytes6[byteIndex2 + 1])
                      .put(bytes6[byteIndex2]);
                }
              }
            } else if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES5) {
              byte[] bytes7 = byteValues;
              ByteBuffer buffer3 = buffer;
              if (this.bytes4 != null) {
                byte byteValue8 = this.bytes4[1];
                byte byteValue9 = this.bytes4[3];
                byte byteValue10 = this.bytes4[5];
                int byteIndex3 = 1;

                for (int index5 = byteValues.length; byteIndex3 < index5; byteIndex3 += 3) {
                  byte byteValue11 = bytes7[byteIndex3];
                  byte byteValue12 = bytes7[byteIndex3 + 1];
                  byte byteValue13 = bytes7[byteIndex3 + 2];
                  byte byteValue14 = -1;
                  if (byteValue11 == byteValue8
                      && byteValue12 == byteValue9
                      && byteValue13 == byteValue10) {
                    byteValue14 = 0;
                  }

                  buffer3.put(byteValue11).put(byteValue12).put(byteValue13).put(byteValue14);
                }
              } else {
                int byteIndex4 = 1;

                for (int index6 = byteValues.length; byteIndex4 < index6; byteIndex4 += 3) {
                  buffer3
                      .put(bytes7[byteIndex4])
                      .put(bytes7[byteIndex4 + 1])
                      .put(bytes7[byteIndex4 + 2])
                      .put((byte) -1);
                }
              }
            } else if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES6) {
              byte[] bytes8 = byteValues;
              ByteBuffer buffer4 = buffer;
              if (this.bytes4 != null) {
                byte byteValue15 = this.bytes4[1];
                byte byteValue16 = this.bytes4[3];
                byte byteValue17 = this.bytes4[5];
                int byteIndex5 = 1;

                for (int index7 = byteValues.length; byteIndex5 < index7; byteIndex5 += 3) {
                  byte byteValue18 = bytes8[byteIndex5];
                  byte byteValue19 = bytes8[byteIndex5 + 1];
                  byte byteValue20 = bytes8[byteIndex5 + 2];
                  byte byteValue21 = -1;
                  if (byteValue18 == byteValue15
                      && byteValue19 == byteValue16
                      && byteValue20 == byteValue17) {
                    byteValue21 = 0;
                  }

                  buffer4.put(byteValue20).put(byteValue19).put(byteValue18).put(byteValue21);
                }
              } else {
                int byteIndex6 = 1;

                for (int index8 = byteValues.length; byteIndex6 < index8; byteIndex6 += 3) {
                  buffer4
                      .put(bytes8[byteIndex6 + 2])
                      .put(bytes8[byteIndex6 + 1])
                      .put(bytes8[byteIndex6])
                      .put((byte) -1);
                }
              }
            } else {
              if (fontCodePointTables != FontCodePointTables.FONT_CODE_POINT_TABLES4) {
                throw new ClientUnsupportedOperationException(
                    StringTable.STR_UNSUPPORTED_FORMAT_FOR_THIS_IMAGE);
              }

              this.applyByteBuffer(buffer, byteValues);
            }
            break;
          case 3:
            switch (this.offset) {
              case 1:
                byte[] bytes9 = bytes5;
                byte[] bytes10 = byteValues;
                int byteIndex7 = 1;

                for (int index9 = bytes5.length; byteIndex7 < index9; byteIndex7 += 8) {
                  int intValue3 = bytes10[1 + (byteIndex7 >> 3)] & 255;
                  switch (index9 - byteIndex7) {
                    default:
                      bytes9[byteIndex7 + 7] = (byte) (intValue3 & 1);
                    case 7:
                      bytes9[byteIndex7 + 6] = (byte) (intValue3 >> 1 & 1);
                    case 6:
                      bytes9[byteIndex7 + 5] = (byte) (intValue3 >> 2 & 1);
                    case 5:
                      bytes9[byteIndex7 + 4] = (byte) (intValue3 >> 3 & 1);
                    case 4:
                      bytes9[byteIndex7 + 3] = (byte) (intValue3 >> 4 & 1);
                    case 3:
                      bytes9[byteIndex7 + 2] = (byte) (intValue3 >> 5 & 1);
                    case 2:
                      bytes9[byteIndex7 + 1] = (byte) (intValue3 >> 6 & 1);
                    case 1:
                      bytes9[byteIndex7] = (byte) (intValue3 >> 7);
                  }
                }
                break;
              case 2:
                this.updateByteArray(byteValues, bytes5);
                break;
              case 3:
              case 5:
              case 6:
              case 7:
              default:
                throw new ClientUnsupportedOperationException(
                    StringTable.STR_UNSUPPORTED_BITDEPTH_FOR_THIS_IMAG);
              case 4:
                this.applyByteArray(byteValues, bytes5);
                break;
              case 8:
                bytes5 = byteValues;
            }

            if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES7) {
              byte[] bytes11 = bytes5;
              ByteBuffer buffer5 = buffer;
              PngDecoder pngDecoder = this;
              if (this.bytes3 != null) {
                int byteIndex8 = 1;

                for (int index10 = bytes5.length; byteIndex8 < index10; byteIndex8++) {
                  int bytes3Index = bytes11[byteIndex8] & 255;
                  byte byteValue22 = pngDecoder.bytes2[bytes3Index * 3];
                  byte byteValue23 = pngDecoder.bytes2[bytes3Index * 3 + 1];
                  byte byteValue24 = pngDecoder.bytes2[bytes3Index * 3 + 2];
                  byte byteValue25 = pngDecoder.bytes3[bytes3Index];
                  buffer5.put(byteValue25).put(byteValue24).put(byteValue23).put(byteValue22);
                }
              } else {
                int byteIndex9 = 1;

                for (int index11 = bytes5.length; byteIndex9 < index11; byteIndex9++) {
                  int intValue4 = bytes11[byteIndex9] & 255;
                  byte byteValue26 = pngDecoder.bytes2[intValue4 * 3];
                  byte byteValue27 = pngDecoder.bytes2[intValue4 * 3 + 1];
                  byte byteValue28 = pngDecoder.bytes2[intValue4 * 3 + 2];
                  buffer5.put((byte) -1).put(byteValue28).put(byteValue27).put(byteValue26);
                }
              }
            } else if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES5) {
              byte[] bytes12 = bytes5;
              ByteBuffer buffer6 = buffer;
              PngDecoder pngDecoder2 = this;
              if (this.bytes3 != null) {
                int byteIndex10 = 1;

                for (int index12 = bytes5.length; byteIndex10 < index12; byteIndex10++) {
                  int bytes3Index2 = bytes12[byteIndex10] & 255;
                  byte byteValue29 = pngDecoder2.bytes2[bytes3Index2 * 3];
                  byte byteValue30 = pngDecoder2.bytes2[bytes3Index2 * 3 + 1];
                  byte byteValue31 = pngDecoder2.bytes2[bytes3Index2 * 3 + 2];
                  byte byteValue32 = pngDecoder2.bytes3[bytes3Index2];
                  buffer6.put(byteValue29).put(byteValue30).put(byteValue31).put(byteValue32);
                }
              } else {
                int byteIndex11 = 1;

                for (int index13 = bytes5.length; byteIndex11 < index13; byteIndex11++) {
                  int intValue5 = bytes12[byteIndex11] & 255;
                  byte byteValue33 = pngDecoder2.bytes2[intValue5 * 3];
                  byte byteValue34 = pngDecoder2.bytes2[intValue5 * 3 + 1];
                  byte byteValue35 = pngDecoder2.bytes2[intValue5 * 3 + 2];
                  buffer6.put(byteValue33).put(byteValue34).put(byteValue35).put((byte) -1);
                }
              }
            } else {
              if (fontCodePointTables != FontCodePointTables.FONT_CODE_POINT_TABLES6) {
                throw new ClientUnsupportedOperationException(
                    StringTable.STR_UNSUPPORTED_FORMAT_FOR_THIS_IMAGE);
              }

              byte[] bytes13 = bytes5;
              ByteBuffer buffer7 = buffer;
              PngDecoder pngDecoder3 = this;
              if (this.bytes3 != null) {
                int byteIndex12 = 1;

                for (int index14 = bytes5.length; byteIndex12 < index14; byteIndex12++) {
                  int bytes3Index3 = bytes13[byteIndex12] & 255;
                  byte byteValue36 = pngDecoder3.bytes2[bytes3Index3 * 3];
                  byte byteValue37 = pngDecoder3.bytes2[bytes3Index3 * 3 + 1];
                  byte byteValue38 = pngDecoder3.bytes2[bytes3Index3 * 3 + 2];
                  byte byteValue39 = pngDecoder3.bytes3[bytes3Index3];
                  buffer7.put(byteValue38).put(byteValue37).put(byteValue36).put(byteValue39);
                }
              } else {
                int byteIndex13 = 1;

                for (int index15 = bytes5.length; byteIndex13 < index15; byteIndex13++) {
                  int intValue6 = bytes13[byteIndex13] & 255;
                  byte byteValue40 = pngDecoder3.bytes2[intValue6 * 3];
                  byte byteValue41 = pngDecoder3.bytes2[intValue6 * 3 + 1];
                  byte byteValue42 = pngDecoder3.bytes2[intValue6 * 3 + 2];
                  buffer7.put(byteValue42).put(byteValue41).put(byteValue40).put((byte) -1);
                }
              }
            }
            break;
          case 4:
            if (fontCodePointTables != FontCodePointTables.FONT_CODE_POINT_TABLES3) {
              throw new ClientUnsupportedOperationException(
                  StringTable.STR_UNSUPPORTED_FORMAT_FOR_THIS_IMAGE);
            }

            this.applyByteBuffer(buffer, byteValues);
            break;
          case 6:
            if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES7) {
              byte[] bytes14 = byteValues;
              ByteBuffer buffer8 = buffer;
              int byteIndex14 = 1;

              for (int index16 = byteValues.length; byteIndex14 < index16; byteIndex14 += 4) {
                buffer8
                    .put(bytes14[byteIndex14 + 3])
                    .put(bytes14[byteIndex14 + 2])
                    .put(bytes14[byteIndex14 + 1])
                    .put(bytes14[byteIndex14]);
              }
            } else if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES5) {
              this.applyByteBuffer(buffer, byteValues);
            } else if (fontCodePointTables == FontCodePointTables.FONT_CODE_POINT_TABLES6) {
              byte[] bytes15 = byteValues;
              ByteBuffer buffer9 = buffer;
              int byteIndex15 = 1;

              for (int index17 = byteValues.length; byteIndex15 < index17; byteIndex15 += 4) {
                buffer9
                    .put(bytes15[byteIndex15 + 2])
                    .put(bytes15[byteIndex15 + 1])
                    .put(bytes15[byteIndex15])
                    .put(bytes15[byteIndex15 + 3]);
              }
            } else {
              if (fontCodePointTables != FontCodePointTables.FONT_CODE_POINT_TABLES4) {
                throw new ClientUnsupportedOperationException(
                    StringTable.STR_UNSUPPORTED_FORMAT_FOR_THIS_IMAGE);
              }

              byte[] bytes16 = byteValues;
              ByteBuffer buffer10 = buffer;
              int byteIndex16 = 1;

              for (int index18 = byteValues.length; byteIndex16 < index18; byteIndex16 += 4) {
                buffer10
                    .put(bytes16[byteIndex16])
                    .put(bytes16[byteIndex16 + 1])
                    .put(bytes16[byteIndex16 + 2]);
              }
            }
        }

        byte[] bytes17 = byteValues;
        byteValues = byteValues2;
        byteValues2 = bytes17;
      }
    } finally {
      this.inflater.end();
    }
  }

  private void applyByteBuffer(ByteBuffer buffer, byte[] bytes5) {
    buffer.put(bytes5, 1, bytes5.length - 1);
  }

  private void applyByteArray(byte[] bytes5, int intValue, byte[] bytes6) {
    if (this.bytes3 != null) {
      int byteIndex = 1;

      for (int index2 = bytes6.length; byteIndex < index2; byteIndex++) {
        int bytes3Index = bytes6[byteIndex] & 255;
        byte byteValue = this.bytes3[bytes3Index];
        bytes5[intValue + byteIndex - 1] = byteValue;
      }
    } else {
      int byteIndex2 = 1;

      for (int index3 = bytes6.length; byteIndex2 < index3; byteIndex2++) {
        int intValue2 = bytes6[byteIndex2] & 255;
        int intValue3 = this.bytes2[intValue2 * 3] & 255;
        int intValue4 = this.bytes2[intValue2 * 3 + 1] & 255;
        intValue2 = this.bytes2[intValue2 * 3 + 2] & 255;
        bytes5[intValue + byteIndex2 - 1] = (byte) ((intValue3 + intValue4 + intValue2) / 3);
      }
    }
  }

  private void applyByteArray(byte[] bytes5, byte[] bytes6) {
    int byteIndex = 1;

    for (int index2 = bytes6.length; byteIndex < index2; byteIndex += 2) {
      int intValue = bytes5[1 + (byteIndex >> 1)] & 255;
      switch (index2 - byteIndex) {
        default:
          bytes6[byteIndex + 1] = (byte) (intValue & 15);
        case 1:
          bytes6[byteIndex] = (byte) (intValue >> 4);
      }
    }
  }

  private void updateByteArray(byte[] bytes5, byte[] bytes6) {
    byte byteIndex = 1;
    int length2 = bytes6.length;

    while (byteIndex < length2) {
      int intValue = bytes5[1 + (byteIndex >> 2)] & 255;
      switch (length2 - byteIndex) {
        default:
          bytes6[byteIndex + 3] = (byte) (intValue & 3);
        case 3:
          bytes6[byteIndex + 2] = (byte) (intValue >> 2 & 3);
        case 2:
          bytes6[byteIndex + 1] = (byte) (intValue >> 4 & 3);
        case 1:
          bytes6[byteIndex] = (byte) (intValue >> 6);
          byteIndex += 4;
      }
    }
  }

  private void writeByteArray(byte[] bytes5, byte[] bytes6) {
    switch (bytes5[0]) {
      case 0:
        return;
      case 1:
        this.setByteArray(bytes5);
        return;
      case 2:
        this.processByteArray(bytes5, bytes6);
        return;
      case 3:
        this.dispatch(bytes5, bytes6);
        return;
      case 4:
        this.applyByteArray2(bytes5, bytes6);
        return;
      default:
        throw new ClientException(
            new ProtectedStringBuilder(StringTable.STR_INVALIDE_FILTER_TYPE_IN_SCANLINE)
                .appendInt(bytes5[0]));
    }
  }

  private void setByteArray(byte[] byteArray) {
    int ticks2 = this.ticks;
    int byteIndex = this.ticks + 1;

    for (int index2 = byteArray.length; byteIndex < index2; byteIndex++) {
      byteArray[byteIndex] += byteArray[byteIndex - ticks2];
    }
  }

  private void processByteArray(byte[] bytes5, byte[] bytes6) {
    int byteIndex = 1;

    for (int index2 = bytes5.length; byteIndex < index2; byteIndex++) {
      bytes5[byteIndex] += bytes6[byteIndex];
    }
  }

  private void dispatch(byte[] bytes5, byte[] bytes6) {
    int ticks2 = this.ticks;

    int byteIndex;
    for (byteIndex = 1; byteIndex <= ticks2; byteIndex++) {
      bytes5[byteIndex] += (byte) ((bytes6[byteIndex] & 255) >>> 1);
    }

    for (int index2 = bytes5.length; byteIndex < index2; byteIndex++) {
      bytes5[byteIndex] +=
          (byte) ((bytes6[byteIndex] & 255) + (bytes5[byteIndex - ticks2] & 255) >>> 1);
    }
  }

  private void applyByteArray2(byte[] bytes5, byte[] bytes6) {
    int ticks2 = this.ticks;

    int byteIndex;
    for (byteIndex = 1; byteIndex <= ticks2; byteIndex++) {
      bytes5[byteIndex] += bytes6[byteIndex];
    }

    for (int index2 = bytes5.length; byteIndex < index2; byteIndex++) {
      int intValue = bytes5[byteIndex - ticks2] & 255;
      int intValue2 = bytes6[byteIndex] & 255;
      int byteValue = bytes6[byteIndex - ticks2] & 255;
      int intValue3;
      int intValue4;
      if ((intValue4 = (intValue3 = intValue + intValue2 - byteValue) - intValue) < 0) {
        intValue4 = -intValue4;
      }

      int intValue5;
      if ((intValue5 = intValue3 - intValue2) < 0) {
        intValue5 = -intValue5;
      }

      if ((intValue3 = intValue3 - byteValue) < 0) {
        intValue3 = -intValue3;
      }

      if (intValue4 <= intValue5 && intValue4 <= intValue3) {
        byteValue = intValue;
      } else if (intValue5 <= intValue3) {
        byteValue = intValue2;
      }

      bytes5[byteIndex] += (byte) byteValue;
    }
  }

  private void update() {
    if (this.size > 0) {
      this.setLong(this.size + 4);
    } else {
      this.updateByteArray(this.bytes, 0, 4);
      int intValue = this.computeInt(this.bytes, 0);
      if ((int) this.cRC32.getValue() != intValue) {
        throw new ClientException(StringTable.STR_INVALID_CRC);
      }
    }

    this.size = 0;
    this.index = 0;
    this.count = 0;
  }

  private void refresh() {
    this.updateByteArray(this.bytes, 0, 8);
    this.index = this.computeInt(this.bytes, 0);
    this.count = this.computeInt(this.bytes, 4);
    this.size = this.index;
    this.cRC32.reset();
    this.cRC32.update(this.bytes, 4, 4);
  }

  private void setInt(int intValue) {
    this.refresh();
    if (this.count != intValue) {
      throw new ClientException(
          new ProtectedStringBuilder(StringTable.STR_EXPECTED_CHUNK)
              .appendString(Integer.toHexString(intValue)));
    }
  }

  private void applyInt(int intValue) {
    if (this.index != intValue) {
      throw new ClientException(StringTable.STR_CHUNK_HAS_WRONG_SIZE);
    }
  }

  private int createInt(byte[] bytes5, int size2) {
    if (size2 > this.size) {
      size2 = this.size;
    }

    this.updateByteArray(bytes5, 0, size2);
    this.cRC32.update(bytes5, 0, size2);
    this.size -= size2;
    return size2;
  }

  private void setInflater(Inflater inflater2) {
    while (this.size == 0) {
      this.update();
      this.setInt(1229209940);
    }

    int intValue = this.createInt(this.bytes, this.bytes.length);
    inflater2.setInput(this.bytes, 0, intValue);
  }

  private void applyByteArray(byte[] bytes5, int total, int intValue) {
    try {
      do {
        int intValue2;
        if ((intValue2 = this.inflater.inflate(bytes5, total, intValue)) <= 0) {
          if (this.inflater.finished()) {
            throw new ClientEofException();
          }

          if (!this.inflater.needsInput()) {
            throw new ClientException(
                new ProtectedStringBuilder(StringTable.STR_CAN_T_INFLATE)
                    .appendInt(intValue)
                    .appendProtectedCharSeque(StringTable.STR_BYTES));
          }

          this.setInflater(this.inflater);
        } else {
          total += intValue2;
          intValue -= intValue2;
        }
      } while (intValue > 0);
    } catch (Exception exception) {
      throw new ClientException(StringTable.STR_INFLATE_ERROR);
    }
  }

  private void updateByteArray(byte[] bytes5, int total, int intValue) {
    try {
      int intValue2;
      while ((intValue2 = this.seekableByteStream.read(bytes5, total, intValue)) >= 0) {
        total += intValue2;
        if ((intValue -= intValue2) <= 0) {
          return;
        }
      }

      throw new ClientEofException();
    } catch (Exception exception) {
      UnsafeMemory.setThrowable(exception);
    }
  }

  private int computeInt(byte[] bytes5, int byteIndex) {
    return bytes5[byteIndex] << 24
        | (bytes5[byteIndex + 1] & 0xFF) << 16
        | (bytes5[byteIndex + 2] & 0xFF) << 8
        | bytes5[byteIndex + 3] & 0xFF;
  }

  private void setLong(long longValue) {
    try {
      while (longValue > 0L) {
        long longValue2;
        if ((longValue2 = this.seekableByteStream.skip(longValue)) < 0L) {
          throw new ClientEofException();
        }

        longValue -= longValue2;
      }
    } catch (Exception exception) {
      UnsafeMemory.setThrowable(exception);
    }
  }

  public final void execute() {
    UnsafeMemory.setByteArray(this.bytes);
    UnsafeMemory.setByteArray(this.bytes2);
    UnsafeMemory.setByteArray(this.bytes3);
    UnsafeMemory.setByteArray(this.bytes4);
  }
}

package com.doomsdayclient.lib.png;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.font.GlyphKerningPair;
import com.doomsdayclient.render.font.PackedFontDataLoader;
import com.doomsdayclient.render.font.UnicodeGlyphMetrics;
import com.doomsdayclient.text.CharSink;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.SeekableByteStream;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.DataInputStream;
import java.util.HashMap;
import java.util.zip.Inflater;

public final class PngDataSource {
  public final ProtectedString protectedString;
  public UnicodeGlyphMetrics unicodeGlyphMetrics;
  public PngRowBuffer[][][] pngRowBuffers = new PngRowBuffer[4][][];
  public GlyphKerningPair[][][][] glyphKerningPairs = new GlyphKerningPair[4][][][];
  public PngRowBuffer[] pngRowBuffers2;
  public GlyphKerningPair[][] glyphKerningPairs2;
  public final HashMap hashMap = new HashMap();
  public final PackedFontDataLoader packedFontDataLoader;

  public PngDataSource(
      ProtectedString protectedString2, PackedFontDataLoader packedFontDataLoader2) {
    this.protectedString = protectedString2;
    this.packedFontDataLoader = packedFontDataLoader2;
  }

  private final synchronized CharSink createCharSink(int intValue, int intValue2, int intValue3) {
    Integer intValue4 = intValue << 24 | intValue2 << 12 | intValue3;
    Object charSink;
    if ((charSink = (CharSink) this.hashMap.get(intValue4)) == null) {
      charSink = new ProtectedAppendable();
      this.hashMap.put(intValue4, charSink);
    }

    return (CharSink) charSink;
  }

  private int getInt(int intValue) {
    if (intValue < this.unicodeGlyphMetrics.count) {
      return this.unicodeGlyphMetrics.count;
    } else {
      return intValue > this.unicodeGlyphMetrics.size ? this.unicodeGlyphMetrics.size : intValue;
    }
  }

  public final int findInt(int ints3Index) {
    ints3Index = this.getInt(ints3Index);
    return this.unicodeGlyphMetrics.ints3[ints3Index];
  }

  private int createInt(byte[] bytes, int byteIndex) {
    int intValue = bytes[byteIndex] & 255;
    int intValue2 = bytes[byteIndex + 1] & 255;
    int intValue3 = bytes[byteIndex + 2] & 255;
    int intValue4 = bytes[byteIndex + 3] & 255;
    return (intValue << 24) + (intValue2 << 16) + (intValue3 << 8) + intValue4;
  }

  private void setInt(int pngRowBuffers2Index) {
    try {
      if (this.pngRowBuffers2[pngRowBuffers2Index] == null) {
        byte[] bytes =
            this.packedFontDataLoader.createByteArray(
                this.protectedString, -1, pngRowBuffers2Index, -1);
        int intValue = this.createInt(bytes, bytes.length - 4);
        Inflater inflater;
        (inflater = new Inflater()).setInput(bytes, bytes.length - 4 - intValue, intValue);
        byte[] byteValues = new byte[8192];
        int intValue2 = inflater.inflate(byteValues);
        inflater.end();
        PngDecoder pngDecoder;
        byte[] byteValues2 =
            new byte
                [(pngDecoder = new PngDecoder(new SeekableByteStream(bytes))).getLength()
                    * pngDecoder.getCapacity()];
        pngDecoder.applyByteArray(byteValues2, pngDecoder.getLength());
        this.pngRowBuffers2[pngRowBuffers2Index] =
            new PngRowBuffer(byteValues2, pngDecoder.getLength(), pngDecoder.getCapacity());
        pngDecoder.execute();
        DataInputStream input = new DataInputStream(new SeekableByteStream(byteValues, intValue2));
        this.glyphKerningPairs2[pngRowBuffers2Index] = new GlyphKerningPair[16];
        this.glyphKerningPairs2[pngRowBuffers2Index][0] = new GlyphKerningPair(input);

        for (int index = 4; index < 16; index++) {
          this.glyphKerningPairs2[pngRowBuffers2Index][index] = new GlyphKerningPair(input);
        }

        UnsafeMemory.setByteArray(bytes);
      }
    } catch (ClientRuntimeException clientRuntimeException) {
      throw clientRuntimeException;
    } catch (Exception exception) {
      throw new ClientRuntimeException(exception);
    }
  }

  private void applyInt(int glyphKerningPairIndex, int index, int index2) {
    try {
      glyphKerningPairIndex &= 3;
      index = this.getInt(index);
      if (this.matchesInt(index2)) {
        index2 = this.unicodeGlyphMetrics.getInt(index2) / this.unicodeGlyphMetrics.capacity;
        synchronized (this.createCharSink(glyphKerningPairIndex, index, index2)) {
          if (this.glyphKerningPairs[glyphKerningPairIndex] == null) {
            this.glyphKerningPairs[glyphKerningPairIndex] =
                new GlyphKerningPair[this.unicodeGlyphMetrics.size + 1][][];
          }

          if (this.pngRowBuffers[glyphKerningPairIndex] == null) {
            this.pngRowBuffers[glyphKerningPairIndex] =
                new PngRowBuffer[this.unicodeGlyphMetrics.size + 1][];
          }

          if (this.glyphKerningPairs[glyphKerningPairIndex][index] == null) {
            this.glyphKerningPairs[glyphKerningPairIndex][index] =
                new GlyphKerningPair[this.unicodeGlyphMetrics.index][];
          }

          if (this.pngRowBuffers[glyphKerningPairIndex][index] == null) {
            this.pngRowBuffers[glyphKerningPairIndex][index] =
                new PngRowBuffer[this.unicodeGlyphMetrics.index];
          }

          if (this.glyphKerningPairs[glyphKerningPairIndex][index][index2] == null) {
            try {
              byte[] bytes =
                  this.packedFontDataLoader.createByteArray(
                      this.protectedString, glyphKerningPairIndex, index, index2);
              this.glyphKerningPairs[glyphKerningPairIndex][index][index2] =
                  new GlyphKerningPair[this.unicodeGlyphMetrics.capacity];
              int intValue = this.createInt(bytes, bytes.length - 4);
              Inflater inflater;
              (inflater = new Inflater()).setInput(bytes, bytes.length - 4 - intValue, intValue);
              byte[] byteValues = new byte[8192];
              int intValue2 = inflater.inflate(byteValues);
              inflater.end();
              DataInputStream input =
                  new DataInputStream(new SeekableByteStream(byteValues, intValue2));

              for (int index3 = 0; index3 < this.unicodeGlyphMetrics.capacity; index3++) {
                this.glyphKerningPairs[glyphKerningPairIndex][index][index2][index3] =
                    new GlyphKerningPair(input);
              }

              PngDecoder pngDecoder;
              byte[] byteValues2 =
                  new byte
                      [(pngDecoder = new PngDecoder(new SeekableByteStream(bytes))).getLength()
                          * pngDecoder.getCapacity()];
              pngDecoder.applyByteArray(byteValues2, pngDecoder.getLength());
              if (this.pngRowBuffers[glyphKerningPairIndex][index] == null) {
                this.pngRowBuffers[glyphKerningPairIndex][index] =
                    new PngRowBuffer[this.unicodeGlyphMetrics.index];
              }

              this.pngRowBuffers[glyphKerningPairIndex][index][index2] =
                  new PngRowBuffer(byteValues2, pngDecoder.getLength(), pngDecoder.getCapacity());
              pngDecoder.execute();
              UnsafeMemory.setByteArray(bytes);
              UnsafeMemory.setByteArray(byteValues);
            } catch (Exception exception) {
              ClientLog.applyThrowable(exception);
            }
          }
        }
      } else {
        this.setInt(index);
      }
    } catch (ClientRuntimeException clientRuntimeException) {
      throw clientRuntimeException;
    } catch (Exception exception2) {
      throw new ClientRuntimeException(exception2);
    }
  }

  private GlyphKerningPair createGlyphKerningPair(int index, int glyphKerningPairs2Index) {
    glyphKerningPairs2Index = this.getInt(glyphKerningPairs2Index);
    this.setInt(glyphKerningPairs2Index);
    return this.glyphKerningPairs2[glyphKerningPairs2Index][index];
  }

  private GlyphKerningPair createGlyphKerningPair(
      int glyphKerningPairIndex, int index, int index2) {
    glyphKerningPairIndex &= 3;
    index = this.getInt(index);
    this.applyInt(glyphKerningPairIndex, index, index2);
    if (this.matchesInt(index2)) {
      int intValue;
      int index3 =
          (intValue = this.unicodeGlyphMetrics.getInt(index2)) / this.unicodeGlyphMetrics.capacity;
      index2 = intValue - index3 * this.unicodeGlyphMetrics.capacity;
      synchronized (this.createCharSink(glyphKerningPairIndex, index, index3)) {
        return this.glyphKerningPairs[glyphKerningPairIndex][index][index3][index2];
      }
    } else {
      return this.glyphKerningPairs2[index][0];
    }
  }

  private PngRowBuffer createPngRowBuffer(int pngRowBufferIndex, int index, int index2) {
    pngRowBufferIndex &= 3;
    index = this.getInt(index);
    this.applyInt(pngRowBufferIndex, index, index2);
    if (this.matchesInt(index2)) {
      index2 = this.unicodeGlyphMetrics.getInt(index2) / this.unicodeGlyphMetrics.capacity;
      synchronized (this.createCharSink(pngRowBufferIndex, index, index2)) {
        return this.pngRowBuffers[pngRowBufferIndex][index][index2];
      }
    } else {
      return this.pngRowBuffers2[index];
    }
  }

  private PngRowBuffer getPngRowBuffer(int pngRowBuffers2Index) {
    pngRowBuffers2Index = this.getInt(pngRowBuffers2Index);
    this.setInt(pngRowBuffers2Index);
    return this.pngRowBuffers2[pngRowBuffers2Index];
  }

  public final void applyInt(
      int intValue,
      int count,
      int intValue2,
      TextureResourceHandle textureResourceHandle,
      int total,
      int total2,
      ClickGuiTheme clickGuiTheme) {
    PngRowBuffer pngRowBuffer = this.createPngRowBuffer(intValue, count, intValue2);
    GlyphKerningPair glyphKerningPair = this.createGlyphKerningPair(intValue, count, intValue2);
    byte[] bytes = pngRowBuffer.bytes;
    if (textureResourceHandle.getObject() instanceof byte[]) {
      byte[] bytes2 = (byte[]) textureResourceHandle.getObject();
      char glyph = glyphKerningPair.glyph;
      char symbol = glyphKerningPair.symbol;
      int sum = glyph + glyphKerningPair.prefix;
      int sum2 = symbol + glyphKerningPair.codePoint;
      total += glyphKerningPair.port;
      total2 += glyphKerningPair.code;
      int index = textureResourceHandle.getIndex();
      int index2 = pngRowBuffer.index;
      int count2 = symbol;

      for (int index3 = total2; count2 < sum2; index3++) {
        try {
          System.arraycopy(
              bytes, count2 * index2 + glyph, bytes2, index3 * index + total, sum - glyph);
        } catch (Throwable exception) {
          int count3 = glyph;

          for (int index4 = total; count3 < sum; index4++) {
            byte byteValue = bytes[count2 * index2 + count3];
            int byteIndex;
            if ((byteIndex = index3 * index + index4) >= 0 && byteIndex < bytes2.length) {
              bytes2[byteIndex] = byteValue;
            }

            count3++;
          }
        }

        count2++;
      }
    } else {
      float width = clickGuiTheme.getWidth();
      float x = clickGuiTheme.getX();
      float y = clickGuiTheme.getY();
      float z = clickGuiTheme.getZ();
      int[] integers = (int[]) textureResourceHandle.getObject();
      char glyph2 = glyphKerningPair.glyph;
      char symbol2 = glyphKerningPair.symbol;
      int sum3 = glyph2 + glyphKerningPair.prefix;
      int sum4 = symbol2 + glyphKerningPair.codePoint;
      total += glyphKerningPair.port;
      total2 += glyphKerningPair.code;
      int count4 = symbol2;

      for (int index5 = total2; count4 < sum4; index5++) {
        int count5 = glyph2;

        for (int index6 = total; count5 < sum3; index6++) {
          int intValue3;
          if ((intValue3 = bytes[count4 * pngRowBuffer.index + count5] & 255) != 0) {
            int integerIndex = index5 * textureResourceHandle.getIndex() + index6;
            int intValue4 = (int) (intValue3 * width);
            int intValue5 = clickGuiTheme.getInt5() | intValue4 << 24;
            float floatValue;
            if ((floatValue = intValue3 * width / 255.0F) < 1.0F && integers[integerIndex] != 0) {
              float quotient = (integers[integerIndex] >>> 24) / 255.0F;
              float quotient2 = (integers[integerIndex] >>> 16 & 0xFF) / 255.0F;
              float quotient3 = (integers[integerIndex] >>> 8 & 0xFF) / 255.0F;
              float quotient4 = (integers[integerIndex] & 0xFF) / 255.0F;
              float difference = 1.0F - (1.0F - floatValue) * (1.0F - quotient);
              float sum5 =
                  x * floatValue / difference
                      + quotient4 * quotient * (1.0F - floatValue) / difference;
              quotient3 =
                  y * floatValue / difference
                      + quotient3 * quotient * (1.0F - floatValue) / difference;
              float sum6 =
                  z * floatValue / difference
                      + quotient2 * quotient * (1.0F - floatValue) / difference;
              intValue5 =
                  0
                      | (int) (difference * 255.0F) << 24
                      | (int) (sum6 * 255.0F) << 16
                      | (int) (quotient3 * 255.0F) << 8
                      | (int) (sum5 * 255.0F);
            }

            if (integerIndex >= 0 && integerIndex < integers.length) {
              integers[integerIndex] = intValue5;
            }
          }

          count5++;
        }

        count4++;
      }
    }

    if (intValue > 3) {
      int originX = total - glyphKerningPair.port;
      int difference2 = total2 - glyphKerningPair.code;
      int sum7 = glyphKerningPair.delimiter + 2;
      ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME;
      total2 = originX;
      TextureResourceHandle textureResourceHandle2 = textureResourceHandle;
      if (intValue >= 4) {
        PngRowBuffer pngRowBuffer2 = this.getPngRowBuffer(count);
        GlyphKerningPair glyphKerningPair2;
        char glyph3 = (glyphKerningPair2 = this.createGlyphKerningPair(intValue, count)).glyph;
        int count6 = glyphKerningPair2.symbol;
        int sum8 = glyph3 + sum7;
        int sum9 = count6 + glyphKerningPair2.codePoint;
        byte[] bytes3 = pngRowBuffer2.bytes;
        int sum10 = difference2 + glyphKerningPair2.code;
        total2 += glyphKerningPair2.port;
        float quotient5 = (float) glyphKerningPair2.prefix / sum7;
        float width2 = clickGuiTheme2.getWidth();
        float x2 = clickGuiTheme2.getX();
        float y2 = clickGuiTheme2.getY();
        float z2 = clickGuiTheme2.getZ();
        if (textureResourceHandle.getObject() instanceof byte[]) {
          byte[] bytes4 = (byte[]) textureResourceHandle.getObject();

          for (int index7 = sum10; count6 < sum9; index7++) {
            count = glyph3;

            for (int index8 = total2; count < sum8; index8++) {
              byte byteValue2;
              int byteIndex2;
              if ((byteValue2 =
                          bytes3[
                              count6 * pngRowBuffer2.index
                                  + glyph3
                                  + MathHelper.getInt((count - glyph3) * quotient5)])
                      != 0
                  && (byteIndex2 = index7 * textureResourceHandle2.getIndex() + index8) >= 0
                  && byteIndex2 < bytes4.length) {
                bytes4[byteIndex2] = byteValue2;
              }

              count++;
            }

            count6++;
          }

          return;
        }

        int[] integers2 = (int[]) textureResourceHandle.getObject();

        for (int index9 = sum10; count6 < sum9; index9++) {
          count = glyph3;

          for (int index10 = total2; count < sum8; index10++) {
            byte byteValue3;
            if ((byteValue3 =
                    bytes3[
                        count6 * pngRowBuffer2.index
                            + glyph3
                            + MathHelper.getInt((count - glyph3) * quotient5)])
                != 0) {
              int integerIndex2 = index9 * textureResourceHandle2.getIndex() + index10;
              int intValue6 = (int) (byteValue3 * width2);
              int intValue7 = clickGuiTheme2.getInt5() | intValue6 << 24;
              float floatValue2;
              if ((floatValue2 = byteValue3 * width2 / 255.0F) < 1.0F
                  && integers2[integerIndex2] != 0) {
                float quotient6 = (integers2[integerIndex2] >>> 24) / 255.0F;
                float quotient7 = (integers2[integerIndex2] >>> 16 & 0xFF) / 255.0F;
                float quotient8 = (integers2[integerIndex2] >>> 8 & 0xFF) / 255.0F;
                float quotient9 = (integers2[integerIndex2] & 0xFF) / 255.0F;
                float difference3 = 1.0F - (1.0F - floatValue2) * (1.0F - quotient6);
                float sum11 =
                    x2 * floatValue2 / difference3
                        + quotient9 * quotient6 * (1.0F - floatValue2) / difference3;
                quotient8 =
                    y2 * floatValue2 / difference3
                        + quotient8 * quotient6 * (1.0F - floatValue2) / difference3;
                float sum12 =
                    z2 * floatValue2 / difference3
                        + quotient7 * quotient6 * (1.0F - floatValue2) / difference3;
                intValue7 =
                    0
                        | (int) (difference3 * 255.0F) << 24
                        | (int) (sum12 * 255.0F) << 16
                        | (int) (quotient8 * 255.0F) << 8
                        | (int) (sum11 * 255.0F);
              }

              if (integerIndex2 >= 0 && integerIndex2 < integers2.length) {
                integers2[integerIndex2] = intValue7;
              }
            }

            count++;
          }

          count6++;
        }
      }
    }
  }

  public final boolean matchesInt(int intValue) {
    return this.unicodeGlyphMetrics.matchesInt(intValue);
  }

  public final int createInt(int codePoint, int style, int size) {
    style &= 3;
    if (!this.matchesInt(codePoint)) {
      if (codePoint == 32 || !this.matchesInt(32)) {
        return 0;
      }
      codePoint = 32;
    }
    return this.unicodeGlyphMetrics.createInt(codePoint, style, size);
  }
}

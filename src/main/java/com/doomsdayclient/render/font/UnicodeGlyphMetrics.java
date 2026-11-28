package com.doomsdayclient.render.font;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.UtfStringView;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.DataInputStream;
import java.nio.charset.Charset;

public final class UnicodeGlyphMetrics {
  public int index;
  public int count;
  public int size;
  private int length;
  private GlyphQuadEntry[] glyphQuadEntries;
  private transient int[] ints;
  private int[] ints2;
  public int[] ints3;
  private GlyphAtlasPage[] glyphAtlasPages;
  public transient int capacity;
  private UtfStringView utfStringView;

  public UnicodeGlyphMetrics() {}

  public UnicodeGlyphMetrics(DataInputStream input) {
    try {
      DataInputStream input2 = input;
      UnicodeGlyphMetrics unicodeGlyphMetrics = this;
      this.index = input.readInt();
      this.count = input.readInt();
      this.size = input.readInt();
      this.length = input.readInt();
      this.capacity = (int) MathHelper.getDouble5((double) this.length / this.index);
      int length2 = input.readInt();
      this.glyphQuadEntries = new GlyphQuadEntry[length2];

      for (int glyphQuadEntryIndex = 0;
          glyphQuadEntryIndex < unicodeGlyphMetrics.glyphQuadEntries.length;
          glyphQuadEntryIndex++) {
        unicodeGlyphMetrics.glyphQuadEntries[glyphQuadEntryIndex] = new GlyphQuadEntry();
        unicodeGlyphMetrics.glyphQuadEntries[glyphQuadEntryIndex].index = input2.readInt();
        unicodeGlyphMetrics.glyphQuadEntries[glyphQuadEntryIndex].count = input2.readInt();
      }

      unicodeGlyphMetrics.ints = new int[unicodeGlyphMetrics.glyphQuadEntries.length + 1];

      for (int glyphQuadEntryIndex2 = 0;
          glyphQuadEntryIndex2 < unicodeGlyphMetrics.glyphQuadEntries.length;
          glyphQuadEntryIndex2++) {
        GlyphQuadEntry glyphQuadEntry;
        unicodeGlyphMetrics.ints[glyphQuadEntryIndex2 + 1] =
            unicodeGlyphMetrics.ints[glyphQuadEntryIndex2]
                + (glyphQuadEntry = unicodeGlyphMetrics.glyphQuadEntries[glyphQuadEntryIndex2])
                    .count
                - glyphQuadEntry.index
                + 1;
      }

      unicodeGlyphMetrics.ints2 = new int[input2.readInt()];

      for (int ints2Index = 0; ints2Index < unicodeGlyphMetrics.ints2.length; ints2Index++) {
        unicodeGlyphMetrics.ints2[ints2Index] = input2.readInt();
      }

      unicodeGlyphMetrics.ints3 = new int[input2.readInt()];

      for (int ints3Index = 0; ints3Index < unicodeGlyphMetrics.ints3.length; ints3Index++) {
        unicodeGlyphMetrics.ints3[ints3Index] = input2.readInt();
      }

      unicodeGlyphMetrics.glyphAtlasPages = new GlyphAtlasPage[input2.readInt()];

      for (int glyphAtlasPageIndex = 0;
          glyphAtlasPageIndex < unicodeGlyphMetrics.glyphAtlasPages.length;
          glyphAtlasPageIndex++) {
        unicodeGlyphMetrics.glyphAtlasPages[glyphAtlasPageIndex] = new GlyphAtlasPage();
        byte[] byteValues = new byte[input2.readShort()];
        input2.readFully(byteValues);
        unicodeGlyphMetrics.glyphAtlasPages[glyphAtlasPageIndex].protectedString =
            new ProtectedString(byteValues, Charset.forName("UTF-8"));

        for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
          byteValues[byteValueIndex] = 0;
        }

        unicodeGlyphMetrics.glyphAtlasPages[glyphAtlasPageIndex].index = input2.readInt();
        unicodeGlyphMetrics.glyphAtlasPages[glyphAtlasPageIndex].count = input2.readInt();
      }

      byte[] byteValues2 = new byte[input2.readInt()];
      input2.readFully(byteValues2);
      unicodeGlyphMetrics.utfStringView =
          new UtfStringView(GlyphKerningDecoder.getByteArray(byteValues2));
      UnsafeMemory.setByteArray(byteValues2);
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }

  public final boolean matchesInt(int intValue) {
    for (int glyphQuadEntryIndex = 0;
        glyphQuadEntryIndex < this.glyphQuadEntries.length;
        glyphQuadEntryIndex++) {
      GlyphQuadEntry glyphQuadEntry = this.glyphQuadEntries[glyphQuadEntryIndex];
      if ((intValue >= glyphQuadEntry.index && intValue <= glyphQuadEntry.count ? 1 : 0) != 0) {
        return true;
      }
    }

    return false;
  }

  public final int getInt(int intValue) {
    int intValue2 = 0;
    int difference = this.glyphQuadEntries.length - 1;

    while (intValue2 <= difference) {
      int glyphQuadEntryIndex = intValue2 + difference >>> 1;
      if (intValue < this.glyphQuadEntries[glyphQuadEntryIndex].index) {
        difference = glyphQuadEntryIndex - 1;
      } else {
        if (intValue <= this.glyphQuadEntries[glyphQuadEntryIndex].count) {
          return this.ints[glyphQuadEntryIndex]
              + (intValue - this.glyphQuadEntries[glyphQuadEntryIndex].index);
        }

        intValue2 = glyphQuadEntryIndex + 1;
      }
    }

    return -1;
  }

  public final int createInt(int intValue, int intValue2, int intValue3) {
    if ((intValue = this.getInt(intValue)) < 0) {
      return 0;
    } else {
      intValue = intValue << 2 | intValue2;
      return (int) MathHelper.getLong(this.utfStringView.getInt(intValue) * intValue3 / 10000.0);
    }
  }
}

package com.doomsdayclient.render.font;

import com.doomsdayclient.mc.effect.StatusEffectAppearance;
import com.doomsdayclient.mc.effect.StatusEffectConsumer;
import com.doomsdayclient.text.ProtectedString;

public final class UnicodeEffectColorSink implements StatusEffectConsumer {
  private final UnicodeFontRenderer unicodeFontRenderer;

  public float x;

  private UnicodeEffectColorSink(UnicodeFontRenderer unicodeFontRenderer2) {
    super();
    this.unicodeFontRenderer = unicodeFontRenderer2;
  }

  @Override
  public final void applyString(String text, StatusEffectAppearance statusEffectAppearance) {
    int length;
    if ((length = text.length()) != 0) {
      int intValue;
      byte fontGlyphQuadCacheIndex = (byte) ((intValue = statusEffectAppearance.getInt()) & 3);
      FontDescriptor fontDescriptor;
      int count =
          (fontDescriptor =
                  this.unicodeFontRenderer.fontDescriptor.appendInt(fontGlyphQuadCacheIndex))
              .count;
      ProtectedString protectedString = fontDescriptor.protectedString;
      int total = 0;

      while (total < length) {
        int intValue2;
        if ((intValue2 = text.codePointAt(total)) == 167 && total + 1 < text.length()) {
          int intValue3;
          if ((intValue3 = FontGlyphColorHelper.getInt(text.charAt(total + 1))) < 16) {
            intValue = statusEffectAppearance.getInt();
          } else if (intValue3 != 16) {
            if (intValue3 == 17) {
              intValue |= 1;
            } else if (intValue3 == 18) {
              intValue |= 8;
            } else if (intValue3 == 19) {
              intValue |= 4;
            } else if (intValue3 == 20) {
              intValue |= 2;
            } else if (intValue3 == 21) {
              intValue = statusEffectAppearance.getInt();
            }
          }

          fontGlyphQuadCacheIndex = (byte) (intValue & 3);
          total++;
        } else if (intValue2 < 65535) {
          int index = intValue2 / 256;
          int index2 = intValue2 % 256;
          if (this.unicodeFontRenderer.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] != null
              && this.unicodeFontRenderer.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index]
                  != null
              && this.unicodeFontRenderer
                      .fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2]
                  != null) {
            FontGlyphQuadCache fontGlyphQuadCache =
                this.unicodeFontRenderer
                    .fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2];
            this.x = this.x + fontGlyphQuadCache.codePoint;
          } else {
            this.x =
                this.x
                    + this.unicodeFontRenderer.fontFamily.createInt(
                        UnicodeFontRenderer.createProtectedString(
                            this.unicodeFontRenderer, protectedString, intValue2),
                        fontGlyphQuadCacheIndex,
                        count,
                        intValue2);
          }
        } else if (this.unicodeFontRenderer.objectArrayDeques[fontGlyphQuadCacheIndex] != null
            && this.unicodeFontRenderer.objectArrayDeques[fontGlyphQuadCacheIndex]
                    .getFontGlyphQuadCache(intValue2)
                != null) {
          FontGlyphQuadCache fontGlyphQuadCache2 =
              this.unicodeFontRenderer.objectArrayDeques[fontGlyphQuadCacheIndex]
                  .getFontGlyphQuadCache(intValue2);
          this.x = this.x + fontGlyphQuadCache2.codePoint;
        } else {
          this.x =
              this.x
                  + this.unicodeFontRenderer.fontFamily.createInt(
                      UnicodeFontRenderer.createProtectedString(
                          this.unicodeFontRenderer, protectedString, intValue2),
                      fontGlyphQuadCacheIndex,
                      count,
                      intValue2);
        }

        total += ProtectedString.findInt(intValue2);
      }
    }
  }

  public UnicodeEffectColorSink(UnicodeFontRenderer unicodeFontRenderer2, byte byteValue) {
    this(unicodeFontRenderer2);
  }
}

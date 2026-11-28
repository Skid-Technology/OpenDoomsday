package com.doomsdayclient.render.font;

import com.doomsdayclient.gui.atlas.AtlasTextureUploadTask;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.mc.effect.PotionEffectAccess;
import com.doomsdayclient.mc.effect.StatusEffectAppearance;
import com.doomsdayclient.mc.effect.StatusEffectConsumer;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.ObjectArrayDeque;
import com.doomsdayclient.util.collections.ObjectArrayRing;
import java.util.Iterator;

public class UnicodeFontRenderer extends AbstractFontRenderer implements StatusEffectConsumer {
  private static PackedColorUtil[] packedColorUtils = new PackedColorUtil[32];
  public final FontGlyphQuadCache[][][] fontGlyphQuadCaches = new FontGlyphQuadCache[4][][];
  public final ObjectArrayDeque[] objectArrayDeques = new ObjectArrayDeque[4];
  private FontGlyphQuadCache[] fontGlyphQuadCaches2 = new FontGlyphQuadCache[16];
  @Deprecated private char[][] chars = new char[4][65536];
  @Deprecated private int[] ints = new int[4];
  private FontGlyphQuadCache fontGlyphQuadCache;
  private char[] chars2 = new char[24];
  private static ProbeUtil probeUtil;
  private float x;
  private float y;
  private float z;
  private float width;
  private RenderHelper renderHelper;
  private boolean enabled;
  private float height = 0.0F;
  private float yaw = 0.0F;
  private UnicodeEffectColorSink unicodeEffectColorSink =
      new UnicodeEffectColorSink(this, (byte) 0);

  static {
    for (int packedColorUtilIndex = 0; packedColorUtilIndex < 32; packedColorUtilIndex++) {
      int product = (packedColorUtilIndex >> 3 & 1) * 85;
      int total = (packedColorUtilIndex >> 2 & 1) * 170 + product;
      int sum = (packedColorUtilIndex >> 1 & 1) * 170 + product;
      product = (packedColorUtilIndex & 1) * 170 + product;
      if (packedColorUtilIndex == 6) {
        total += 85;
      }

      if (packedColorUtilIndex >= 16) {
        total /= 4;
        sum /= 4;
        product /= 4;
      }

      packedColorUtils[packedColorUtilIndex] = new PackedColorUtil(total, sum, product);
    }

    probeUtil = new ProbeUtil();
  }

  public static UnicodeFontRenderer createUnicodeFontRendere(
      FontDescriptor fontDescriptor2, FontFamily fontFamily2, GlyphAtlas glyphAtlas2) {
    return new UnicodeFontRenderer(fontDescriptor2, fontFamily2, glyphAtlas2);
  }

  private UnicodeFontRenderer(
      FontDescriptor fontDescriptor2, FontFamily fontFamily2, GlyphAtlas glyphAtlas2) {
    super(fontDescriptor2, fontFamily2, glyphAtlas2);
  }

  public final void applyInt(int intValue, int intValue2, FontDescriptor fontDescriptor2) {
    this.matchesInt(intValue, intValue2, fontDescriptor2);
  }

  public final void applyInt(int fontGlyphQuadCaches2Index, FontDescriptor fontDescriptor2) {
    FontGlyphQuadCache fontGlyphQuadCache2;
    synchronized (this.fontGlyphQuadCaches2) {
      if (this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] != null) {
        return;
      }

      (fontGlyphQuadCache2 = new FontGlyphQuadCache()).glyph3 = ' ';
      this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] = fontGlyphQuadCache2;
    }

    try {
      this.createFontGlyphQuadCache(fontGlyphQuadCache2, 32, fontDescriptor2);
    } catch (Throwable exception) {
      if (super.fontDescriptor != fontDescriptor2) {
        synchronized (this.fontGlyphQuadCaches2) {
          this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] = null;
          super.glyphAtlas.matchesAtlasDrawQuad(fontGlyphQuadCache2);
        }
      }
    }
  }

  private FontGlyphQuadCache createFontGlyphQuadCache(
      FontGlyphQuadCache cachedGlyph2, int glyph3, FontDescriptor fontDescriptor2) {
    int separator = super.fontFamily.getInt(fontDescriptor2);
    TextureResourceHandle textureResourceHan;
    int count =
        (textureResourceHan =
                super.fontFamily.createTextureResourceHan(separator + separator, separator, 10))
            .getIndex();
    int count2 = textureResourceHan.getCount();
    byte[] bytes = (byte[]) textureResourceHan.getObject();

    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      bytes[byteIndex] = 0;
    }

    int codePoint = super.fontFamily.createInt(fontDescriptor2, glyph3);
    super.fontFamily.applyFontDescriptor(
        fontDescriptor2, glyph3, textureResourceHan, fontDescriptor2.count / 2, 0);
    int total = 0;
    int code = 0;
    int count3 = codePoint;
    int count4 = 0;

    for (int byteIndex2 = 0; byteIndex2 < bytes.length; byteIndex2++) {
      if (bytes[byteIndex2] != 0) {
        code = byteIndex2 / count;
        break;
      }
    }

    for (int byteIndex3 = bytes.length - 1; byteIndex3 >= 0; byteIndex3 += -1) {
      if (bytes[byteIndex3] != 0) {
        count4 = byteIndex3 / count + 1;
        break;
      }
    }

    boolean opaquePixelFound = false;
    for (int index = 0; (index < count) && !opaquePixelFound; index++) {
      for (int index2 = code; index2 < count4; index2++) {
        if (bytes[index2 * count + index] != 0) {
          total = index;
          opaquePixelFound = true;
          break;
        }
      }
    }

    boolean opaquePixelFound2 = false;
    for (int index3 = count - 1; (index3 > 0) && !opaquePixelFound2; index3 += -1) {
      for (int index4 = code; index4 < count4; index4++) {
        if (bytes[index4 * count + index3] != 0) {
          count3 = index3 + 1;
          opaquePixelFound2 = true;
          break;
        }
      }
    }

    total += -1;
    code += -1;
    count4++;
    count3++;
    if (total < 0) {
      total = 0;
    }

    if (code < 0) {
      code = 0;
    }

    if (count3 > count) {
      count3 = count;
    }

    if (count4 > count2) {
      count4 = count2;
    }

    separator = count3 - total;
    int glyph2 = count4 - code;
    GlyphAtlas glyphAtlas2 = super.glyphAtlas;
    FontGlyphQuadCache cachedGlyph = cachedGlyph2;
    AtlasTextureUploadTask atlasTextureUploadTask = () -> cachedGlyph;
    (cachedGlyph2 =
                (FontGlyphQuadCache)
                    glyphAtlas2.createAtlasDrawQuad(
                        bytes, total, code, count3, count4, count, atlasTextureUploadTask))
            .port =
        (short) (total - fontDescriptor2.count / 2);
    cachedGlyph2.code = (short) code;
    cachedGlyph2.codePoint = (char) codePoint;
    cachedGlyph2.separator = (char) separator;
    cachedGlyph2.glyph2 = (char) glyph2;
    cachedGlyph2.glyph3 = (char) glyph3;
    return cachedGlyph2;
  }

  private boolean matchesInt(int glyph3, int intValue, FontDescriptor fontDescriptor2) {
    FontDescriptor fontDescriptor3 = fontDescriptor2;
    byte fontGlyphQuadCacheIndex = (byte) (intValue & 3);
    if (glyph3 < 65535) {
      int index = glyph3 >> 8;
      int index2 = glyph3 & 0xFF;
      FontGlyphQuadCache fontGlyphQuadCache2;
      synchronized (this.fontGlyphQuadCaches) {
        if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] == null) {
          this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] = new FontGlyphQuadCache[256][];
        }

        (fontGlyphQuadCache2 = new FontGlyphQuadCache()).glyph3 = (char) glyph3;
        if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index] == null) {
          this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index] = new FontGlyphQuadCache[256];
        }

        if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2] != null) {
          return false;
        }

        if (!super.fontFamily.matchesFontDescriptor(fontDescriptor3, glyph3)
            && super.protectedStrings != null) {
          for (int protectedStringIndex = 0;
              protectedStringIndex < super.protectedStrings.length;
              protectedStringIndex++) {
            FontDescriptor fontDescriptor4 =
                new FontDescriptor(
                    super.protectedStrings[protectedStringIndex],
                    fontDescriptor3.index,
                    fontDescriptor3.count);
            if (super.fontFamily.matchesFontDescriptor(fontDescriptor4, glyph3)) {
              fontDescriptor3 = fontDescriptor4;
              break;
            }
          }
        }

        if (!super.fontFamily.matchesFontDescriptor(fontDescriptor3, glyph3)) {
          if (this.fontGlyphQuadCache != null) {
            this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2] =
                this.fontGlyphQuadCache;
            return false;
          }

          this.fontGlyphQuadCache = fontGlyphQuadCache2;
        }

        this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2] = fontGlyphQuadCache2;
      }

      if (super.fontDescriptor != fontDescriptor2) {
        synchronized (this.fontGlyphQuadCaches) {
          if (this.fontGlyphQuadCache == fontGlyphQuadCache2) {
            this.fontGlyphQuadCache = null;
          }

          this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2] = null;
          return false;
        }
      }

      try {
        this.createFontGlyphQuadCache(fontGlyphQuadCache2, glyph3, fontDescriptor3);
        this.chars[fontGlyphQuadCacheIndex][this.ints[fontGlyphQuadCacheIndex]++] = (char) glyph3;
      } catch (Throwable exception) {
        synchronized (this.fontGlyphQuadCaches) {
          this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2] = null;
        }
      }

      if (super.fontDescriptor != fontDescriptor2) {
        synchronized (this.fontGlyphQuadCaches) {
          if (this.fontGlyphQuadCache == fontGlyphQuadCache2) {
            this.fontGlyphQuadCache = null;
          }

          this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2] = null;
          super.glyphAtlas.matchesAtlasDrawQuad(fontGlyphQuadCache2);
          return false;
        }
      }
    } else {
      FontGlyphQuadCache fontGlyphQuadCache3;
      ObjectArrayDeque objectArrayDeque;
      synchronized (this.fontGlyphQuadCaches) {
        if ((objectArrayDeque = this.objectArrayDeques[fontGlyphQuadCacheIndex]) == null) {
          this.objectArrayDeques[fontGlyphQuadCacheIndex] = new ObjectArrayDeque((byte) 0);
          objectArrayDeque = this.objectArrayDeques[fontGlyphQuadCacheIndex];
        }

        (fontGlyphQuadCache3 = new FontGlyphQuadCache()).glyph3 = (char) glyph3;
        if (objectArrayDeque.getFontGlyphQuadCache(glyph3) != null) {
          return false;
        }

        if (!super.fontFamily.matchesFontDescriptor(fontDescriptor3, glyph3)
            && super.protectedStrings != null) {
          for (int protectedStringIndex2 = 0;
              protectedStringIndex2 < super.protectedStrings.length;
              protectedStringIndex2++) {
            FontDescriptor fontDescriptor5 =
                new FontDescriptor(
                    super.protectedStrings[protectedStringIndex2],
                    fontDescriptor3.index,
                    fontDescriptor3.count);
            if (super.fontFamily.matchesFontDescriptor(fontDescriptor5, glyph3)) {
              fontDescriptor3 = fontDescriptor5;
              break;
            }
          }
        }

        if (!super.fontFamily.matchesFontDescriptor(fontDescriptor3, glyph3)) {
          if (this.fontGlyphQuadCache != null) {
            objectArrayDeque.createFontGlyphQuadCache(glyph3, this.fontGlyphQuadCache);
            return false;
          }

          this.fontGlyphQuadCache = fontGlyphQuadCache3;
        }

        objectArrayDeque.createFontGlyphQuadCache(glyph3, fontGlyphQuadCache3);
      }

      if (super.fontDescriptor != fontDescriptor2) {
        synchronized (this.fontGlyphQuadCaches) {
          if (this.fontGlyphQuadCache == fontGlyphQuadCache3) {
            this.fontGlyphQuadCache = null;
          }

          objectArrayDeque.findFontGlyphQuadCache(glyph3);
          return false;
        }
      }

      try {
        this.createFontGlyphQuadCache(fontGlyphQuadCache3, glyph3, fontDescriptor3);
      } catch (Throwable exception2) {
        synchronized (this.fontGlyphQuadCaches) {
          objectArrayDeque.findFontGlyphQuadCache(glyph3);
        }
      }

      if (super.fontDescriptor != fontDescriptor2) {
        synchronized (this.fontGlyphQuadCaches) {
          if (this.fontGlyphQuadCache == fontGlyphQuadCache3) {
            this.fontGlyphQuadCache = null;
          }

          objectArrayDeque.findFontGlyphQuadCache(glyph3);
          super.glyphAtlas.matchesAtlasDrawQuad(fontGlyphQuadCache3);
          return false;
        }
      }
    }

    return true;
  }

  private FontGlyphQuadCache getFontGlyphQuadCache(int fontGlyphQuadCaches2Index) {
    if (this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] == null) {
      if (super.guiFontResourceCoordinator != null) {
        super.guiFontResourceCoordinator.setFontResourceTask(
            new UnicodeFontUploadTask(this, fontGlyphQuadCaches2Index, super.fontDescriptor));
      } else {
        this.applyInt(fontGlyphQuadCaches2Index, super.fontDescriptor);
      }
    }

    return this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index];
  }

  private FontGlyphQuadCache createFontGlyphQuadCache(int intValue, int fontGlyphQuadCacheIndex) {
    int fontGlyphQuadCacheIndex2 = intValue / 256;
    int fontGlyphQuadCacheIndex3 = intValue % 256;
    fontGlyphQuadCacheIndex &= 3;
    if (intValue < 65535) {
      FontGlyphQuadCache[][] fontGlyphQuadCaches3 =
          this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex];
      FontGlyphQuadCache[] fontGlyphQuadCaches4 = null;
      FontGlyphQuadCache fontGlyphQuadCache2 = null;
      if (fontGlyphQuadCaches3 != null) {
        fontGlyphQuadCaches4 = fontGlyphQuadCaches3[fontGlyphQuadCacheIndex2];
      }

      if (fontGlyphQuadCaches4 != null) {
        fontGlyphQuadCache2 = fontGlyphQuadCaches4[fontGlyphQuadCacheIndex3];
      }

      if (fontGlyphQuadCache2 == null) {
        if (super.guiFontResourceCoordinator != null) {
          super.guiFontResourceCoordinator.setFontResourceTask(
              new UnicodeFontInitTask(
                  this, intValue, fontGlyphQuadCacheIndex, super.fontDescriptor));
        } else {
          this.applyInt(intValue, fontGlyphQuadCacheIndex, super.fontDescriptor);
          FontGlyphQuadCache[] fontGlyphQuadCaches5;
          if ((fontGlyphQuadCaches3 = this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]) != null
              && (fontGlyphQuadCaches5 = fontGlyphQuadCaches3[fontGlyphQuadCacheIndex2]) != null) {
            fontGlyphQuadCache2 = fontGlyphQuadCaches5[fontGlyphQuadCacheIndex3];
          }
        }
      }

      return fontGlyphQuadCache2;
    } else {
      FontGlyphQuadCache fontGlyphQuadCache3 = null;
      ObjectArrayDeque objectArrayDeque;
      if ((objectArrayDeque = this.objectArrayDeques[fontGlyphQuadCacheIndex]) != null) {
        fontGlyphQuadCache3 = objectArrayDeque.getFontGlyphQuadCache(intValue);
      }

      if (fontGlyphQuadCache3 == null) {
        if (super.guiFontResourceCoordinator != null) {
          super.guiFontResourceCoordinator.setFontResourceTask(
              new UnicodeFontInitTask(
                  this, intValue, fontGlyphQuadCacheIndex, super.fontDescriptor));
        } else {
          this.applyInt(intValue, fontGlyphQuadCacheIndex, super.fontDescriptor);
          if (this.objectArrayDeques[fontGlyphQuadCacheIndex] != null) {
            fontGlyphQuadCache3 =
                this.objectArrayDeques[fontGlyphQuadCacheIndex].getFontGlyphQuadCache(intValue);
          }
        }
      }

      return fontGlyphQuadCache3;
    }
  }

  private char createChar(byte intIndex, int intValue) {
    int chars2Index = 0;

    for (int index = 0; index < this.ints[intIndex]; index++) {
      char character = this.chars[intIndex][index];
      if (this.createFontGlyphQuadCache(character, intIndex).codePoint == intValue) {
        this.chars2[chars2Index] = character;
        if (++chars2Index >= 24) {
          break;
        }
      }
    }

    if (24 > chars2Index) {
      FontDescriptor fontDescriptor2 = super.fontDescriptor.appendInt(intIndex);

      for (int index2 = 0; index2 < 65536; index2++) {
        if (super.fontFamily.createInt(fontDescriptor2, (char) index2) == intValue) {
          this.createFontGlyphQuadCache(index2, intIndex);
          this.chars2[chars2Index] = (char) index2;
        }

        if (chars2Index >= 24) {
          break;
        }
      }
    }

    return this.chars2[probeUtil.findInt(chars2Index)];
  }

  private int fromProtectedCharSeque(ProtectedCharSequence text) {
    if (text != null && text.getInt() != 0) {
      ProtectedString protectedString = super.fontDescriptor.protectedString;
      int index = super.fontDescriptor.index;
      int count = super.fontDescriptor.count;
      int total = 0;
      int total2 = 0;

      while (total2 < text.getInt()) {
        int intValue;
        if ((intValue = text.getInt(total2)) == 167 && total2 + 1 < text.getInt()) {
          int intValue2;
          if ((intValue2 = FontGlyphColorHelper.getInt(text.getChar(total2 + 1))) < 16) {
            index = super.fontDescriptor.index;
          } else if (intValue2 != 16) {
            if (intValue2 == 17) {
              index |= 1;
            } else if (intValue2 == 18) {
              index |= 8;
            } else if (intValue2 == 19) {
              index |= 4;
            } else if (intValue2 == 20) {
              index |= 2;
            } else if (intValue2 == 21) {
              index = super.fontDescriptor.index;
            }
          }

          total2++;
        } else {
          byte fontGlyphQuadCacheIndex = (byte) (index & 3);
          if (intValue < 65535) {
            int index2 = intValue / 256;
            int index3 = intValue % 256;
            if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] != null
                && this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index2] != null
                && this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index2][index3] != null) {
              FontGlyphQuadCache fontGlyphQuadCache2 =
                  this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index2][index3];
              total += fontGlyphQuadCache2.codePoint;
            } else {
              total +=
                  super.fontFamily.createInt(
                      this.createProtectedString(protectedString, intValue),
                      fontGlyphQuadCacheIndex,
                      count,
                      intValue);
            }
          } else if (this.objectArrayDeques[fontGlyphQuadCacheIndex] != null
              && this.objectArrayDeques[fontGlyphQuadCacheIndex].getFontGlyphQuadCache(intValue)
                  != null) {
            FontGlyphQuadCache fontGlyphQuadCache3 =
                this.objectArrayDeques[fontGlyphQuadCacheIndex].getFontGlyphQuadCache(intValue);
            total += fontGlyphQuadCache3.codePoint;
          } else {
            total +=
                super.fontFamily.createInt(
                    this.createProtectedString(protectedString, intValue),
                    fontGlyphQuadCacheIndex,
                    count,
                    intValue);
          }
        }

        total2 += ProtectedString.findInt(intValue);
      }

      return total;
    } else {
      return 0;
    }
  }

  private ProtectedString createProtectedString(ProtectedString text, int intValue) {
    if (super.protectedStrings != null
        && super.protectedStrings.length > 0
        && !super.fontFamily.matchesProtectedString(text, intValue)) {
      for (int protectedStringIndex = 0;
          protectedStringIndex < super.protectedStrings.length;
          protectedStringIndex++) {
        if (super.fontFamily.matchesProtectedString(
            super.protectedStrings[protectedStringIndex], intValue)) {
          return super.protectedStrings[protectedStringIndex];
        }
      }
    }

    return text;
  }

  @Override
  public final float getFloat(ProtectedCharSequence text) {
    return (float) (this.fromProtectedCharSeque(text) / this.getX());
  }

  @Override
  public final float getFloat() {
    return (float) (this.getInt() / this.getX());
  }

  @Override
  public final int getInt(ProtectedCharSequence text) {
    return this.fromProtectedCharSeque(text);
  }

  @Override
  public final int getInt() {
    return super.fontFamily.getInt(super.fontDescriptor);
  }

  @Override
  public final void setFontDescriptor(FontDescriptor fontDescriptor2) {
    if (!super.fontDescriptor.matchesFontDescriptor(fontDescriptor2)) {
      super.fontDescriptor = fontDescriptor2;
      this.update();
      this.isActive();
      if (super.guiFontResourceCoordinator != null) {
        super.guiFontResourceCoordinator.setAbstractFontRender(this);
        super.guiFontResourceCoordinator.setObject(this);
      }
    }
  }

  @Override
  public final void setProtectedStringArray(ProtectedString[] protectedStringArray) {
    super.setProtectedStringArray(protectedStringArray);
    byte byteValue = 0;
    synchronized (this.fontGlyphQuadCaches) {
      for (int fontGlyphQuadCacheIndex = 0;
          fontGlyphQuadCacheIndex < this.fontGlyphQuadCaches.length;
          fontGlyphQuadCacheIndex++) {
        if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] != null) {
          for (int index = 0;
              index < this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex].length;
              index++) {
            if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index] != null) {
              for (int index2 = 0;
                  index2 < this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index].length;
                  index2++) {
                int intValue = index << 8 & index2;
                if (!super.fontFamily.matchesFontDescriptor(super.fontDescriptor, intValue)) {
                  for (int protectedStringIndex = 0;
                      protectedStringIndex < protectedStringArray.length;
                      protectedStringIndex++) {
                    if (super.fontFamily.matchesProtectedString(
                        protectedStringArray[protectedStringIndex], intValue)) {
                      byteValue = 1;
                      break;
                    }
                  }
                }
              }
            }
          }
        }
      }

      for (int objectArrayDequeIndex = 0;
          objectArrayDequeIndex < this.objectArrayDeques.length;
          objectArrayDequeIndex++) {
        if (this.objectArrayDeques[objectArrayDequeIndex] != null) {
          Iterator iterator = this.objectArrayDeques[objectArrayDequeIndex].iterator();

          while (iterator.hasNext()) {
            int count = ((ObjectArrayRing) iterator.next()).getCount();
            if (!super.fontFamily.matchesFontDescriptor(super.fontDescriptor, count)) {
              for (int protectedStringIndex2 = 0;
                  protectedStringIndex2 < protectedStringArray.length;
                  protectedStringIndex2++) {
                if (super.fontFamily.matchesProtectedString(
                    protectedStringArray[protectedStringIndex2], count)) {
                  byteValue = 1;
                  break;
                }
              }
            }
          }
        }
      }

      if (byteValue != 0) {
        this.isActive();
        if (super.guiFontResourceCoordinator != null) {
          super.guiFontResourceCoordinator.setAbstractFontRender(this);
          super.guiFontResourceCoordinator.setObject(this);
        }
      }
    }
  }

  private FontGlyphQuadCache findFontGlyphQuadCache(int fontGlyphQuadCaches2Index) {
    if (this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] == null) {
      if (super.guiFontResourceCoordinator != null) {
        super.guiFontResourceCoordinator.setFontResourceTask(
            new UnicodeFontUploadTask(this, fontGlyphQuadCaches2Index, super.fontDescriptor));
      } else {
        this.applyInt(fontGlyphQuadCaches2Index, super.fontDescriptor);
      }
    }

    return this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index];
  }

  private boolean isActive() {
    this.fontGlyphQuadCache = null;

    for (int intIndex = 0; intIndex < this.ints.length; intIndex++) {
      this.ints[intIndex] = 0;
    }

    for (int fontGlyphQuadCacheIndex = 0;
        fontGlyphQuadCacheIndex < this.fontGlyphQuadCaches.length;
        fontGlyphQuadCacheIndex++) {
      if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] != null) {
        for (int index = 0;
            index < this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex].length;
            index++) {
          if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index] != null) {
            for (int index2 = 0;
                index2 < this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index].length;
                index2++) {
              super.glyphAtlas.matchesAtlasDrawQuad(
                  this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2]);
              this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex][index][index2] = null;
            }
          }
        }
      }
    }

    for (int objectArrayDequeIndex = 0;
        objectArrayDequeIndex < this.objectArrayDeques.length;
        objectArrayDequeIndex++) {
      if (this.objectArrayDeques[objectArrayDequeIndex] != null) {
        for (ObjectArrayRing objectArrayRing : this.objectArrayDeques[objectArrayDequeIndex]) {
          super.glyphAtlas.matchesAtlasDrawQuad(objectArrayRing.getFontGlyphQuadCache());
        }

        this.objectArrayDeques[objectArrayDequeIndex].update();
      }
    }

    super.textureResourceHandle.execute();

    for (int fontGlyphQuadCaches2Index = 0;
        fontGlyphQuadCaches2Index < this.fontGlyphQuadCaches2.length;
        fontGlyphQuadCaches2Index++) {
      if (FontDescriptor.matchesInt(fontGlyphQuadCaches2Index)
          || FontDescriptor.supportsInt(fontGlyphQuadCaches2Index)) {
        this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] = null;
      }
    }

    for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
      for (int charIndex2 = 0; charIndex2 < this.chars.length; charIndex2++) {
        this.chars[charIndex][charIndex2] = 0;
      }
    }

    for (int chars2Index = 0; chars2Index < this.chars2.length; chars2Index++) {
      this.chars2[chars2Index] = 0;
    }

    return false;
  }

  @Override
  public final boolean matchesChar(char character) {
    return super.fontFamily.matchesProtectedString(
        this.createProtectedString(super.fontDescriptor.protectedString, character), character);
  }

  @Override
  public final int getInt(char character) {
    int count = super.fontDescriptor.count;
    int index = super.fontDescriptor.index;
    return super.fontFamily.createInt(
        this.createProtectedString(super.fontDescriptor.protectedString, character),
        index,
        count,
        character);
  }

  @Override
  public final int getInt(int intValue) {
    int count = super.fontDescriptor.count;
    int index = super.fontDescriptor.index;
    return super.fontFamily.createInt(
        this.createProtectedString(super.fontDescriptor.protectedString, intValue),
        index,
        count,
        intValue);
  }

  @Override
  public final int findInt(ProtectedCharSequence text) {
    return this.fromProtectedCharSeque(text);
  }

  public final float getFloat(PotionEffectAccess potionEffectAccess) {
    this.unicodeEffectColorSink.x = 0.0F;
    potionEffectAccess.setStatusEffectConsum(this.unicodeEffectColorSink);
    return this.unicodeEffectColorSink.x;
  }

  public final float createFloat(
      RenderHelper renderHelper2,
      PotionEffectAccess potionEffectAccess,
      float z2,
      float width2,
      boolean enabled2,
      float floatValue) {
    float floatValue2 = this.getFloat(potionEffectAccess);
    this.x = floatValue / floatValue2;
    this.y = floatValue / floatValue2;
    this.z = z2;
    this.width = width2;
    this.enabled = enabled2;
    this.renderHelper = renderHelper2;
    potionEffectAccess.setStatusEffectConsum(this);
    return this.z;
  }

  @Override
  public final void applyString(String text, StatusEffectAppearance statusEffectAppearance) {
    int length;
    if ((length = text.length()) != 0) {
      int intValue;
      int intValue2 =
          (intValue = 0xFF000000 | statusEffectAppearance.index) & -16711936
              | (intValue & 0xFF) << 16
              | intValue >> 16 & 0xFF;
      int fontGlyphQuadCaches2Index = statusEffectAppearance.getInt();
      FontGlyphQuadCache fontGlyphQuadCache2 = null;
      boolean running = statusEffectAppearance.running;
      int size = intValue2;
      if (this.enabled) {
        size = packedColorUtils[31].size;
      }

      ProtectedString protectedString = super.fontDescriptor.protectedString;
      int count = super.fontDescriptor.count;
      byte byteValue = (byte) (fontGlyphQuadCaches2Index & 3);
      int total = 0;

      while (total < length) {
        int intValue3;
        if ((intValue3 = text.codePointAt(total)) == 167 && total + 1 < length) {
          int packedColorUtilIndex;
          if ((packedColorUtilIndex = FontGlyphColorHelper.getInt(text.charAt(total + 1))) < 16) {
            fontGlyphQuadCaches2Index = statusEffectAppearance.getInt();
            running = false;
          } else if (packedColorUtilIndex == 16) {
            fontGlyphQuadCaches2Index = statusEffectAppearance.getInt();
            running = true;
          } else if (packedColorUtilIndex == 17) {
            fontGlyphQuadCaches2Index |= 1;
          } else if (packedColorUtilIndex == 18) {
            fontGlyphQuadCaches2Index |= 8;
          } else if (packedColorUtilIndex == 19) {
            fontGlyphQuadCaches2Index |= 4;
          } else if (packedColorUtilIndex == 20) {
            fontGlyphQuadCaches2Index |= 2;
          } else if (packedColorUtilIndex == 21) {
            fontGlyphQuadCaches2Index = statusEffectAppearance.getInt();
            running = false;
          }

          if (fontGlyphQuadCache2 != this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index]
              || this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] == null) {
            this.height = this.yaw;
            this.yaw = this.z;
            if (fontGlyphQuadCache2 != null && this.height != this.yaw) {
              float sum = this.height + fontGlyphQuadCache2.port * this.x;
              float sum2 = this.width + fontGlyphQuadCache2.code * this.y;
              float yaw2 = this.yaw;
              float sum3 = sum2 + fontGlyphQuadCache2.glyph2 * this.y;
              float quotient = (fontGlyphQuadCache2.z - fontGlyphQuadCache2.x) / 4.0F;
              float sum4 = fontGlyphQuadCache2.x + quotient;
              float difference = fontGlyphQuadCache2.z - quotient;
              float width2 = fontGlyphQuadCache2.width;
              float y2 = fontGlyphQuadCache2.y;
              this.renderHelper.writeFloat(
                  sum, sum2, yaw2, sum3, sum4, y2, difference, width2, size);
            }

            fontGlyphQuadCache2 = this.findFontGlyphQuadCache(fontGlyphQuadCaches2Index);
          }

          byteValue = (byte) (fontGlyphQuadCaches2Index & 3);
          if (packedColorUtilIndex < 16) {
            if (this.enabled) {
              size = packedColorUtils[packedColorUtilIndex + 16].size;
            } else {
              size = packedColorUtils[packedColorUtilIndex].size;
            }
          }

          if (packedColorUtilIndex == 21) {
            size = intValue2;
          }

          total++;
        } else {
          if (running) {
            int intValue4 =
                super.fontFamily.createInt(
                    this.createProtectedString(protectedString, intValue3),
                    byteValue,
                    count,
                    intValue3);
            intValue3 = this.createChar(byteValue, intValue4);
          }

          FontGlyphQuadCache fontGlyphQuadCache3;
          if ((fontGlyphQuadCache3 = this.createFontGlyphQuadCache(intValue3, byteValue)) != null) {
            float sum5 = this.z + fontGlyphQuadCache3.port * this.x;
            float sum6 = this.width + fontGlyphQuadCache3.code * this.y;
            float sum7 = sum5 + fontGlyphQuadCache3.separator * this.x;
            float sum8 = sum6 + fontGlyphQuadCache3.glyph2 * this.y;
            float width3 = fontGlyphQuadCache3.width;
            float z2 = fontGlyphQuadCache3.z;
            float y3 = fontGlyphQuadCache3.y;
            float x2 = fontGlyphQuadCache3.x;
            this.renderHelper.writeFloat(sum5, sum6, sum7, sum8, x2, y3, z2, width3, size);
            this.z = this.z + fontGlyphQuadCache3.codePoint * this.x;
          } else {
            this.z =
                this.z
                    + super.fontFamily.createInt(
                            this.createProtectedString(protectedString, intValue3),
                            byteValue,
                            count,
                            intValue3)
                        * this.x;
          }
        }

        total += ProtectedString.findInt(intValue3);
      }

      if (fontGlyphQuadCache2 != null) {
        float sum9 = this.yaw + fontGlyphQuadCache2.port * this.x;
        float sum10 = this.width + fontGlyphQuadCache2.code * this.y;
        float z3 = this.z;
        float sum11 = sum10 + fontGlyphQuadCache2.glyph2 * this.y;
        float quotient2 = (fontGlyphQuadCache2.z - fontGlyphQuadCache2.x) / 4.0F;
        float sum12 = fontGlyphQuadCache2.x + quotient2;
        float difference2 = fontGlyphQuadCache2.z - quotient2;
        float width4 = fontGlyphQuadCache2.width;
        float y4 = fontGlyphQuadCache2.y;
        this.renderHelper.writeFloat(sum9, sum10, z3, sum11, sum12, y4, difference2, width4, size);
      }
    }
  }

  @Override
  public final float createFloat(
      RenderHelper renderHelper2,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float total,
      int intValue2) {
    float floatValue2 = total;
    total = floatValue;
    int intValue3 = intValue;
    ProtectedCharSequence text2 = text;
    RenderHelper renderHelper3 = renderHelper2;
    UnicodeFontRenderer unicodeFontRenderer = this;
    float floatValue3 = 0.0F;
    FontGlyphQuadCache fontGlyphQuadCache2 = null;
    int fontGlyphQuadCaches2Index = super.fontDescriptor.index;
    ProtectedString protectedString = super.fontDescriptor.protectedString;
    int count = super.fontDescriptor.count;
    int index = super.fontDescriptor.index;
    byte byteValue = 0;
    int size = intValue2;
    int total2 = 0;

    while (total2 < intValue3) {
      int intValue4;
      if ((intValue4 = text2.getInt(total2)) == 167 && total2 + 1 < intValue3) {
        int packedColorUtilIndex;
        if ((packedColorUtilIndex = FontGlyphColorHelper.getInt(text2.getChar(total2 + 1))) < 16) {
          fontGlyphQuadCaches2Index = index;
          byteValue = 0;
        } else if (packedColorUtilIndex == 16) {
          fontGlyphQuadCaches2Index = index;
          byteValue = 1;
        } else if (packedColorUtilIndex == 17) {
          fontGlyphQuadCaches2Index |= 1;
        } else if (packedColorUtilIndex == 18) {
          fontGlyphQuadCaches2Index |= 8;
        } else if (packedColorUtilIndex == 19) {
          fontGlyphQuadCaches2Index |= 4;
        } else if (packedColorUtilIndex == 20) {
          fontGlyphQuadCaches2Index |= 2;
        } else if (packedColorUtilIndex == 21) {
          fontGlyphQuadCaches2Index = index;
          byteValue = 0;
        }

        if (fontGlyphQuadCache2
                != unicodeFontRenderer.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index]
            || unicodeFontRenderer.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] == null) {
          float floatValue4 = floatValue3;
          floatValue3 = total;
          if (fontGlyphQuadCache2 != null && floatValue4 != total) {
            float sum = floatValue4 + fontGlyphQuadCache2.port;
            float sum2 = floatValue2 + fontGlyphQuadCache2.code;
            float sum3 = sum2 + fontGlyphQuadCache2.glyph2;
            float quotient = (fontGlyphQuadCache2.z - fontGlyphQuadCache2.x) / 4.0F;
            float sum4 = fontGlyphQuadCache2.x + quotient;
            float difference = fontGlyphQuadCache2.z - quotient;
            float width2 = fontGlyphQuadCache2.width;
            float y2 = fontGlyphQuadCache2.y;
            renderHelper3.writeFloat(sum, sum2, total, sum3, sum4, y2, difference, width2, size);
          }

          fontGlyphQuadCache2 =
              unicodeFontRenderer.getFontGlyphQuadCache(fontGlyphQuadCaches2Index);
        }

        if (packedColorUtilIndex < 16) {
          size = packedColorUtils[packedColorUtilIndex].size;
        }

        if (packedColorUtilIndex == 21) {
          size = packedColorUtils[15].size;
        }

        total2++;
      } else {
        byte byteValue2 = (byte) (fontGlyphQuadCaches2Index & 3);
        if (byteValue != 0) {
          int intValue5 =
              unicodeFontRenderer.fontFamily.createInt(
                  unicodeFontRenderer.createProtectedString(protectedString, intValue4),
                  byteValue2,
                  count,
                  intValue4);
          intValue4 = unicodeFontRenderer.createChar(byteValue2, intValue5);
        }

        FontGlyphQuadCache fontGlyphQuadCache3;
        if ((fontGlyphQuadCache3 =
                unicodeFontRenderer.createFontGlyphQuadCache(intValue4, byteValue2))
            != null) {
          float sum5 = total + fontGlyphQuadCache3.port;
          float sum6 = floatValue2 + fontGlyphQuadCache3.code;
          float sum7 = sum5 + fontGlyphQuadCache3.separator;
          float sum8 = sum6 + fontGlyphQuadCache3.glyph2;
          float width3 = fontGlyphQuadCache3.width;
          float z2 = fontGlyphQuadCache3.z;
          float y3 = fontGlyphQuadCache3.y;
          float x2 = fontGlyphQuadCache3.x;
          renderHelper3.writeFloat(sum5, sum6, sum7, sum8, x2, y3, z2, width3, size);
          total += fontGlyphQuadCache3.codePoint;
        } else {
          total +=
              unicodeFontRenderer.fontFamily.createInt(
                  unicodeFontRenderer.createProtectedString(protectedString, intValue4),
                  byteValue2,
                  count,
                  intValue4);
        }
      }

      total2 += ProtectedString.findInt(intValue4);
    }

    if (fontGlyphQuadCache2 != null) {
      float sum9 = floatValue3 + fontGlyphQuadCache2.port;
      float sum10 = floatValue2 + fontGlyphQuadCache2.code;
      float sum11 = sum10 + fontGlyphQuadCache2.glyph2;
      float quotient2 = (fontGlyphQuadCache2.z - fontGlyphQuadCache2.x) / 4.0F;
      float sum12 = fontGlyphQuadCache2.x + quotient2;
      float difference2 = fontGlyphQuadCache2.z - quotient2;
      float width4 = fontGlyphQuadCache2.width;
      float y4 = fontGlyphQuadCache2.y;
      renderHelper3.writeFloat(sum9, sum10, total, sum11, sum12, y4, difference2, width4, size);
    }

    return total;
  }

  @Override
  public final float createFloat(
      RenderHelper renderHelper2,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3) {
    return this.createFloat(
        renderHelper2,
        text,
        intValue,
        floatValue,
        floatValue2,
        intValue2,
        false,
        floatValue3,
        floatValue3);
  }

  @Override
  public final float computeFloat(
      RenderHelper renderHelper2,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3) {
    floatValue3 /= this.fromProtectedCharSeque(text);
    return this.createFloat(
        renderHelper2,
        text,
        intValue,
        floatValue,
        floatValue2,
        intValue2,
        false,
        floatValue3,
        floatValue3);
  }

  @Override
  public final float createFloat(
      RenderHelper renderHelper2,
      ProtectedString text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3,
      float floatValue4) {
    float quotient = floatValue3 / this.fromProtectedCharSeque(text);
    float quotient2 = floatValue4 / super.fontFamily.getInt(super.fontDescriptor);
    return this.createFloat(
        renderHelper2,
        text,
        intValue,
        floatValue,
        floatValue2,
        intValue2,
        false,
        quotient,
        quotient2);
  }

  public final float createFloat(
      RenderHelper renderHelper2,
      ProtectedCharSequence text,
      float floatValue,
      float floatValue2,
      int intValue,
      boolean flag,
      float floatValue3) {
    floatValue3 /= this.fromProtectedCharSeque(text);
    int intValue2 = text.getInt();
    return this.createFloat(
        renderHelper2,
        text,
        intValue2,
        floatValue,
        floatValue2,
        intValue,
        flag,
        floatValue3,
        floatValue3);
  }

  private float createFloat(
      RenderHelper renderHelper2,
      ProtectedCharSequence text,
      int intValue,
      float total,
      float floatValue,
      int intValue2,
      boolean flag,
      float floatValue2,
      float floatValue3) {
    float floatValue4 = 0.0F;
    FontGlyphQuadCache fontGlyphQuadCache2 = null;
    int fontGlyphQuadCaches2Index = super.fontDescriptor.index;
    ProtectedString protectedString = super.fontDescriptor.protectedString;
    int count = super.fontDescriptor.count;
    int index = super.fontDescriptor.index;
    byte byteValue = 0;
    int size = intValue2;
    if (flag) {
      size = packedColorUtils[31].size;
    }

    int total2 = 0;

    while (total2 < intValue) {
      int intValue3;
      if ((intValue3 = text.getInt(total2)) == 167 && total2 + 1 < intValue) {
        int packedColorUtilIndex;
        if ((packedColorUtilIndex = FontGlyphColorHelper.getInt(text.getChar(total2 + 1))) < 16) {
          fontGlyphQuadCaches2Index = index;
          byteValue = 0;
        } else if (packedColorUtilIndex == 16) {
          fontGlyphQuadCaches2Index = index;
          byteValue = 1;
        } else if (packedColorUtilIndex == 17) {
          fontGlyphQuadCaches2Index |= 1;
        } else if (packedColorUtilIndex == 18) {
          fontGlyphQuadCaches2Index |= 8;
        } else if (packedColorUtilIndex == 19) {
          fontGlyphQuadCaches2Index |= 4;
        } else if (packedColorUtilIndex == 20) {
          fontGlyphQuadCaches2Index |= 2;
        } else if (packedColorUtilIndex == 21) {
          fontGlyphQuadCaches2Index = index;
          byteValue = 0;
        }

        if (fontGlyphQuadCache2 != this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index]
            || this.fontGlyphQuadCaches2[fontGlyphQuadCaches2Index] == null) {
          float total3 = floatValue4;
          floatValue4 = total;
          if (fontGlyphQuadCache2 != null && total3 != total) {
            total3 += fontGlyphQuadCache2.port * floatValue2;
            float sum = floatValue + fontGlyphQuadCache2.code * floatValue3;
            float sum2 = sum + fontGlyphQuadCache2.glyph2 * floatValue3;
            float quotient = (fontGlyphQuadCache2.z - fontGlyphQuadCache2.x) / 4.0F;
            float sum3 = fontGlyphQuadCache2.x + quotient;
            float difference = fontGlyphQuadCache2.z - quotient;
            float width2 = fontGlyphQuadCache2.width;
            float y2 = fontGlyphQuadCache2.y;
            renderHelper2.writeFloat(total3, sum, total, sum2, sum3, y2, difference, width2, size);
          }

          fontGlyphQuadCache2 = this.getFontGlyphQuadCache(fontGlyphQuadCaches2Index);
        }

        if (packedColorUtilIndex < 16) {
          if (flag) {
            size = packedColorUtils[packedColorUtilIndex + 16].size;
          } else {
            size = packedColorUtils[packedColorUtilIndex].size;
          }
        }

        if (packedColorUtilIndex == 21) {
          if (flag) {
            size = packedColorUtils[31].size;
          } else {
            size = packedColorUtils[15].size;
          }
        }

        total2++;
      } else {
        byte byteValue2 = (byte) (fontGlyphQuadCaches2Index & 3);
        if (byteValue != 0) {
          int intValue4 =
              super.fontFamily.createInt(
                  this.createProtectedString(protectedString, intValue3),
                  byteValue2,
                  count,
                  intValue3);
          intValue3 = this.createChar(byteValue2, intValue4);
        }

        FontGlyphQuadCache fontGlyphQuadCache3;
        if ((fontGlyphQuadCache3 = this.createFontGlyphQuadCache(intValue3, byteValue2)) != null) {
          float sum4 = total + fontGlyphQuadCache3.port * floatValue2;
          float sum5 = floatValue + fontGlyphQuadCache3.code * floatValue3;
          float sum6 = sum4 + fontGlyphQuadCache3.separator * floatValue2;
          float sum7 = sum5 + fontGlyphQuadCache3.glyph2 * floatValue3;
          float width3 = fontGlyphQuadCache3.width;
          float z2 = fontGlyphQuadCache3.z;
          float y3 = fontGlyphQuadCache3.y;
          float x2 = fontGlyphQuadCache3.x;
          renderHelper2.writeFloat(sum4, sum5, sum6, sum7, x2, y3, z2, width3, size);
          total += fontGlyphQuadCache3.codePoint * floatValue2;
        } else {
          total +=
              super.fontFamily.createInt(
                      this.createProtectedString(protectedString, intValue3),
                      byteValue2,
                      count,
                      intValue3)
                  * floatValue2;
        }
      }

      total2 += ProtectedString.findInt(intValue3);
    }

    if (fontGlyphQuadCache2 != null) {
      float sum8 = floatValue4 + fontGlyphQuadCache2.port * floatValue2;
      float sum9 = floatValue + fontGlyphQuadCache2.code * floatValue3;
      float sum10 = sum9 + fontGlyphQuadCache2.glyph2 * floatValue3;
      float quotient2 = (fontGlyphQuadCache2.z - fontGlyphQuadCache2.x) / 4.0F;
      float sum11 = fontGlyphQuadCache2.x + quotient2;
      float difference2 = fontGlyphQuadCache2.z - quotient2;
      float width4 = fontGlyphQuadCache2.width;
      float y4 = fontGlyphQuadCache2.y;
      renderHelper2.writeFloat(sum8, sum9, total, sum10, sum11, y4, difference2, width4, size);
    }

    return total;
  }

  @Override
  public final void execute() {
    this.isActive();
  }

  @Override
  public final void setGuiFontResourceCoo(GuiFontResourceCoordinator guiFontResourceCoordinator2) {
    super.guiFontResourceCoordinator = guiFontResourceCoordinator2;
  }

  public final boolean isValid() {
    return (super.glyphAtlas.getLength() >= 0);
  }

  public final void setRenderHelper(RenderHelper renderHelper2) {
    renderHelper2.setInt(super.glyphAtlas.getLength());
  }

  public static ProtectedString createProtectedString(
      UnicodeFontRenderer unicodeFontRenderer, ProtectedString text, int intValue) {
    return unicodeFontRenderer.createProtectedString(text, intValue);
  }

  private static FontGlyphQuadCache getFontGlyphQuadCache(FontGlyphQuadCache fontGlyphQuadCache2) {
    return fontGlyphQuadCache2;
  }
}

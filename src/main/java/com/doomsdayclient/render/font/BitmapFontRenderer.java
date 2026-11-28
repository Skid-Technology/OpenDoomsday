package com.doomsdayclient.render.font;

import com.doomsdayclient.gui.atlas.AtlasTextureUploadTask;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.ObjectArrayDeque;
import com.doomsdayclient.util.collections.ObjectArrayRing;
import java.util.Iterator;

public class BitmapFontRenderer extends AbstractFontRenderer {
  private FontGlyphQuadCache[] fontGlyphQuadCaches = new FontGlyphQuadCache[65536];
  private ObjectArrayDeque objectArrayDeque = new ObjectArrayDeque((byte) 0);
  private int index;
  private FontGlyphQuadCache fontGlyphQuadCache;

  public static BitmapFontRenderer createBitmapFontRenderer(
      FontDescriptor fontDescriptor2, FontFamily fontFamily2, GlyphAtlas glyphAtlas2) {
    return new BitmapFontRenderer(fontDescriptor2, fontFamily2, glyphAtlas2);
  }

  private BitmapFontRenderer(
      FontDescriptor fontDescriptor2, FontFamily fontFamily2, GlyphAtlas glyphAtlas2) {
    super(fontDescriptor2, fontFamily2, glyphAtlas2);
  }

  public final void applyProtectedCharSeque(
      ProtectedCharSequence text, FontDescriptor fontDescriptor2) {
    int total = 0;
    int intValue = text.getInt();

    while (total < intValue) {
      int intValue2 = text.getInt(total);
      int intValue3 = super.fontFamily.getInt(fontDescriptor2);
      this.matchesInt(
          intValue2,
          super.fontFamily.createTextureResourceHan(intValue3 + intValue3, intValue3, 10),
          fontDescriptor2);
      total += ProtectedString.findInt(intValue2);
    }
  }

  private boolean matchesInt(
      int glyph3, TextureResourceHandle textureResourceHandle2, FontDescriptor fontDescriptor2) {
    FontDescriptor fontDescriptor3 = fontDescriptor2;
    if (super.fontDescriptor != fontDescriptor2) {
      return false;
    } else {
      FontGlyphQuadCache fontGlyphQuadCache2;
      synchronized (this.fontGlyphQuadCaches) {
        if (glyph3 < 65535) {
          if (this.fontGlyphQuadCaches[glyph3] != null) {
            return false;
          }
        } else if (this.objectArrayDeque.getFontGlyphQuadCache(glyph3) != null) {
          return false;
        }

        (fontGlyphQuadCache2 = new FontGlyphQuadCache()).glyph3 = (char) glyph3;
        if (glyph3 < 65535) {
          this.fontGlyphQuadCaches[glyph3] = fontGlyphQuadCache2;
        } else {
          this.objectArrayDeque.createFontGlyphQuadCache(glyph3, fontGlyphQuadCache2);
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
            if (glyph3 < 65535) {
              this.fontGlyphQuadCaches[glyph3] = this.fontGlyphQuadCache;
            } else {
              this.objectArrayDeque.createFontGlyphQuadCache(glyph3, fontGlyphQuadCache2);
            }

            return false;
          }

          this.fontGlyphQuadCache = fontGlyphQuadCache2;
        }
      }

      byte[] bytes = (byte[]) textureResourceHandle2.getObject();
      int count = textureResourceHandle2.getIndex();
      int count2 = textureResourceHandle2.getCount();

      for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
        bytes[byteIndex] = 0;
      }

      int codePoint = super.fontFamily.createInt(fontDescriptor3, glyph3);

      try {
        super.fontFamily.applyFontDescriptor(
            fontDescriptor3, glyph3, textureResourceHandle2, fontDescriptor3.count / 2, 0);
      } catch (Throwable exception) {
        synchronized (this.fontGlyphQuadCaches) {
          if (glyph3 < 65535) {
            this.fontGlyphQuadCaches[glyph3] = null;
          } else {
            this.objectArrayDeque.findFontGlyphQuadCache(glyph3);
          }
        }

        ClientLog.applyThrowable(exception);
        return false;
      }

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
      for (int index2 = 0; (index2 < count) && !opaquePixelFound; index2++) {
        for (int index3 = code; index3 < count4; index3++) {
          if (bytes[index3 * count + index2] != 0) {
            total = index2;
            opaquePixelFound = true;
            break;
          }
        }
      }

      boolean opaquePixelFound2 = false;
      for (int index4 = count - 1; (index4 > 0) && !opaquePixelFound2; index4 += -1) {
        for (int index5 = code; index5 < count4; index5++) {
          if (bytes[index5 * count + index4] != 0) {
            count3 = index4 + 1;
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

      int separator = count3 - total;
      int glyph2 = count4 - code;
      fontGlyphQuadCache2.port = (short) (total - fontDescriptor3.count / 2);
      fontGlyphQuadCache2.code = (short) code;
      fontGlyphQuadCache2.codePoint = (char) codePoint;
      fontGlyphQuadCache2.glyph2 = (char) glyph2;
      fontGlyphQuadCache2.separator = (char) separator;
      fontGlyphQuadCache2.glyph3 = (char) glyph3;
      if (super.fontDescriptor != fontDescriptor2) {
        synchronized (this.fontGlyphQuadCaches) {
          if (this.fontGlyphQuadCache == fontGlyphQuadCache2) {
            this.fontGlyphQuadCache = null;
          }

          if (glyph3 < 65535) {
            this.fontGlyphQuadCaches[glyph3] = null;
          } else {
            this.objectArrayDeque.findFontGlyphQuadCache(glyph3);
          }

          return false;
        }
      } else {
        GlyphAtlas glyphAtlas2 = super.glyphAtlas;
        FontGlyphQuadCache cachedGlyph = fontGlyphQuadCache2;
        AtlasTextureUploadTask atlasTextureUploadTask = () -> cachedGlyph;
        FontGlyphQuadCache atlasDrawQuad =
            (FontGlyphQuadCache)
                glyphAtlas2.createAtlasDrawQuad(
                    bytes, total, code, count3, count4, count, atlasTextureUploadTask);
        if (super.fontDescriptor != fontDescriptor2) {
          synchronized (this.fontGlyphQuadCaches) {
            if (this.fontGlyphQuadCache == fontGlyphQuadCache2) {
              this.fontGlyphQuadCache = null;
            }

            if (glyph3 < 65535) {
              this.fontGlyphQuadCaches[glyph3] = null;
            } else {
              this.objectArrayDeque.findFontGlyphQuadCache(glyph3);
            }

            super.glyphAtlas.matchesAtlasDrawQuad(atlasDrawQuad);
            return false;
          }
        } else {
          return true;
        }
      }
    }
  }

  private FontGlyphQuadCache createFontGlyphQuadCache(
      int fontGlyphQuadCacheIndex, ProtectedCharSequence text) {
    FontGlyphQuadCache fontGlyphQuadCache2;
    if ((fontGlyphQuadCache2 =
            fontGlyphQuadCacheIndex < 65535
                ? this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]
                : this.objectArrayDeque.getFontGlyphQuadCache(fontGlyphQuadCacheIndex))
        == null) {
      FontDescriptor fontDescriptor2 = super.fontDescriptor;
      if (super.guiFontResourceCoordinator != null) {
        super.guiFontResourceCoordinator.setFontResourceTask(
            new GlyphTextureUploadTask(this, text, super.fontDescriptor));
      } else {
        this.applyProtectedCharSeque(text, fontDescriptor2);
      }

      fontGlyphQuadCache2 =
          fontGlyphQuadCacheIndex < 65535
              ? this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]
              : this.objectArrayDeque.getFontGlyphQuadCache(fontGlyphQuadCacheIndex);
    }

    return fontGlyphQuadCache2;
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

  private int fromProtectedCharSeque(ProtectedCharSequence text) {
    if (text != null && text.getInt() != 0) {
      int total = 0;
      int total2 = 0;
      int intValue = text.getInt();

      while (total2 < intValue) {
        FontGlyphQuadCache fontGlyphQuadCache2;
        int fontGlyphQuadCacheIndex;
        if ((fontGlyphQuadCache2 =
                (fontGlyphQuadCacheIndex = text.getInt(total2)) < 65535
                    ? this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]
                    : this.objectArrayDeque.getFontGlyphQuadCache(fontGlyphQuadCacheIndex))
            == null) {
          total += this.getInt(fontGlyphQuadCacheIndex);
        } else {
          total += fontGlyphQuadCache2.codePoint;
        }

        total2 += ProtectedString.findInt(fontGlyphQuadCacheIndex);
      }

      return total;
    } else {
      return 0;
    }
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
  public final int findInt(ProtectedCharSequence text) {
    if (text != null && text.getInt() != 0) {
      int total = 0;
      int total2 = 0;
      int intValue = text.getInt();

      while (total2 < intValue) {
        FontGlyphQuadCache fontGlyphQuadCache2;
        int fontGlyphQuadCacheIndex;
        if ((fontGlyphQuadCache2 =
                (fontGlyphQuadCacheIndex = text.getInt(total2)) < 65535
                    ? this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]
                    : this.objectArrayDeque.getFontGlyphQuadCache(fontGlyphQuadCacheIndex))
            == null) {
          if (total2 == intValue - 1) {
            FontGlyphQuadCache fontGlyphQuadCache3;
            total +=
                (fontGlyphQuadCache3 =
                            fontGlyphQuadCacheIndex < 65535
                                ? this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]
                                : this.objectArrayDeque.getFontGlyphQuadCache(
                                    fontGlyphQuadCacheIndex))
                        == null
                    ? this.getInt(fontGlyphQuadCacheIndex)
                    : fontGlyphQuadCache3.separator;
          } else {
            total += this.getInt(fontGlyphQuadCacheIndex);
          }
        } else if (total2 == intValue - 1) {
          total += fontGlyphQuadCache2.separator;
        } else {
          total += fontGlyphQuadCache2.codePoint;
        }

        total2 += ProtectedString.findInt(fontGlyphQuadCacheIndex);
      }

      return total;
    } else {
      return 0;
    }
  }

  @Override
  public final int getInt() {
    return super.fontFamily.getInt(super.fontDescriptor);
  }

  @Override
  public final int getInt(ProtectedStringBuilder builder) {
    char glyph2 = 0;
    if (builder != null && builder.getInt() != 0) {
      int total = 0;
      int intValue = builder.getInt();

      while (total < intValue) {
        FontGlyphQuadCache fontGlyphQuadCache2;
        int fontGlyphQuadCacheIndex;
        if ((fontGlyphQuadCache2 =
                    (fontGlyphQuadCacheIndex = builder.getInt(total)) < 65535
                        ? this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]
                        : this.objectArrayDeque.getFontGlyphQuadCache(fontGlyphQuadCacheIndex))
                != null
            && fontGlyphQuadCache2.glyph2 > glyph2) {
          glyph2 = fontGlyphQuadCache2.glyph2;
        }

        total += ProtectedString.findInt(fontGlyphQuadCacheIndex);
      }

      return glyph2;
    } else {
      return 0;
    }
  }

  @Override
  public final boolean matchesChar(char character) {
    if (super.fontFamily.matchesFontDescriptor(super.fontDescriptor, character)) {
      return true;
    } else {
      if (super.protectedStrings != null) {
        for (int protectedStringIndex = 0;
            protectedStringIndex < super.protectedStrings.length;
            protectedStringIndex++) {
          FontDescriptor fontDescriptor2 =
              new FontDescriptor(
                  super.protectedStrings[protectedStringIndex],
                  super.fontDescriptor.index,
                  super.fontDescriptor.count);
          if (super.fontFamily.matchesFontDescriptor(fontDescriptor2, character)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public final int getInt(char character) {
    if (super.protectedStrings == null) {
      return super.fontFamily.createInt(super.fontDescriptor, character);
    } else {
      if (!super.fontFamily.matchesFontDescriptor(super.fontDescriptor, character)) {
        for (int protectedStringIndex = 0;
            protectedStringIndex < super.protectedStrings.length;
            protectedStringIndex++) {
          if (super.fontFamily.matchesProtectedString(
              super.protectedStrings[protectedStringIndex], character)) {
            return super.fontFamily.createInt(
                super.protectedStrings[protectedStringIndex],
                super.fontDescriptor.index,
                super.fontDescriptor.count,
                character);
          }
        }
      }

      return super.fontFamily.createInt(super.fontDescriptor, character);
    }
  }

  @Override
  public final int getInt(int intValue) {
    if (super.protectedStrings == null) {
      return super.fontFamily.createInt(super.fontDescriptor, intValue);
    } else {
      if (!super.fontFamily.matchesFontDescriptor(super.fontDescriptor, intValue)) {
        for (int protectedStringIndex = 0;
            protectedStringIndex < super.protectedStrings.length;
            protectedStringIndex++) {
          if (super.fontFamily.matchesProtectedString(
              super.protectedStrings[protectedStringIndex], intValue)) {
            return super.fontFamily.createInt(
                super.protectedStrings[protectedStringIndex],
                super.fontDescriptor.index,
                super.fontDescriptor.count,
                intValue);
          }
        }
      }

      return super.fontFamily.createInt(super.fontDescriptor, intValue);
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
        if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] != null
            && !super.fontFamily.matchesFontDescriptor(
                super.fontDescriptor, fontGlyphQuadCacheIndex)) {
          for (int protectedStringIndex = 0;
              protectedStringIndex < protectedStringArray.length;
              protectedStringIndex++) {
            if (super.fontFamily.matchesProtectedString(
                protectedStringArray[protectedStringIndex], fontGlyphQuadCacheIndex)) {
              byteValue = 1;
              break;
            }
          }
        }
      }

      Iterator iterator = this.objectArrayDeque.iterator();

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

      if (byteValue != 0) {
        this.isActive();
        if (super.guiFontResourceCoordinator != null) {
          super.guiFontResourceCoordinator.setAbstractFontRender(this);
          super.guiFontResourceCoordinator.setObject(this);
        }
      }
    }
  }

  private boolean isActive() {
    this.fontGlyphQuadCache = null;
    this.index = 0;
    synchronized (this.fontGlyphQuadCaches) {
      for (int fontGlyphQuadCacheIndex = 0;
          fontGlyphQuadCacheIndex < this.fontGlyphQuadCaches.length;
          fontGlyphQuadCacheIndex++) {
        if (this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] != null) {
          super.glyphAtlas.matchesAtlasDrawQuad(this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex]);
          this.fontGlyphQuadCaches[fontGlyphQuadCacheIndex] = null;
        }
      }

      for (ObjectArrayRing objectArrayRing : this.objectArrayDeque) {
        super.glyphAtlas.matchesAtlasDrawQuad(objectArrayRing.getFontGlyphQuadCache());
      }

      this.objectArrayDeque.update();
    }

    super.textureResourceHandle.execute();
    return false;
  }

  @Override
  public final float createFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      int intValue,
      float total,
      float floatValue,
      int intValue2) {
    int total2 = 0;

    while (total2 < intValue) {
      int intValue3 = text.getInt(total2);
      FontGlyphQuadCache fontGlyphQuadCache2;
      if ((fontGlyphQuadCache2 = this.createFontGlyphQuadCache(intValue3, text)) != null) {
        float sum = total + fontGlyphQuadCache2.port;
        float sum2 = floatValue + fontGlyphQuadCache2.code;
        float sum3 = sum + fontGlyphQuadCache2.separator;
        float sum4 = sum2 + fontGlyphQuadCache2.glyph2;
        float width = fontGlyphQuadCache2.width;
        float z = fontGlyphQuadCache2.z;
        float y = fontGlyphQuadCache2.y;
        float x = fontGlyphQuadCache2.x;
        renderHelper.writeFloat(sum, sum2, sum3, sum4, x, y, z, width, intValue2);
        total += fontGlyphQuadCache2.codePoint;
      } else {
        total += this.getInt(intValue3);
      }

      total2 += ProtectedString.findInt(intValue3);
    }

    return total;
  }

  @Override
  public final float computeFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3) {
    floatValue3 /= this.fromProtectedCharSeque(text);
    return this.createFloat(
        renderHelper, text, intValue, floatValue, floatValue2, intValue2, floatValue3, floatValue3);
  }

  @Override
  public final float createFloat(
      RenderHelper renderHelper,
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
        renderHelper,
        (ProtectedCharSequence) text,
        intValue,
        floatValue,
        floatValue2,
        intValue2,
        quotient,
        quotient2);
  }

  @Override
  public final float createFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3) {
    return this.createFloat(
        renderHelper, text, intValue, floatValue, floatValue2, intValue2, floatValue3, floatValue3);
  }

  private float createFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      int intValue,
      float total,
      float floatValue,
      int intValue2,
      float floatValue2,
      float floatValue3) {
    int total2 = 0;

    while (total2 < intValue) {
      int intValue3 = text.getInt(total2);
      FontGlyphQuadCache fontGlyphQuadCache2;
      if ((fontGlyphQuadCache2 = this.createFontGlyphQuadCache(intValue3, text)) != null) {
        float sum = total + fontGlyphQuadCache2.port * floatValue2;
        float sum2 = floatValue + fontGlyphQuadCache2.code * floatValue3;
        float sum3 = sum + fontGlyphQuadCache2.separator * floatValue2;
        float sum4 = sum2 + fontGlyphQuadCache2.glyph2 * floatValue3;
        float width = fontGlyphQuadCache2.width;
        float z = fontGlyphQuadCache2.z;
        float y = fontGlyphQuadCache2.y;
        float x = fontGlyphQuadCache2.x;
        renderHelper.writeFloat(sum, sum2, sum3, sum4, x, y, z, width, intValue2);
        total += fontGlyphQuadCache2.codePoint * floatValue2;
      } else {
        total += this.getInt(intValue3) * floatValue2;
      }

      total2 += ProtectedString.findInt(intValue3);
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

  private static FontGlyphQuadCache getFontGlyphQuadCache(FontGlyphQuadCache fontGlyphQuadCache2) {
    return fontGlyphQuadCache2;
  }
}

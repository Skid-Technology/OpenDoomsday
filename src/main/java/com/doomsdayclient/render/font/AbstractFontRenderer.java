package com.doomsdayclient.render.font;

import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.component.FontSizeObserver;
import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public abstract class AbstractFontRenderer implements FontSizeObserver {
  public GuiFontResourceCoordinator guiFontResourceCoordinator;
  public volatile FontDescriptor fontDescriptor;
  public volatile ProtectedString[] protectedStrings;
  public TextureResourceHandle textureResourceHandle;
  private double x = 1.0;
  public FontFamily fontFamily;
  public final GlyphAtlas glyphAtlas;
  private int index;
  private int count = 10;
  private FastArrayList fastArrayList = new FastArrayList(20);

  public AbstractFontRenderer(
      FontDescriptor fontDescriptor2, FontFamily fontFamily2, GlyphAtlas glyphAtlas2) {
    this.fontDescriptor = fontDescriptor2;
    this.index = fontDescriptor2.count;
    this.fontFamily = fontFamily2;
    this.glyphAtlas = glyphAtlas2;
    this.update();
    this.applyDouble(1.0);
  }

  public final void update() {
    int intValue;
    if ((intValue = this.fontFamily.getInt(this.fontDescriptor)) < 2) {
      intValue = 2;
    }

    this.textureResourceHandle =
        this.fontFamily.createTextureResourceHan(intValue + intValue, intValue, 10);
  }

  public final FontDescriptor getFontDescriptor() {
    return this.fontDescriptor;
  }

  public void setProtectedStringArray(ProtectedString[] protectedStringArray) {
    if (protectedStringArray != null && protectedStringArray.length != 0) {
      int length = 0;

      for (int protectedStringIndex = 0;
          protectedStringIndex < protectedStringArray.length;
          protectedStringIndex++) {
        if (protectedStringArray[protectedStringIndex] != null) {
          length++;
        }
      }

      this.protectedStrings = new ProtectedString[length];
      int protectedStringIndex2 = 0;

      for (int index2 = 0;
          protectedStringIndex2 < protectedStringArray.length;
          protectedStringIndex2++) {
        if (protectedStringArray[protectedStringIndex2] != null) {
          this.protectedStrings[index2++] = protectedStringArray[protectedStringIndex2];
        }
      }
    } else {
      this.protectedStrings = null;
    }
  }

  public final void applyFontDescriptor(FontDescriptor fontDescriptor2) {
    this.index = fontDescriptor2.count;
    if (this.x != 1.0) {
      fontDescriptor2 =
          fontDescriptor2.appendFloat(
              MathHelper.computeFloat(this.count, (float) (this.index * this.x)));
    }

    this.setFontDescriptor(fontDescriptor2);
  }

  public int getInt(ProtectedStringBuilder builder) {
    return this.getInt();
  }

  public abstract void setFontDescriptor(FontDescriptor fontDescriptor2);

  public final float createFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      float floatValue,
      float floatValue2,
      int intValue) {
    int intValue2 = text.getInt();
    return this.createFloat(renderHelper, text, intValue2, floatValue, floatValue2, intValue);
  }

  public abstract float createFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3);

  public final float createFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      float floatValue,
      float floatValue2,
      int intValue,
      float floatValue3) {
    int intValue2 = text.getInt();
    return this.createFloat(
        renderHelper, text, intValue2, floatValue, floatValue2, intValue, floatValue3);
  }

  public abstract float computeFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3);

  public abstract float createFloat(
      RenderHelper renderHelper,
      ProtectedString text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2,
      float floatValue3,
      float floatValue4);

  public abstract float createFloat(
      RenderHelper renderHelper,
      ProtectedCharSequence text,
      int intValue,
      float floatValue,
      float floatValue2,
      int intValue2);

  private void applyDouble(double x2) {
    this.x = x2;

    for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
      double doubleValue;
      if ((doubleValue = ((FontMetricsCallback) this.fastArrayList.getObject(index2)).x - x2)
              > -0.001
          && doubleValue < 0.001) {
        return;
      }
    }

    this.fastArrayList.matchesObject(new FontMetricsCallback(x2, this.fontDescriptor.count));
  }

  @Override
  public final double getX() {
    return this.x;
  }

  @Override
  public final void setDouble(double doubleValue) {
    this.applyDouble(doubleValue);
    this.setFontDescriptor(
        this.fontDescriptor.appendFloat(
            MathHelper.computeFloat(this.count, (float) (this.index * doubleValue))));
  }

  public final GlyphAtlas getGlyphAtlas() {
    return this.glyphAtlas;
  }
}

package com.doomsdayclient.render.font;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.CustomFontTextureHandle;
import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.text.ProtectedString;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;

public final class AwtFontAtlasBuilder extends FontFamily {
  private ProtectedString protectedString;
  private Font font;
  private HashMap hashMap = new HashMap();
  private HashMap hashMap2 = new HashMap();
  private final Graphics2D graphics2D =
      new CustomFontTextureHandle(1, 1, 2).getBufferedImage().createGraphics();

  private FontMetrics getFontMetrics(FontDescriptor fontDescriptor) {
    FontMetrics fontMetrics;
    if ((fontMetrics = (FontMetrics) this.hashMap.get(fontDescriptor)) == null) {
      fontMetrics = this.graphics2D.getFontMetrics(getFont(fontDescriptor));
      this.hashMap.put(fontDescriptor, fontMetrics);
    }

    return fontMetrics;
  }

  public AwtFontAtlasBuilder(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    this.font = new Font(new ProtectedString(protectedString2).readString(), 0, 12);
  }

  @Override
  public final int getInt(FontDescriptor fontDescriptor) {
    return this.getFontMetrics(fontDescriptor).getHeight();
  }

  @Override
  public final int createInt(FontDescriptor fontDescriptor, int intValue) {
    return this.getFontMetrics(fontDescriptor).charWidth(intValue);
  }

  @Override
  public final boolean matchesProtectedString(ProtectedString text, int intValue) {
    if (text.getInt() == 0) {
      return false;
    } else {
      Font font2;
      if ((font2 = (Font) this.hashMap2.get(text)) == null) {
        font2 = new Font(text.readString(), 0, 20);
      }

      return font2.canDisplay(intValue);
    }
  }

  @Override
  public final int createInt(ProtectedString text, int intValue, int intValue2, int intValue3) {
    return this.createInt(new FontDescriptor(text, intValue, intValue2), intValue3);
  }

  private static Font getFont(FontDescriptor fontDescriptor) {
    if (fontDescriptor.getObject() == null) {
      Map attributes;
      (attributes =
              new Font(
                      new ProtectedString(fontDescriptor.protectedString).readString(),
                      0,
                      fontDescriptor.count)
                  .getAttributes())
          .put(
              TextAttribute.WEIGHT,
              fontDescriptor.isActive() ? TextAttribute.WEIGHT_BOLD : TextAttribute.WEIGHT_REGULAR);
      attributes.put(
          TextAttribute.POSTURE,
          fontDescriptor.isValid() ? TextAttribute.POSTURE_OBLIQUE : TextAttribute.POSTURE_REGULAR);
      attributes.put(
          TextAttribute.UNDERLINE, fontDescriptor.isReady() ? TextAttribute.UNDERLINE_ON : -1);
      attributes.put(
          TextAttribute.STRIKETHROUGH,
          fontDescriptor.isSupported() ? TextAttribute.STRIKETHROUGH_ON : false);
      Font font2 = new Font(attributes);
      fontDescriptor.setObject(font2);
    }

    return (Font) fontDescriptor.getObject();
  }

  @Override
  public final void applyFontDescriptor(
      FontDescriptor fontDescriptor,
      int intValue,
      TextureResourceHandle textureResourceHandle,
      int intValue2,
      int intValue3) {
    ClickGuiTheme clickGuiTheme = ClickGuiTheme.CLICK_GUI_THEME;
    Graphics2D graphics2D2;
    (graphics2D2 = (Graphics2D) textureResourceHandle.readObject())
        .setRenderingHint(
            RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    graphics2D2.setRenderingHint(
        RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    graphics2D2.setFont(getFont(fontDescriptor));
    if (clickGuiTheme.readObject() == null) {
      Color color =
          new Color(
              clickGuiTheme.getX(),
              clickGuiTheme.getY(),
              clickGuiTheme.getZ(),
              clickGuiTheme.getWidth());
      clickGuiTheme.setObject(color);
    }

    graphics2D2.setColor((Color) clickGuiTheme.readObject());
    Font font2 = (Font) fontDescriptor.getObject();
    graphics2D2.drawString(
        new String(new int[] {intValue}, 0, 1),
        intValue2,
        intValue3 + graphics2D2.getFontMetrics().getAscent());
  }

  @Override
  public final boolean matchesFontDescriptor(FontDescriptor fontDescriptor, int intValue) {
    return fontDescriptor.protectedString.matchesProtectedCharSeque(this.protectedString)
        ? this.font.canDisplay(intValue)
        : getFont(fontDescriptor).canDisplay(intValue);
  }

  @Override
  public final void execute() {}

  @Override
  public final TextureResourceHandle createTextureResourceHan(
      int intValue, int intValue2, int intValue3) {
    return new CustomFontTextureHandle(intValue, intValue2, intValue3);
  }
}

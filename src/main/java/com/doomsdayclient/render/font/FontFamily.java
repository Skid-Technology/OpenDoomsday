package com.doomsdayclient.render.font;

import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.text.ProtectedString;

public abstract class FontFamily {
  public abstract int getInt(FontDescriptor fontDescriptor);

  public abstract boolean matchesProtectedString(ProtectedString text, int intValue);

  public abstract boolean matchesFontDescriptor(FontDescriptor fontDescriptor, int intValue);

  public abstract int createInt(FontDescriptor fontDescriptor, int intValue);

  public abstract int createInt(ProtectedString text, int intValue, int intValue2, int intValue3);

  public abstract void applyFontDescriptor(
      FontDescriptor fontDescriptor,
      int intValue,
      TextureResourceHandle textureResourceHandle,
      int intValue2,
      int intValue3);

  public abstract void execute();

  public abstract TextureResourceHandle createTextureResourceHan(
      int intValue, int intValue2, int intValue3);
}

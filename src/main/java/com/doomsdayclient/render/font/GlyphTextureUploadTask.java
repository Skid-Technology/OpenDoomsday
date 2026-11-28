package com.doomsdayclient.render.font;

import com.doomsdayclient.jvm.FontResourceTask;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;

public final class GlyphTextureUploadTask extends FontResourceTask {
  private BitmapFontRenderer bitmapFontRenderer;
  private ProtectedString protectedString;
  private FontDescriptor fontDescriptor;

  public GlyphTextureUploadTask(
      BitmapFontRenderer bitmapFontRenderer2,
      ProtectedCharSequence text,
      FontDescriptor fontDescriptor2) {
    super(bitmapFontRenderer2);
    this.bitmapFontRenderer = bitmapFontRenderer2;
    this.protectedString = new ProtectedString(text);
    this.fontDescriptor = fontDescriptor2;
  }

  @Override
  public final void execute() {
    this.bitmapFontRenderer.applyProtectedCharSeque(this.protectedString, this.fontDescriptor);
  }

  @Override
  public final int hashCode() {
    return (31 + (this.protectedString == null ? 0 : this.protectedString.hashCode())) * 31
        + (this.bitmapFontRenderer == null ? 0 : this.bitmapFontRenderer.hashCode());
  }

  @Override
  public final boolean equals(Object obj) {
    if (this == obj) {
      return true;
    } else if (obj == null) {
      return false;
    } else if (this.getClass() != obj.getClass()) {
      return false;
    } else {
      GlyphTextureUploadTask other = (GlyphTextureUploadTask) obj;
      if (this.protectedString == null) {
        if (other.protectedString != null) {
          return false;
        }
      } else if (!this.protectedString.equals(other.protectedString)) {
        return false;
      }

      if (this.bitmapFontRenderer == null) {
        if (other.bitmapFontRenderer != null) {
          return false;
        }
      } else if (!this.bitmapFontRenderer.equals(other.bitmapFontRenderer)) {
        return false;
      }

      return true;
    }
  }
}

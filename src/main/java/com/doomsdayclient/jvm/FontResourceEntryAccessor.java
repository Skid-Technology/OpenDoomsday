package com.doomsdayclient.jvm;

import com.doomsdayclient.render.font.DynamicFontRenderer;

public final class FontResourceEntryAccessor extends FontResourceTask {
  private DynamicFontRenderer dynamicFontRenderer;

  public FontResourceEntryAccessor(DynamicFontRenderer dynamicFontRenderer2) {
    super(dynamicFontRenderer2);
    this.dynamicFontRenderer = dynamicFontRenderer2;
  }

  @Override
  public final void execute() {
    this.dynamicFontRenderer.update();
  }

  @Override
  public final int hashCode() {
    return 31 + (this.dynamicFontRenderer == null ? 0 : this.dynamicFontRenderer.hashCode());
  }

  @Override
  public final boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      FontResourceEntryAccessor other = (FontResourceEntryAccessor) other2;
      if (this.dynamicFontRenderer == null) {
        if (other.dynamicFontRenderer != null) {
          return false;
        }
      } else if (!this.dynamicFontRenderer.equals(other.dynamicFontRenderer)) {
        return false;
      }

      return true;
    }
  }
}

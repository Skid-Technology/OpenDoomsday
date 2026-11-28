package com.doomsdayclient.jvm;

import com.doomsdayclient.render.font.DynamicFontRenderer;

public final class FontResourceEntryProvider extends FontResourceTask {
  private DynamicFontRenderer dynamicFontRenderer;
  private int index;
  private int count;
  private int size;

  public FontResourceEntryProvider(DynamicFontRenderer dynamicFontRenderer2, int count2) {
    super(dynamicFontRenderer2);
    this.dynamicFontRenderer = dynamicFontRenderer2;
    this.index = 500;
    this.count = count2;
    this.size = 3;
  }

  @Override
  public final void execute() {
    this.dynamicFontRenderer.applyInt(this.index, this.count, this.size);
  }

  @Override
  public final int hashCode() {
    return (((31 + this.index) * 31 + this.count) * 31 + this.size) * 31
        + (this.dynamicFontRenderer == null ? 0 : this.dynamicFontRenderer.hashCode());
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
      FontResourceEntryProvider other = (FontResourceEntryProvider) other2;
      if (this.index != other.index) {
        return false;
      } else if (this.count != other.count) {
        return false;
      } else if (this.size != other.size) {
        return false;
      } else {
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
}

package com.doomsdayclient.jvm;

import com.doomsdayclient.render.font.DynamicFontRenderer;

public final class FontResourceEntry extends FontResourceTask {
  private DynamicFontRenderer dynamicFontRenderer;
  private int index;
  private int count;
  private int size;
  private int length;

  public FontResourceEntry(
      DynamicFontRenderer dynamicFontRenderer2, int index2, int count2, int size2, int length2) {
    super(dynamicFontRenderer2);
    this.dynamicFontRenderer = dynamicFontRenderer2;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.length = length2;
  }

  @Override
  public final void execute() {
    this.dynamicFontRenderer.applyInt(this.index, this.count, this.size, this.length);
  }

  @Override
  public final int hashCode() {
    return ((((31 + this.index) * 31 + this.count) * 31 + this.size) * 31 + this.length) * 31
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
      FontResourceEntry other = (FontResourceEntry) other2;
      if (this.index != other.index) {
        return false;
      } else if (this.count != other.count) {
        return false;
      } else if (this.size != other.size) {
        return false;
      } else if (this.length != other.length) {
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

package com.doomsdayclient.render.font;

import com.doomsdayclient.jvm.FontResourceTask;

public final class ScaledFontTextureTask extends FontResourceTask {
  private ScaledFontRenderer scaledFontRenderer;
  private int index;
  private int count;
  private int size;
  private int length;

  public ScaledFontTextureTask(
      ScaledFontRenderer scaledFontRenderer2, int index2, int count2, int size2, int length2) {
    super(scaledFontRenderer2);
    this.scaledFontRenderer = scaledFontRenderer2;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.length = length2;
  }

  @Override
  public final void execute() {
    this.scaledFontRenderer.applyInt(this.index, this.count, this.size, this.length);
  }

  @Override
  public final int hashCode() {
    return ((((31 + this.index) * 31 + this.count) * 31 + this.size) * 31 + this.length) * 31
        + (this.scaledFontRenderer == null ? 0 : this.scaledFontRenderer.hashCode());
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
      ScaledFontTextureTask other = (ScaledFontTextureTask) obj;
      if (this.index != other.index) {
        return false;
      } else if (this.count != other.count) {
        return false;
      } else if (this.size != other.size) {
        return false;
      } else if (this.length != other.length) {
        return false;
      } else {
        if (this.scaledFontRenderer == null) {
          if (other.scaledFontRenderer != null) {
            return false;
          }
        } else if (!this.scaledFontRenderer.equals(other.scaledFontRenderer)) {
          return false;
        }

        return true;
      }
    }
  }
}

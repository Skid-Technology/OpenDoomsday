package com.doomsdayclient.render.font;

import com.doomsdayclient.jvm.FontResourceTask;

public final class UnicodeFontUploadTask extends FontResourceTask {
  private UnicodeFontRenderer unicodeFontRenderer;
  private int index;
  private FontDescriptor fontDescriptor;

  public UnicodeFontUploadTask(
      UnicodeFontRenderer unicodeFontRenderer2, int index2, FontDescriptor fontDescriptor2) {
    super(unicodeFontRenderer2);
    this.unicodeFontRenderer = unicodeFontRenderer2;
    this.index = index2;
    this.fontDescriptor = fontDescriptor2;
  }

  @Override
  public final void execute() {
    this.unicodeFontRenderer.applyInt(this.index, this.fontDescriptor);
  }

  @Override
  public final int hashCode() {
    return (31 + (this.unicodeFontRenderer == null ? 0 : this.unicodeFontRenderer.hashCode())) * 31
        + this.index;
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
      UnicodeFontUploadTask other = (UnicodeFontUploadTask) obj;
      if (this.unicodeFontRenderer == null) {
        if (other.unicodeFontRenderer != null) {
          return false;
        }
      } else if (!this.unicodeFontRenderer.equals(other.unicodeFontRenderer)) {
        return false;
      }

      return !(this.index != other.index);
    }
  }
}

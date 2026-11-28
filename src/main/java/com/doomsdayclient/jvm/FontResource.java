package com.doomsdayclient.jvm;

import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.render.UiItemRenderer;

public final class FontResource extends FontResourceTask {
  private UiItemRenderer uiItemRenderer;
  private int[] ints;
  private AtlasDrawQuadAdapter atlasDrawQuadAdapter;
  private AtlasDrawQuadAdapter atlasDrawQuadAdapter2;
  private int index;
  private int count;
  private int size;
  private int length;
  private float x;

  public FontResource(
      UiItemRenderer uiItemRenderer2,
      int[] ints2,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter3,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter22,
      int index2,
      int count2,
      int size2,
      int length2,
      float x2) {
    super(uiItemRenderer2);
    this.uiItemRenderer = uiItemRenderer2;
    this.ints = ints2;
    this.atlasDrawQuadAdapter = atlasDrawQuadAdapter3;
    this.atlasDrawQuadAdapter2 = atlasDrawQuadAdapter22;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.length = length2;
    this.x = x2;
  }

  public FontResource(
      UiItemRenderer uiItemRenderer2,
      int[] integers,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter3,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter4,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    this(
        uiItemRenderer2,
        integers,
        atlasDrawQuadAdapter3,
        atlasDrawQuadAdapter4,
        intValue,
        intValue2,
        intValue3,
        intValue4,
        0.0F);
  }

  @Override
  public final void execute() {
    float x2 = this.x;
    int size2 = this.size;
    int count2 = this.count;
    int index2 = this.index;
    AtlasDrawQuadAdapter atlasDrawQuadAdapter22 = this.atlasDrawQuadAdapter2;
    AtlasDrawQuadAdapter atlasDrawQuadAdapter3 = this.atlasDrawQuadAdapter;
    int[] ints2 = this.ints;
    this.uiItemRenderer.applyIntArray(
        ints2, atlasDrawQuadAdapter3, atlasDrawQuadAdapter22, index2, count2, size2, x2);
  }

  @Override
  public final int hashCode() {
    return (((((31 + (this.atlasDrawQuadAdapter == null ? 0 : this.atlasDrawQuadAdapter.hashCode()))
                                            * 31
                                        + this.count)
                                    * 31
                                + this.index)
                            * 31
                        + this.size)
                    * 31
                + this.length)
            * 31
        + (this.atlasDrawQuadAdapter2 == null ? 0 : this.atlasDrawQuadAdapter2.hashCode());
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
      FontResource other = (FontResource) other2;
      if (this.atlasDrawQuadAdapter == null) {
        if (other.atlasDrawQuadAdapter != null) {
          return false;
        }
      } else if (!this.atlasDrawQuadAdapter.equals(other.atlasDrawQuadAdapter)) {
        return false;
      }

      if (this.count != other.count) {
        return false;
      } else if (this.index != other.index) {
        return false;
      } else if (this.size != other.size) {
        return false;
      } else if (this.length != other.length) {
        return false;
      } else if (this.x != other.x) {
        return false;
      } else {
        if (this.atlasDrawQuadAdapter2 == null) {
          if (other.atlasDrawQuadAdapter2 != null) {
            return false;
          }
        } else if (!this.atlasDrawQuadAdapter2.equals(other.atlasDrawQuadAdapter2)) {
          return false;
        }

        return true;
      }
    }
  }
}

package com.doomsdayclient.gui.component;

import com.doomsdayclient.util.math.MathHelper;

public final class ContextPopupMenu extends PopupMenuOverlay {
  private float x = 300.0F;
  private float y = 20.0F;
  private float z = 1.0F;

  public ContextPopupMenu(int intValue) {
    super(intValue);
  }

  @Override
  public final float getFloat(float floatValue) {
    float index2 = super.index;
    float z2 = this.z;
    float y2 = this.y;
    float x2 = this.x;
    floatValue *= index2 / 1000.0F;
    index2 = (float) MathHelper.getDouble7(x2 / z2);
    if ((x2 = y2 / (2.0F * (float) MathHelper.getDouble7(x2 * z2))) < 1.0F) {
      z2 =
          (float)
              MathHelper.findDouble(
                  y2 = index2 * (float) MathHelper.getDouble7(1.0F - x2 * x2), x2 * index2);
      return 1.0F
          - (float)
              (MathHelper.getDouble11(-x2 * index2 * floatValue)
                  * MathHelper.getDouble13(y2 * floatValue + z2)
                  / MathHelper.getDouble13(z2));
    } else if (x2 > 1.0F) {
      y2 = -index2 * (x2 - (float) MathHelper.getDouble7(x2 * x2 - 1.0F));
      z2 = -index2 * (x2 + (float) MathHelper.getDouble7(x2 * x2 - 1.0F));
      return 1.0F
          - (float)
              ((y2 * MathHelper.getDouble11(z2 * floatValue)
                      - z2 * MathHelper.getDouble11(y2 * floatValue))
                  / (y2 - z2));
    } else {
      return 1.0F
          - (float) ((1.0F + index2 * floatValue) * MathHelper.getDouble11(-index2 * floatValue));
    }
  }
}

package com.doomsdayclient.gui.component;

import com.doomsdayclient.util.math.MathHelper;

public abstract class SliderValueFormatter {
  public static int createInt(float floatValue, float floatValue2, float floatValue3) {
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    if (floatValue2 == 0.0F) {
      intValue = intValue2 = intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
    } else {
      float selector;
      float floatValue4 =
          selector = (floatValue - (float) MathHelper.getDouble4(floatValue)) * 6.0F;
      float difference = floatValue4 - (float) MathHelper.getDouble4(floatValue4);
      float product = floatValue3 * (1.0F - floatValue2);
      float product2 = floatValue3 * (1.0F - floatValue2 * difference);
      floatValue2 = floatValue3 * (1.0F - floatValue2 * (1.0F - difference));
      switch ((int) selector) {
        case 0:
          intValue = (int) (floatValue3 * 255.0F + 0.5F);
          intValue2 = (int) (floatValue2 * 255.0F + 0.5F);
          intValue3 = (int) (product * 255.0F + 0.5F);
          break;
        case 1:
          intValue = (int) (product2 * 255.0F + 0.5F);
          intValue2 = (int) (floatValue3 * 255.0F + 0.5F);
          intValue3 = (int) (product * 255.0F + 0.5F);
          break;
        case 2:
          intValue = (int) (product * 255.0F + 0.5F);
          intValue2 = (int) (floatValue3 * 255.0F + 0.5F);
          intValue3 = (int) (floatValue2 * 255.0F + 0.5F);
          break;
        case 3:
          intValue = (int) (product * 255.0F + 0.5F);
          intValue2 = (int) (product2 * 255.0F + 0.5F);
          intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
          break;
        case 4:
          intValue = (int) (floatValue2 * 255.0F + 0.5F);
          intValue2 = (int) (product * 255.0F + 0.5F);
          intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
          break;
        case 5:
          intValue = (int) (floatValue3 * 255.0F + 0.5F);
          intValue2 = (int) (product * 255.0F + 0.5F);
          intValue3 = (int) (product2 * 255.0F + 0.5F);
      }
    }

    return intValue3 << 16 | intValue2 << 8 | intValue;
  }
}

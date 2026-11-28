package com.doomsdayclient.render;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.util.math.MathHelper;
import org.lwjgl.opengl.GL11;

public class GlStateGuard1_15 {
  public static int index = 0;
  public static int count = 1;
  private static int size = 2;

  static {
    MathHelper.getDouble7(MathHelper.getDouble7(2.0));
  }

  public final void render(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    GlStateGuard.render(floatValue5);
    GL11.glBegin(1);
    GL11.glVertex2f(floatValue, floatValue2);
    GL11.glVertex2f(floatValue3, floatValue4);
    GL11.glEnd();
  }

  public final void setInt(int intValue) {
    if (intValue == 0) {
      GlStateGuard.draw(3553);
    } else {
      if (intValue == count || intValue == size) {
        GlStateGuard.render(3553);
      }
    }
  }

  public final void render(float floatValue) {
    GL11.glRotatef(floatValue, 0.0F, 0.0F, -1.0F);
  }

  public final void render(ClickGuiTheme clickGuiTheme) {
    float product = clickGuiTheme.getX() * 0.7F;
    float product2 = clickGuiTheme.getY() * 0.7F;
    float product3 = clickGuiTheme.getZ() * 0.7F;
    GL11.glColor4f(product, product2, product3, clickGuiTheme.getWidth());
  }

  public final void draw(ClickGuiTheme clickGuiTheme) {
    float product = clickGuiTheme.getX() * 1.5F;
    float product2 = clickGuiTheme.getY() * 1.5F;
    float product3 = clickGuiTheme.getZ() * 1.5F;
    GL11.glColor4f(product, product2, product3, clickGuiTheme.getWidth());
  }

  public final void render(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    GL11.glColor4f(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public final void draw(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    GL11.glBegin(7);
    GL11.glVertex2f(floatValue, floatValue4);
    GL11.glVertex2f(floatValue3, floatValue4);
    GL11.glVertex2f(floatValue3, floatValue2);
    GL11.glVertex2f(floatValue, floatValue2);
    GL11.glEnd();
  }

  public final void render(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10) {
    GL11.glBegin(7);
    GL11.glColor4f(floatValue8, floatValue9, floatValue10, 1.0F);
    GL11.glVertex2f(floatValue, floatValue2);
    GL11.glColor4f(floatValue5, floatValue6, floatValue7, 1.0F);
    GL11.glVertex2f(floatValue, floatValue4);
    GL11.glColor4f(floatValue5, floatValue6, floatValue7, 1.0F);
    GL11.glVertex2f(floatValue3, floatValue4);
    GL11.glColor4f(floatValue8, floatValue9, floatValue10, 1.0F);
    GL11.glVertex2f(floatValue3, floatValue2);
    GL11.glEnd();
  }

  public final void render(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10,
      float floatValue11) {
    GL11.glBegin(7);
    GL11.glColor4f(floatValue5, floatValue6, floatValue7, floatValue8);
    GL11.glVertex2f(floatValue, floatValue2);
    GL11.glVertex2f(floatValue, floatValue4);
    GL11.glColor4f(floatValue9, floatValue10, floatValue11, 1.0F);
    GL11.glVertex2f(floatValue3, floatValue4);
    GL11.glVertex2f(floatValue3, floatValue2);
    GL11.glEnd();
  }

  public final void render(float floatValue, float floatValue2) {
    double quotient = 6.2831852 / 12.0;
    float floatValue3 = (float) MathHelper.getDouble14(0.5235987666666667);
    float floatValue4 = (float) MathHelper.getDouble13(0.5235987666666667);
    float floatValue5 = 0.0F;
    float floatValue6 = -2.0F;
    GL11.glBegin(2);

    for (int index2 = 0; index2 < 12; index2++) {
      GL11.glVertex2f(floatValue + floatValue5, floatValue2 + floatValue6);
      float floatValue7 = floatValue5;
      floatValue5 = floatValue3 * floatValue5 - floatValue4 * floatValue6;
      floatValue6 = floatValue4 * floatValue7 + floatValue3 * floatValue6;
    }

    GL11.glEnd();
  }

  public final void render(int count2, float floatValue, float floatValue2, float floatValue3) {
    double doubleValue;
    float floatValue4 = (float) MathHelper.getDouble14(doubleValue = -6.2831852 / count2);
    float floatValue5 = (float) MathHelper.getDouble13(doubleValue);
    float floatValue6 = 0.0F;
    floatValue3 = -floatValue3;
    GL11.glBegin(6);
    GL11.glVertex2f(floatValue, floatValue2);

    for (int index2 = 0; index2 <= count2; index2++) {
      GL11.glVertex2f(floatValue + floatValue6, floatValue2 + floatValue3);
      float floatValue7 = floatValue6;
      floatValue6 = floatValue4 * floatValue6 - floatValue5 * floatValue3;
      floatValue3 = floatValue5 * floatValue7 + floatValue4 * floatValue3;
    }

    GL11.glEnd();
  }

  public final void render(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    floatValue5 = floatValue6 - floatValue5;
    int count2 =
        (int)
                (MathHelper.getDouble7(
                        MathHelper.getDouble7(
                            floatValue3 * floatValue3 + floatValue4 * floatValue4))
                    * (floatValue5 * 0.008726646259971648))
            + 1;
    double doubleValue;
    floatValue5 =
        (float) MathHelper.getDouble14(doubleValue = (-Math.PI / 180.0) * floatValue5 / count2);
    float floatValue7 = (float) MathHelper.getDouble13(doubleValue);
    float floatValue8 = (float) MathHelper.getDouble13(MathHelper.createDouble(floatValue6));
    floatValue6 = (float) MathHelper.getDouble14(MathHelper.createDouble(180.0F - floatValue6));
    GL11.glBegin(6);
    GL11.glVertex2f(floatValue, floatValue2);

    for (int index2 = 0; index2 <= count2; index2++) {
      GL11.glVertex2f(
          floatValue + floatValue8 * floatValue3, floatValue2 + floatValue6 * floatValue4);
      float floatValue9 = floatValue8;
      floatValue8 = floatValue5 * floatValue8 - floatValue7 * floatValue6;
      floatValue6 = floatValue7 * floatValue9 + floatValue5 * floatValue6;
    }

    GL11.glEnd();
  }
}

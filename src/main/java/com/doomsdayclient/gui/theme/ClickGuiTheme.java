package com.doomsdayclient.gui.theme;

import com.doomsdayclient.gui.component.SliderChangeListenerEntry;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.math.MathHelper;
import java.nio.FloatBuffer;
import org.lwjgl.opengl.GL11;

public class ClickGuiTheme {
  public static final ClickGuiTheme CLICK_GUI_THEME = new ClickGuiTheme(1.0F, 1.0F, 1.0F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME2 = new ClickGuiTheme(1.0F, 0.0F, 0.0F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME3 = new ClickGuiTheme(0.0F, 1.0F, 0.0F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME4 = new ClickGuiTheme(0.0F, 0.0F, 0.0F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME5 = new ClickGuiTheme(0.5F, 0.5F, 0.5F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME6 = new ClickGuiTheme(0.0F, 1.0F, 1.0F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME7 = new ClickGuiTheme(0.0F, 1.0F, 1.0F, 0.5F);
  public static final ClickGuiTheme CLICK_GUI_THEME8 = new ClickGuiTheme(0.2F, 0.2F, 0.2F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME9 = new ClickGuiTheme(0.3F, 0.3F, 0.3F, 1.0F);
  public static final ClickGuiTheme CLICK_GUI_THEME10 = new ClickGuiTheme(255, 200, 0, 255);
  public static final int INDEX = CLICK_GUI_THEME9.getInt7();
  private float x;
  private float y;
  private float z;
  private float width = 1.0F;
  private Object object;

  static {
    new ClickGuiTheme(0, 0, 0, 0);
    new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.0F);
    new ClickGuiTheme(1.0F, 1.0F, 0.0F, 1.0F);
    new ClickGuiTheme(0.0F, 0.0F, 1.0F, 1.0F);
    new ClickGuiTheme(0.7F, 0.7F, 0.7F, 1.0F);
    new ClickGuiTheme(255, 175, 175, 255);
    new ClickGuiTheme(255, 0, 255, 255);
  }

  public ClickGuiTheme(ClickGuiTheme clickGuiTheme) {
    this.x = clickGuiTheme.x;
    this.y = clickGuiTheme.y;
    this.z = clickGuiTheme.z;
    this.width = clickGuiTheme.width;
  }

  public ClickGuiTheme(FloatBuffer buffer) {
    this.x = buffer.get();
    this.y = buffer.get();
    this.z = buffer.get();
    this.width = buffer.get();
  }

  public void setClickGuiTheme(ClickGuiTheme clickGuiTheme) {
    this.width = clickGuiTheme.width;
    this.x = clickGuiTheme.x;
    this.y = clickGuiTheme.y;
    this.z = clickGuiTheme.z;
  }

  public void setColorSetting(ColorSetting colorSetting) {
    this.width = colorSetting.x;
    this.x = colorSetting.y;
    this.y = colorSetting.z;
    this.z = colorSetting.width;
  }

  public float getX() {
    return this.x;
  }

  public void setX(float x2) {
    this.x = x2;
  }

  public float getY() {
    return this.y;
  }

  public void setY(float y2) {
    this.y = y2;
  }

  public float getZ() {
    return this.z;
  }

  public void setZ(float z2) {
    this.z = z2;
  }

  public float getWidth() {
    return this.width;
  }

  public void setWidth(float width2) {
    this.width = width2;
  }

  public ClickGuiTheme(float x2, float y2, float z2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.width = 1.0F;
  }

  public ClickGuiTheme(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.x = MathHelper.createFloat(floatValue, 1.0F);
    this.y = MathHelper.createFloat(floatValue2, 1.0F);
    this.z = MathHelper.createFloat(floatValue3, 1.0F);
    this.width = MathHelper.createFloat(floatValue4, 1.0F);
  }

  public ClickGuiTheme(int intValue, int intValue2, int intValue3) {
    this.x = intValue / 255.0F;
    this.y = intValue2 / 255.0F;
    this.z = intValue3 / 255.0F;
    this.width = 1.0F;
  }

  public ClickGuiTheme(int intValue, int intValue2, int intValue3, int intValue4) {
    this.x = intValue / 255.0F;
    this.y = intValue2 / 255.0F;
    this.z = intValue3 / 255.0F;
    this.width = intValue4 / 255.0F;
  }

  public ClickGuiTheme(int intValue) {
    int total = (intValue & 0xFF000000) >>> 24;
    int intValue2 = intValue >>> 16 & 0xFF;
    int intValue3 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    if (total < 0) {
      total += 256;
    }

    if (total == 0) {
      total = 255;
    }

    this.x = intValue2 / 255.0F;
    this.y = intValue3 / 255.0F;
    this.z = intValue / 255.0F;
    this.width = total / 255.0F;
  }

  public static ClickGuiTheme getClickGuiTheme(String text) {
    return new ClickGuiTheme(Integer.decode(text));
  }

  public static ClickGuiTheme getClickGuiTheme(int intValue) {
    int intValue2 = intValue >>> 16 & 0xFF;
    int intValue3 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    return new ClickGuiTheme(intValue2, intValue3, intValue, 255);
  }

  public static ClickGuiTheme findClickGuiTheme(int intValue) {
    int intValue2 = (intValue & 0xFF000000) >>> 24;
    int intValue3 = intValue >>> 16 & 0xFF;
    int intValue4 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    return new ClickGuiTheme(intValue3, intValue4, intValue, intValue2);
  }

  public void render() {
    GL11.glColor4f(this.x, this.y, this.z, this.width);
  }

  @Override
  public int hashCode() {
    return (int) (this.x + this.y + this.z + this.width) * 255;
  }

  @Override
  public boolean equals(Object other) {
    if (other instanceof ClickGuiTheme) {
      ClickGuiTheme clickGuiTheme;
      return ((clickGuiTheme = (ClickGuiTheme) other).x == this.x
          && clickGuiTheme.y == this.y
          && clickGuiTheme.z == this.z
          && clickGuiTheme.width == this.width);
    } else {
      return false;
    }
  }

  public static int createInt(int intValue, int intValue2, float floatValue) {
    floatValue = MathHelper.computeFloat(0.0F, MathHelper.createFloat(1.0F, floatValue));
    int intValue3 = intValue & 0xFF & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF & 0xFF;
    int intValue5 = intValue >> 16 & 0xFF & 0xFF;
    intValue >>>= 24;
    int intValue6 = intValue2 & 0xFF & 0xFF;
    int intValue7 = intValue2 >> 8 & 0xFF & 0xFF;
    int intValue8 = intValue2 >> 16 & 0xFF & 0xFF;
    intValue2 >>>= 24;
    intValue3 = (int) (intValue3 + (intValue6 - intValue3) * floatValue);
    intValue4 = (int) (intValue4 + (intValue7 - intValue4) * floatValue);
    intValue5 = (int) (intValue5 + (intValue8 - intValue5) * floatValue);
    return (int) (intValue + (intValue2 - intValue) * floatValue) << 24
        | intValue5 << 16
        | intValue4 << 8
        | intValue3;
  }

  public ClickGuiTheme append() {
    return this.appendFloat(0.5F);
  }

  public ClickGuiTheme appendFloat(float floatValue) {
    floatValue = 1.0F - floatValue;
    return new ClickGuiTheme(
        this.x * floatValue, this.y * floatValue, this.z * floatValue, this.width);
  }

  public static int getInt(int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >>> 16 & 0xFF;
    int intValue4 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    intValue3 = (int) (intValue3 / 1.75F);
    intValue4 = (int) (intValue4 / 1.75F);
    intValue = (int) (intValue / 1.75F);
    return intValue2 << 24 | intValue3 << 16 | intValue4 << 8 | intValue;
  }

  public static int createInt(int intValue, float floatValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >>> 16 & 0xFF;
    int intValue4 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    intValue3 = (int) (intValue3 * floatValue);
    intValue4 = (int) (intValue4 * floatValue);
    intValue = (int) (intValue * floatValue);
    return intValue2 << 24 | intValue3 << 16 | intValue4 << 8 | intValue;
  }

  public boolean matchesFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    return (floatValue == this.x
        && floatValue2 == this.y
        && floatValue3 == this.z
        && floatValue4 == this.width);
  }

  public boolean matchesInt(int intValue, int intValue2, int intValue3, int intValue4) {
    if (this.getInt() != intValue) {
      return false;
    } else if (this.readInt() != intValue2) {
      return false;
    } else if (this.buildInt() != intValue3) {
      return false;
    } else {
      return !(this.createInt() != intValue4);
    }
  }

  public ClickGuiTheme configure() {
    return this.withFloat(0.2F);
  }

  public int getInt() {
    return (int) (this.x * 255.0F);
  }

  public int readInt() {
    return (int) (this.y * 255.0F);
  }

  public int buildInt() {
    return (int) (this.z * 255.0F);
  }

  public int createInt() {
    return (int) (this.width * 255.0F);
  }

  public int getInt(float floatValue) {
    return (int) (this.width * floatValue * 255.0F);
  }

  public int computeInt() {
    return (int) (this.x * 255.0F);
  }

  public int getInt2() {
    return (int) (this.y * 255.0F);
  }

  public int getInt3() {
    return (int) (this.z * 255.0F);
  }

  public int getInt4() {
    return (int) (this.width * 255.0F);
  }

  public int getInt5() {
    return this.buildInt() << 16 | this.readInt() << 8 | this.getInt();
  }

  public int getInt6() {
    return this.createInt() << 24 | this.getInt() << 16 | this.readInt() << 8 | this.buildInt();
  }

  public int getInt7() {
    return this.createInt() << 24 | this.buildInt() << 16 | this.readInt() << 8 | this.getInt();
  }

  public int getInt(SliderChangeListenerEntry sliderChangeListenerEntry) {
    return sliderChangeListenerEntry.index == 9 && sliderChangeListenerEntry.y != 1.0F
        ? this.getInt(sliderChangeListenerEntry.y) << 24
            | this.buildInt() << 16
            | this.readInt() << 8
            | this.getInt()
        : this.createInt() << 24 | this.buildInt() << 16 | this.readInt() << 8 | this.getInt();
  }

  public int getInt(UiRenderHelperEntry uiRenderHelperEntry) {
    return this.getInt(uiRenderHelperEntry.sliderChangeListenerEntry);
  }

  public int getInt(ClickGuiTheme clickGuiTheme) {
    return this.createInt(clickGuiTheme, (SliderChangeListenerEntry) null);
  }

  public int createInt(ClickGuiTheme clickGuiTheme, UiRenderHelperEntry uiRenderHelperEntry) {
    return this.createInt(clickGuiTheme, uiRenderHelperEntry.sliderChangeListenerEntry);
  }

  public static int createInt(int intValue, int intValue2) {
    int intValue3 = intValue >>> 24;
    int intValue4 = intValue >> 16 & 0xFF;
    int intValue5 = intValue >> 8 & 0xFF;
    intValue &= 255;
    int intValue6 = intValue2 >>> 24;
    int intValue7 = intValue2 >> 16 & 0xFF;
    int intValue8 = intValue2 >> 8 & 0xFF;
    intValue2 &= 255;
    intValue = (intValue * intValue3 + intValue2 * (255 - intValue3)) / 255;
    intValue2 = (intValue5 * intValue3 + intValue8 * (255 - intValue3)) / 255;
    intValue4 = (intValue4 * intValue3 + intValue7 * (255 - intValue3)) / 255;
    return (intValue3 * 255 + intValue6 * (255 - intValue3)) / 255 << 24
        | intValue4 << 16
        | intValue2 << 8
        | intValue;
  }

  public int createInt(
      ClickGuiTheme clickGuiTheme, SliderChangeListenerEntry sliderChangeListenerEntry) {
    float x2 = clickGuiTheme.x;
    float y2 = clickGuiTheme.y;
    float z2 = clickGuiTheme.z;
    float width2 = clickGuiTheme.width;
    float x3 = this.x;
    float y3 = this.y;
    float z3 = this.z;
    float width3 = this.width;
    x2 = x2 * width2 + x3 * (1.0F - width2);
    y2 = y2 * width2 + y3 * (1.0F - width2);
    z2 = z2 * width2 + z3 * (1.0F - width2);
    float sum = width2 + width3 * (1.0F - width2);
    x2 = getFloat(x2);
    y2 = getFloat(y2);
    z2 = getFloat(z2);
    float floatValue = getFloat(sum);
    int intValue = (int) (x2 * 255.0F);
    int intValue2 = (int) (y2 * 255.0F);
    int intValue3 = (int) (z2 * 255.0F);
    int intValue4;
    if (sliderChangeListenerEntry != null
        && sliderChangeListenerEntry.index == 9
        && sliderChangeListenerEntry.y != 1.0F) {
      intValue4 = (int) (floatValue * sliderChangeListenerEntry.y * 255.0F);
    } else {
      intValue4 = (int) (floatValue * 255.0F);
    }

    return intValue4 << 24 | intValue3 << 16 | intValue2 << 8 | intValue;
  }

  private static float getFloat(float floatValue) {
    return MathHelper.computeFloat(0.0F, MathHelper.createFloat(1.0F, floatValue));
  }

  public int findInt(int intValue) {
    return intValue << 24 | this.buildInt() << 16 | this.readInt() << 8 | this.getInt();
  }

  public int createInt(float total, float floatValue) {
    total = 1.0F - total;
    float total2 = this.x * total + floatValue;
    float total3 = this.y * total + floatValue;
    total = this.z * total + floatValue;
    if (total2 >= 1.0F) {
      total2 = 1.0F;
      total3 += floatValue;
      total += floatValue;
    }

    if (total3 >= 1.0F) {
      total3 = 1.0F;
      total2 += floatValue;
      total += floatValue;
    }

    if (total >= 1.0F) {
      total = 1.0F;
      total2 += floatValue;
      total3 += floatValue;
    }

    if (total2 > 1.0F) {
      total2 = 1.0F;
    }

    if (total3 > 1.0F) {
      total3 = 1.0F;
    }

    int intValue = (int) (total2 * 255.0F);
    int intValue2 = (int) (total3 * 255.0F);
    int intValue3 = (int) (total * 255.0F);
    return this.createInt() << 24 | intValue3 << 16 | intValue2 << 8 | intValue;
  }

  public int findInt(float floatValue) {
    floatValue = 1.0F - floatValue;
    int intValue = (int) (this.x * floatValue * 255.0F);
    int intValue2 = (int) (this.y * floatValue * 255.0F);
    int intValue3 = (int) (this.z * floatValue * 255.0F);
    return this.createInt() << 24 | intValue3 << 16 | intValue2 << 8 | intValue;
  }

  public int fromFloat(float floatValue) {
    float total = this.x + floatValue;
    float total2 = this.y + floatValue;
    float total3 = this.z + floatValue;
    if (total >= 1.0F) {
      total = 1.0F;
      total2 += floatValue;
      total3 += floatValue;
    }

    if (total2 >= 1.0F) {
      total2 = 1.0F;
      total += floatValue;
      total3 += floatValue;
    }

    if (total3 >= 1.0F) {
      total3 = 1.0F;
      total += floatValue;
      total2 += floatValue;
    }

    if (total > 1.0F) {
      total = 1.0F;
    }

    if (total2 > 1.0F) {
      total2 = 1.0F;
    }

    int intValue = (int) (total * 255.0F);
    int intValue2 = (int) (total2 * 255.0F);
    int intValue3 = (int) (total3 * 255.0F);
    return this.createInt() << 24 | intValue3 << 16 | intValue2 << 8 | intValue;
  }

  public ClickGuiTheme withFloat(float count) {
    return new ClickGuiTheme(this.x * ++count, this.y * count, this.z * count, this.width);
  }

  public ClickGuiTheme appendClickGuiTheme(ClickGuiTheme clickGuiTheme) {
    return new ClickGuiTheme(
        this.x * clickGuiTheme.x,
        this.y * clickGuiTheme.y,
        this.z * clickGuiTheme.z,
        this.width * clickGuiTheme.width);
  }

  public void applyClickGuiTheme(ClickGuiTheme clickGuiTheme) {
    this.x = this.x + clickGuiTheme.x;
    this.y = this.y + clickGuiTheme.y;
    this.z = this.z + clickGuiTheme.z;
    this.width = this.width + clickGuiTheme.width;
  }

  public void onClickGuiTheme(ClickGuiTheme clickGuiTheme) {
    this.x = this.x - clickGuiTheme.x;
    this.y = this.y - clickGuiTheme.y;
    this.z = this.z - clickGuiTheme.z;
    this.width = this.width - clickGuiTheme.width;
  }

  public void setFloat(float floatValue) {
    this.x *= floatValue;
    this.y *= floatValue;
    this.z *= floatValue;
    this.width *= floatValue;
  }

  public ClickGuiTheme appendFloat2(float floatValue) {
    float total = this.x;
    float total2 = this.y;
    float total3 = this.z;
    total += floatValue;
    total2 += floatValue;
    total3 += floatValue;
    if (total >= 1.0F) {
      total = 1.0F;
      total2 += floatValue;
      total3 += floatValue;
    }

    if (total2 >= 1.0F) {
      total2 = 1.0F;
      total += floatValue;
      total3 += floatValue;
    }

    if (total3 >= 1.0F) {
      total3 = 1.0F;
      total += floatValue;
      total2 += floatValue;
    }

    if (total > 1.0F) {
      total = 1.0F;
    }

    if (total2 > 1.0F) {
      total2 = 1.0F;
    }

    return new ClickGuiTheme(total, total2, total3, this.width);
  }

  public void applyFloat(float floatValue) {
    float width2 = this.width;
    float x2 = this.x;
    float y2 = this.y;
    float z2 = this.z;
    this.x += floatValue;
    this.y += floatValue;
    this.z += floatValue;
    if (this.x >= 1.0F) {
      this.x = 1.0F;
      this.y += floatValue;
      this.z += floatValue;
    }

    if (this.y >= 1.0F) {
      this.y = 1.0F;
      this.x += floatValue;
      this.z += floatValue;
    }

    if (this.z >= 1.0F) {
      this.z = 1.0F;
      this.x += floatValue;
      this.y += floatValue;
    }

    if (this.x > 1.0F) {
      this.x = 1.0F;
    }

    if (this.y > 1.0F) {
      this.y = 1.0F;
    }

    this.render();
    this.width = width2;
    this.x = x2;
    this.y = y2;
    this.z = z2;
  }

  public ClickGuiTheme withClickGuiTheme(ClickGuiTheme clickGuiTheme) {
    ClickGuiTheme clickGuiTheme2;
    ClickGuiTheme clickGuiTheme3 =
        clickGuiTheme2 = new ClickGuiTheme(this.x, this.y, this.z, this.width);
    clickGuiTheme3.x = clickGuiTheme3.x + clickGuiTheme.x;
    clickGuiTheme2.y = clickGuiTheme2.y + clickGuiTheme.y;
    clickGuiTheme2.z = clickGuiTheme2.z + clickGuiTheme.z;
    clickGuiTheme2.width = clickGuiTheme2.width + clickGuiTheme.width;
    return clickGuiTheme2;
  }

  public ClickGuiTheme appendFloat3(float floatValue) {
    ClickGuiTheme clickGuiTheme;
    (clickGuiTheme = new ClickGuiTheme(this.x, this.y, this.z, this.width)).x *= floatValue;
    clickGuiTheme.y *= floatValue;
    clickGuiTheme.z *= floatValue;
    clickGuiTheme.width *= floatValue;
    return clickGuiTheme;
  }

  public Object getObject() {
    return new ClickGuiTheme(this.x, this.y, this.z, this.width);
  }

  public Object readObject() {
    return this.object;
  }

  public void setObject(Object object2) {
    this.object = object2;
  }
}

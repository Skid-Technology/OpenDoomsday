package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class HueSpectrumBar extends ColorGradientSurface {
  private final HueSaturationPanel hueSaturationPanel;

  private float speed;

  public HueSpectrumBar(
      HueSaturationPanel hueSaturationPanel2, float floatValue, float floatValue2) {
    super(hueSaturationPanel2);
    this.hueSaturationPanel = hueSaturationPanel2;

    this.updateFloat(floatValue, 0.0F, 3.0F, floatValue2);
  }

  @Override
  public final void writeFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  @Override
  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      int difference = super.limit - super.state;
      if ((floatValue3 =
              this.hueSaturationPanel.colorWheelContainer.getWidth()
                  / this.hueSaturationPanel.colorWheelContainer.getSpeed()
                  * difference)
          < 10.0F) {
        floatValue3 = 10.0F;
      }

      if (floatValue3 > difference) {
        floatValue3 = difference;
      }

      floatValue4 =
          this.hueSaturationPanel.colorWheelContainer.getSpeed()
              - this.hueSaturationPanel.colorWheelContainer.getWidth();
      Float.isNaN(-this.hueSaturationPanel.colorWheelContainer.getY() / floatValue4);
      if ((floatValue = -((floatValue2 + this.speed) / (difference - floatValue3)) * floatValue4)
          > 0.0F) {
        floatValue = 0.0F;
      }

      if (floatValue < -floatValue4) {
        floatValue = -floatValue4;
      }

      if (Float.isNaN(floatValue)) {
        floatValue = 0.0F;
      }

      floatValue =
          MathHelper.getInt(floatValue * super.guiActionListener.getFloat())
              / super.guiActionListener.getFloat();
      this.hueSaturationPanel.colorWheelContainer.dispatch(
          this.hueSaturationPanel.colorWheelContainer.getX(), floatValue);
    }
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    int difference = super.limit - super.state;
    float floatValue3;
    if ((floatValue3 =
            this.hueSaturationPanel.colorWheelContainer.getWidth()
                / this.hueSaturationPanel.colorWheelContainer.getSpeed()
                * difference)
        < 10.0F) {
      floatValue3 = 10.0F;
    }

    if (floatValue3 > difference) {
      floatValue3 = difference;
    }

    float difference2 =
        this.hueSaturationPanel.colorWheelContainer.getSpeed()
            - this.hueSaturationPanel.colorWheelContainer.getWidth();
    float floatValue4;
    if (Float.isNaN(
        floatValue4 = -this.hueSaturationPanel.colorWheelContainer.getY() / difference2)) {
      floatValue4 = 1.0F;
    }

    floatValue4 = (difference - floatValue3) * floatValue4;
    float sum = super.state + floatValue4;
    floatValue4 = super.state + floatValue4 + floatValue3;
    if (floatValue2 > floatValue4) {
      if ((floatValue4 =
              -((floatValue2 - super.state + 1.0F - floatValue3) / (difference - floatValue3))
                  * difference2)
          < -difference2) {
        floatValue4 = -difference2;
      }

      if (Float.isNaN(floatValue4)) {
        floatValue4 = 0.0F;
      }

      this.hueSaturationPanel.colorWheelContainer.dispatch(
          this.hueSaturationPanel.colorWheelContainer.getX(), floatValue4);
    }

    if (floatValue2 < sum) {
      if ((floatValue4 =
              -((floatValue2 - super.state - 1.0F) / (difference - floatValue3)) * difference2)
          > 0.0F) {
        floatValue4 = 0.0F;
      }

      if (Float.isNaN(floatValue4)) {
        floatValue4 = 0.0F;
      }

      floatValue4 =
          MathHelper.getInt(floatValue4 * super.guiActionListener.getFloat())
              / super.guiActionListener.getFloat();
      this.hueSaturationPanel.colorWheelContainer.dispatch(
          this.hueSaturationPanel.colorWheelContainer.getX(), floatValue4);
    }

    if (Float.isNaN(
        floatValue4 = -this.hueSaturationPanel.colorWheelContainer.getY() / difference2)) {
      floatValue4 = 1.0F;
    }

    floatValue4 = (difference - floatValue3) * floatValue4;
    this.speed = floatValue4 - floatValue2;
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index112 = super.index11;
    int index122 = super.index12;
    int index132 = super.index13;
    int index142 = super.index14;
    if (index122 < index142) {
      int intValue;
      if ((intValue = index132 - index112) > 0) {
        int index32 = super.guiContainer.index3;
        int index42 = super.guiContainer.index4;
        int index52 = super.guiContainer.index5;
        int index62 = super.guiContainer.index6;
        uiRenderHelper.applyInt(index32, index42, index52, index62);
        uiRenderHelper.applyInt(
            index112,
            index122,
            index132,
            index142,
            3,
            ClickGuiTheme.CLICK_GUI_THEME8.getInt(uiRenderHelperEntry));
        index142 -= index122;
        float floatValue;
        if ((floatValue =
                this.hueSaturationPanel.colorWheelContainer.getWidth()
                    / this.hueSaturationPanel.colorWheelContainer.getSpeed()
                    * index142)
            < 10.0F) {
          floatValue = 10.0F;
        }

        if (floatValue > index142) {
          floatValue = index142;
        }

        float floatValue2;
        if (Float.isNaN(
            floatValue2 =
                -this.hueSaturationPanel.colorWheelContainer.getY()
                    / (this.hueSaturationPanel.colorWheelContainer.getSpeed()
                        - this.hueSaturationPanel.colorWheelContainer.getWidth()))) {
          floatValue2 = 1.0F;
        }

        float product = (index142 - floatValue) * floatValue2;
        index42 = MathHelper.getInt(index122 + product);
        index122 = MathHelper.getInt(index122 + product + floatValue);
        uiRenderHelper.applyInt(
            index112 + 1,
            index42,
            index132 - 1,
            index122,
            MathHelper.createInt(intValue / 2, 3),
            ClickGuiTheme.CLICK_GUI_THEME.getInt(uiRenderHelperEntry));
      }
    }
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    uiRenderHelper.applyInt(
        super.mode,
        super.state,
        super.flags,
        super.limit,
        ClickGuiTheme.CLICK_GUI_THEME8.getInt7());
    int difference = super.limit - super.state;
    float floatValue;
    if ((floatValue =
            this.hueSaturationPanel.colorWheelContainer.getWidth()
                / this.hueSaturationPanel.colorWheelContainer.getSpeed()
                * difference)
        < 10.0F) {
      floatValue = 10.0F;
    }

    if (floatValue > difference) {
      floatValue = difference;
    }

    float floatValue2;
    if (Float.isNaN(
        floatValue2 =
            -this.hueSaturationPanel.colorWheelContainer.getY()
                / (this.hueSaturationPanel.colorWheelContainer.getSpeed()
                    - this.hueSaturationPanel.colorWheelContainer.getWidth()))) {
      floatValue2 = 1.0F;
    }

    float product = (difference - floatValue) * floatValue2;
    int intValue = MathHelper.getInt(super.state + product);
    difference = MathHelper.getInt(super.state + product + floatValue);
    uiRenderHelper.applyInt(
        super.mode + 1,
        intValue,
        super.flags - 1,
        difference,
        ClickGuiTheme.CLICK_GUI_THEME.getInt7());
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    ClickGuiTheme.CLICK_GUI_THEME4.render();
    glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
    int difference = super.limit - super.state;
    float floatValue2;
    if ((floatValue2 =
            this.hueSaturationPanel.colorWheelContainer.getWidth()
                / this.hueSaturationPanel.colorWheelContainer.getSpeed()
                * difference)
        < 10.0F) {
      floatValue2 = 10.0F;
    }

    if (floatValue2 > difference) {
      floatValue2 = difference;
    }

    float floatValue3;
    if (Float.isNaN(
        floatValue3 =
            -this.hueSaturationPanel.colorWheelContainer.getY()
                / (this.hueSaturationPanel.colorWheelContainer.getSpeed()
                    - this.hueSaturationPanel.colorWheelContainer.getWidth()))) {
      floatValue3 = 1.0F;
    }

    float product = (difference - floatValue2) * floatValue3;
    floatValue3 = super.state + product;
    float sum = super.state + product + floatValue2;
    ClickGuiTheme.CLICK_GUI_THEME.render();
    glStateGuard1_15.draw(super.mode + 1, floatValue3, super.flags - 1, sum);
  }
}

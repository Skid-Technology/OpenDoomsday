package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class SaturationValueGradient extends ColorGradientSurface {
  private final HueSaturationPanel hueSaturationPanel;

  private float speed;

  public SaturationValueGradient(
      HueSaturationPanel hueSaturationPanel2, float floatValue, float floatValue2) {
    super(hueSaturationPanel2);
    this.hueSaturationPanel = hueSaturationPanel2;

    this.updateFloat(0.0F, floatValue, floatValue2, 3.0F);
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
      int difference = super.flags - super.mode;
      if ((floatValue3 =
              this.hueSaturationPanel.colorWheelContainer.getZ2()
                  / this.hueSaturationPanel.colorWheelContainer.getRange()
                  * difference)
          < 10.0F) {
        floatValue3 = 10.0F;
      }

      if (floatValue3 > difference) {
        floatValue3 = difference;
      }

      floatValue4 =
          this.hueSaturationPanel.colorWheelContainer.getRange()
              - this.hueSaturationPanel.colorWheelContainer.getZ2();
      Float.isNaN(-this.hueSaturationPanel.colorWheelContainer.getX() / floatValue4);
      if ((floatValue = -((floatValue + this.speed) / (difference - floatValue3)) * floatValue4)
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
          floatValue, this.hueSaturationPanel.colorWheelContainer.getY());
    }
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    int difference = super.flags - super.mode;
    float floatValue3;
    if ((floatValue3 =
            this.hueSaturationPanel.colorWheelContainer.getZ2()
                / this.hueSaturationPanel.colorWheelContainer.getRange()
                * difference)
        < 10.0F) {
      floatValue3 = 10.0F;
    }

    if (floatValue3 > difference) {
      floatValue3 = difference;
    }

    float difference2 = this.hueSaturationPanel.colorWheelContainer.getRange() - difference;
    float floatValue4;
    if (Float.isNaN(
        floatValue4 = -this.hueSaturationPanel.colorWheelContainer.getX() / difference2)) {
      floatValue4 = 1.0F;
    }

    floatValue4 = (difference - floatValue3) * floatValue4;
    float sum = super.mode + floatValue4;
    floatValue4 = super.mode + floatValue4 + floatValue3;
    if (floatValue > floatValue4) {
      if ((floatValue4 =
              -((floatValue - super.mode + 1.0F - floatValue3) / (difference - floatValue3))
                  * difference2)
          < -difference2) {
        floatValue4 = -difference2;
      }

      if (Float.isNaN(floatValue4)) {
        floatValue4 = 0.0F;
      }

      this.hueSaturationPanel.colorWheelContainer.dispatch(
          floatValue4, this.hueSaturationPanel.colorWheelContainer.getY());
    }

    if (floatValue < sum) {
      if ((floatValue4 =
              -((floatValue - super.mode - 1.0F) / (difference - floatValue3)) * difference2)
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
          floatValue4, this.hueSaturationPanel.colorWheelContainer.getY());
    }

    if (Float.isNaN(
        floatValue4 = -this.hueSaturationPanel.colorWheelContainer.getX() / difference2)) {
      floatValue4 = 1.0F;
    }

    floatValue4 = (difference - floatValue3) * floatValue4;
    this.speed = floatValue4 - floatValue;
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index112 = super.index11;
    int index122 = super.index12;
    int index132 = super.index13;
    int index142 = super.index14;
    int intValue;
    if ((intValue = index132 - index112) > 0) {
      if (index142 - index122 > 0) {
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
            ClickGuiTheme.CLICK_GUI_THEME4.getInt(uiRenderHelperEntry));
        float floatValue;
        if ((floatValue =
                this.hueSaturationPanel.colorWheelContainer.getZ2()
                    / this.hueSaturationPanel.colorWheelContainer.getRange()
                    * intValue)
            < 10.0F) {
          floatValue = 10.0F;
        }

        if (floatValue > intValue) {
          floatValue = intValue;
        }

        float floatValue2;
        if (Float.isNaN(
            floatValue2 =
                -this.hueSaturationPanel.colorWheelContainer.getX()
                    / (this.hueSaturationPanel.colorWheelContainer.getRange()
                        - this.hueSaturationPanel.colorWheelContainer.getZ2()))) {
          floatValue2 = 1.0F;
        }

        float product = (intValue - floatValue) * floatValue2;
        int intValue2;
        index132 =
            MathHelper.getInt((intValue2 = MathHelper.getInt(index112 + product)) + floatValue);
        uiRenderHelper.applyInt(
            intValue2,
            index122 + 1,
            index132,
            index142 - 1,
            ClickGuiTheme.CLICK_GUI_THEME.getInt(uiRenderHelperEntry));
      }
    }
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.readGuiActionListener().setUiRenderHelper(uiRenderHelper);
    int difference = super.flags - super.mode;
    uiRenderHelper.applyInt(
        super.mode,
        super.state,
        super.flags,
        super.limit,
        ClickGuiTheme.CLICK_GUI_THEME4.getInt7());
    float floatValue;
    if ((floatValue =
            this.hueSaturationPanel.colorWheelContainer.getZ2()
                / this.hueSaturationPanel.colorWheelContainer.getRange()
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
            -this.hueSaturationPanel.colorWheelContainer.getX()
                / (this.hueSaturationPanel.colorWheelContainer.getRange()
                    - this.hueSaturationPanel.colorWheelContainer.getZ2()))) {
      floatValue2 = 1.0F;
    }

    float product = (difference - floatValue) * floatValue2;
    int intValue =
        MathHelper.getInt((difference = MathHelper.getInt(super.mode + product)) + floatValue);
    uiRenderHelper.applyInt(
        difference,
        super.state + 1,
        intValue,
        super.limit - 1,
        ClickGuiTheme.CLICK_GUI_THEME.getInt7());
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    int difference = super.flags - super.mode;
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    ClickGuiTheme.CLICK_GUI_THEME4.render();
    glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
    this.setRenderHelper(renderHelper);
    float floatValue2;
    if ((floatValue2 =
            this.hueSaturationPanel.colorWheelContainer.getZ2()
                / this.hueSaturationPanel.colorWheelContainer.getRange()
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
            -this.hueSaturationPanel.colorWheelContainer.getX()
                / (this.hueSaturationPanel.colorWheelContainer.getRange()
                    - this.hueSaturationPanel.colorWheelContainer.getZ2()))) {
      floatValue3 = 1.0F;
    }

    floatValue = (difference - floatValue2) * floatValue3;
    float floatValue4;
    float sum = (floatValue4 = super.mode + floatValue) + floatValue2;
    ClickGuiTheme.CLICK_GUI_THEME.render();
    glStateGuard1_15.draw(floatValue4, super.state + 1, sum, super.limit - 1);
  }
}

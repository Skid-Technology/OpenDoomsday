package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class HueSaturationPanel extends FlexPanelContainer {
  public final ColorWheelContainer colorWheelContainer;
  private HueSpectrumBar hueSpectrumBar;
  private SaturationValueGradient saturationValueGradient;
  public boolean ready;
  private boolean cancelled;

  public HueSaturationPanel(
      float floatValue, float floatValue2, float floatValue3, byte byteValue) {
    this(floatValue, floatValue2, floatValue3);
  }

  private HueSaturationPanel(float floatValue, float floatValue2, float floatValue3) {
    super.initialized = false;
    super.enabled = true;
    this.colorWheelContainer = new ColorWheelContainer(floatValue2, floatValue3);
    this.cancelled = false;
    this.hueSpectrumBar = new HueSpectrumBar(this, floatValue2 - 3.0F, floatValue3);
    this.saturationValueGradient =
        new SaturationValueGradient(this, floatValue3 - 3.0F, floatValue2);
    this.dispatch(0.0F, floatValue);
    this.applyFloat2(floatValue2, floatValue3);
    this.colorWheelContainer.setInt(15);
    super.matchesGuiComponent(this.colorWheelContainer);
    this.hueSpectrumBar.setInt(14);
    super.matchesGuiComponent(this.hueSpectrumBar);
    this.saturationValueGradient.setInt(13);
    super.matchesGuiComponent(this.saturationValueGradient);
  }

  @Override
  public final void writeFloat(float floatValue, float floatValue2) {
    if (super.pitch != floatValue) {
      this.saturationValueGradient.setFloat4(super.pitch);
      this.execute15();
    }

    if (super.scale != floatValue2) {
      this.hueSpectrumBar.setFloat2(super.scale);
      this.execute14();
    }
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    this.applyUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    this.setRenderHelper(renderHelper);
    this.updateRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final void applyFloat(float floatValue, float floatValue2, int intValue) {
    if (super.guiActionListener.isReady()) {
      if (this.colorWheelContainer.getRange() > this.colorWheelContainer.getZ2()) {
        floatValue = this.colorWheelContainer.getX() + intValue * 0.1F;
        floatValue2 = this.colorWheelContainer.getRange() - this.colorWheelContainer.getZ2();
        if (floatValue < -floatValue2) {
          floatValue = -floatValue2;
        }

        if (floatValue > 0.0F) {
          floatValue = 0.0F;
        }

        this.colorWheelContainer.dispatch(floatValue, this.colorWheelContainer.getY());
        return;
      }
    } else if (this.colorWheelContainer.getSpeed() > this.colorWheelContainer.getWidth()) {
      floatValue = this.colorWheelContainer.getY() + intValue * 0.1F;
      floatValue2 = this.colorWheelContainer.getSpeed() - this.colorWheelContainer.getWidth();
      if (floatValue < -floatValue2) {
        floatValue = -floatValue2;
      }

      if (floatValue > 0.0F) {
        floatValue = 0.0F;
      }

      this.colorWheelContainer.dispatch(this.colorWheelContainer.getX(), floatValue);
    }
  }

  public final void execute2() {
    this.execute15();
  }

  public final void execute14() {
    this.execute15();
    float y2 = this.colorWheelContainer.getY();
    float difference = this.colorWheelContainer.getSpeed() - this.colorWheelContainer.getWidth();
    if (y2 < -difference) {
      y2 = -difference;
    }

    if (y2 > 0.0F) {
      y2 = 0.0F;
    }

    if (y2 != this.colorWheelContainer.getY()) {
      this.colorWheelContainer.dispatch(this.colorWheelContainer.getX(), y2);
    }
  }

  public final HueSpectrumBar getHueSpectrumBar() {
    return this.hueSpectrumBar;
  }

  public final SaturationValueGradient getSaturationValueGradient() {
    return this.saturationValueGradient;
  }

  public final void execute15() {
    if (!this.ready) {
      int intValue =
          MathHelper.getInt(
              this.colorWheelContainer.getSpeed()
                  * (super.guiActionListener == null ? 1.0F : super.guiActionListener.getFloat()));
      int intValue2 =
          MathHelper.getInt(
              this.colorWheelContainer.getWidth()
                  * (super.guiActionListener == null ? 1.0F : super.guiActionListener.getFloat()));
      if (intValue > intValue2) {
        this.hueSpectrumBar.applyBoolean(true);
        this.colorWheelContainer.updateFloat(super.pitch - this.hueSpectrumBar.getZ2(), true);
        if (this.colorWheelContainer.getRange() > this.colorWheelContainer.getZ2()) {
          this.saturationValueGradient.applyBoolean(true);
          this.colorWheelContainer.setFloat2(super.scale - this.saturationValueGradient.getWidth());
        } else {
          this.saturationValueGradient.applyBoolean(false);
          this.colorWheelContainer.setFloat2(super.scale);
        }
      } else {
        this.hueSpectrumBar.applyBoolean(false);
        this.colorWheelContainer.updateFloat(super.pitch, true);
        if (this.colorWheelContainer.getRange() > this.colorWheelContainer.getZ2()) {
          this.saturationValueGradient.applyBoolean(true);
          this.colorWheelContainer.setFloat2(super.scale - this.saturationValueGradient.getWidth());
        } else {
          this.saturationValueGradient.applyBoolean(false);
          this.colorWheelContainer.setFloat2(super.scale);
        }
      }
    }
  }

  @Override
  public final void onFloat(float floatValue) {
    if (floatValue > 0.0F) {
      floatValue = this.colorWheelContainer.getY() + floatValue;
      float difference = this.colorWheelContainer.getSpeed() - this.colorWheelContainer.getWidth();
      if (floatValue < -difference) {
        floatValue = -difference;
      }

      if (floatValue > 0.0F) {
        floatValue = 0.0F;
      }

      this.colorWheelContainer.dispatch(this.colorWheelContainer.getX(), floatValue);
    }

    this.execute15();
  }

  @Override
  public final void writeFloat(float floatValue) {
    if (floatValue > 0.0F) {
      floatValue = this.colorWheelContainer.getX() + floatValue;
      float difference = this.colorWheelContainer.getRange() - this.colorWheelContainer.getZ2();
      if (floatValue < -difference) {
        floatValue = -difference;
      }

      if (floatValue > 0.0F) {
        floatValue = 0.0F;
      }

      this.colorWheelContainer.dispatch(floatValue, this.colorWheelContainer.getY());
    }

    this.execute15();
  }

  public final void execute16() {
    this.colorWheelContainer.dispatch(this.colorWheelContainer.getX(), 0.0F);
  }

  public final void execute17() {
    float floatValue;
    if ((floatValue = this.colorWheelContainer.getSpeed() - this.colorWheelContainer.getWidth())
        < 0.0F) {
      floatValue = 0.0F;
    }

    if (Float.isNaN(floatValue)) {
      floatValue = 0.0F;
    }

    this.colorWheelContainer.dispatch(this.colorWheelContainer.getX(), -floatValue);
  }

  @Override
  public final boolean matchesGuiComponent(GuiComponent guiComponent) {
    return this.colorWheelContainer.matchesGuiComponent(guiComponent);
  }

  @Override
  public final boolean supportsGuiComponent(GuiComponent guiComponent) {
    return this.colorWheelContainer.supportsGuiComponent(guiComponent);
  }

  @Override
  public final boolean containsGuiComponent(GuiComponent guiComponent) {
    return this.colorWheelContainer.containsGuiComponent(guiComponent);
  }

  public final float getFloat13() {
    return this.colorWheelContainer.getSpeed();
  }
}

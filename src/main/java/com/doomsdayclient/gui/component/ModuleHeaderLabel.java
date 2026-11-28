package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.ClickGuiNumberSettingActionAdapter;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class ModuleHeaderLabel extends LabeledComponent {
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME2;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME5;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME10;
  private float speed;
  private float range = 10.0F;
  private float distance;
  private float factor;
  private int index17 = 3;
  private int index18;
  private int index19;
  private int index20;
  private int index21;
  private int index22;
  private int index23;
  private ClickGuiNumberSettingActionAdapter clickGuiNumberSettingActio;

  public ModuleHeaderLabel() {}

  public ModuleHeaderLabel(float floatValue) {
    this.updateFloat(0.0F, 0.0F, floatValue, 8.0F);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.z >= 0.0F && super.width >= 0.0F) {
      int index222 = this.index22;
      int index232 = this.index23;
      int index202 = this.index20;
      int index212 = this.index21;
      float index182;
      if ((index182 = this.index18 / (this.range - this.distance) * (this.speed - this.distance))
          < 0.0F) {
        index182 = 0.0F;
      } else if (index182 > this.index18) {
        index182 = this.index18;
      }

      int intValue = MathHelper.getInt(index202 + index182);
      if (this.isActive3()) {
        uiRenderHelper.applyInt(
            index202, index222, intValue, index232, this.clickGuiTheme4.getInt7());
        uiRenderHelper.applyInt(
            intValue, index222, index212, index232, this.clickGuiTheme3.getInt7());
      } else {
        uiRenderHelper.applyInt(
            index202, index222, intValue, index232, this.clickGuiTheme4.findInt(0.3F));
        uiRenderHelper.applyInt(
            intValue, index222, index212, index232, this.clickGuiTheme3.findInt(0.3F));
      }

      uiRenderHelper.updateInt(
          intValue - this.index19, super.state, this.index19 << 1, this.clickGuiTheme4.getInt7());
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    if (super.clickGuiTheme != null) {
      super.clickGuiTheme.render();
    }

    if (super.z >= 0.0F && super.width >= 0.0F) {
      float index222 = this.index22;
      float index232 = this.index23;
      float index202 = this.index20;
      float index212 = this.index21;
      float index182;
      if ((index182 = this.index18 / (this.range - this.distance) * (this.speed - this.distance))
          < 0.0F) {
        index182 = 0.0F;
      } else if (index182 > this.index18) {
        index182 = this.index18;
      }

      index182 = index202 + index182;
      if (this.isActive3()) {
        this.clickGuiTheme4.render();
        glStateGuard1_15.draw(index202, index222, index182, index232);
        this.clickGuiTheme3.render();
        glStateGuard1_15.draw(index182, index222, index212, index232);
        this.clickGuiTheme2.render();
      } else {
        glStateGuard1_15.render(this.clickGuiTheme4);
        glStateGuard1_15.draw(index202, index222, index182, index232);
        glStateGuard1_15.render(this.clickGuiTheme3);
        glStateGuard1_15.draw(index182, index222, index212, index232);
        glStateGuard1_15.render(this.clickGuiTheme2);
      }

      glStateGuard1_15.render(
          12, index182, (float) (super.state + this.index19), (float) this.index19);
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
      }
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  private void setFloat9(float float9) {
    float index202 = this.index20;
    this.speed = this.distance + (float9 - index202) / this.index18 * (this.range - this.distance);
    if (this.index17 > 0) {
      int intValue = this.getInt(this.index17 - 1);
      this.speed = (float) MathHelper.getInt(this.speed * intValue) / intValue;
    }

    if (this.speed < this.distance) {
      this.speed = this.distance;
    } else if (this.speed > this.range) {
      this.speed = this.range;
    }

    this.setBoolean(true);
  }

  private int getInt(int count2) {
    byte byteValue = 10;

    for (int index24 = 0; index24 < count2; index24++) {
      byteValue *= 10;
    }

    return byteValue;
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.setFloat9(floatValue);
    }
  }

  @Override
  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.setFloat9(floatValue);
    }
  }

  @Override
  public final void d_() {
    super.d_();
    int intValue;
    int quotient = (intValue = super.limit - super.state) / 2;
    float sum = super.mode + quotient;
    float difference = super.flags - quotient;
    this.index18 = (int) (difference - sum);
    int intValue2 = (int) (intValue / 3.0F);
    this.index19 = intValue / 2;
    this.index20 = super.mode + quotient;
    this.index21 = super.flags - quotient;
    this.index22 = super.state + (intValue - intValue2) / 2;
    this.index23 = this.index22 + intValue2;
  }

  public final void setRange(float range2) {
    this.range = range2;
  }

  public final void setDistance(float distance2) {
    this.distance = distance2;
  }

  public final float getSpeed() {
    return this.speed;
  }

  public final void setFloat10(float speed2) {
    this.speed = speed2;
    if (this.index17 > 0) {
      int intValue = this.getInt(this.index17 - 1);
      this.speed = (float) MathHelper.getInt(this.speed * intValue) / intValue;
    }

    this.setBoolean(false);
  }

  public final void applyInt(int index172) {
    this.index17 = index172;
    if (index172 > 0) {
      index172 = this.getInt(index172 - 1);
      this.speed = (float) MathHelper.getInt(this.speed * index172) / index172;
    }
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public final void setClickGuiTheme4(ClickGuiTheme clickGuiTheme42) {
    this.clickGuiTheme4 = clickGuiTheme42;
  }

  public final void setClickGuiNumberSettingActio(
      ClickGuiNumberSettingActionAdapter clickGuiNumberSettingActio2) {
    this.clickGuiNumberSettingActio = clickGuiNumberSettingActio2;
  }

  private void setBoolean(boolean booleanValue) {
    if (this.clickGuiNumberSettingActio != null) {
      this.clickGuiNumberSettingActio.applyModuleHeaderLabel(this, booleanValue);
    }
  }
}

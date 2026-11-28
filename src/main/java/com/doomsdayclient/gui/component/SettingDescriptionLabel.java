package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.ClickGuiNumberSettingActionDelegate;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.setting.NumberSetting;
import com.doomsdayclient.util.math.MathHelper;

public final class SettingDescriptionLabel extends LabeledComponent {
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME2;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME5;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME10;
  private ClickGuiTheme clickGuiTheme5;
  private ClickGuiTheme clickGuiTheme6;
  private double minX;
  private double minY = 10.0;
  private double minZ;
  private double maxX;
  private boolean initialized;
  private int index17 = 3;
  private int index18;
  private int index19;
  private int index20;
  private int index21;
  private int index22;
  private int index23;
  private float speed;
  private float range;
  private boolean running;
  private float distance;
  private float factor;
  private ClickGuiNumberSettingActionDelegate clickGuiNumberSettingActio;
  private float progress;
  private float opacity;
  private long address;

  public SettingDescriptionLabel() {}

  public SettingDescriptionLabel(float floatValue) {
    this.updateFloat(0.0F, 0.0F, floatValue, 8.0F);
    this.speed = 8.0F / 3.0F;
    this.range = this.speed;
    this.distance = 8.0F / 2.0F;
    this.running = true;
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int total = super.guiContainer.index3;
    int index122 = super.guiContainer.index4;
    int index132 = super.guiContainer.index5;
    int index142 = super.guiContainer.index6;
    uiRenderHelper.applyInt(total, index122, index132, index142);
    total = super.index11;
    index122 = super.index12;
    index132 = super.index13;
    index142 = super.index14;
    if (super.z >= 0.0F && super.width >= 0.0F) {
      boolean active = this.isActive3();
      int intValue = MathHelper.getInt(this.distance * uiRenderHelper.x);
      int intValue2 = MathHelper.getInt(this.factor * uiRenderHelper.x);
      int intValue3 = computeInt(intValue, intValue2);
      int intValue4 = MathHelper.getInt(this.range * uiRenderHelper.x);
      int intValue5 = MathHelper.getInt(this.speed * uiRenderHelper.x);
      int difference = index142 - index122;
      int intValue6;
      int sum =
          (intValue6 = MathHelper.getInt(index122 + (difference - intValue4) / 2.0F)) + intValue4;
      int intValue7;
      int sum2 =
          (intValue7 = MathHelper.getInt(index122 + (difference - intValue5) / 2.0F)) + intValue5;
      total += intValue3;
      double doubleValue;
      if ((doubleValue =
              (intValue3 = (index132 = index132 - intValue3) - total)
                  / (this.minY - this.minZ)
                  * (this.minX - this.minZ))
          < 0.0) {
        doubleValue = 0.0;
      } else if (doubleValue > intValue3) {
        doubleValue = intValue3;
      }

      intValue3 = (int) MathHelper.getLong(total + doubleValue);
      index122 = MathHelper.getInt(index122 + (index142 - index122) / 2.0F);
      index142 = active ? this.clickGuiTheme4.getInt7() : this.clickGuiTheme4.findInt(0.3F);
      int intValue8 = active ? this.clickGuiTheme3.getInt7() : this.clickGuiTheme3.findInt(0.3F);
      if (this.running) {
        uiRenderHelper.applyInt(total, intValue7, intValue3, sum2, intValue5 / 2, index142);
        uiRenderHelper.applyInt(intValue3, intValue6, index132, sum, intValue4 / 2, intValue8);
      } else {
        uiRenderHelper.applyInt(total, intValue7, intValue3, sum2, index142);
        uiRenderHelper.applyInt(intValue3, intValue6, index132, sum, intValue8);
      }

      if (intValue > 0) {
        uiRenderHelper.updateInt(
            intValue3 - intValue, index122 - intValue, intValue << 1, index142);
      }

      if (intValue2 > 0) {
        ;
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    long longValue;
    if (super.protectedString != null
        && this.initialized
        && (longValue = getLong()) - this.address > 250L
        && longValue - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.progress, (int) this.opacity);
    }

    super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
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
      double index182;
      if ((index182 = this.index18 / (this.minY - this.minZ) * (this.minX - this.minZ)) < 0.0) {
        index182 = 0.0;
      } else if (index182 > this.index18) {
        index182 = this.index18;
      }

      int intValue = (int) MathHelper.getLong(index202 + index182);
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
      double index182;
      if ((index182 = this.index18 / (this.minY - this.minZ) * (this.minX - this.minZ)) < 0.0) {
        index182 = 0.0;
      } else if (index182 > this.index18) {
        index182 = this.index18;
      }

      float floatValue2 = (float) (index202 + index182);
      if (this.isActive3()) {
        this.clickGuiTheme4.render();
        glStateGuard1_15.draw(index202, index222, floatValue2, index232);
        this.clickGuiTheme3.render();
        glStateGuard1_15.draw(floatValue2, index222, index212, index232);
        this.clickGuiTheme2.render();
      } else {
        glStateGuard1_15.render(this.clickGuiTheme4);
        glStateGuard1_15.draw(index202, index222, floatValue2, index232);
        glStateGuard1_15.render(this.clickGuiTheme3);
        glStateGuard1_15.draw(floatValue2, index222, index212, index232);
        glStateGuard1_15.render(this.clickGuiTheme2);
      }

      glStateGuard1_15.render(
          12, floatValue2, (float) (super.state + this.index19), (float) this.index19);
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
      }
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  private void setFloat9(float float9) {
    float sum = super.index + this.index19;
    this.minX = this.minZ + (float9 - sum) / this.index18 * (this.minY - this.minZ);
    this.minX = NumberSetting.createDouble(this.minX, this.index17);
    if (this.minX < this.minZ) {
      this.minX = this.minZ;
    } else if (this.minX > this.minY) {
      this.minX = this.minY;
    }

    this.setBoolean(true);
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

  public final void setDouble(double doubleValue) {
    this.minY = NumberSetting.createDouble(doubleValue, this.index17);
  }

  public final void applyDouble(double doubleValue) {
    this.minZ = NumberSetting.createDouble(doubleValue, this.index17);
  }

  public final double getMinX() {
    return this.minX;
  }

  public final void refresh() {
    this.index17 = 3;
    this.minX = NumberSetting.createDouble(this.minX, 3);
    this.minZ = NumberSetting.createDouble(this.minZ, 3);
    this.minY = NumberSetting.createDouble(this.minY, 3);
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public final void setClickGuiTheme4(ClickGuiTheme clickGuiTheme42) {
    this.clickGuiTheme4 = clickGuiTheme42;
  }

  public final void setClickGuiNumberSettingActio(
      ClickGuiNumberSettingActionDelegate clickGuiNumberSettingActio2) {
    this.clickGuiNumberSettingActio = clickGuiNumberSettingActio2;
  }

  public final void onDouble(double doubleValue) {
    if (this.minX != doubleValue) {
      this.minX = NumberSetting.createDouble(doubleValue, this.index17);
      this.setBoolean(false);
    }
  }

  private void setBoolean(boolean booleanValue) {
    if (this.clickGuiNumberSettingActio != null) {
      this.clickGuiNumberSettingActio.applySettingDescription(this, booleanValue);
    }
  }

  @Override
  public final void applyFloat(
      float progress2, float opacity2, float floatValue, float floatValue2) {
    this.progress = progress2;
    this.opacity = opacity2;
  }

  @Override
  public final void applyFloat(float progress2, float opacity2) {
    this.address = GuiComponent.getLong();
    this.progress = progress2;
    this.opacity = opacity2;
    this.initialized = true;
    super.applyFloat(progress2, opacity2);
  }

  @Override
  public final void execute() {
    this.initialized = false;
    super.execute();
  }
}

package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.IntSettingActionAdapter;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class CategoryHeaderLabel extends LabeledComponent {
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME2;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME5;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME10;
  private ClickGuiTheme clickGuiTheme5;
  private ClickGuiTheme clickGuiTheme6;
  private int index17;
  private int index18 = 10;
  private int index19;
  private int index20;
  private boolean initialized;
  private int index21;
  private int index22;
  private int index23;
  private int index24;
  private int index25;
  private int index26;
  private float speed;
  private float range;
  private boolean running;
  private float distance;
  private float factor;
  private IntSettingActionAdapter intSettingActionAdapter;
  private float progress;
  private float opacity;
  private long address;

  public CategoryHeaderLabel() {}

  public CategoryHeaderLabel(float floatValue) {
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
      float floatValue;
      if ((floatValue =
              (float) (intValue3 = (index132 = index132 - intValue3) - total)
                  / (this.index18 - this.index19)
                  * (this.index17 - this.index19))
          < 0.0F) {
        floatValue = 0.0F;
      } else if (floatValue > intValue3) {
        floatValue = intValue3;
      }

      intValue3 = MathHelper.getInt(total + floatValue);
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

    long intValue9;
    if (super.protectedString != null
        && this.initialized
        && (intValue9 = super.guiActionListener.buildInt()) - this.address > 250L
        && intValue9 - this.address < 7500L) {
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
      int index252 = this.index25;
      int index262 = this.index26;
      int index232 = this.index23;
      int index242 = this.index24;
      float index212;
      if ((index212 =
              (float) this.index21 / (this.index18 - this.index19) * (this.index17 - this.index19))
          < 0.0F) {
        index212 = 0.0F;
      } else if (index212 > this.index21) {
        index212 = this.index21;
      }

      int intValue = MathHelper.getInt(index232 + index212);
      if (this.isActive3()) {
        uiRenderHelper.applyInt(
            index232, index252, intValue, index262, this.clickGuiTheme4.getInt7());
        uiRenderHelper.applyInt(
            intValue, index252, index242, index262, this.clickGuiTheme3.getInt7());
      } else {
        uiRenderHelper.applyInt(
            index232, index252, intValue, index262, this.clickGuiTheme4.findInt(0.3F));
        uiRenderHelper.applyInt(
            intValue, index252, index242, index262, this.clickGuiTheme3.findInt(0.3F));
      }

      uiRenderHelper.updateInt(
          intValue - this.index22, super.state, this.index22 << 1, this.clickGuiTheme4.getInt7());
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    long intValue2;
    if (super.protectedString != null
        && this.initialized
        && (intValue2 = super.guiActionListener.buildInt()) - this.address > 250L
        && intValue2 - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.progress, (int) this.opacity);
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    renderHelper.writeFloat(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null) {
      super.clickGuiTheme.render();
    }

    if (super.z >= 0.0F && super.width >= 0.0F) {
      float index252 = this.index25;
      float index262 = this.index26;
      float index232 = this.index23;
      float index242 = this.index24;
      float index212;
      if ((index212 =
              (float) this.index21 / (this.index18 - this.index19) * (this.index17 - this.index19))
          < 0.0F) {
        index212 = 0.0F;
      } else if (index212 > this.index21) {
        index212 = this.index21;
      }

      index212 = index232 + index212;
      if (this.isActive3()) {
        this.clickGuiTheme4.render();
        glStateGuard1_15.draw(index232, index252, index212, index262);
        this.clickGuiTheme3.render();
        glStateGuard1_15.draw(index212, index252, index242, index262);
        this.clickGuiTheme2.render();
      } else {
        glStateGuard1_15.render(this.clickGuiTheme4);
        glStateGuard1_15.draw(index232, index252, index212, index262);
        glStateGuard1_15.render(this.clickGuiTheme3);
        glStateGuard1_15.draw(index212, index252, index242, index262);
        glStateGuard1_15.render(this.clickGuiTheme2);
      }

      glStateGuard1_15.render(
          12, index212, (float) (super.state + this.index22), (float) this.index22);
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
      }
    }

    long intValue;
    if (super.protectedString != null
        && this.initialized
        && (intValue = super.guiActionListener.buildInt()) - this.address > 700L
        && intValue - this.address < 6000L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, this.progress, this.opacity);
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  private void setFloat9(float float9) {
    float index232 = this.index23;
    this.index17 =
        this.index19
            + MathHelper.getInt((float9 - index232) / this.index21 * (this.index18 - this.index19));
    if (this.index17 < this.index19) {
      this.index17 = this.index19;
    } else if (this.index17 > this.index18) {
      this.index17 = this.index18;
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
    this.index21 = (int) (difference - sum);
    int intValue2 = (int) (intValue / 3.0F);
    this.index22 = intValue / 2;
    this.index23 = super.mode + quotient;
    this.index24 = super.flags - quotient;
    this.index25 = super.state + (intValue - intValue2) / 2;
    this.index26 = this.index25 + intValue2;
  }

  public final void setIndex18(int index182) {
    this.index18 = index182;
  }

  public final void setIndex19(int index192) {
    this.index19 = index192;
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public final void setClickGuiTheme4(ClickGuiTheme clickGuiTheme42) {
    this.clickGuiTheme4 = clickGuiTheme42;
  }

  public final int getIndex17() {
    return this.index17;
  }

  public final void applyInt(int index172) {
    if (this.index17 != index172) {
      this.index17 = index172;
      this.setBoolean(false);
    }
  }

  private void setBoolean(boolean booleanValue) {
    if (this.intSettingActionAdapter != null) {
      this.intSettingActionAdapter.applyCategoryHeaderLabe(this, booleanValue);
    }
  }

  public final void setIntSettingActionAdapter(IntSettingActionAdapter intSettingActionAdapter2) {
    this.intSettingActionAdapter = intSettingActionAdapter2;
  }

  @Override
  public final void applyFloat(
      float progress2, float opacity2, float floatValue, float floatValue2) {
    this.progress = progress2;
    this.opacity = opacity2;
  }

  @Override
  public final void applyFloat(float progress2, float opacity2) {
    this.address = super.guiActionListener.buildInt();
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

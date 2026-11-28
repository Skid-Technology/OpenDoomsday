package com.doomsdayclient.gui.component;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class UserBadgePlaceholder extends GuiComponent {
  private byte kind = 1;
  private boolean initialized;
  private boolean running;
  private ButtonClickListener buttonClickListener;
  private ClickGuiTheme clickGuiTheme2;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME;

  public UserBadgePlaceholder() {}

  public UserBadgePlaceholder(float floatValue) {
    this.updateFloat(floatValue, 30.0F, 60.0F, 60.0F);
    this.setDialogModalOverlay(super.dialogModalOverlay);
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    if (super.clickGuiTheme != null) {
      int intValue = super.clickGuiTheme.getInt7();
      uiRenderHelper.applyInt(super.mode, super.state, super.flags, super.limit, intValue);
    } else if (this.initialized) {
      ;
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    float difference = this.getPitch() - 8.0F;
    float difference2 = this.getScale() - 8.0F;
    double quotient = 6.2831852 / 8.0;
    difference /= 2.0F;
    difference2 /= 2.0F;
    float sum = super.color + difference + 4.0F;
    float sum2 = super.keyCode + difference2 + 4.0F;
    float floatValue = (float) MathHelper.getDouble14(0.78539815);
    float floatValue2 = (float) MathHelper.getDouble13(0.78539815);
    float floatValue3 = 0.0F;
    float floatValue4 = -1.0F;

    for (int index17 = 0; index17 < 8; index17++) {
      int intValue2 = (DoomsDay.getLong() / 100L % 8L == index17 ? 1 : 0) != 0 ? 4 : 3;
      uiRenderHelper.updateInt(
          MathHelper.getInt(sum + floatValue3 * difference - intValue2),
          MathHelper.getInt(sum2 + floatValue4 * difference2 - intValue2),
          intValue2 << 1,
          -1);
      float floatValue5 = floatValue3;
      floatValue3 = floatValue * floatValue3 - floatValue2 * floatValue4;
      floatValue4 = floatValue2 * floatValue5 + floatValue * floatValue4;
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    if (super.clickGuiTheme != null) {
      super.clickGuiTheme.render();
      glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
    } else if (this.initialized) {
      ;
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
    }

    float difference = this.getPitch() - 8.0F;
    float difference2 = this.getScale() - 8.0F;
    double quotient = 6.2831852 / 8.0;
    difference /= 2.0F;
    difference2 /= 2.0F;
    float sum = super.color + difference + 4.0F;
    float sum2 = super.keyCode + difference2 + 4.0F;
    float floatValue2 = (float) MathHelper.getDouble14(0.78539815);
    float floatValue3 = (float) MathHelper.getDouble13(0.78539815);
    float floatValue4 = 0.0F;
    float floatValue5 = -1.0F;
    ClickGuiTheme.CLICK_GUI_THEME.render();

    for (int index17 = 0; index17 < 8; index17++) {
      int intValue = DoomsDay.getLong() / 100L % 8L == index17 ? 1 : 0;
      glStateGuard1_15.render(
          14,
          sum + floatValue4 * difference,
          sum2 + floatValue5 * difference2,
          (float) (intValue != 0 ? 4 : 3));
      float floatValue6 = floatValue4;
      floatValue4 = floatValue2 * floatValue4 - floatValue3 * floatValue5;
      floatValue5 = floatValue3 * floatValue6 + floatValue2 * floatValue5;
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {
    this.initialized = true;
  }

  @Override
  public final void execute() {
    this.initialized = false;
  }
}

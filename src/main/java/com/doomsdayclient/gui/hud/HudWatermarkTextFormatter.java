package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.util.math.MathHelper;

public final class HudWatermarkTextFormatter extends HudTextFormatter {
  private int size;

  public HudWatermarkTextFormatter(HudMetricElement hudMetricElement2, int size2) {
    super(hudMetricElement2);
    this.size = size2;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    int intValue = this.findInt(uiRenderHelper);
    Hud hud = super.hudMetricElement.hud;
    if (super.hudMetricElement.hud.booleanSetting26.isActive()) {
      uiRenderHelper.processInt(
          this.size,
          MathHelper.getInt(super.index + super.hudMetricElement.getFloat()),
          MathHelper.getInt(super.count + super.hudMetricElement.getFloat()),
          intValue,
          intValue,
          ClickGuiTheme.createInt(-1, hud.floatSetting12.getX()));
    }

    uiRenderHelper.processInt(this.size, super.index, super.count, intValue, intValue, -1);
  }

  @Override
  public final int findInt(UiRenderHelper uiRenderHelper) {
    return ModuleFactory.getInt(super.hudMetricElement.getAbstractFontRender().getInt());
  }

  @Override
  public final int getInt(UiRenderHelper uiRenderHelper) {
    return ModuleFactory.getInt(super.hudMetricElement.getAbstractFontRender().getInt());
  }
}

package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.util.math.MathHelper;

public final class HudVersionTextFormatter extends HudTextFormatter {
  public HudVersionTextFormatter(HudWatermarkElement hudWatermarkElement) {
    super(hudWatermarkElement);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    int intValue = this.findInt(uiRenderHelper);
    Hud hud = super.hudMetricElement.hud;
    if (super.hudMetricElement.hud.booleanSetting26.isActive()) {
      uiRenderHelper.processInt(
          FontAsciiTable.index3,
          MathHelper.getInt(super.index + super.hudMetricElement.getFloat()),
          MathHelper.getInt(super.count + super.hudMetricElement.getFloat()),
          intValue,
          intValue,
          ClickGuiTheme.createInt(-1, hud.floatSetting12.getX()));
    }

    uiRenderHelper.processInt(
        FontAsciiTable.index3, super.index, super.count, intValue, intValue, -1);
  }

  @Override
  public final int findInt(UiRenderHelper uiRenderHelper) {
    return ModuleFactory.getInt(
        super.hudMetricElement.hud.intSetting19.getIndex() * uiRenderHelper.x);
  }

  @Override
  public final int getInt(UiRenderHelper uiRenderHelper) {
    return ModuleFactory.getInt(
        super.hudMetricElement.hud.intSetting19.getIndex() * uiRenderHelper.x);
  }
}

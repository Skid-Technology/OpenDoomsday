package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.FontAsciiTable;

public class HudFpsElement extends HudMetricElement {
  private HudWatermarkTextFormatter hudWatermarkTextFormatter =
      new HudWatermarkTextFormatter(this, FontAsciiTable.index4);
  private HudFpsLabelFormatter hudFpsLabelFormatter = new HudFpsLabelFormatter(this);

  public HudFpsElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting22;
    super.modeSetting2 = super.hud.modeSetting23;
    super.intSetting = super.hud.intSetting22;
    super.intSetting2 = super.hud.intSetting23;
    super.booleanSetting = super.hud.booleanSetting20;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    super.fastArrayList2.update();
    if (this.isActive()) {
      super.fastArrayList2.matchesObject(this.hudWatermarkTextFormatter);
      super.fastArrayList2.matchesObject(this.hudFpsLabelFormatter);
    }

    super.color = 4;
    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final boolean isActive() {
    return super.hud.booleanSetting20.isActive();
  }
}

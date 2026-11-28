package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.FontAsciiTable;

public class HudTpsElement extends HudMetricElement {
  private HudWatermarkTextFormatter hudWatermarkTextFormatter =
      new HudWatermarkTextFormatter(this, FontAsciiTable.index6);
  private HudTpsLabelFormatter hudTpsLabelFormatter = new HudTpsLabelFormatter(this);

  public HudTpsElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting24;
    super.modeSetting2 = super.hud.modeSetting25;
    super.intSetting = super.hud.intSetting24;
    super.intSetting2 = super.hud.intSetting25;
    super.booleanSetting = super.hud.booleanSetting22;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    super.fastArrayList2.update();
    if (this.isActive()) {
      super.fastArrayList2.matchesObject(this.hudWatermarkTextFormatter);
      super.fastArrayList2.matchesObject(this.hudTpsLabelFormatter);
    }

    super.color = 4;
    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final boolean isActive() {
    return super.hud.booleanSetting22.isActive();
  }
}

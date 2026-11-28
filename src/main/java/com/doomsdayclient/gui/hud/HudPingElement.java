package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.FontAsciiTable;

public class HudPingElement extends HudMetricElement {
  private HudWatermarkTextFormatter hudWatermarkTextFormatter =
      new HudWatermarkTextFormatter(this, FontAsciiTable.index5);
  private HudPingLabelFormatter hudPingLabelFormatter = new HudPingLabelFormatter(this);

  public HudPingElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting26;
    super.modeSetting2 = super.hud.modeSetting27;
    super.intSetting = super.hud.intSetting26;
    super.intSetting2 = super.hud.intSetting27;
    super.booleanSetting = super.hud.booleanSetting21;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    super.fastArrayList2.update();
    if (this.isActive()) {
      super.fastArrayList2.matchesObject(this.hudWatermarkTextFormatter);
      super.fastArrayList2.matchesObject(this.hudPingLabelFormatter);
    }

    super.color = 4;
    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final boolean isActive() {
    return super.hud.booleanSetting21.isActive();
  }
}

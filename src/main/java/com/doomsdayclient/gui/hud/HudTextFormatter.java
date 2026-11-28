package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;

public abstract class HudTextFormatter {
  public int index;
  public int count;
  public final HudMetricElement hudMetricElement;

  public HudTextFormatter(HudMetricElement hudMetricElement2) {
    this.hudMetricElement = hudMetricElement2;
  }

  public void execute() {}

  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {}

  public int getInt(UiRenderHelper uiRenderHelper) {
    return 0;
  }

  public int findInt(UiRenderHelper uiRenderHelper) {
    return 0;
  }
}

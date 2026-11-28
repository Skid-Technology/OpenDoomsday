package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class HudTpsLabelFormatter extends HudLabeledMetricFormatter {
  private ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();

  public HudTpsLabelFormatter(HudTpsElement hudTpsElement) {
    super(hudTpsElement, null);
    super.protectedCharSequence = this.protectedStringBuilder;
  }

  @Override
  public final void execute() {
    double doubleValue = super.hudMetricElement.hud.getDouble();
    this.protectedStringBuilder.append2();
    this.protectedStringBuilder.appendDouble(doubleValue);
    this.protectedStringBuilder.appendChar(' ');
    this.protectedStringBuilder.appendProtectedCharSeque(StringTable.STR_TPS);
  }

  @Override
  public final int findInt(UiRenderHelper uiRenderHelper) {
    return super.hudMetricElement.getAbstractFontRender().getInt(super.protectedCharSequence);
  }

  @Override
  public final int getInt(UiRenderHelper uiRenderHelper) {
    return super.hudMetricElement.getAbstractFontRender().getInt();
  }
}

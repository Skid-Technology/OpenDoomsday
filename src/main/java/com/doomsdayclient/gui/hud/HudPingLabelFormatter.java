package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class HudPingLabelFormatter extends HudLabeledMetricFormatter {
  private ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();

  public HudPingLabelFormatter(HudPingElement hudPingElement) {
    super(hudPingElement, null);
    super.protectedCharSequence = this.protectedStringBuilder;
  }

  @Override
  public final void execute() {
    int intValue = super.hudMetricElement.hud.readInt();
    this.protectedStringBuilder.append2();
    this.protectedStringBuilder.appendInt(intValue);
    this.protectedStringBuilder.appendChar(' ');
    this.protectedStringBuilder.appendProtectedCharSeque(StringTable.STR_MS2);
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

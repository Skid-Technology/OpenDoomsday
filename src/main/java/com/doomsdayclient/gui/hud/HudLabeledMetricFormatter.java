package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;

public class HudLabeledMetricFormatter extends HudTextFormatter {
  public ProtectedCharSequence protectedCharSequence;

  public HudLabeledMetricFormatter(
      HudMetricElement hudMetricElement2, ProtectedString protectedCharSequence2) {
    super(hudMetricElement2);
    this.protectedCharSequence = protectedCharSequence2;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (super.hudMetricElement.hud.booleanSetting26.isActive()) {
      AbstractFontRenderer abstractFontRender = super.hudMetricElement.getAbstractFontRender();
      RenderHelper renderHelper = uiRenderHelper.getRenderHelper();
      ProtectedCharSequence protectedCharSequence2 = this.protectedCharSequence;
      float sum = super.index + super.hudMetricElement.getFloat();
      float sum2 = super.count + super.hudMetricElement.getFloat();
      int intValue = ClickGuiTheme.createInt(-1, super.hudMetricElement.hud.floatSetting12.getX());
      abstractFontRender.createFloat(renderHelper, protectedCharSequence2, sum, sum2, intValue);
    }

    uiRenderHelper.applyAbstractFontRender(
        super.hudMetricElement.getAbstractFontRender(),
        this.protectedCharSequence,
        super.index,
        super.count,
        -1);
  }

  @Override
  public int findInt(UiRenderHelper uiRenderHelper) {
    return super.hudMetricElement.getAbstractFontRender().findInt(this.protectedCharSequence);
  }

  @Override
  public int getInt(UiRenderHelper uiRenderHelper) {
    return super.hudMetricElement.getAbstractFontRender().getInt();
  }
}

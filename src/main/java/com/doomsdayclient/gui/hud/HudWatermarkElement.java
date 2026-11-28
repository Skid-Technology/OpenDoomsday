package com.doomsdayclient.gui.hud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class HudWatermarkElement extends HudMetricElement {
  private BitmapFontRenderer bitmapFontRenderer;
  private float x;
  private HudVersionTextFormatter hudVersionTextFormatter = new HudVersionTextFormatter(this);
  private HudLabeledMetricFormatter hudLabeledMetricFormatter =
      new HudLabeledMetricFormatter(this, StringTable.STR_DOOMSDAY);
  private HudLabeledMetricFormatter hudLabeledMetricFormatter2 =
      new HudLabeledMetricFormatter(this, DoomsDay.getProtectedString());

  public HudWatermarkElement(Hud hud2) {
    super(hud2);
  }

  public final void clearState() {
    super.modeSetting = super.hud.modeSetting20;
    super.modeSetting2 = super.hud.modeSetting21;
    super.intSetting = super.hud.intSetting20;
    super.intSetting2 = super.hud.intSetting21;
    super.booleanSetting = super.hud.booleanSetting19;
  }

  @Override
  public final AbstractFontRenderer getAbstractFontRender() {
    if (this.bitmapFontRenderer == null) {
      int intValue =
          ModuleFactory.getInt(
              super.hud.buttonSetting5.getFontDescriptor2().count * super.hud.readFloat());
      this.bitmapFontRenderer =
          super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              super.hud.buttonSetting5.getFontDescriptor2().appendFloat(intValue),
              super.hud.buttonSetting5.getProtectedStrings2());
    }

    return this.bitmapFontRenderer;
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.refresh();
    int count2 =
        ModuleFactory.getInt(
            super.hud.buttonSetting5.getFontDescriptor2().count * uiRenderHelper.x);
    if (this.bitmapFontRenderer == null) {
      this.bitmapFontRenderer =
          super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
              super.hud.buttonSetting5.getFontDescriptor2().appendFloat(count2),
              super.hud.buttonSetting5.getProtectedStrings2());
    }

    if (!this.bitmapFontRenderer
        .getFontDescriptor()
        .matchesProtectedString(
            super.hud.buttonSetting5.getFontDescriptor2().protectedString,
            super.hud.buttonSetting5.getFontDescriptor2().index,
            count2)) {
      this.bitmapFontRenderer.applyFontDescriptor(
          super.hud.buttonSetting5.getFontDescriptor2().appendFloat(count2));
      this.bitmapFontRenderer.setProtectedStringArray(
          super.hud.buttonSetting5.getProtectedStrings2());
    }

    super.fastArrayList2.update();
    if (super.hud.modeSetting19.getInt() == 0) {
      super.fastArrayList2.matchesObject(this.hudVersionTextFormatter);
    } else if (super.hud.modeSetting19.getInt() == 1) {
      super.fastArrayList2.matchesObject(this.hudLabeledMetricFormatter);
    }

    if (super.hud.booleanSetting25.isActive()) {
      super.fastArrayList2.matchesObject(this.hudLabeledMetricFormatter2);
    }

    super.color = 4;
    super.count = 0;

    for (int index2 = 0; index2 < super.fastArrayList2.getIndex(); index2++) {
      if ((count2 =
              ((HudTextFormatter) super.fastArrayList2.getObject(index2)).getInt(uiRenderHelper))
          > super.count) {
        super.count = count2;
      }
    }

    if (super.hud.booleanSetting23.isActive()) {
      super.delay = ModuleFactory.getInt(super.hud.intSetting17.getIndex() * uiRenderHelper.x);
    } else {
      super.delay = super.count;
    }

    count2 = 0 + MathHelper.computeInt((super.delay - super.count) / 2, 0);

    for (int index3 = 0; index3 < super.fastArrayList2.getIndex(); index3++) {
      HudTextFormatter hudTextFormatter = (HudTextFormatter) super.fastArrayList2.getObject(index3);
      count2 += hudTextFormatter.findInt(uiRenderHelper);
      if (index3 < super.fastArrayList2.getIndex() - 1) {
        count2 += super.color;
      }
    }

    count2 += MathHelper.computeInt((super.delay - super.count) / 2, 0);
    super.offset = count2;
    if (!this.isActive()) {
      super.offset = 0;
    }

    if (this.append() != null && super.hud.booleanSetting24.isActive()) {
      super.offset += 6;
    }
  }

  @Override
  public final boolean isActive() {
    return super.hud.booleanSetting19.isActive();
  }

  @Override
  public final float getFloat() {
    return this.x;
  }
}

package com.doomsdayclient.jvm;

import com.doomsdayclient.gui.render.UiItemRendererAdapter1_21_6;
import com.doomsdayclient.mc.registry.Registry1_21_6;

public final class FontResource1_21_6 implements Registry1_21_6 {
  public final UiItemRendererAdapter1_21_6 uiItemRendererAdapter1_21_;

  public FontResource1_21_6(UiItemRendererAdapter1_21_6 uiItemRendererAdapter1_21_2) {
    this.uiItemRendererAdapter1_21_ = uiItemRendererAdapter1_21_2;
  }

  @Override
  public final void applyIntArray(int[] integers, int intValue, int intValue2) {
    UiItemRendererAdapter1_21_6 uiItemRendererAdapter1_21_2 = this.uiItemRendererAdapter1_21_;
    this.uiItemRendererAdapter1_21_.uiItemRenderer1_21_6.guiFontResourceCoordinator
        .setFontResourceTask(
            new FontResource(
                uiItemRendererAdapter1_21_2.uiItemRenderer1_21_6,
                integers,
                uiItemRendererAdapter1_21_2.atlasDrawQuadAdapter,
                uiItemRendererAdapter1_21_2.atlasDrawQuadAdapter2,
                intValue,
                intValue2,
                uiItemRendererAdapter1_21_2.index,
                uiItemRendererAdapter1_21_2.count,
                uiItemRendererAdapter1_21_2.x));
  }
}

package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSmA;

public class BlockIconButton1_13_1 extends BlockIconButton {
  public float distance;
  public float factor;
  public MC_CLASSmA mcmA;
  public ProtectedString protectedString2;
  public boolean ready;

  public BlockIconButton1_13_1() {}

  public BlockIconButton1_13_1(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index32 = super.guiContainer.index3;
    int index42 = super.guiContainer.index4;
    int index52 = super.guiContainer.index5;
    int index62 = super.guiContainer.index6;
    uiRenderHelper.applyInt(index32, index42, index52, index62);
    int index112 = super.index11;
    int index122 = super.index12;
    int index132 = super.index13;
    int index142 = super.index14;
    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * super.range);
    index132 -= index112;
    index142 -= index122;
    uiRenderHelper.applyUiItemRenderer(
        uiItemRenderer, this.mcmA, index112, index122, index132, index142);
    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    if (this.ready && this.protectedString2 != null) {
      super.guiActionListener.applyProtectedString(
          this.protectedString2, (int) this.distance, (int) this.factor);
    }

    uiRenderHelper.applyInt(index32, index42, index52, index62);
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * 1.25F);
    uiRenderHelper.applyUiItemRenderer(uiItemRenderer, this.mcmA, super.mode, super.state);
    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    if (this.ready && this.protectedString2 != null) {
      super.guiActionListener.applyProtectedString(
          this.protectedString2, (int) this.distance, (int) this.factor);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
  }

  @Override
  public void applyFloat(float distance2, float factor2) {
    this.ready = true;
    this.distance = distance2;
    this.factor = factor2;
  }

  @Override
  public void execute() {
    this.ready = false;
  }

  @Override
  public void setObject(Object mcmA2) {
    this.mcmA = (MC_CLASSmA) mcmA2;
  }

  @Override
  public void applyFloat(float distance2, float factor2, float floatValue, float floatValue2) {
    this.distance = distance2;
    this.factor = factor2;
  }

  @Override
  public void applyFloat(float distance2, float factor2, int intValue) {
    this.distance = distance2;
    this.factor = factor2;
  }

  @Override
  public void setProtectedString2(ProtectedString protectedString22) {
    this.protectedString2 = protectedString22;
  }
}

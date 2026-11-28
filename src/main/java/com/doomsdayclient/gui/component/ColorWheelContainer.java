package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.render.RenderHelper;

public final class ColorWheelContainer extends FlexPanelContainer {
  private float speed;
  private float range;

  public ColorWheelContainer() {}

  public ColorWheelContainer(float floatValue, float floatValue2) {
    this.updateFloat(0.0F, 0.0F, floatValue, floatValue2);
  }

  @Override
  public final void update() {
    if (super.guiContainer != null) {
      super.offset = super.guiContainer.offset;
      super.capacity = super.guiContainer.capacity;
      super.delay = super.guiContainer.delay;
      super.ticks = super.guiContainer.ticks;
    }

    for (int index17 = 0; index17 < super.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) super.fastArrayList.getObject(index17)).hasActive()) {
        guiComponent.d_();
        guiComponent.update();
        if (guiComponent.expandableModulePanel != null) {
          guiComponent.expandableModulePanel.d_();
          guiComponent.expandableModulePanel.update();
        }
      }
    }
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    uiRenderHelper.applyInt(
        super.guiContainer.index3,
        super.guiContainer.index4,
        super.guiContainer.index5,
        super.guiContainer.index6 + 100);
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    this.updateUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks + 100);
    this.applyUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    renderHelper.writeFloat(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks + 100);
    this.updateRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final boolean matchesFloat(float floatValue, float floatValue2) {
    if (!super.active) {
      return false;
    } else if (floatValue >= super.guiContainer.capacity
        && floatValue <= super.guiContainer.delay
        && floatValue2 >= super.guiContainer.offset
        && floatValue2 <= super.guiContainer.ticks) {
      return true;
    } else {
      if (super.running) {
        for (int index17 = super.fastArrayList.getIndex() - 1; index17 >= 0; index17 += -1) {
          if (((GuiComponent) super.fastArrayList.getObject(index17))
              .matchesFloat(floatValue, floatValue2)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    super.applyGuiComponent(guiComponent, floatValue, floatValue2, floatValue3, floatValue4);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute14();
    ((HueSaturationPanel) super.guiContainer).execute2();
  }

  @Override
  public final void writeGuiComponent(GuiComponent guiComponent, float floatValue) {
    super.writeGuiComponent(guiComponent, floatValue);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute2();
  }

  @Override
  public final void processGuiComponent(GuiComponent guiComponent, float floatValue) {
    super.processGuiComponent(guiComponent, floatValue);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute2();
  }

  @Override
  public final void applyGuiComponent(GuiComponent guiComponent, float floatValue) {
    super.applyGuiComponent(guiComponent, floatValue);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute14();
  }

  @Override
  public final void updateGuiComponent(GuiComponent guiComponent, float floatValue) {
    super.updateGuiComponent(guiComponent, floatValue);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute14();
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent, float floatValue, float floatValue2) {
    super.applyGuiComponent(guiComponent, floatValue, floatValue2);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute14();
    ((HueSaturationPanel) super.guiContainer).execute2();
  }

  @Override
  public final void updateGuiComponent(
      GuiComponent guiComponent, float floatValue, float floatValue2) {
    super.updateGuiComponent(guiComponent, floatValue, floatValue2);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute14();
    ((HueSaturationPanel) super.guiContainer).execute2();
  }

  @Override
  public final void applyGuiComponent(GuiComponent guiComponent, boolean flag) {
    super.applyGuiComponent(guiComponent, flag);
    this.refresh();
    ((HueSaturationPanel) super.guiContainer).execute14();
    ((HueSaturationPanel) super.guiContainer).execute2();
  }

  @Override
  public final boolean matchesGuiComponent(GuiComponent guiComponent) {
    boolean flag = super.matchesGuiComponent(guiComponent);
    this.refresh();
    return flag;
  }

  @Override
  public final boolean supportsGuiComponent(GuiComponent guiComponent) {
    boolean flag = super.supportsGuiComponent(guiComponent);
    this.refresh();
    return flag;
  }

  @Override
  public final boolean containsGuiComponent(GuiComponent guiComponent) {
    super.containsGuiComponent(guiComponent);
    this.refresh();
    return true;
  }

  private void refresh() {
    if (!super.fastArrayList.isActive()) {
      float range2 = 0.0F;
      float speed2 = 0.0F;

      for (int index17 = 0; index17 < super.fastArrayList.getIndex(); index17++) {
        GuiComponent guiComponent;
        if ((guiComponent = (GuiComponent) super.fastArrayList.getObject(index17)).hasActive()) {
          float floatValue = guiComponent.getFloat4();
          float floatValue2 = guiComponent.getFloat3();
          if (floatValue > range2 || range2 == 0.0F) {
            range2 = floatValue;
          }

          if (floatValue2 > speed2 || speed2 == 0.0F) {
            speed2 = floatValue2;
          }
        }
      }

      this.speed = speed2;
      this.range = range2;
    } else {
      this.speed = super.z;
      this.range = super.width;
    }

    ((HueSaturationPanel) super.guiContainer).execute14();
    ((HueSaturationPanel) super.guiContainer).execute2();
  }

  public final float getSpeed() {
    return this.speed;
  }

  public final float getRange() {
    return this.range;
  }
}

package com.doomsdayclient.gui.component;

public class SliderTrackComponent extends SettingRowPanel {
  private boolean dirty = true;
  private boolean focused = true;
  public int index17;

  public SliderTrackComponent() {}

  public SliderTrackComponent(float floatValue, float floatValue2) {
    this.updateFloat(0.0F, 0.0F, floatValue, floatValue2);
  }

  @Override
  public final void updateGuiComponent(
      GuiComponent guiComponent, float floatValue, float floatValue2) {
    super.updateGuiComponent(guiComponent, floatValue, floatValue2);
  }

  public void setGuiContainer(GuiContainer guiContainer2) {
    if (guiContainer2.getY() < 0.0F) {
      guiContainer2.dispatch(guiContainer2.getX(), 0.0F);
    }

    if (guiContainer2.getY() + guiContainer2.getWidth() > super.scale) {
      guiContainer2.dispatch(guiContainer2.getX(), super.scale - guiContainer2.getWidth());
    }

    this.matchesGuiContainer(guiContainer2);
    if (super.clickGuiRangeSliderAction != null) {
      super.clickGuiRangeSliderAction.execute();
    }

    this.execute2();
  }

  public void applyGuiContainer(GuiContainer guiContainer2) {
    this.matchesGuiContainer(guiContainer2);
    float total = 0.0F;

    for (int index18 = 0; index18 < super.fastArrayList2.getIndex(); index18++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) super.fastArrayList2.getObject(index18)).hasActive()) {
        if (guiComponent != guiContainer2) {
          guiComponent.dispatch(guiComponent.getX(), total);
        }

        total += guiComponent.getWidth() + super.speed;
      }
    }

    if (super.clickGuiRangeSliderAction != null) {
      super.clickGuiRangeSliderAction.execute();
    }
  }

  public final void writeGuiContainer(GuiContainer guiContainer2) {
    this.index17 = super.fastArrayList2.getInt(guiContainer2);
  }

  public final boolean isFocused() {
    return this.focused;
  }

  public final void setFocused(boolean focused2) {
    this.focused = focused2;
  }

  @Override
  public final boolean isValid() {
    return this.dirty;
  }

  public final void reset6() {
    this.dirty = false;
  }

  @Override
  public boolean matchesGuiComponent(GuiComponent guiComponent) {
    return super.matchesGuiComponent(guiComponent);
  }

  @Override
  public boolean supportsGuiComponent(GuiComponent guiComponent) {
    return super.supportsGuiComponent(guiComponent);
  }
}

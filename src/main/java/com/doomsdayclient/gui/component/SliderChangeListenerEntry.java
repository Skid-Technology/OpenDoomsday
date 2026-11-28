package com.doomsdayclient.gui.component;

public class SliderChangeListenerEntry {
  public GuiComponent guiComponent;
  public int index;
  public float x = 1.0F;
  public float y = 1.0F;
  public int count;
  public int size;
  public boolean enabled;
  public float z;
  public float width;
  public SliderChangeListener sliderChangeListener;

  public final void setSliderChangeListen(SliderChangeListenerEntry sliderChangeListen) {
    this.guiComponent = sliderChangeListen.guiComponent;
    this.index = sliderChangeListen.index;
    this.y = sliderChangeListen.y;
    this.count = sliderChangeListen.count;
    this.size = sliderChangeListen.size;
    this.z = sliderChangeListen.z;
    this.width = sliderChangeListen.width;
    this.enabled = sliderChangeListen.enabled;
    this.sliderChangeListener = sliderChangeListen.sliderChangeListener;
  }

  public final float getFloat() {
    if (this.index == 6) {
      return this.y;
    } else {
      return this.index == 7 ? 1.0F - this.y : 1.0F;
    }
  }
}

package com.doomsdayclient.gui.render;

import com.doomsdayclient.gui.component.SliderChangeListenerEntry;

public class UiRenderHelperEntry {
  public SliderChangeListenerEntry sliderChangeListenerEntry = new SliderChangeListenerEntry();
  private final SliderChangeListenerEntry[] sliderChangeListenerEntries =
      new SliderChangeListenerEntry[128];
  private int index;

  public UiRenderHelperEntry() {
    for (int sliderChangeListenerEntryIndex = 0;
        sliderChangeListenerEntryIndex < this.sliderChangeListenerEntries.length;
        sliderChangeListenerEntryIndex++) {
      this.sliderChangeListenerEntries[sliderChangeListenerEntryIndex] =
          new SliderChangeListenerEntry();
    }
  }

  public final void update() {
    this.sliderChangeListenerEntries[this.index].setSliderChangeListen(
        this.sliderChangeListenerEntry);
    this.index++;
  }

  public final void refresh() {
    this.index--;
    this.sliderChangeListenerEntry.setSliderChangeListen(
        this.sliderChangeListenerEntries[this.index]);
  }

  public final int getInt(int intValue) {
    if (this.sliderChangeListenerEntry.index == 9 && this.sliderChangeListenerEntry.y != 1.0F) {
      int intValue2 = intValue >>> 24;
      int intValue3 = intValue >> 16 & 0xFF;
      int intValue4 = intValue >> 8 & 0xFF;
      intValue &= 255;
      return (int) (intValue2 * this.sliderChangeListenerEntry.y) << 24
          | intValue3 << 16
          | intValue4 << 8
          | intValue;
    } else {
      return intValue;
    }
  }
}

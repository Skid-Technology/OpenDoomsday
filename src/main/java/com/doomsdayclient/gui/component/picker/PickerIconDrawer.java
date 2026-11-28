package com.doomsdayclient.gui.component.picker;

public interface PickerIconDrawer {
  void applyItemPickerComponen(
      ItemPickerComponent itemPickerComponent, ItemEntryResolver itemEntryResolver);

  void updateItemPickerComponen(
      ItemPickerComponent itemPickerComponent, ItemEntryResolver itemEntryResolver);
}

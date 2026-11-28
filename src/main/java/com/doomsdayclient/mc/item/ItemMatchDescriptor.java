package com.doomsdayclient.mc.item;

import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.PickerIconDrawer;
import com.doomsdayclient.json.JsonArray;

public interface ItemMatchDescriptor {
  void setItemPickerComponen(ItemPickerComponent itemPickerComponen);

  void setJsonArray(JsonArray jsonArray);

  void update();

  JsonArray getJsonArray();

  void execute();

  void setPickerIconDrawer(PickerIconDrawer pickerIconDrawer);
}

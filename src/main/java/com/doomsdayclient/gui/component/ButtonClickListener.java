package com.doomsdayclient.gui.component;

import com.doomsdayclient.input.KeyNameRegistry;

public interface ButtonClickListener {
  void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry);
}

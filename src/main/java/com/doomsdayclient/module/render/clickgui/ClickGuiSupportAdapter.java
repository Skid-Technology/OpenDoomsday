package com.doomsdayclient.module.render.clickgui;

import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.json.JsonObject;

public interface ClickGuiSupportAdapter {
  ClickGuiSupport getClickGuiSupport();

  JsonObject getJsonObject();

  boolean isActive();

  GuiActionListener getGuiActionListener();

  boolean isValid();
}

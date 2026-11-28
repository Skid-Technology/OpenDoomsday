package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ConfigBrowserListAction implements ButtonClickListener {
  private final ConfigBrowserDialog configBrowserDialog;

  public ConfigBrowserListAction(ConfigBrowserDialog configBrowserDialog2) {
    super();
    this.configBrowserDialog = configBrowserDialog2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.configBrowserDialog.updateFloat(floatValue, floatValue2, keyNameRegistry);
  }
}

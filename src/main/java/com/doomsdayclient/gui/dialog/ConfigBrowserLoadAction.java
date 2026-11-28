package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;

public final class ConfigBrowserLoadAction implements ButtonClickListener {
  private final ConfigBrowserDialog configBrowserDialog;
  private final ModuleManager moduleManager;
  private final ConfigListItem configListItem;

  public ConfigBrowserLoadAction(
      ConfigBrowserDialog configBrowserDialog2,
      ModuleManager moduleManager2,
      ConfigListItem configListItem2) {
    super();
    this.configBrowserDialog = configBrowserDialog2;
    this.moduleManager = moduleManager2;
    this.configListItem = configListItem2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.moduleManager.profileManager.containsProtectedString(
        new ProtectedString(this.configListItem.getProtectedCharSequence()));
  }
}

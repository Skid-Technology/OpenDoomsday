package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.gui.component.SettingsColumnContainer;

public final class ClickGuiScreenActionFactory implements ClickGuiScreenActionListenerEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final SettingsColumnContainer settingsColumnContainer;

  public ClickGuiScreenActionFactory(
      ClickGuiScreen clickGuiScreen2, SettingsColumnContainer settingsColumnContainer2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.settingsColumnContainer = settingsColumnContainer2;
  }

  @Override
  public final void setSettingRowPanel(SettingRowPanel settingRowPanel) {
    this.settingsColumnContainer.setFloat6(settingRowPanel.getRed() + 2.0F);
  }
}

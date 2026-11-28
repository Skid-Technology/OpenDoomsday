package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ClickGuiButtonClickActionResolver implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final FlexPanelContainer flexPanelContainer;
  private final SettingRowPanel settingRowPanel;

  public ClickGuiButtonClickActionResolver(
      ClickGuiScreen clickGuiScreen2,
      FlexPanelContainer flexPanelContainer2,
      SettingRowPanel settingRowPanel2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.flexPanelContainer = flexPanelContainer2;
    this.settingRowPanel = settingRowPanel2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.flexPanelContainer.applyBoolean(false);
    this.settingRowPanel.applyBoolean(true);
  }
}

package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.ScrollableListContainer;
import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.input.KeyNameRegistry;

public final class ClickGuiButtonClickActionStrategy implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final SettingRowPanel settingRowPanel;
  private final FlexPanelContainer flexPanelContainer;
  private final HueSaturationPanel hueSaturationPanel;
  private final ScrollableListContainer scrollableListContainer;

  public ClickGuiButtonClickActionStrategy(
      ClickGuiScreen clickGuiScreen2,
      SettingRowPanel settingRowPanel2,
      FlexPanelContainer flexPanelContainer2,
      HueSaturationPanel hueSaturationPanel2,
      ScrollableListContainer scrollableListContainer2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.settingRowPanel = settingRowPanel2;
    this.flexPanelContainer = flexPanelContainer2;
    this.hueSaturationPanel = hueSaturationPanel2;
    this.scrollableListContainer = scrollableListContainer2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.settingRowPanel.applyBoolean(true);
    this.flexPanelContainer.applyBoolean(false);
    this.hueSaturationPanel.setFloat4(this.scrollableListContainer.getZ2() - 4.0F);
  }
}

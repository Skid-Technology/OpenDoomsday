package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ScrollableListContainer;
import com.doomsdayclient.gui.component.SettingRowPanel;

public final class ClickGuiScreenActionListener implements ClickGuiScreenActionListenerEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final SettingRowPanel settingRowPanel;
  private final float x;
  private final int index;
  private final ScrollableListContainer scrollableListContainer;

  public ClickGuiScreenActionListener(
      ClickGuiScreen clickGuiScreen2,
      SettingRowPanel settingRowPanel2,
      float x2,
      int index2,
      ScrollableListContainer scrollableListContainer2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.settingRowPanel = settingRowPanel2;
    this.x = x2;
    this.index = index2;
    this.scrollableListContainer = scrollableListContainer2;
  }

  @Override
  public final void setSettingRowPanel(SettingRowPanel settingRowPanel2) {
    float total;
    if (this.settingRowPanel.getWidth() == 0.0F) {
      total = this.x + 4.0F;
    } else {
      total = this.settingRowPanel.getRed() + this.x + 4.0F + 2.0F;
    }

    if (this.index == 1) {
      total += 14.0F;
    }

    this.scrollableListContainer.setFloat6(total);
  }
}

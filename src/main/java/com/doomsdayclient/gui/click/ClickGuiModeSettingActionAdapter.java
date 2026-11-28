package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CheckableToggleRow;
import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.ScrollableListContainer;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.setting.ModeSetting;

public final class ClickGuiModeSettingActionAdapter implements ClickGuiModeSettingActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final ModeSetting modeSetting;
  private final ClickGuiModeSettingAction clickGuiModeSettingAction;
  private final ModuleFactory moduleFactory;
  private final ScrollableListContainer scrollableListContainer;
  private final ModuleToggleCard moduleToggleCard;

  public ClickGuiModeSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      ModeSetting modeSetting2,
      ClickGuiModeSettingAction clickGuiModeSettingAction2,
      ModuleFactory moduleFactory2,
      ScrollableListContainer scrollableListContainer2,
      ModuleToggleCard moduleToggleCard2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.modeSetting = modeSetting2;
    this.clickGuiModeSettingAction = clickGuiModeSettingAction2;
    this.moduleFactory = moduleFactory2;
    this.scrollableListContainer = scrollableListContainer2;
    this.moduleToggleCard = moduleToggleCard2;
  }

  @Override
  public final void applyCheckableToggleRow(
      CheckableToggleRow checkableToggleRow, int intValue, boolean flag) {
    if (flag) {
      this.modeSetting.applyInt(checkableToggleRow.getIndex17(), this.clickGuiModeSettingAction);
    }

    if (this.modeSetting.getInt() != intValue
        && this.moduleFactory.matchesSetting(this.modeSetting)) {
      this.clickGuiScreen.applyScrollableListCont(
          this.scrollableListContainer, this.moduleToggleCard);
    }
  }
}

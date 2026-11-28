package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ComboBoxComponent;
import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.ScrollableListContainer;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.setting.ModeSetting;

public final class ModeSettingActionAdapter implements ClickGuiScreenActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final ModeSetting modeSetting;
  private final ComboBoxComponent comboBoxComponent;
  private final ModeSettingAction modeSettingAction;
  private final ModuleFactory moduleFactory;
  private final ScrollableListContainer scrollableListContainer;
  private final ModuleToggleCard moduleToggleCard;

  public ModeSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      ModeSetting modeSetting2,
      ComboBoxComponent comboBoxComponent2,
      ModeSettingAction modeSettingAction2,
      ModuleFactory moduleFactory2,
      ScrollableListContainer scrollableListContainer2,
      ModuleToggleCard moduleToggleCard2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.modeSetting = modeSetting2;
    this.comboBoxComponent = comboBoxComponent2;
    this.modeSettingAction = modeSettingAction2;
    this.moduleFactory = moduleFactory2;
    this.scrollableListContainer = scrollableListContainer2;
    this.moduleToggleCard = moduleToggleCard2;
  }

  @Override
  public final void applyComboBoxComponent(
      ComboBoxComponent comboBoxComponent2, int intValue, boolean flag) {
    if (flag) {
      if (this.modeSetting.isActive()) {
        this.modeSetting.applyProtectedString(
            this.comboBoxComponent.getProtectedString(), this.modeSettingAction);
      } else {
        this.modeSetting.applyInt(this.comboBoxComponent.getIndex17(), this.modeSettingAction);
      }
    }

    if (this.modeSetting.getInt() != intValue
        && this.moduleFactory.matchesSetting(this.modeSetting)) {
      this.clickGuiScreen.applyScrollableListCont(
          this.scrollableListContainer, this.moduleToggleCard);
    }
  }
}

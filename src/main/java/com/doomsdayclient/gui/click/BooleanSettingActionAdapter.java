package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.CheckboxComponentEntry;
import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.ScrollableListContainer;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.setting.BooleanSetting;

public final class BooleanSettingActionAdapter implements CheckboxComponentEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final BooleanSetting booleanSetting;
  private final BooleanSettingAction booleanSettingAction;
  private final ModuleFactory moduleFactory;
  private final ScrollableListContainer scrollableListContainer;
  private final ModuleToggleCard moduleToggleCard;

  public BooleanSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      BooleanSetting booleanSetting2,
      BooleanSettingAction booleanSettingAction2,
      ModuleFactory moduleFactory2,
      ScrollableListContainer scrollableListContainer2,
      ModuleToggleCard moduleToggleCard2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.booleanSetting = booleanSetting2;
    this.booleanSettingAction = booleanSettingAction2;
    this.moduleFactory = moduleFactory2;
    this.scrollableListContainer = scrollableListContainer2;
    this.moduleToggleCard = moduleToggleCard2;
  }

  @Override
  public final void applyCheckboxComponent(
      CheckboxComponent checkboxComponent, boolean flag, boolean flag2) {
    if (flag2) {
      this.booleanSetting.applyBoolean(
          checkboxComponent.isInitialized(), this.booleanSettingAction);
    }

    if (this.booleanSetting.isActive() != flag
        && this.moduleFactory.matchesSetting(this.booleanSetting)) {
      this.clickGuiScreen.applyScrollableListCont(
          this.scrollableListContainer, this.moduleToggleCard);
    }
  }
}

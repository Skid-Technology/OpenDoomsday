package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntry;
import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.setting.ArgbColorSetting;

public final class ClickGuiColorSettingActionFactory implements ColorHexInputActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final ArgbColorSetting argbColorSetting;
  private final ClickGuiColorSettingActionBridge clickGuiColorSettingAction;

  public ClickGuiColorSettingActionFactory(
      ClickGuiScreen clickGuiScreen2,
      ArgbColorSetting argbColorSetting2,
      ClickGuiColorSettingActionBridge clickGuiColorSettingAction2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.argbColorSetting = argbColorSetting2;
    this.clickGuiColorSettingAction = clickGuiColorSettingAction2;
  }

  @Override
  public final void applyColorPickerDialogC(
      ColorPickerDialogComponent colorPickerDialogComponent, boolean flag) {
    if (flag) {
      this.argbColorSetting.colorSetting.applyInt(
          colorPickerDialogComponent.getIndex19(),
          colorPickerDialogComponent.getIndex20(),
          colorPickerDialogComponent.getIndex21(),
          colorPickerDialogComponent.getIndex22(),
          this.clickGuiColorSettingAction);
    }
  }
}

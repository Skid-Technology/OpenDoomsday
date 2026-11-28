package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntry;
import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.setting.ArgbColorSetting;

public final class ClickGuiColorSettingActionSupport implements ColorHexInputActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final ArgbColorSetting argbColorSetting;
  private final ClickGuiColorSettingActionProxy clickGuiColorSettingAction;

  public ClickGuiColorSettingActionSupport(
      ClickGuiScreen clickGuiScreen2,
      ArgbColorSetting argbColorSetting2,
      ClickGuiColorSettingActionProxy clickGuiColorSettingAction2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.argbColorSetting = argbColorSetting2;
    this.clickGuiColorSettingAction = clickGuiColorSettingAction2;
  }

  @Override
  public final void applyColorPickerDialogC(
      ColorPickerDialogComponent colorPickerDialogComponent, boolean flag) {
    if (flag) {
      this.argbColorSetting.colorSetting2.applyInt(
          colorPickerDialogComponent.getIndex19(),
          colorPickerDialogComponent.getIndex20(),
          colorPickerDialogComponent.getIndex21(),
          colorPickerDialogComponent.getIndex22(),
          this.clickGuiColorSettingAction);
    }
  }
}

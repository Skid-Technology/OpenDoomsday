package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntry;
import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.setting.ColorSetting;

public final class ClickGuiColorSettingActionAccessor implements ColorHexInputActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final ColorSetting colorSetting;
  private final ClickGuiColorSettingActionStrategy clickGuiColorSettingAction;

  public ClickGuiColorSettingActionAccessor(
      ClickGuiScreen clickGuiScreen2,
      ColorSetting colorSetting2,
      ClickGuiColorSettingActionStrategy clickGuiColorSettingAction2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.colorSetting = colorSetting2;
    this.clickGuiColorSettingAction = clickGuiColorSettingAction2;
  }

  @Override
  public final void applyColorPickerDialogC(
      ColorPickerDialogComponent colorPickerDialogComponent, boolean flag) {
    if (flag) {
      this.colorSetting.applyInt(
          colorPickerDialogComponent.getIndex19(),
          colorPickerDialogComponent.getIndex20(),
          colorPickerDialogComponent.getIndex21(),
          colorPickerDialogComponent.getIndex22(),
          this.clickGuiColorSettingAction);
    }
  }
}

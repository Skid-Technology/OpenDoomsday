package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ColorHexInputActionEntry;
import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.setting.ColorSetting;

public final class DialogRowSelectAction implements ColorHexInputActionEntry {
  public ColorSetting colorSetting;
  public DialogRowToggleAction dialogRowToggleAction;

  @Override
  public final void applyColorPickerDialogC(
      ColorPickerDialogComponent colorPickerDialogComponent, boolean flag) {
    if (flag && this.colorSetting != null) {
      this.colorSetting.applyInt(
          colorPickerDialogComponent.getIndex19(),
          colorPickerDialogComponent.getIndex20(),
          colorPickerDialogComponent.getIndex21(),
          colorPickerDialogComponent.getIndex22(),
          this.dialogRowToggleAction);
    }
  }
}

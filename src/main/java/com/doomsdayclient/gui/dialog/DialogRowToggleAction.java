package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.gui.component.SliderValueFormatter;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;

public final class DialogRowToggleAction implements ColorSettingVisitor {
  public ColorSetting colorSetting;
  public ColorPickerDialogComponent colorPickerDialogComponent;
  private SliderValueFormatter sliderValueFormatter;

  @Override
  public final void setColorSetting(ColorSetting colorSetting2) {
    if (colorSetting2 == this.colorSetting) {
      if (this.colorPickerDialogComponent != null) {
        this.colorPickerDialogComponent.applyInt(
            colorSetting2.getCount(),
            colorSetting2.getSize(),
            colorSetting2.getLength(),
            colorSetting2.getIndex());
      } else {
        throw new NullPointerException();
      }
    }
  }
}

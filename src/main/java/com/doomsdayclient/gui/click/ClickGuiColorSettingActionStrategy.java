package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;

public final class ClickGuiColorSettingActionStrategy implements ColorSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final ColorPickerDialogComponent colorPickerDialogComponent;

  public ClickGuiColorSettingActionStrategy(
      ClickGuiScreen clickGuiScreen2, ColorPickerDialogComponent colorPickerDialogComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.colorPickerDialogComponent = colorPickerDialogComponent2;
  }

  @Override
  public final void setColorSetting(ColorSetting colorSetting) {
    this.colorPickerDialogComponent.applyInt(
        colorSetting.getCount(),
        colorSetting.getSize(),
        colorSetting.getLength(),
        colorSetting.getIndex());
  }
}

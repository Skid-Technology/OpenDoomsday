package com.doomsdayclient.gui.click;

import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;

public final class ClickGuiColorSettingActionDelegate implements ColorSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiColorSettingActionDelegate(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void setColorSetting(ColorSetting colorSetting) {
    this.clickGuiScreen.clickGuiTheme4.setColorSetting(colorSetting);
  }
}

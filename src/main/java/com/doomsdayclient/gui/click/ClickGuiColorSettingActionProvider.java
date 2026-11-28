package com.doomsdayclient.gui.click;

import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;

public final class ClickGuiColorSettingActionProvider implements ColorSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiColorSettingActionProvider(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void setColorSetting(ColorSetting colorSetting) {
    this.clickGuiScreen.clickGuiTheme3.setColorSetting(colorSetting);
  }
}

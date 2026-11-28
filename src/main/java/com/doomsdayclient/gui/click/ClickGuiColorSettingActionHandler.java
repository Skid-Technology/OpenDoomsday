package com.doomsdayclient.gui.click;

import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;

public final class ClickGuiColorSettingActionHandler implements ColorSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiColorSettingActionHandler(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void setColorSetting(ColorSetting colorSetting) {
    this.clickGuiScreen.clickGuiTheme6.setColorSetting(colorSetting);
  }
}

package com.doomsdayclient.gui.click;

import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;

public final class ClickGuiColorSettingAction implements ColorSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiColorSettingAction(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void setColorSetting(ColorSetting colorSetting) {
    this.clickGuiScreen.clickGuiTheme7.setColorSetting(colorSetting);
    if (this.clickGuiScreen.clickGuiTheme7.getWidth() < 0.2F) {
      this.clickGuiScreen.clickGuiTheme7.setWidth(0.2F);
    }
  }
}

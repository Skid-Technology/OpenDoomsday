package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.visitor.BooleanSettingVisitor;

public final class BooleanSettingAction implements BooleanSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final CheckboxComponent checkboxComponent;

  public BooleanSettingAction(
      ClickGuiScreen clickGuiScreen2, CheckboxComponent checkboxComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.checkboxComponent = checkboxComponent2;
  }

  @Override
  public final void setBooleanSetting(BooleanSetting booleanSetting) {
    this.checkboxComponent.setBoolean(booleanSetting.isActive());
  }
}

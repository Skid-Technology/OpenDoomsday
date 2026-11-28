package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ComboBoxComponent;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.visitor.ModeSettingVisitor;

public final class ModeSettingAction implements ModeSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final ComboBoxComponent comboBoxComponent;

  public ModeSettingAction(ClickGuiScreen clickGuiScreen2, ComboBoxComponent comboBoxComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.comboBoxComponent = comboBoxComponent2;
  }

  @Override
  public final void setModeSetting(ModeSetting modeSetting) {
    if (modeSetting.isActive()) {
      this.comboBoxComponent.setProtectedString(modeSetting.readProtectedString());
    } else {
      this.comboBoxComponent.applyInt(modeSetting.getInt());
    }
  }
}

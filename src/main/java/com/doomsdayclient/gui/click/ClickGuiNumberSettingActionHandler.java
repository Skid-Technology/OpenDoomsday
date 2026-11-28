package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.SettingDescriptionLabel;
import com.doomsdayclient.setting.NumberSetting;
import com.doomsdayclient.setting.visitor.NumberSettingVisitor;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClickGuiNumberSettingActionHandler implements NumberSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final SettingDescriptionLabel settingDescriptionLabel;
  private final ListItemComponent listItemComponent;

  public ClickGuiNumberSettingActionHandler(
      ClickGuiScreen clickGuiScreen2,
      SettingDescriptionLabel settingDescriptionLabel2,
      ListItemComponent listItemComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.settingDescriptionLabel = settingDescriptionLabel2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void setNumberSetting(NumberSetting numberSetting) {
    this.settingDescriptionLabel.onDouble(numberSetting.buildDouble());
    if (numberSetting.isActive()) {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(numberSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendProtectedCharSeque(numberSetting.protectedString4));
    } else {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(numberSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendString(Double.toString(numberSetting.buildDouble())));
    }
  }
}

package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.SettingDescriptionLabel;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClickGuiNumberSettingActionDelegate implements ClickGuiNumberSettingActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final DoubleSetting doubleSetting;
  private final ClickGuiNumberSettingActionHandler clickGuiNumberSettingActio;
  private final ListItemComponent listItemComponent;

  public ClickGuiNumberSettingActionDelegate(
      ClickGuiScreen clickGuiScreen2,
      DoubleSetting doubleSetting2,
      ClickGuiNumberSettingActionHandler clickGuiNumberSettingActio2,
      ListItemComponent listItemComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.doubleSetting = doubleSetting2;
    this.clickGuiNumberSettingActio = clickGuiNumberSettingActio2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void applySettingDescription(
      SettingDescriptionLabel settingDescriptionLabel, boolean flag) {
    if (flag) {
      this.doubleSetting.applyDouble(
          settingDescriptionLabel.getMinX(), this.clickGuiNumberSettingActio);
      if (this.doubleSetting.isActive()) {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.doubleSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendProtectedCharSeque(this.doubleSetting.protectedString4));
        return;
      }

      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(this.doubleSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendString(Double.toString(this.doubleSetting.getX())));
    }
  }
}

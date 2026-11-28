package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.SettingTitleLabel;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.visitor.PrecisionFloatSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class PrecisionFloatSettingAction implements PrecisionFloatSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final SettingTitleLabel settingTitleLabel;
  private final PrecisionFloatSetting precisionFloatSetting;
  private final ListItemComponent listItemComponent;
  private final ProtectedString protectedString;

  public PrecisionFloatSettingAction(
      ClickGuiScreen clickGuiScreen2,
      SettingTitleLabel settingTitleLabel2,
      PrecisionFloatSetting precisionFloatSetting2,
      ListItemComponent listItemComponent2,
      ProtectedString protectedString2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.settingTitleLabel = settingTitleLabel2;
    this.precisionFloatSetting = precisionFloatSetting2;
    this.listItemComponent = listItemComponent2;
    this.protectedString = protectedString2;
  }

  @Override
  public final void setPrecisionFloatSett(PrecisionFloatSetting precisionFloatSett) {
    this.settingTitleLabel.setFloat9(precisionFloatSett.getX());
    this.settingTitleLabel.setFloat10(precisionFloatSett.getY());
    if (this.precisionFloatSetting.isActive()) {
      if (this.precisionFloatSetting.active) {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.protectedString)
                .appendString(Float.toString(this.precisionFloatSetting.getX()))
                .appendChar('%'));
      } else {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.protectedString)
                .appendString(Float.toString(this.precisionFloatSetting.getX())));
      }
    } else if (this.precisionFloatSetting.active) {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(this.protectedString)
              .appendString(Float.toString(this.precisionFloatSetting.getX()))
              .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
              .appendString(Float.toString(this.precisionFloatSetting.getY()))
              .appendChar('%'));
    } else {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(this.protectedString)
              .appendString(Float.toString(this.precisionFloatSetting.getX()))
              .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
              .appendString(Float.toString(this.precisionFloatSetting.getY())));
    }
  }
}

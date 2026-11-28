package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.SettingTitleLabel;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class PrecisionFloatSettingActionAdapter implements PrecisionFloatSettingActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final PrecisionFloatSetting precisionFloatSetting;
  private final PrecisionFloatSettingAction precisionFloatSettingActio;
  private final ListItemComponent listItemComponent;
  private final ProtectedString protectedString;

  public PrecisionFloatSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      PrecisionFloatSetting precisionFloatSetting2,
      PrecisionFloatSettingAction precisionFloatSettingActio2,
      ListItemComponent listItemComponent2,
      ProtectedString protectedString2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.precisionFloatSetting = precisionFloatSetting2;
    this.precisionFloatSettingActio = precisionFloatSettingActio2;
    this.listItemComponent = listItemComponent2;
    this.protectedString = protectedString2;
  }

  @Override
  public final void applySettingTitleLabel(SettingTitleLabel settingTitleLabel, boolean flag) {
    if (flag) {
      this.precisionFloatSetting.applyFloat(
          (float) settingTitleLabel.getMinX(),
          (float) settingTitleLabel.getMinY(),
          this.precisionFloatSettingActio);
      if (this.precisionFloatSetting.isActive()) {
        if (this.precisionFloatSetting.active) {
          this.listItemComponent.setProtectedCharSeque(
              new ProtectedStringBuilder(this.protectedString)
                  .appendString(Float.toString(this.precisionFloatSetting.getX()))
                  .appendChar('%'));
          return;
        }

        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.protectedString)
                .appendString(Float.toString(this.precisionFloatSetting.getX())));
        return;
      }

      if (this.precisionFloatSetting.active) {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.protectedString)
                .appendString(Float.toString(this.precisionFloatSetting.getX()))
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
                .appendString(Float.toString(this.precisionFloatSetting.getY()))
                .appendChar('%'));
        return;
      }

      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(this.protectedString)
              .appendString(Float.toString(this.precisionFloatSetting.getX()))
              .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
              .appendString(Float.toString(this.precisionFloatSetting.getY())));
    }
  }
}

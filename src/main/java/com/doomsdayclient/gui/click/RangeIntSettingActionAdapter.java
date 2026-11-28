package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.SettingSubtitleLabel;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class RangeIntSettingActionAdapter implements RangeIntSettingActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final RangeIntSetting rangeIntSetting;
  private final RangeIntSettingAction rangeIntSettingAction;
  private final ListItemComponent listItemComponent;

  public RangeIntSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      RangeIntSetting rangeIntSetting2,
      RangeIntSettingAction rangeIntSettingAction2,
      ListItemComponent listItemComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.rangeIntSetting = rangeIntSetting2;
    this.rangeIntSettingAction = rangeIntSettingAction2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void applySettingSubtitleLab(
      SettingSubtitleLabel settingSubtitleLabel, boolean flag) {
    if (flag) {
      this.rangeIntSetting.applyInt(
          settingSubtitleLabel.getIndex17(),
          settingSubtitleLabel.getIndex18(),
          this.rangeIntSettingAction);
      if (this.rangeIntSetting.isActive()) {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.rangeIntSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendString(Integer.toString(this.rangeIntSetting.getIndex())));
        return;
      }

      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(this.rangeIntSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendString(Integer.toString(this.rangeIntSetting.getIndex()))
              .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
              .appendString(Integer.toString(this.rangeIntSetting.getCount())));
    }
  }
}

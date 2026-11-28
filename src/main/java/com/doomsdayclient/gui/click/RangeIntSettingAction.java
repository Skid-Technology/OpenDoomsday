package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.SettingSubtitleLabel;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.setting.visitor.RangeIntSettingVisitor;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class RangeIntSettingAction implements RangeIntSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final SettingSubtitleLabel settingSubtitleLabel;
  private final ListItemComponent listItemComponent;

  public RangeIntSettingAction(
      ClickGuiScreen clickGuiScreen2,
      SettingSubtitleLabel settingSubtitleLabel2,
      ListItemComponent listItemComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.settingSubtitleLabel = settingSubtitleLabel2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void setRangeIntSetting(RangeIntSetting rangeIntSetting) {
    this.settingSubtitleLabel.applyInt(rangeIntSetting.getIndex());
    this.settingSubtitleLabel.onInt(rangeIntSetting.getCount());
    if (rangeIntSetting.isActive()) {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(rangeIntSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendString(Integer.toString(rangeIntSetting.getIndex())));
    } else {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(rangeIntSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendString(Integer.toString(rangeIntSetting.getIndex()))
              .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
              .appendString(Integer.toString(rangeIntSetting.getCount())));
    }
  }
}

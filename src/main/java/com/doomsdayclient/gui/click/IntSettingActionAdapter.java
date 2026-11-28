package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CategoryHeaderLabel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class IntSettingActionAdapter implements IntSettingActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final IntSetting intSetting;
  private final IntSettingAction intSettingAction;
  private final ListItemComponent listItemComponent;

  public IntSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      IntSetting intSetting2,
      IntSettingAction intSettingAction2,
      ListItemComponent listItemComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.intSetting = intSetting2;
    this.intSettingAction = intSettingAction2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void applyCategoryHeaderLabe(CategoryHeaderLabel categoryHeaderLabel, boolean flag) {
    if (flag) {
      this.intSetting.applyInt(categoryHeaderLabel.getIndex17(), this.intSettingAction);
      if (this.intSetting.isActive()) {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.intSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendProtectedCharSeque(this.intSetting.protectedString4));
        return;
      }

      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(this.intSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendString(Integer.toString(this.intSetting.getIndex())));
    }
  }
}

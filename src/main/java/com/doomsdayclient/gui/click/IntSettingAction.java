package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.CategoryHeaderLabel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.visitor.IntSettingVisitor;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class IntSettingAction implements IntSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final CategoryHeaderLabel categoryHeaderLabel;
  private final ListItemComponent listItemComponent;

  public IntSettingAction(
      ClickGuiScreen clickGuiScreen2,
      CategoryHeaderLabel categoryHeaderLabel2,
      ListItemComponent listItemComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.categoryHeaderLabel = categoryHeaderLabel2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void setIntSetting(IntSetting intSetting) {
    this.categoryHeaderLabel.applyInt(intSetting.getIndex());
    if (intSetting.isActive()) {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(intSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendProtectedCharSeque(intSetting.protectedString4));
    } else {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(intSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendString(Integer.toString(intSetting.getIndex())));
    }
  }
}

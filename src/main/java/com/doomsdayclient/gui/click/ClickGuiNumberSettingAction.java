package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.ModuleHeaderLabel;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.NumberSetting;
import com.doomsdayclient.setting.visitor.NumberSettingVisitor;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClickGuiNumberSettingAction implements NumberSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;
  private final ModuleHeaderLabel moduleHeaderLabel;
  private final ListItemComponent listItemComponent;

  public ClickGuiNumberSettingAction(
      ClickGuiScreen clickGuiScreen2,
      ModuleHeaderLabel moduleHeaderLabel2,
      ListItemComponent listItemComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.moduleHeaderLabel = moduleHeaderLabel2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void setNumberSetting(NumberSetting numberSetting) {
    this.moduleHeaderLabel.setFloat10(((FloatSetting) numberSetting).getX());
    if (numberSetting.isActive()) {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(numberSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendProtectedCharSeque(numberSetting.protectedString4));
    } else if (numberSetting.active) {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(numberSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendFloat(this.moduleHeaderLabel.getSpeed())
              .appendChar('%'));
    } else {
      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(numberSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendFloat(this.moduleHeaderLabel.getSpeed()));
    }
  }
}

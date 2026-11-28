package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.ModuleHeaderLabel;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ClickGuiNumberSettingActionAdapter
    implements ClickGuiNumberSettingActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final FloatSetting floatSetting;
  private final ClickGuiNumberSettingAction clickGuiNumberSettingActio;
  private final ListItemComponent listItemComponent;
  private final ModuleHeaderLabel moduleHeaderLabel;

  public ClickGuiNumberSettingActionAdapter(
      ClickGuiScreen clickGuiScreen2,
      FloatSetting floatSetting2,
      ClickGuiNumberSettingAction clickGuiNumberSettingActio2,
      ListItemComponent listItemComponent2,
      ModuleHeaderLabel moduleHeaderLabel2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.floatSetting = floatSetting2;
    this.clickGuiNumberSettingActio = clickGuiNumberSettingActio2;
    this.listItemComponent = listItemComponent2;
    this.moduleHeaderLabel = moduleHeaderLabel2;
  }

  @Override
  public final void applyModuleHeaderLabel(ModuleHeaderLabel moduleHeaderLabel2, boolean flag) {
    if (flag) {
      this.floatSetting.applyDouble(moduleHeaderLabel2.getSpeed(), this.clickGuiNumberSettingActio);
      if (this.floatSetting.isActive()) {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.floatSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendProtectedCharSeque(this.floatSetting.protectedString4));
        return;
      }

      if (this.floatSetting.active) {
        this.listItemComponent.setProtectedCharSeque(
            new ProtectedStringBuilder(this.floatSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendFloat(this.moduleHeaderLabel.getSpeed())
                .appendChar('%'));
        return;
      }

      this.listItemComponent.setProtectedCharSeque(
          new ProtectedStringBuilder(this.floatSetting.protectedString2)
              .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
              .appendFloat(this.moduleHeaderLabel.getSpeed()));
    }
  }
}

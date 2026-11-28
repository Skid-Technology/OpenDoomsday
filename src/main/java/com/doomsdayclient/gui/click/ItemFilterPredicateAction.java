package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.gui.component.picker.BlockIconButton;
import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.dialog.DialogRowSelectAction;
import com.doomsdayclient.gui.dialog.DialogRowToggleAction;
import com.doomsdayclient.mc.item.ItemFilterPredicate;
import com.doomsdayclient.setting.BlockHighlightColorSetting;
import com.doomsdayclient.setting.ColorOpacitySetting;

public final class ItemFilterPredicateAction implements ItemFilterPredicateActionEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final ColorOpacitySetting colorOpacitySetting;
  private final FlexPanelContainer flexPanelContainer;
  private final HueSaturationPanel hueSaturationPanel;
  private final SettingRowPanel settingRowPanel;
  private final BlockIconButton blockIconButton;
  private final DialogRowToggleAction dialogRowToggleAction;
  private final DialogRowSelectAction dialogRowSelectAction;
  private final ColorPickerDialogComponent colorPickerDialogComponent;
  private final DialogRowToggleAction dialogRowToggleAction2;
  private final DialogRowSelectAction dialogRowSelectAction2;
  private final ColorPickerDialogComponent colorPickerDialogComponent2;

  public ItemFilterPredicateAction(
      ClickGuiScreen clickGuiScreen2,
      ColorOpacitySetting colorOpacitySetting2,
      FlexPanelContainer flexPanelContainer2,
      HueSaturationPanel hueSaturationPanel2,
      SettingRowPanel settingRowPanel2,
      BlockIconButton blockIconButton2,
      DialogRowToggleAction dialogRowToggleAction3,
      DialogRowSelectAction dialogRowSelectAction3,
      ColorPickerDialogComponent colorPickerDialogComponent3,
      DialogRowToggleAction dialogRowToggleAction22,
      DialogRowSelectAction dialogRowSelectAction22,
      ColorPickerDialogComponent colorPickerDialogComponent22) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.colorOpacitySetting = colorOpacitySetting2;
    this.flexPanelContainer = flexPanelContainer2;
    this.hueSaturationPanel = hueSaturationPanel2;
    this.settingRowPanel = settingRowPanel2;
    this.blockIconButton = blockIconButton2;
    this.dialogRowToggleAction = dialogRowToggleAction3;
    this.dialogRowSelectAction = dialogRowSelectAction3;
    this.colorPickerDialogComponent = colorPickerDialogComponent3;
    this.dialogRowToggleAction2 = dialogRowToggleAction22;
    this.dialogRowSelectAction2 = dialogRowSelectAction22;
    this.colorPickerDialogComponent2 = colorPickerDialogComponent22;
  }

  @Override
  public final void setItemEntryResolver(ItemEntryResolver itemEntryResolver) {
    ItemFilterPredicate abstractItemEntry =
        (ItemFilterPredicate)
            this.colorOpacitySetting
                .getItemSelectionGroup()
                .getAbstractItemEntry(itemEntryResolver);
    this.flexPanelContainer.dispatch(
        this.hueSaturationPanel.getX(), this.hueSaturationPanel.getY());
    this.settingRowPanel.applyBoolean(false);
    this.hueSaturationPanel.execute16();
    this.flexPanelContainer.applyBoolean(true);
    this.blockIconButton.setObject(itemEntryResolver.getMc_A());
    this.blockIconButton.setProtectedString2(itemEntryResolver.getProtectedString());
    BlockHighlightColorSetting colorSetting = abstractItemEntry.getBlockHighlightColorSetting();
    this.dialogRowToggleAction.colorSetting = colorSetting;
    this.dialogRowSelectAction.colorSetting = colorSetting;
    this.dialogRowSelectAction.dialogRowToggleAction = this.dialogRowToggleAction;
    if (!colorSetting.fastArrayList2.supportsObject(this.dialogRowToggleAction)) {
      colorSetting.fastArrayList2.matchesObject(this.dialogRowToggleAction);
    }

    this.colorPickerDialogComponent.applyInt(
        colorSetting.getCount(),
        colorSetting.getSize(),
        colorSetting.getLength(),
        colorSetting.getIndex());
    BlockHighlightColorSetting colorSetting2 = abstractItemEntry.getBlockHighlightColorSetting2();
    this.dialogRowToggleAction2.colorSetting = colorSetting2;
    this.dialogRowSelectAction2.colorSetting = colorSetting2;
    this.dialogRowSelectAction2.dialogRowToggleAction = this.dialogRowToggleAction2;
    if (!colorSetting2.fastArrayList2.supportsObject(this.dialogRowToggleAction2)) {
      colorSetting2.fastArrayList2.matchesObject(this.dialogRowToggleAction2);
    }

    this.colorPickerDialogComponent2.applyInt(
        colorSetting2.getCount(),
        colorSetting2.getSize(),
        colorSetting2.getLength(),
        colorSetting2.getIndex());
  }
}

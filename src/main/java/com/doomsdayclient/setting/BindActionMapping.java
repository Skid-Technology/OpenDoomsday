package com.doomsdayclient.setting;

import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.setting.visitor.ColorPickerSettingVisitor;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;
import com.doomsdayclient.setting.visitor.SettingVisitor;

public class BindActionMapping extends ColorSetting {
  private BlockSelectionEntry blockSelectionEntry;

  public BindActionMapping(BlockSelectionEntry blockSelectionEntry2) {
    super(null);
    this.blockSelectionEntry = blockSelectionEntry2;
  }

  @Override
  public final void setColorSettingVisito(ColorSettingVisitor colorSettingVisito) {
    for (int index2 = 0; index2 < super.fastArrayList2.getIndex(); index2++) {
      SettingVisitor colorPickerSettingVisitor;
      ColorPickerSettingVisitor colorPickerSettingVisitor2;
      if ((colorPickerSettingVisitor = (SettingVisitor) super.fastArrayList2.getObject(index2))
              instanceof ColorPickerSettingVisitor
          && (colorPickerSettingVisitor2 = (ColorPickerSettingVisitor) colorPickerSettingVisitor)
              != colorSettingVisito) {
        colorPickerSettingVisitor2.applyBlockSelectionEntr(this.blockSelectionEntry, this);
      }
    }
  }
}

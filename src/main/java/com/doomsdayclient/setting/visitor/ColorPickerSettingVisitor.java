package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.setting.ColorSetting;

public interface ColorPickerSettingVisitor extends SettingVisitor {
  void applyBlockSelectionEntr(BlockSelectionEntry blockSelectionEntry, ColorSetting colorSetting);
}

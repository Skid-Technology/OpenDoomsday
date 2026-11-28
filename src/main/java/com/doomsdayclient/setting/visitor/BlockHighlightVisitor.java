package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.mc.item.ItemFilterPredicate;
import com.doomsdayclient.setting.ColorSetting;

public interface BlockHighlightVisitor extends SettingVisitor {
  void applyItemFilterPredicat(ItemFilterPredicate itemFilterPredicate, ColorSetting colorSetting);
}

package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.ColorSetting;

public interface ColorSettingVisitor extends SettingVisitor {
  void setColorSetting(ColorSetting colorSetting);
}

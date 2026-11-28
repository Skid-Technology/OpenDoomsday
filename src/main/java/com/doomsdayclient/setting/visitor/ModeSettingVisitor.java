package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.ModeSetting;

public interface ModeSettingVisitor extends SettingVisitor {
  void setModeSetting(ModeSetting modeSetting);
}

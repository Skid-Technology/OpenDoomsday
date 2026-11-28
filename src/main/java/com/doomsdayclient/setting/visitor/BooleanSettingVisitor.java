package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.BooleanSetting;

public interface BooleanSettingVisitor extends SettingVisitor {
  void setBooleanSetting(BooleanSetting booleanSetting);
}

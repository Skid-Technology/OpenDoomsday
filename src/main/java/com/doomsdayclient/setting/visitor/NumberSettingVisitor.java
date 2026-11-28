package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.NumberSetting;

public interface NumberSettingVisitor extends SettingVisitor {
  void setNumberSetting(NumberSetting numberSetting);
}

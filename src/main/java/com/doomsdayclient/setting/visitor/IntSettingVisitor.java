package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.IntSetting;

public interface IntSettingVisitor extends SettingVisitor {
  void setIntSetting(IntSetting intSetting);
}

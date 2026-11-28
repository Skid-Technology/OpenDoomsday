package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.PrecisionFloatSetting;

public interface PrecisionFloatSettingVisitor extends SettingVisitor {
  void setPrecisionFloatSett(PrecisionFloatSetting precisionFloatSett);
}

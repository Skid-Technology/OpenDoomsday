package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.RangeIntSetting;

public interface RangeIntSettingVisitor extends SettingVisitor {
  void setRangeIntSetting(RangeIntSetting rangeIntSetting);
}

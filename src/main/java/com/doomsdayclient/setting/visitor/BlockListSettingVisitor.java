package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.BlockListSetting;

public interface BlockListSettingVisitor extends SettingVisitor {
  void setBlockListSetting(BlockListSetting blockListSetting);
}

package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.ChatColorSetting;

public interface ChatColorSettingVisitor extends SettingVisitor {
  void setChatColorSetting(ChatColorSetting chatColorSetting);
}

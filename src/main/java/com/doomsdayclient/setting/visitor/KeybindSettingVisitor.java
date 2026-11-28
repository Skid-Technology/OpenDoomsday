package com.doomsdayclient.setting.visitor;

import com.doomsdayclient.setting.KeybindSetting;

public interface KeybindSettingVisitor extends SettingVisitor {
  void setKeybindSetting(KeybindSetting keybindSetting);
}

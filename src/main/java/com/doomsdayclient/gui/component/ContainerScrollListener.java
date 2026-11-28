package com.doomsdayclient.gui.component;

import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.setting.KeybindSetting;

public interface ContainerScrollListener {
  Object getObject();

  KeybindSetting readKeybindSetting();

  String getString();

  void setString(String string);

  boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry);

  int getInt();

  int readInt();

  float readFloat();

  float buildFloat();

  boolean isActive();

  boolean isValid();
}

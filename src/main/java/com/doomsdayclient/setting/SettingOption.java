package com.doomsdayclient.setting;

public abstract class SettingOption {
  public final byte kind;
  public final Setting setting;

  public SettingOption(byte kind2, Setting setting2) {
    this.kind = kind2;
    this.setting = setting2;
  }

  public abstract boolean isActive();
}

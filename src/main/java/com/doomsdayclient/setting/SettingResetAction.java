package com.doomsdayclient.setting;

public final class SettingResetAction extends SettingOption {
  private boolean enabled;

  public SettingResetAction(byte byteValue, BooleanSetting booleanSetting, boolean enabled2) {
    super(byteValue, booleanSetting);
    this.enabled = enabled2;
  }

  @Override
  public final boolean isActive() {
    return (((BooleanSetting) super.setting).isActive() == this.enabled);
  }
}

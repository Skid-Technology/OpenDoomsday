package com.doomsdayclient.setting;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public abstract class Setting {
  public FastArrayList fastArrayList;
  public ProtectedString protectedString;
  public ProtectedString protectedString2;
  public ProtectedString protectedString3;
  public byte kind;
  public volatile boolean enabled;
  public static ProbeUtil probeUtil = new ProbeUtil();
  private ProtectedString protectedString4;
  private ProtectedString protectedString5;

  public Setting(ProtectedString text) {
    this(text, (byte) 0);
  }

  private Setting(ProtectedString protectedString6, byte byteValue) {
    this.protectedString = protectedString6;
    this.protectedString2 = protectedString6;
    this.protectedString3 = null;
    this.kind = 0;
  }

  public final ProtectedString getProtectedString5() {
    return this.protectedString5;
  }

  public final ProtectedString getProtectedString4() {
    return this.protectedString4;
  }

  public abstract void update();

  public abstract void setObject(Object object);

  public abstract Object getObject();

  public Setting withProtectedString(ProtectedString protectedString22) {
    this.protectedString2 = protectedString22;
    return this;
  }

  public Setting appendProtectedString(ProtectedString protectedString32) {
    this.protectedString3 = protectedString32;
    return this;
  }

  public Setting appendByte(byte kind2) {
    this.kind = kind2;
    return this;
  }

  public Setting append(ModeSetting modeSetting, int... integers) {
    return this.appendSettingOption(new SettingToggleAction((byte) 1, modeSetting, integers));
  }

  public Setting append(BooleanSetting booleanSetting, boolean flag) {
    return this.appendSettingOption(new SettingResetAction((byte) 1, booleanSetting, flag));
  }

  public Setting configure(ModeSetting modeSetting, int... integers) {
    return this.appendSettingOption(new SettingToggleAction((byte) 0, modeSetting, integers));
  }

  public Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return this.appendSettingOption(new SettingResetAction((byte) 0, booleanSetting, flag));
  }

  private Setting appendSettingOption(SettingOption settingOption) {
    if (this.fastArrayList == null) {
      this.fastArrayList = new FastArrayList(3);
    }

    this.fastArrayList.matchesObject(settingOption);
    return this;
  }

  public boolean a_() {
    return true;
  }

  public final boolean isEnabled() {
    return this.enabled;
  }
}

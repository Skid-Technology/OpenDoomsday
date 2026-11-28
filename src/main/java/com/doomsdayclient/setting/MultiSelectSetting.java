package com.doomsdayclient.setting;

import com.doomsdayclient.text.ProtectedString;

public class MultiSelectSetting extends Setting {
  public MultiSelectSetting(ProtectedString text) {
    super(text);
  }

  public final MultiSelectSetting appendByte(byte byteValue) {
    return (MultiSelectSetting) super.appendByte(byteValue);
  }

  public final MultiSelectSetting build(ModeSetting modeSetting, int... integers) {
    return (MultiSelectSetting) super.configure(modeSetting, integers);
  }

  public final MultiSelectSetting append(BooleanSetting booleanSetting, boolean flag) {
    return (MultiSelectSetting) super.append(booleanSetting, flag);
  }

  public final MultiSelectSetting appendProtectedString2(ProtectedString text) {
    return (MultiSelectSetting) super.withProtectedString(text);
  }

  @Override
  public final void setObject(Object object) {}

  @Override
  public final boolean a_() {
    return false;
  }

  @Override
  public final Object getObject() {
    return null;
  }

  @Override
  public final void update() {}

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (MultiSelectSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return this.build(modeSetting, integers);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return this.appendProtectedString2(text);
  }
}

package com.doomsdayclient.setting;

import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.ProtectedString;

public class EmptySetting extends Setting {
  public ProtectedString[] protectedStrings;
  private boolean[] flags;
  private boolean[] flags2;

  public EmptySetting(ProtectedString label) {
    super(label);
  }

  @Override
  public final void setObject(Object object) {
    if (object != null) {
      if ((JsonObject) object != null && 0 < this.flags.length) {
        throw new NullPointerException();
      }

      super.enabled = true;
    }
  }

  @Override
  public final void update() {
    this.flags = this.flags2;
  }

  @Override
  public final Object getObject() {
    throw new NullPointerException();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (EmptySetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (EmptySetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (EmptySetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (EmptySetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (EmptySetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (EmptySetting) super.appendProtectedString(text);
  }
}

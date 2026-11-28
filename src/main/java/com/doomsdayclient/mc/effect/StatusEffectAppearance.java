package com.doomsdayclient.mc.effect;

public class StatusEffectAppearance {
  public int index;
  public boolean enabled;
  public boolean active;
  public boolean visible;
  public boolean initialized;
  public boolean running;
  public Object object;
  public Integer integer;

  public final int getInt() {
    byte byteValue = 0;
    if (this.enabled) {
      byteValue = 1;
    }

    if (this.active) {
      byteValue |= 2;
    }

    if (this.visible) {
      byteValue |= 4;
    }

    if (this.initialized) {
      byteValue |= 8;
    }

    return byteValue;
  }
}

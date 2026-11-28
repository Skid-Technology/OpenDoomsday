package com.doomsdayclient.gui.component;

public final class PanelHeaderBar {
  public int index = -1;
  public int count = -1;
  public int size = -1;
  public int length = -1;
  public boolean enabled;
  public int capacity = 0;
  public int offset = 0;
  public int delay = 0;
  public int ticks = 0;
  public int color = 0;
  public int width = 0;
  public int height = 0;
  public int x = 0;
  public int y = 0;
  public int z = 0;
  public int keyCode = 0;
  public int button = -1;
  public int slot = -1;
  public int mode = -1;
  public int state = -1;

  public final PanelHeaderBar appendInt(int capacity2) {
    this.enabled = true;
    this.capacity = capacity2;
    this.ticks = capacity2;
    this.color = capacity2;
    this.width = capacity2;
    this.height = capacity2;
    this.x = capacity2;
    this.y = capacity2;
    this.z = capacity2;
    this.keyCode = capacity2;
    return this;
  }

  public final void applyInt(int delay2, int offset2) {
    this.delay = delay2;
    this.offset = offset2;
    int intValue = (delay2 & 4) == 4 ? 1 : 0;
    int intValue2 = (delay2 & 1) == 1 ? 1 : 0;
    int intValue3 = (delay2 & 8) == 8 ? 1 : 0;
    delay2 = (delay2 & 2) == 2 ? 1 : 0;
    if (intValue3 != 0) {
      this.ticks = offset2;
    } else {
      this.ticks = this.capacity;
    }

    if (intValue2 != 0) {
      this.color = offset2;
    } else {
      this.color = this.capacity;
    }

    if (delay2 != 0) {
      this.width = offset2;
    } else {
      this.width = this.capacity;
    }

    if (intValue != 0) {
      this.height = offset2;
    } else {
      this.height = this.capacity;
    }

    if (intValue3 == 0 && intValue2 == 0) {
      this.x = this.capacity;
    } else {
      this.x = offset2;
    }

    if (delay2 == 0 && intValue2 == 0) {
      this.y = this.capacity;
    } else {
      this.y = offset2;
    }

    if (intValue3 == 0 && intValue == 0) {
      this.z = this.capacity;
    } else {
      this.z = offset2;
    }

    if (delay2 == 0 && intValue == 0) {
      this.keyCode = this.capacity;
    } else {
      this.keyCode = offset2;
    }

    this.enabled = true;
  }
}

package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.DoomsDay;

public class ContainerSlotActionBase {
  public int index;
  public long address;

  public final void update() {
    if (this.address == 0L) {
      this.address = DoomsDay.getLong();
    }

    this.isActive();
  }

  public boolean isActive() {
    return false;
  }

  public boolean isValid() {
    if (this.address == 0L) {
      return false;
    } else {
      return (DoomsDay.getLong() - this.address > this.index);
    }
  }
}

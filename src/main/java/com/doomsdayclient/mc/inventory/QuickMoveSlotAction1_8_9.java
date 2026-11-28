package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSLA;

public class QuickMoveSlotAction1_8_9 extends QuickMoveSlotAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else {
      this.mcAA.MC_FIELDKA.MC_METHOD1B(
          super.count, super.size, super.length, super.capacity, (MC_CLASSLA) super.object);
      this.enabled = true;
      return false;
    }
  }
}

package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import net.minecraft.obf.MC_CLASSAA;

public class QuickMoveSlotAction1_17 extends QuickMoveSlotAction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public boolean enabled;

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else {
      Object object2 = super.object;
      int capacity2 = super.capacity;
      int length2 = super.length;
      int size2 = super.size;
      int count2 = super.count;
      MinecraftGameBridge.setInventoryClickTran(
          new InventoryClickTransaction(count2, size2, length2, capacity2, object2));
      this.enabled = true;
      return false;
    }
  }
}

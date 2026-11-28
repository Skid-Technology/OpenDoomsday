package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;

public class HotbarSwapAction1_13 extends HotbarSwapAction {
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else if (this.mcAA.MC_FIELDAA != null && this.mcAA.MC_FIELDjA != null) {
      int currentItem = this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA;
      this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA = super.count;
      super.minecraftBridge.minecraftGameBridge.refresh();
      super.minecraftBridge.containerSlotMoveHelper.createObject(
          this.mcAA.MC_FIELDAA, this.mcAA.MC_FIELDjA, 0);
      this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA = currentItem;
      super.minecraftBridge.minecraftGameBridge.refresh();
      super.minecraftBridge.containerScreenCloser.execute();
      this.enabled = true;
      return false;
    } else {
      this.enabled = true;
      return false;
    }
  }
}

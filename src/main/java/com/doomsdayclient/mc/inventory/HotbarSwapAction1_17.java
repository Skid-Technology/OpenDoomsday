package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;

public class HotbarSwapAction1_17 extends HotbarSwapAction {
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public boolean enabled;

  private int getInt() {
    return super.minecraftBridge.minecraftGameBridge.getInt();
  }

  private void setInt(int intValue) {
    super.minecraftBridge.minecraftGameBridge.setInt(intValue);
  }

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else if (this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDiB != null) {
      int intValue = this.getInt();
      this.setInt(super.count);
      super.minecraftBridge.minecraftGameBridge.refresh();
      super.minecraftBridge.containerSlotMoveHelper.createObject(
          this.mcAA.MC_FIELDWA, this.mcAA.MC_FIELDiB, 0);
      this.setInt(intValue);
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

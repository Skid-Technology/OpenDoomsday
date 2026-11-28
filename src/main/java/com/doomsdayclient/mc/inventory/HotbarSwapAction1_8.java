package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSAA;

public class HotbarSwapAction1_8 extends HotbarSwapAction {
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return false;
    } else if (this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDlA != null) {
      int currentItem = this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A;
      this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A = super.count;
      super.minecraftBridge.minecraftGameBridge.refresh();
      super.minecraftBridge.containerSlotMoveHelper.createObject(
          this.mcAA.MC_FIELDDA, this.mcAA.MC_FIELDlA, 0);
      this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A = currentItem;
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

package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSNA;

public class BlockPlaceCheckAccess1_8_9 extends BlockPlaceCheckAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object movingObjectPosition) {
    MC_CLASSDA movingObjectPosition2 = (MC_CLASSDA) movingObjectPosition;
    byte byteValue = 1;
    MC_CLASSNA heldItem = this.mcAA.MC_FIELDFA.MC_METHODXA();
    if (scaffold.matchesObject5(heldItem)
        && this.mcAA.MC_FIELDKA.MC_METHODaA(
            this.mcAA.MC_FIELDFA,
            this.mcAA.MC_FIELDEA,
            heldItem,
            movingObjectPosition2.MC_METHODCA(),
            movingObjectPosition2.MC_FIELDjA,
            movingObjectPosition2.MC_FIELDkA)) {
      scaffold.ticks = 0;
      scaffold.color++;
      this.mcAA.MC_FIELDFA.MC_METHODbA();
      byteValue = 0;
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASSNA stack = this.mcAA.MC_FIELDFA.MC_FIELDlA.MC_METHODcA(index).MC_METHODdA();
        if (scaffold.matchesObject5(stack)) {
          int currentItem = this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDJA;
          this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDJA = index - 36;
          if (this.mcAA.MC_FIELDKA.MC_METHODaA(
              this.mcAA.MC_FIELDFA,
              this.mcAA.MC_FIELDEA,
              stack,
              movingObjectPosition2.MC_METHODCA(),
              movingObjectPosition2.MC_FIELDjA,
              movingObjectPosition2.MC_FIELDkA)) {
            scaffold.ticks = 0;
            scaffold.color++;
            this.mcAA.MC_FIELDFA.MC_METHODbA();
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDJA = currentItem;
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

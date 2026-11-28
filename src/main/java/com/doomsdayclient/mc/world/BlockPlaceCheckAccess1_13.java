package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSmA;

public class BlockPlaceCheckAccess1_13 extends BlockPlaceCheckAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object rayTraceResult) {
    MC_CLASSfA rayTraceResult2 = (MC_CLASSfA) rayTraceResult;
    byte byteValue = 1;
    MC_CLASSmA itemStack =
        (MC_CLASSmA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
    if (scaffold.matchesObject5(itemStack)
        && this.mcAA.MC_FIELDnA.MC_METHODID(
                this.mcAA.MC_FIELDAA,
                this.mcAA.MC_FIELDjA,
                rayTraceResult2.MC_METHODzA(),
                rayTraceResult2.MC_FIELDEB,
                rayTraceResult2.MC_FIELD0B,
                MC_CLASS4B.MC_FIELDgC)
            == MC_CLASS5B.MC_FIELDhC) {
      scaffold.ticks = 0;
      scaffold.color++;
      this.mcAA.MC_FIELDAA.MC_METHODJD(MC_CLASS4B.MC_FIELDgC);
      byteValue = 0;
    }

    if (byteValue != 0) {
      itemStack =
          (MC_CLASSmA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
      if (scaffold.matchesObject5(itemStack)
          && this.mcAA.MC_FIELDnA.MC_METHODID(
                  this.mcAA.MC_FIELDAA,
                  this.mcAA.MC_FIELDjA,
                  rayTraceResult2.MC_METHODzA(),
                  rayTraceResult2.MC_FIELDEB,
                  rayTraceResult2.MC_FIELD0B,
                  MC_CLASS4B.MC_FIELDiC)
              == MC_CLASS5B.MC_FIELDhC) {
        scaffold.ticks = 0;
        scaffold.color++;
        this.mcAA.MC_FIELDAA.MC_METHODJD(MC_CLASS4B.MC_FIELDiC);
        byteValue = 0;
      }
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASSmA stack = this.mcAA.MC_FIELDAA.MC_FIELDjC.MC_METHODKD(index).MC_METHODLD();
        if (scaffold.matchesObject5(stack)) {
          int currentItem = this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA;
          this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA = index - 36;
          if (this.mcAA.MC_FIELDnA.MC_METHODID(
                  this.mcAA.MC_FIELDAA,
                  this.mcAA.MC_FIELDjA,
                  rayTraceResult2.MC_METHODzA(),
                  rayTraceResult2.MC_FIELDEB,
                  rayTraceResult2.MC_FIELD0B,
                  MC_CLASS4B.MC_FIELDgC)
              == MC_CLASS5B.MC_FIELDhC) {
            scaffold.ticks = 0;
            scaffold.color++;
            this.mcAA.MC_FIELDAA.MC_METHODJD(MC_CLASS4B.MC_FIELDgC);
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA = currentItem;
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSpA;

public class BlockPlaceCheckAccess1_14 extends BlockPlaceCheckAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object blockRayTraceResult) {
    MC_CLASSjA blockRayTraceResult2 = (MC_CLASSjA) blockRayTraceResult;
    byte byteValue = 1;
    MC_CLASSpA itemStack =
        (MC_CLASSpA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
    if (scaffold.matchesObject5(itemStack)
        && this.mcAA.MC_FIELDnA.MC_METHODUD(
                this.mcAA.MC_FIELDFA,
                this.mcAA.MC_FIELDjA,
                MC_CLASS3B.MC_FIELDnC,
                blockRayTraceResult2)
            == B.MC_FIELDoC) {
      scaffold.ticks = 0;
      scaffold.color++;
      this.mcAA.MC_FIELDFA.MC_METHODVD(MC_CLASS3B.MC_FIELDnC);
      byteValue = 0;
    }

    if (byteValue != 0) {
      itemStack =
          (MC_CLASSpA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
      if (scaffold.matchesObject5(itemStack)
          && this.mcAA.MC_FIELDnA.MC_METHODUD(
                  this.mcAA.MC_FIELDFA,
                  this.mcAA.MC_FIELDjA,
                  MC_CLASS3B.MC_FIELDpC,
                  blockRayTraceResult2)
              == B.MC_FIELDoC) {
        scaffold.ticks = 0;
        scaffold.color++;
        this.mcAA.MC_FIELDFA.MC_METHODVD(MC_CLASS3B.MC_FIELDpC);
        byteValue = 0;
      }
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASSpA stack = this.mcAA.MC_FIELDFA.MC_FIELDqC.MC_METHODWD(index).MC_METHODXD();
        if (scaffold.matchesObject5(stack)) {
          int currentItem = this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_FIELDmA;
          this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_FIELDmA = index - 36;
          if (this.mcAA.MC_FIELDnA.MC_METHODUD(
                  this.mcAA.MC_FIELDFA,
                  this.mcAA.MC_FIELDjA,
                  MC_CLASS3B.MC_FIELDnC,
                  blockRayTraceResult2)
              == B.MC_FIELDoC) {
            scaffold.ticks = 0;
            scaffold.color++;
            this.mcAA.MC_FIELDFA.MC_METHODVD(MC_CLASS3B.MC_FIELDnC);
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_FIELDmA = currentItem;
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

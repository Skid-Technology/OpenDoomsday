package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSsB;

public class BlockPlaceCheckAccess1_9 extends BlockPlaceCheckAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object rayTraceResult) {
    MC_CLASSnA rayTraceResult2 = (MC_CLASSnA) rayTraceResult;
    byte byteValue = 1;
    MC_CLASSaA itemStack =
        (MC_CLASSaA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
    if (scaffold.matchesObject5(itemStack)
        && (MC_CLASSsB)
                super.moduleManager.minecraftBridge.blockEntityQuery.createObject(
                    this.mcAA.MC_FIELDDA,
                    this.mcAA.MC_FIELDlA,
                    itemStack,
                    rayTraceResult2.MC_METHOD5A(),
                    rayTraceResult2.MC_FIELDKB,
                    rayTraceResult2.MC_FIELDBC,
                    MC_CLASSrB.MC_FIELDUC)
            == MC_CLASSsB.MC_FIELDVC) {
      scaffold.ticks = 0;
      scaffold.color++;
      this.mcAA.MC_FIELDDA.MC_METHOD6C(MC_CLASSrB.MC_FIELDUC);
      byteValue = 0;
    }

    if (byteValue != 0) {
      itemStack =
          (MC_CLASSaA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
      if (scaffold.matchesObject5(itemStack)
          && (MC_CLASSsB)
                  super.moduleManager.minecraftBridge.blockEntityQuery.createObject(
                      this.mcAA.MC_FIELDDA,
                      this.mcAA.MC_FIELDlA,
                      itemStack,
                      rayTraceResult2.MC_METHOD5A(),
                      rayTraceResult2.MC_FIELDKB,
                      rayTraceResult2.MC_FIELDBC,
                      MC_CLASSrB.MC_FIELDWC)
              == MC_CLASSsB.MC_FIELDVC) {
        scaffold.ticks = 0;
        scaffold.color++;
        this.mcAA.MC_FIELDDA.MC_METHOD6C(MC_CLASSrB.MC_FIELDWC);
        byteValue = 0;
      }
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASSaA stack = this.mcAA.MC_FIELDDA.MC_FIELDXC.MC_METHOD7C(index).MC_METHOD8C();
        if (scaffold.matchesObject5(stack)) {
          int currentItem = this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A;
          this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A = index - 36;
          if ((MC_CLASSsB)
                  super.moduleManager.minecraftBridge.blockEntityQuery.createObject(
                      this.mcAA.MC_FIELDDA,
                      this.mcAA.MC_FIELDlA,
                      stack,
                      rayTraceResult2.MC_METHOD5A(),
                      rayTraceResult2.MC_FIELDKB,
                      rayTraceResult2.MC_FIELDBC,
                      MC_CLASSrB.MC_FIELDUC)
              == MC_CLASSsB.MC_FIELDVC) {
            scaffold.ticks = 0;
            scaffold.color++;
            this.mcAA.MC_FIELDDA.MC_METHOD6C(MC_CLASSrB.MC_FIELDUC);
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A = currentItem;
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

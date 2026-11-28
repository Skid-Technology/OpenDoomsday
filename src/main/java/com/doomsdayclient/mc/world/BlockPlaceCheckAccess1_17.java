package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;

public class BlockPlaceCheckAccess1_17 extends BlockPlaceCheckAccess {
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object blockHitResult) {
    MC_CLASSiA blockHitResult2 = (MC_CLASSiA) blockHitResult;
    byte byteValue = 1;
    MC_CLASSjA itemStack =
        (MC_CLASSjA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
    if (scaffold.matchesObject5(itemStack)
        && this.mcBA.MC_FIELDPA.MC_METHODrA(
                this.mcBA.MC_FIELDQA, this.mcBA.MC_FIELDAA, MC_CLASSfA.MC_FIELDRA, blockHitResult2)
            == MC_CLASShA.MC_FIELDSA) {
      scaffold.ticks = 0;
      scaffold.color++;
      this.mcBA.MC_FIELDQA.MC_METHODsA(MC_CLASSfA.MC_FIELDRA);
      byteValue = 0;
    }

    if (byteValue != 0) {
      itemStack =
          (MC_CLASSjA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
      if (scaffold.matchesObject5(itemStack)
          && this.mcBA.MC_FIELDPA.MC_METHODrA(
                  this.mcBA.MC_FIELDQA,
                  this.mcBA.MC_FIELDAA,
                  MC_CLASSfA.MC_FIELDTA,
                  blockHitResult2)
              == MC_CLASShA.MC_FIELDSA) {
        scaffold.ticks = 0;
        scaffold.color++;
        this.mcBA.MC_FIELDQA.MC_METHODsA(MC_CLASSfA.MC_FIELDTA);
        byteValue = 0;
      }
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASSjA item = this.mcBA.MC_FIELDQA.MC_FIELDUA.MC_METHODtA(index).MC_METHODuA();
        if (scaffold.matchesObject5(item)) {
          int selected = this.mcBA.MC_FIELDQA.MC_METHODRA().MC_FIELDVA;
          this.mcBA.MC_FIELDQA.MC_METHODRA().MC_FIELDVA = index - 36;
          if (this.mcBA.MC_FIELDPA.MC_METHODrA(
                  this.mcBA.MC_FIELDQA,
                  this.mcBA.MC_FIELDAA,
                  MC_CLASSfA.MC_FIELDRA,
                  blockHitResult2)
              == MC_CLASShA.MC_FIELDSA) {
            scaffold.ticks = 0;
            scaffold.color++;
            this.mcBA.MC_FIELDQA.MC_METHODsA(MC_CLASSfA.MC_FIELDRA);
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.mcBA.MC_FIELDQA.MC_METHODRA().MC_FIELDVA = selected;
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

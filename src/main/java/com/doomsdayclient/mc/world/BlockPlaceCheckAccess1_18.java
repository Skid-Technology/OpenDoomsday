package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;

public class BlockPlaceCheckAccess1_18 extends BlockPlaceCheckAccess {
  public MC_CLASSTA mcTA = MC_CLASSTA.MC_METHODGA();

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object blockHitResult) {
    MC_CLASSgA blockHitResult2 = (MC_CLASSgA) blockHitResult;
    byte byteValue = 1;
    MC_CLASShA itemStack =
        (MC_CLASShA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
    if (scaffold.matchesObject5(itemStack)
        && this.mcTA.MC_FIELDOA.MC_METHODqA(
                this.mcTA.MC_FIELDPA, this.mcTA.MC_FIELDQA, MC_CLASSdA.MC_FIELDRA, blockHitResult2)
            == MC_CLASSfA.MC_FIELDSA) {
      scaffold.ticks = 0;
      scaffold.color++;
      this.mcTA.MC_FIELDPA.MC_METHODrA(MC_CLASSdA.MC_FIELDRA);
      byteValue = 0;
    }

    if (byteValue != 0) {
      itemStack =
          (MC_CLASShA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
      if (scaffold.matchesObject5(itemStack)
          && this.mcTA.MC_FIELDOA.MC_METHODqA(
                  this.mcTA.MC_FIELDPA,
                  this.mcTA.MC_FIELDQA,
                  MC_CLASSdA.MC_FIELDTA,
                  blockHitResult2)
              == MC_CLASSfA.MC_FIELDSA) {
        scaffold.ticks = 0;
        scaffold.color++;
        this.mcTA.MC_FIELDPA.MC_METHODrA(MC_CLASSdA.MC_FIELDTA);
        byteValue = 0;
      }
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASShA item = this.mcTA.MC_FIELDPA.MC_FIELDUA.MC_METHODsA(index).MC_METHODtA();
        if (scaffold.matchesObject5(item)) {
          int selected = this.mcTA.MC_FIELDPA.MC_METHODQA().MC_FIELDVA;
          this.mcTA.MC_FIELDPA.MC_METHODQA().MC_FIELDVA = index - 36;
          if (this.mcTA.MC_FIELDOA.MC_METHODqA(
                  this.mcTA.MC_FIELDPA,
                  this.mcTA.MC_FIELDQA,
                  MC_CLASSdA.MC_FIELDRA,
                  blockHitResult2)
              == MC_CLASSfA.MC_FIELDSA) {
            scaffold.ticks = 0;
            scaffold.color++;
            this.mcTA.MC_FIELDPA.MC_METHODrA(MC_CLASSdA.MC_FIELDRA);
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.mcTA.MC_FIELDPA.MC_METHODQA().MC_FIELDVA = selected;
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

package com.doomsdayclient.mc.world;

import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;

public class BlockPlaceCheckAccess1_19 extends BlockPlaceCheckAccess {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object blockHitResult) {
    MC_CLASSZA blockHitResult2 = (MC_CLASSZA) blockHitResult;
    byte byteValue = 1;
    MC_CLASSaA itemStack =
        (MC_CLASSaA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
    if (scaffold.matchesObject5(itemStack)
        && this.mcLA.MC_FIELDKA.MC_METHODPA(
                this.mcLA.MC_FIELDLA, MC_CLASSdA.MC_FIELDMA, blockHitResult2)
            == MC_CLASSeA.MC_FIELDNA) {
      scaffold.ticks = 0;
      scaffold.color++;
      this.mcLA.MC_FIELDLA.MC_METHODQA(MC_CLASSdA.MC_FIELDMA);
      byteValue = 0;
    }

    if (byteValue != 0) {
      itemStack =
          (MC_CLASSaA) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
      if (scaffold.matchesObject5(itemStack)
          && this.mcLA.MC_FIELDKA.MC_METHODPA(
                  this.mcLA.MC_FIELDLA, MC_CLASSdA.MC_FIELDOA, blockHitResult2)
              == MC_CLASSeA.MC_FIELDNA) {
        scaffold.ticks = 0;
        scaffold.color++;
        this.mcLA.MC_FIELDLA.MC_METHODQA(MC_CLASSdA.MC_FIELDOA);
        byteValue = 0;
      }
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASSaA item = this.mcLA.MC_FIELDLA.MC_FIELDPA.MC_METHODRA(index).MC_METHODSA();
        if (scaffold.matchesObject5(item)) {
          int selected = this.mcLA.MC_FIELDLA.MC_METHODTA().MC_FIELDQA;
          this.mcLA.MC_FIELDLA.MC_METHODTA().MC_FIELDQA = index - 36;
          if (this.mcLA.MC_FIELDKA.MC_METHODPA(
                  this.mcLA.MC_FIELDLA, MC_CLASSdA.MC_FIELDMA, blockHitResult2)
              == MC_CLASSeA.MC_FIELDNA) {
            scaffold.ticks = 0;
            scaffold.color++;
            this.mcLA.MC_FIELDLA.MC_METHODQA(MC_CLASSdA.MC_FIELDMA);
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.mcLA.MC_FIELDLA.MC_METHODTA().MC_FIELDQA = selected;
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

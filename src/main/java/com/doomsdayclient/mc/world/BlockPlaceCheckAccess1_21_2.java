package com.doomsdayclient.mc.world;

import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.module.player.Scaffold;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFD;
import net.minecraft.obf.MC_CLASSXD;
import net.minecraft.obf.MC_CLASS_A;

public class BlockPlaceCheckAccess1_21_2 extends BlockPlaceCheckAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  private int getInt() {
    return super.moduleManager.minecraftBridge.minecraftGameBridge.getInt();
  }

  private void setInt(int intValue) {
    super.moduleManager.minecraftBridge.minecraftGameBridge.setInt(intValue);
  }

  @Override
  public boolean matchesScaffold(Scaffold scaffold, Object c) {
    C c2 = (C) c;
    byte byteValue = 1;
    MC_CLASS_A itemStack =
        (MC_CLASS_A) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
    if (scaffold.matchesObject5(itemStack)
        && this.mcAA.MC_FIELDvB.MC_METHODwO(this.mcAA.MC_FIELDWA, MC_CLASSFD.MC_FIELDwB, c2)
            == MC_CLASSXD.MC_FIELDCH) {
      scaffold.ticks = 0;
      scaffold.color++;
      BoundingBoxAccess.setObject4(MC_CLASSFD.MC_FIELDwB);
      byteValue = 0;
    }

    if (byteValue != 0) {
      itemStack =
          (MC_CLASS_A) scaffold.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
      if (scaffold.matchesObject5(itemStack)
          && this.mcAA.MC_FIELDvB.MC_METHODwO(this.mcAA.MC_FIELDWA, MC_CLASSFD.MC_FIELD3B, c2)
              == MC_CLASSXD.MC_FIELDCH) {
        scaffold.ticks = 0;
        scaffold.color++;
        BoundingBoxAccess.setObject4(MC_CLASSFD.MC_FIELD3B);
        byteValue = 0;
      }
    }

    if (byteValue != 0 && (scaffold.spoofHotbar.isActive() || scaffold.autoHotbar.isActive())) {
      for (int index = 36; index <= 44; index++) {
        MC_CLASS_A item = this.mcAA.MC_FIELDWA.MC_FIELDzB.MC_METHODSC(index).MC_METHODUC();
        if (scaffold.matchesObject5(item)) {
          int intValue = this.getInt();
          this.setInt(index - 36);
          if (this.mcAA.MC_FIELDvB.MC_METHODwO(this.mcAA.MC_FIELDWA, MC_CLASSFD.MC_FIELDwB, c2)
              == MC_CLASSXD.MC_FIELDCH) {
            scaffold.ticks = 0;
            scaffold.color++;
            BoundingBoxAccess.setObject4(MC_CLASSFD.MC_FIELDwB);
            byteValue = 0;
          }

          if (scaffold.spoofHotbar.isActive()) {
            this.setInt(intValue);
            scaffold.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
          }
          break;
        }
      }
    }

    return ((byteValue != 0));
  }
}

package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSHA;

public class AttackPacketHelper1_15 extends AttackPacketHelperAdapter1_16 {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();

  @Override
  public void execute() {
    if (this.mcHA.MC_FIELDCA.MC_FIELDUB.MC_FIELDJB
        && (!(this.mcHA.MC_FIELDCA.MC_METHODnB() > 0.0)
            || this.mcHA.MC_FIELDCA.MC_FIELDDA && !(this.mcHA.MC_FIELDCA.MC_METHODnB() > 0.4))
        && !this.mcHA.MC_FIELDCA.MC_METHODkD()
        && (this.mcHA.MC_FIELDCA.MC_FIELDDA
            || this.mcHA.MC_FIELDCA.MC_METHODnB() > 0.0
                && this.mcHA.MC_FIELDCA.MC_METHODnB() <= 0.4)
        && super.moduleManager.worldStateAdapter.memberAccessorBase60.readInt(this.mcHA.MC_FIELDCA)
            == 0) {
      this.tick();
    }
  }
}

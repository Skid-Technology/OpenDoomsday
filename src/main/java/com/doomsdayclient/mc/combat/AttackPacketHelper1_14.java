package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSCA;

public class AttackPacketHelper1_14 extends AttackPacketHelperAdapter1_16 {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public void execute() {
    if (this.mcCA.MC_FIELDDA.MC_FIELDHC.MC_FIELD3C
        && (!(this.mcCA.MC_FIELDDA.MC_METHODUE() > 0.0)
            || this.mcCA.MC_FIELDDA.MC_FIELDEA && !(this.mcCA.MC_FIELDDA.MC_METHODUE() > 0.4))
        && !this.mcCA.MC_FIELDDA.MC_METHODMH()
        && (this.mcCA.MC_FIELDDA.MC_FIELDEA
            || this.mcCA.MC_FIELDDA.MC_METHODUE() > 0.0
                && this.mcCA.MC_FIELDDA.MC_METHODUE() <= 0.4)
        && super.moduleManager.worldStateAdapter.memberAccessorBase60.readInt(this.mcCA.MC_FIELDDA)
            == 0) {
      this.tick();
    }
  }
}

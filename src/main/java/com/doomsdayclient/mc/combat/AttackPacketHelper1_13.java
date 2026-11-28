package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSAA;

public class AttackPacketHelper1_13 extends AttackPacketHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void execute() {
    if (this.mcAA.MC_FIELDAA.MC_FIELDBA.MC_FIELDOA
        && (!(this.mcAA.MC_FIELDAA.MC_METHODSJ() > 0.0)
            || this.mcAA.MC_FIELDAA.MC_FIELDrA && !(this.mcAA.MC_FIELDAA.MC_METHODSJ() > 0.4))
        && !this.mcAA.MC_FIELDAA.MC_METHOD$A()
        && (this.mcAA.MC_FIELDAA.MC_FIELDrA
            || this.mcAA.MC_FIELDAA.MC_METHODSJ() > 0.0
                && this.mcAA.MC_FIELDAA.MC_METHODSJ() <= 0.4)
        && super.moduleManager.movementStateAdapter.memberAccessorBase22.readInt(
                this.mcAA.MC_FIELDAA)
            == 0) {
      this.tick();
    }
  }
}

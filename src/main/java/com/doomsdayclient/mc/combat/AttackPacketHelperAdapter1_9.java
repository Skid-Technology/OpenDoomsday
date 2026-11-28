package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSAA;

public abstract class AttackPacketHelperAdapter1_9 extends AttackPacketHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void execute() {
    if (this.mcAA.MC_FIELDDA.MC_FIELDEA.MC_FIELDRA
        && !this.mcAA.MC_FIELDDA.MC_METHODBB()
        && !this.mcAA.MC_FIELDDA.MC_METHODCB()
        && this.mcAA.MC_FIELDDA.MC_FIELD3A
        && super.moduleManager.combatStateAdapter.memberAccessorBase27.readInt(this.mcAA.MC_FIELDDA)
            == 0) {
      this.tick();
    }
  }
}

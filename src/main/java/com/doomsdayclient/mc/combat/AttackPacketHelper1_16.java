package com.doomsdayclient.mc.combat;

import com.doomsdayclient.module.helper.WorldStateAdapter;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFF;

public class AttackPacketHelper1_16 extends AttackPacketHelperAdapter1_16 {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void execute() {
    if (this.mcAA.MC_FIELDFA.MC_FIELDGA.MC_FIELDOA && this.mcAA.MC_FIELDFA.MC_METHODgQ()) {
      double doubleValue;
      if (this.mcAA.MC_FIELDFA.MC_METHOD$A()) {
        doubleValue = this.mcAA.MC_FIELDFA.MC_METHODhQ(MC_CLASSFF.MC_FIELDXK);
      } else {
        doubleValue = this.mcAA.MC_FIELDFA.MC_METHODhQ(MC_CLASSFF.MC_FIELDgI);
      }

      int intValue = this.mcAA.MC_FIELDFA.MC_METHOD0A() && doubleValue > 0.0 ? 1 : 0;
      double doubleValue2 = this.mcAA.MC_FIELDFA.MC_METHODiQ();
      boolean flag = super.moduleManager.minecraftBridge.minecraftGameBridge.canRun();
      WorldStateAdapter worldStateAdapter = super.moduleManager.worldStateAdapter;
      if ((intValue == 0 || flag && !(doubleValue > doubleValue2))
          && (!this.mcAA.MC_FIELDFA.MC_METHOD$A() || flag && !(doubleValue > doubleValue2))
          && (flag || intValue != 0 && doubleValue <= doubleValue2)
          && worldStateAdapter.memberAccessorBase60.readInt(this.mcAA.MC_FIELDFA) == 0) {
        this.tick();
      }
    }
  }
}

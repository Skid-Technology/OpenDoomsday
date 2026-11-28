package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSpG;

public class AttackPacketHelper1_18_2 extends AttackPacketHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public void execute() {
    if (ClientWorldEntitiesAccess.matchesObject9(this.mcAA.MC_FIELDWA.MC_FIELDmB)
        && this.mcAA.MC_FIELDWA.MC_METHODSM()) {
      double fluidHeight;
      if (this.mcAA.MC_FIELDWA.MC_METHODfC()) {
        fluidHeight = this.mcAA.MC_FIELDWA.MC_METHODTM(MC_CLASSpG.MC_FIELDDG);
      } else {
        fluidHeight = this.mcAA.MC_FIELDWA.MC_METHODTM(MC_CLASSpG.MC_FIELDEG);
      }

      int intValue = this.mcAA.MC_FIELDWA.MC_METHODVC() && fluidHeight > 0.0 ? 1 : 0;
      double fluidJumpThreshold = this.mcAA.MC_FIELDWA.MC_METHODUM();
      if ((intValue == 0
              || this.mcAA.MC_FIELDWA.MC_METHOD7D() && !(fluidHeight > fluidJumpThreshold))
          && (!this.mcAA.MC_FIELDWA.MC_METHODfC()
              || this.mcAA.MC_FIELDWA.MC_METHOD7D() && !(fluidHeight > fluidJumpThreshold))
          && (this.mcAA.MC_FIELDWA.MC_METHOD7D()
              || intValue != 0 && fluidHeight <= fluidJumpThreshold)
          && super.moduleManager.clientSessionStateAdapter.memberAccessorBase31.readInt(
                  this.mcAA.MC_FIELDWA)
              == 0) {
        this.tick();
      }
    }
  }
}

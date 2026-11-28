package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSFC;

public class AttackPacketHelper1_17 extends AttackPacketHelper {
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public void execute() {
    if (this.mcBA.MC_FIELDQA.MC_FIELDXC.MC_FIELDEA && this.mcBA.MC_FIELDQA.MC_METHODyD()) {
      double fluidHeight;
      if (this.mcBA.MC_FIELDQA.MC_METHODzD()) {
        fluidHeight = this.mcBA.MC_FIELDQA.MC_METHOD1D(MC_CLASSFC.MC_FIELDYC);
      } else {
        fluidHeight = this.mcBA.MC_FIELDQA.MC_METHOD1D(MC_CLASSFC.MC_FIELDZC);
      }

      int intValue = this.mcBA.MC_FIELDQA.MC_METHOD2D() && fluidHeight > 0.0 ? 1 : 0;
      double fluidJumpThreshold = this.mcBA.MC_FIELDQA.MC_METHOD3D();
      if ((intValue == 0
              || this.mcBA.MC_FIELDQA.MC_METHOD4D() && !(fluidHeight > fluidJumpThreshold))
          && (!this.mcBA.MC_FIELDQA.MC_METHODzD()
              || this.mcBA.MC_FIELDQA.MC_METHOD4D() && !(fluidHeight > fluidJumpThreshold))
          && (this.mcBA.MC_FIELDQA.MC_METHOD4D()
              || intValue != 0 && fluidHeight <= fluidJumpThreshold)
          && super.moduleManager.clientSessionStateAdapter.memberAccessorBase31.readInt(
                  this.mcBA.MC_FIELDQA)
              == 0) {
        this.tick();
      }
    }
  }
}

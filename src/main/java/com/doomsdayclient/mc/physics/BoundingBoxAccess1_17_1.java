package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSkC;

public class BoundingBoxAccess1_17_1 extends LegacyBoundingBoxAccess1_17 {
  private MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public void setBoolean(boolean booleanValue) {
    if (!this.mcBA.MC_FIELDQA.MC_METHOD_E() && this.mcBA.MC_FIELDQA.MC_METHODAF(booleanValue)) {
      this.mcBA.MC_FIELDQA.MC_METHODsA(MC_CLASSfA.MC_FIELDRA);
    }
  }

  @Override
  public Object getObject(Object clientboundRemoveEntitiesPacket) {
    return ((MC_CLASSkC) clientboundRemoveEntitiesPacket).MC_METHODBF();
  }
}

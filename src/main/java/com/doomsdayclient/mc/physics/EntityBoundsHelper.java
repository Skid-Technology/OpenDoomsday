package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSQD;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSSD;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSrA;
import org.joml.Quaternionf;

public abstract class EntityBoundsHelper extends LegacyBoundingBoxAccess {
  @Override
  public int fromObject(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASSSD) clientboundLevelChunkWithLightPacket).MC_METHODcH();
  }

  @Override
  public int parseInt(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASSSD) clientboundLevelChunkWithLightPacket).MC_METHODdH();
  }

  @Override
  public int findInt(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSQD) serverboundUseItemOnPacket).MC_METHODaH();
  }

  @Override
  public int getInt(Object serverboundUseItemPacket) {
    return ((MC_CLASSRD) serverboundUseItemPacket).MC_METHODbH();
  }

  @Override
  public Object createObject(Object vecDeltaCodec, Object clientboundMoveEntityPacket) {
    MC_CLASSKB clientboundMoveEntityPacket2 = (MC_CLASSKB) clientboundMoveEntityPacket;
    return ((MC_CLASSLB) vecDeltaCodec)
        .MC_METHODkB(
            clientboundMoveEntityPacket2.MC_METHODhB(),
            clientboundMoveEntityPacket2.MC_METHODiB(),
            clientboundMoveEntityPacket2.MC_METHODjB());
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    if (!super.mcLA.MC_FIELDLA.MC_METHODxD() && super.mcLA.MC_FIELDLA.MC_METHODoH(booleanValue)) {
      super.mcLA.MC_FIELDLA.MC_METHODQA(MC_CLASSdA.MC_FIELDMA);
    }
  }

  @Override
  public Object getObject(Object clientboundRemoveEntitiesPacket) {
    return ((MC_CLASSYD) clientboundRemoveEntitiesPacket).MC_METHODpH();
  }

  @Override
  public void applyObject(Object poseStack, Object quaternionf) {
    ((MC_CLASSBB) poseStack).MC_METHOD$B((Quaternionf) quaternionf);
  }

  @Override
  public boolean matchesObject(Object entity) {
    return ((MC_CLASSrA) entity).MC_FIELDvC;
  }
}

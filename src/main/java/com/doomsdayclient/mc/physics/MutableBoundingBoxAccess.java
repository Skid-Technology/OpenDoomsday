package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSwA;

public abstract class MutableBoundingBoxAccess extends LegacyBoundingBoxAccess {
  private MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();

  @Override
  public void applyObject(Object poseStack, Object quaternion) {
    ((MC_CLASSUA) poseStack).MC_METHODvA((MC_CLASSmA) quaternion);
  }

  @Override
  public Object getObject(Object clientboundRemoveEntitiesPacket) {
    return ((MC_CLASS6C) clientboundRemoveEntitiesPacket).MC_METHODpH();
  }

  @Override
  public float getFloat(Object value) {
    return 0.0F;
  }

  @Override
  public float findFloat(Object value) {
    return 0.0F;
  }

  @Override
  public int fromObject(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASS9C) clientboundLevelChunkWithLightPacket).MC_METHODwH();
  }

  @Override
  public int parseInt(Object clientboundLevelChunkWithLightPacket) {
    return ((MC_CLASS9C) clientboundLevelChunkWithLightPacket).MC_METHODxH();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    if (!this.mcQA.MC_FIELDVB.MC_METHODGD() && this.mcQA.MC_FIELDVB.MC_METHODqH(booleanValue)) {
      this.mcQA.MC_FIELDVB.MC_METHODrH(MC_CLASSwA.MC_FIELDbA);
    }
  }

  @Override
  public boolean matchesObject(Object entity) {
    return ((MC_CLASSSA) entity).MC_FIELDTB;
  }
}

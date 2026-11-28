package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSoA;

public class LegacyBoundingBoxAccess1_17 extends LegacyBoundingBoxAccess {
  private MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public int getInt(Object value) {
    return 0;
  }

  @Override
  public int findInt(Object value) {
    return 0;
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
  public Object createObject(Object vec3, Object clientboundMoveEntityPacket) {
    return ((MC_CLASS4A) clientboundMoveEntityPacket).MC_METHODXB((MC_CLASSoA) vec3);
  }

  @Override
  public int fromObject(Object a) {
    return ((A) a).MC_METHODyB();
  }

  @Override
  public int parseInt(Object a) {
    return ((A) a).MC_METHODzB();
  }

  @Override
  public void applyObject(Object poseStack, Object quaternion) {
    ((MC_CLASSEB) poseStack).MC_METHODcE((MC_CLASSXC) quaternion);
  }

  @Override
  public void setBoolean(boolean booleanValue) {}

  @Override
  public Object getObject(Object value) {
    return null;
  }

  @Override
  public boolean matchesObject(Object value) {
    return false;
  }
}

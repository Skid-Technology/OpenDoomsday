package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSyA;

public class MutableBoundingBoxAccess1_18 extends MutableBoundingBoxAccess {
  @Override
  public int getInt(Object value) {
    return 0;
  }

  @Override
  public int findInt(Object value) {
    return 0;
  }

  @Override
  public Object createObject(Object vec3, Object clientboundMoveEntityPacket) {
    return ((MC_CLASSyA) clientboundMoveEntityPacket).MC_METHODTB((MC_CLASSmA) vec3);
  }
}

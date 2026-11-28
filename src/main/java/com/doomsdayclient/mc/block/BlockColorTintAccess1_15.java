package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSRA;

public class BlockColorTintAccess1_15 extends BlockColorTintAccess {
  @Override
  public int getInt(Object sChangeGameStatePacket) {
    return ((MC_CLASSRA) sChangeGameStatePacket).MC_METHODYA();
  }
}

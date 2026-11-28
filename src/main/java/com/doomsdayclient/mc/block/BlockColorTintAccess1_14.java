package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSaA;

public class BlockColorTintAccess1_14 extends BlockColorTintAccess {
  @Override
  public int getInt(Object sChangeGameStatePacket) {
    return ((MC_CLASSaA) sChangeGameStatePacket).MC_METHODkA();
  }
}

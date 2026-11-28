package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSmB;

public class BlockColorTintAccess1_16 extends BlockColorTintAccess {
  @Override
  public int getInt(Object sChangeGameStatePacket) {
    if ((sChangeGameStatePacket = ((MC_CLASSmB) sChangeGameStatePacket).MC_METHODdC())
        == MC_CLASSmB.MC_FIELDuB) {
      return 0;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELDvB) {
      return 1;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELDwB) {
      return 2;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELDxB) {
      return 3;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELDyB) {
      return 4;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELDzB) {
      return 5;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELD1B) {
      return 6;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELD2B) {
      return 7;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELD3B) {
      return 8;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELD4B) {
      return 9;
    } else if (sChangeGameStatePacket == MC_CLASSmB.MC_FIELD5B) {
      return 10;
    } else {
      return sChangeGameStatePacket == MC_CLASSmB.MC_FIELD6B ? 11 : -1;
    }
  }
}

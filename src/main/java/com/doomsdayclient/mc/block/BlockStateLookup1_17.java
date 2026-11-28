package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSMB;

public class BlockStateLookup1_17 extends BlockStateLookup {
  @Override
  public Object getObject(Object armorItem) {
    return ((MC_CLASSMB) armorItem).MC_METHODJC();
  }
}

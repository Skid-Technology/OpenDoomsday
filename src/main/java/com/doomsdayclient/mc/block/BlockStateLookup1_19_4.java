package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSnA;

public class BlockStateLookup1_19_4 extends BlockStateLookup {
  @Override
  public Object getObject(Object armorItem) {
    return ((MC_CLASSnA) armorItem).MC_METHODDB().MC_METHODEB();
  }
}

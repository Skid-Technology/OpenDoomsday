package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSVA;

public class BlockStateLookup1_20 extends BlockStateLookup {
  @Override
  public Object getObject(Object armorItem) {
    return ((MC_CLASSVA) armorItem).MC_METHODNA().MC_METHODOA();
  }
}

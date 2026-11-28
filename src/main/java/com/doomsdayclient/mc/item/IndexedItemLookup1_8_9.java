package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASSLA;

public class IndexedItemLookup1_8_9 extends IndexedItemLookup {
  @Override
  public Object createObject(Object entityPlayer, int armorInventoryIndex) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDVB.MC_FIELDWB[armorInventoryIndex];
  }
}

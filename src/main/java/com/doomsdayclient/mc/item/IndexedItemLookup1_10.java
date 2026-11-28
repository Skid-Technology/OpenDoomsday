package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASSLA;

public class IndexedItemLookup1_10 extends IndexedItemLookup {
  @Override
  public Object createObject(Object entityPlayer, int armorInventoryIndex) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDDA.MC_FIELDEA[armorInventoryIndex];
  }
}

package com.doomsdayclient.mc.item;

import net.minecraft.obf.MC_CLASSNA;

public class IndexedItemLookup1_11 extends IndexedItemLookup {
  @Override
  public Object createObject(Object entityPlayer, int intValue) {
    return ((MC_CLASSNA) entityPlayer).MC_FIELDID.MC_FIELDJD.MC_METHODHE(intValue);
  }
}

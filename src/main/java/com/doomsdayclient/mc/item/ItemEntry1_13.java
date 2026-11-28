package com.doomsdayclient.mc.item;

import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSmA;

public class ItemEntry1_13 extends AbstractItemEntry {
  public final MC_CLASSmA mcmA;

  public ItemEntry1_13(ProtectedString text, int intValue, MC_CLASSmA mcmA2) {
    super(text, intValue);
    this.mcmA = mcmA2;
  }

  public boolean matchesItemEntryAdapter1_(ItemEntryAdapter1_13 itemEntryAdapter1_13) {
    return (this.mcmA.MC_METHODXB() == itemEntryAdapter1_13.getMc_A().MC_METHODXB());
  }
}

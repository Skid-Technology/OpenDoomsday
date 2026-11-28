package com.doomsdayclient.mc.item;

import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSpA;

public class ItemEntry1_14 extends AbstractItemEntry {
  public final MC_CLASSpA mcpA;

  public ItemEntry1_14(ProtectedString text, int intValue, MC_CLASSpA mcpA2) {
    super(text, intValue);
    this.mcpA = mcpA2;
  }

  public boolean matchesItemEntryAdapter1_(ItemEntryAdapter1_14 itemEntryAdapter1_14) {
    return (this.mcpA.MC_METHODVB() == itemEntryAdapter1_14.getMc_A().MC_METHODVB());
  }
}

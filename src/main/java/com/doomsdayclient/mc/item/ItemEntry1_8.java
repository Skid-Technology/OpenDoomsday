package com.doomsdayclient.mc.item;

import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSaA;

public class ItemEntry1_8 extends AbstractItemEntry {
  public final MC_CLASSaA mcaA;

  public ItemEntry1_8(ProtectedString text, int intValue, MC_CLASSaA mcaA2) {
    super(text, intValue);
    this.mcaA = mcaA2;
  }

  public boolean matchesItemEntryAdapter1_(ItemEntryAdapter1_8 itemEntryAdapter1_8) {
    MC_CLASSaA mc_A = itemEntryAdapter1_8.getMc_A();
    return (this.mcaA.MC_METHODvA() == mc_A.MC_METHODvA()
        && this.mcaA.MC_METHODXD() == mc_A.MC_METHODXD());
  }
}

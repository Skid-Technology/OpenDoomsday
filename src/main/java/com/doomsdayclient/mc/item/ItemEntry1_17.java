package com.doomsdayclient.mc.item;

import com.doomsdayclient.MinecraftVersionEntryHandler1_17;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS6C;

public class ItemEntry1_17 extends AbstractItemEntry {
  public final MC_CLASS6C mc6C;

  public ItemEntry1_17(ProtectedString text, int intValue, MC_CLASS6C mc6C2) {
    super(text, intValue);
    this.mc6C = mc6C2;
  }

  public boolean matchesMinecraftVersionEn(
      MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17) {
    return (this.mc6C == minecraftVersionEntryHandler1_17.getMc_A().MC_METHODlB());
  }
}

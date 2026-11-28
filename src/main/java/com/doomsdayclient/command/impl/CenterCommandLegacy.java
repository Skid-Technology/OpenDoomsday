package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSRA;

public class CenterCommandLegacy extends CenterCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    MC_CLASSAA minecraft;
    (minecraft = MC_CLASSAA.MC_METHODAA())
        .MC_FIELDDA.MC_METHODLC(
            MC_CLASSRA.MC_METHODGC(minecraft.MC_FIELDDA.MC_FIELDoA) + 0.5,
            minecraft.MC_FIELDDA.MC_FIELDpA,
            MC_CLASSRA.MC_METHODGC(minecraft.MC_FIELDDA.MC_FIELDqA) + 0.5);
    return false;
  }
}

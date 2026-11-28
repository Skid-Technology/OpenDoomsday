package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSDA;

public class CenterCommandModern extends CenterCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    MC_CLASSAA instance;
    MC_CLASSDA position = (instance = MC_CLASSAA.MC_METHODuA()).MC_FIELDWA.MC_METHODxB();
    instance.MC_FIELDWA.MC_METHOD3G(
        MC_CLASSBD.MC_METHODXC(position.MC_FIELDlA) + 0.5,
        position.MC_FIELDmA,
        MC_CLASSBD.MC_METHODXC(position.MC_FIELDnA) + 0.5);
    return false;
  }
}

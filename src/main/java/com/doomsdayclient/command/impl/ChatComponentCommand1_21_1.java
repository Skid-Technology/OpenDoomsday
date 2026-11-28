package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSZB;

public class ChatComponentCommand1_21_1 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return MC_CLASSZB.MC_METHODOC(new MC_CLASSVB(""));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSZB mutableComponent;
    (mutableComponent = MC_CLASSZB.MC_METHODOC(new MC_CLASSVB(text)))
        .MC_METHODQC(MC_CLASSSB.MC_FIELDxB.MC_METHODPC(intValue));
    ((MC_CLASSIA) component).MC_METHODCC().add(mutableComponent);
  }
}

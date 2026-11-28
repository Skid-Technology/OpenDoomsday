package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSSB;

public class ChatComponentCommand1_21_4 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return MC_CLASSSB.MC_METHOD8B(new MC_CLASSNB(""));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSSB mutableComponent;
    (mutableComponent = MC_CLASSSB.MC_METHOD8B(new MC_CLASSNB(text)))
        .MC_METHOD0B(MC_CLASSKB.MC_FIELDqB.MC_METHOD9B(intValue));
    ((MC_CLASSIA) component).MC_METHODvB().add(mutableComponent);
  }
}

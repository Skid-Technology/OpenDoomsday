package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSUC;

public class ChatComponentCommand1_20_1 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return MC_CLASSQC.MC_METHODdG(new MC_CLASSUC(""));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSQC mutableComponent;
    (mutableComponent = MC_CLASSQC.MC_METHODdG(new MC_CLASSUC(text)))
        .MC_METHODfG(MC_CLASSRC.MC_FIELD1D.MC_METHODeG(intValue));
    ((MC_CLASSFA) component).MC_METHODNG().add(mutableComponent);
  }
}

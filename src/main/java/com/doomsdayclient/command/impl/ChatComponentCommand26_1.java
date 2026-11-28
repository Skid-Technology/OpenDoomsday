package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSHE;
import net.minecraft.obf.MC_CLASSKE;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSlG;

public class ChatComponentCommand26_1 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return MC_CLASSKE.MC_METHOD$L(new MC_CLASSlG(""));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSKE mutableComponent;
    (mutableComponent = MC_CLASSKE.MC_METHOD$L(new MC_CLASSlG(text)))
        .MC_METHODAM(MC_CLASSHE.MC_FIELDBG.MC_METHOD_L(intValue));
    ((MC_CLASSQB) component).MC_METHODrF().add(mutableComponent);
  }
}

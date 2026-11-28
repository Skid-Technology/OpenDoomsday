package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSjB;

public class ChatComponentCommand1_20_4 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return MC_CLASSfB.MC_METHOD2C(new MC_CLASSjB(""));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSfB mutableComponent;
    (mutableComponent = MC_CLASSfB.MC_METHOD2C(new MC_CLASSjB(text)))
        .MC_METHOD4C(MC_CLASSgB.MC_FIELD0B.MC_METHOD3C(intValue));
    ((MC_CLASSNA) component).MC_METHODpC().add(mutableComponent);
  }
}

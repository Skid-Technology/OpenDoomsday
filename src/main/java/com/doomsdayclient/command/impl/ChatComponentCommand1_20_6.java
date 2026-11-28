package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSjB;

public class ChatComponentCommand1_20_6 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return MC_CLASSfB.MC_METHOD3C(new MC_CLASSjB(""));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSfB mutableComponent;
    (mutableComponent = MC_CLASSfB.MC_METHOD3C(new MC_CLASSjB(text)))
        .MC_METHOD5C(MC_CLASSgB.MC_FIELD4B.MC_METHOD4C(intValue));
    ((MC_CLASSHA) component).MC_METHODqC().add(mutableComponent);
  }
}

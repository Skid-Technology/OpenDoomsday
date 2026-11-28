package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSmA;

public class ChatComponentCommand1_19_1 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return new MC_CLASSmA(text);
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSmA textComponent;
    (textComponent = new MC_CLASSmA(text)).MC_METHODAE(MC_CLASSaA.MC_FIELDaC.MC_METHOD_D(intValue));
    ((MC_CLASSdA) component).MC_METHODnA().add(textComponent);
  }
}

package com.doomsdayclient.command.impl;

import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSkA;

public class ChatComponentCommand1_19_3 extends ChatCommandFormatted {
  @Override
  public Object getObject(String text) {
    return new MC_CLASSkA(text);
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSkA textComponent;
    (textComponent = new MC_CLASSkA(text)).MC_METHODpD(MC_CLASSYA.MC_FIELDQC.MC_METHODoD(intValue));
    ((MC_CLASSbA) component).MC_METHODmA().add(textComponent);
  }
}

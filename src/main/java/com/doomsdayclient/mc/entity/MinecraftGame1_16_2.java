package com.doomsdayclient.mc.entity;

import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSbH;

public class MinecraftGame1_16_2 extends AbstractEntityDataAccess1_16 {
  @Override
  public Object getObject4(Object chatLine) {
    return ((MC_CLASSbH) chatLine).MC_METHODwS();
  }

  @Override
  public Object createObject(Object chatLine, Object iTextComponent) {
    MC_CLASSbH chatLine2 = (MC_CLASSbH) chatLine;
    MC_CLASSTA iTextComponent2 = (MC_CLASSTA) iTextComponent;
    return new MC_CLASSbH(chatLine2.MC_METHODxS(), iTextComponent2, chatLine2.MC_METHODyS());
  }
}

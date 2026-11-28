package com.doomsdayclient.mc.gui;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSbA;

public class GuiButtonWidgetAccess1_16 extends GuiButtonWidgetAccess {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyObject(Object screen, int intValue, int intValue2) {
    ((MC_CLASSZA) screen).MC_METHODaJ(this.mcAA2, intValue, intValue2);
  }

  @Override
  public void applyObject(Object screen, int intValue, int intValue2, float floatValue) {
    ((MC_CLASSZA) screen).MC_METHODoA(new MC_CLASSbA(), intValue, intValue2, floatValue);
  }

  @Override
  public Object getObject() {
    return new GuiButtonWidgetAccessHandler1_16(this.mcAA2.MC_FIELDFA);
  }

  @Override
  public Object readObject() {
    return new GuiButtonWidgetAccessAdapter1_16(this.mcAA2.MC_FIELDFA);
  }
}

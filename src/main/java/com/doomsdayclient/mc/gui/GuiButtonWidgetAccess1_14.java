package com.doomsdayclient.mc.gui;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASStA;

public class GuiButtonWidgetAccess1_14 extends GuiButtonWidgetAccess {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public void applyObject(Object screen, int intValue, int intValue2) {
    ((MC_CLASSHA) screen).MC_METHODgD(this.mcCA, intValue, intValue2);
  }

  @Override
  public void applyObject(Object screen, int intValue, int intValue2, float floatValue) {
    ((MC_CLASSHA) screen).MC_METHODLA(intValue, intValue2, floatValue);
    MC_CLASStA.MC_METHOD3A();
  }

  @Override
  public Object getObject() {
    return new GuiButtonWidgetAccessHandler1_14(this.mcCA.MC_FIELDDA);
  }

  @Override
  public Object readObject() {
    return new GuiButtonWidgetAccessAdapter1_14(this.mcCA.MC_FIELDDA);
  }
}

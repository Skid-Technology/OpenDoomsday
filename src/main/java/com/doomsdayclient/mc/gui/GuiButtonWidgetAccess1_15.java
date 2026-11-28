package com.doomsdayclient.mc.gui;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSHA;

public class GuiButtonWidgetAccess1_15 extends GuiButtonWidgetAccess {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();

  @Override
  public void applyObject(Object screen, int intValue, int intValue2) {
    ((MC_CLASSCA) screen).MC_METHOD4A(this.mcHA, intValue, intValue2);
  }

  @Override
  public void applyObject(Object screen, int intValue, int intValue2, float floatValue) {
    ((MC_CLASSCA) screen).MC_METHODDA(intValue, intValue2, floatValue);
  }

  @Override
  public Object getObject() {
    return new GuiButtonWidgetAccessHandler1_15(this.mcHA.MC_FIELDCA);
  }

  @Override
  public Object readObject() {
    return new GuiButtonWidgetAccessAdapter1_15(this.mcHA.MC_FIELDCA);
  }
}

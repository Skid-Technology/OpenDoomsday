package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSfB;

public class ScreenSlotIndexAccess1_14 extends ScreenSlotIndexAccess {
  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSfB) framebuffer).MC_FIELDqB;
  }

  @Override
  public void applyObject(Object screen, int intValue, int intValue2, float floatValue) {
    ((MC_CLASSHA) screen).MC_METHODLA(intValue, intValue2, floatValue);
  }
}

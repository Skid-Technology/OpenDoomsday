package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSjA;

public class ScreenSlotIndexAccess1_15 extends ScreenSlotIndexAccess {
  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSjA) framebuffer).MC_FIELDPA;
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSCA) object).MC_METHOD2C();
  }
}

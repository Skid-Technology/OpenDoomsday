package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSjC;

public class ScreenSlotIndexAccess1_16_2 extends ScreenSlotIndexAccess {
  public MC_CLASSbA mcbA = new MC_CLASSbA();

  @Override
  public int getInt(Object framebuffer) {
    return ((MC_CLASSjC) framebuffer).MC_METHODFI();
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSZA) object).MC_METHODpO(this.mcbA);
  }
}

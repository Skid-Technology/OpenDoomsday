package com.doomsdayclient.mc.inventory;

import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSbA;

public class ScreenSlotIndexAccess1_16 extends ScreenSlotIndexAccess {
  public MC_CLASSbA mcbA = new MC_CLASSbA();

  @Override
  public int getInt(Object value) {
    return super.worldStateAdapter.memberAccessorBase58.readInt(value);
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSZA) object).MC_METHODpO(this.mcbA);
  }
}

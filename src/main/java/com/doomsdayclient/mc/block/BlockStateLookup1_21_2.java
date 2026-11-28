package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASS_A;

public class BlockStateLookup1_21_2 extends BlockStateLookup {
  @Override
  public Object getObject(Object item) {
    return MC_CLASSAA.MC_METHODuA().MC_FIELDWA.MC_METHODZO(new MC_CLASS_A((MC_CLASS6C) item));
  }
}

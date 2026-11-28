package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSgH;

public class BlockEntityLookup1_17 extends BlockEntityLookup {
  @Override
  public Object createObject(Object property, Object blockState2) {
    MC_CLASSKA blockState;
    try {
      if ((blockState = (MC_CLASSKA) blockState2).MC_METHODbO((MC_CLASSgH) property)) {
        return blockState.MC_METHODcO((MC_CLASSgH) property);
      }
    } catch (Throwable exception) {
    }

    return null;
  }
}

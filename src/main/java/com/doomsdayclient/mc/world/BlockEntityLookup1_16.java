package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnA;

public class BlockEntityLookup1_16 extends BlockEntityLookup {
  @Override
  public Object createObject(Object property, Object blockState2) {
    MC_CLASSnA blockState;
    try {
      if ((blockState = (MC_CLASSnA) blockState2).MC_METHODgJ((MC_CLASSiB) property)) {
        return blockState.MC_METHODRC((MC_CLASSiB) property);
      }
    } catch (Throwable exception) {
    }

    return null;
  }
}

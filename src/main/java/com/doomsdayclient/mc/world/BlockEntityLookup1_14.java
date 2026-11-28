package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSYA;

public class BlockEntityLookup1_14 extends BlockEntityLookup {
  @Override
  public Object createObject(Object iProperty, Object blockState2) {
    MC_CLASSVA blockState;
    try {
      if ((blockState = (MC_CLASSVA) blockState2).MC_METHODkD((MC_CLASSYA) iProperty)) {
        return blockState.MC_METHODgA((MC_CLASSYA) iProperty);
      }
    } catch (Throwable exception) {
    }

    return null;
  }
}

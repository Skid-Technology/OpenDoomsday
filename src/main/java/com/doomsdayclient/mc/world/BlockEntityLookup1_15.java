package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;

public class BlockEntityLookup1_15 extends BlockEntityLookup {
  @Override
  public Object createObject(Object iProperty, Object blockState2) {
    MC_CLASSMA blockState;
    try {
      if ((blockState = (MC_CLASSMA) blockState2).MC_METHOD0A((MC_CLASSPA) iProperty)) {
        return blockState.MC_METHODUA((MC_CLASSPA) iProperty);
      }
    } catch (Throwable exception) {
    }

    return null;
  }
}

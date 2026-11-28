package com.doomsdayclient.mc.render;

import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;

public class FramebufferIdAccess1_16 extends FramebufferIdAccess {
  @Override
  public int getInt(Object value) {
    WorldStateAdapter worldStateAdapter;
    MemberAccessorBase memberAccessorBase;
    return (memberAccessorBase =
                (worldStateAdapter =
                            super.moduleManager != null
                                ? super.moduleManager.worldStateAdapter
                                : null)
                        != null
                    ? worldStateAdapter.memberAccessorBase58
                    : null)
            != null
        ? memberAccessorBase.readInt(value)
        : -1;
  }
}

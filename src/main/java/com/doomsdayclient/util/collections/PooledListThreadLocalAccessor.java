package com.doomsdayclient.util.collections;

import net.minecraft.obf.MC_CLASSYD;

public class PooledListThreadLocalAccessor extends PooledListThreadLocal {
  public MC_CLASSYD getObject() {
    return new MC_CLASSYD();
  }
}

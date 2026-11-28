package com.doomsdayclient.util.collections;

import net.minecraft.obf.MC_CLASShB;

public class PooledListThreadLocalResolver extends PooledListThreadLocal {
  public MC_CLASShB getObject() {
    return new MC_CLASShB();
  }
}

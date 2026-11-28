package com.doomsdayclient.util.collections;

import net.minecraft.obf.MC_CLASSlB;

public class PooledListThreadLocalStrategy extends PooledListThreadLocal {
  public MC_CLASSlB getObject() {
    return new MC_CLASSlB();
  }
}

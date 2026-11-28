package com.doomsdayclient.mc.registry;

import net.minecraft.obf.MC_CLASS.A;

public abstract class RegistryPredicateBase extends RegistryHolderAccess {
  @Override
  public boolean matchesObject(Object a) {
    return ((A) a).MC_METHOD2Q();
  }
}

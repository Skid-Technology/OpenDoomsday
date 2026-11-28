package com.doomsdayclient.mc.registry;

import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASShB;

public class RegistryEntries1_21_5 extends RegistryEntriesAdapter {
  @Override
  public Object getObject(int intValue) {
    MC_CLASSfB mobEffectTextures;
    return (mobEffectTextures = MC_CLASSMA.MC_METHODPA().MC_METHOD2D()) != null
        ? mobEffectTextures.MC_METHOD3D((MC_CLASSZB) this.createObject(intValue))
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSfB mobEffectTextures;
    return (mobEffectTextures = MC_CLASSMA.MC_METHODPA().MC_METHOD2D()) != null
        ? mobEffectTextures.MC_METHOD3D(((MC_CLASShB) mobEffectInstance).MC_METHOD4D())
        : null;
  }
}

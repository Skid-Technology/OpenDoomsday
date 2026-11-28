package com.doomsdayclient.mc.registry;

import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlC;

public class RegistryEntries1_21 extends RegistryEntriesAdapter {
  @Override
  public Object getObject(int intValue) {
    MC_CLASSlC mobEffectTextures;
    return (mobEffectTextures = MC_CLASSLA.MC_METHODBA().MC_METHOD4F()) != null
        ? mobEffectTextures.MC_METHOD5F((MC_CLASSlA) this.createObject(intValue))
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSlC mobEffectTextures;
    return (mobEffectTextures = MC_CLASSLA.MC_METHODBA().MC_METHOD4F()) != null
        ? mobEffectTextures.MC_METHOD5F(((MC_CLASSLC) mobEffectInstance).MC_METHOD6F())
        : null;
  }
}

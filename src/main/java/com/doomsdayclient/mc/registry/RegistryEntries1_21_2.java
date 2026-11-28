package com.doomsdayclient.mc.registry;

import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSzB;

public class RegistryEntries1_21_2 extends RegistryEntriesAdapter {
  @Override
  public Object getObject(int intValue) {
    MC_CLASSGC mobEffectTextures;
    return (mobEffectTextures = MC_CLASSIA.MC_METHODMA().MC_METHODbF()) != null
        ? mobEffectTextures.MC_METHODcF((MC_CLASSzB) this.createObject(intValue))
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSGC mobEffectTextures;
    return (mobEffectTextures = MC_CLASSIA.MC_METHODMA().MC_METHODbF()) != null
        ? mobEffectTextures.MC_METHODcF(((MC_CLASSjB) mobEffectInstance).MC_METHODdF())
        : null;
  }
}

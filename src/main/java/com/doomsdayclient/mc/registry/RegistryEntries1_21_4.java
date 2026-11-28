package com.doomsdayclient.mc.registry;

import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSvB;

public class RegistryEntries1_21_4 extends RegistryEntriesAdapter {
  @Override
  public Object getObject(int intValue) {
    MC_CLASSNC mobEffectTextures;
    return (mobEffectTextures = MC_CLASSIA.MC_METHODDA().MC_METHODrF()) != null
        ? mobEffectTextures.MC_METHODsF((MC_CLASSvB) this.createObject(intValue))
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSNC mobEffectTextures;
    return (mobEffectTextures = MC_CLASSIA.MC_METHODDA().MC_METHODrF()) != null
        ? mobEffectTextures.MC_METHODsF(((MC_CLASSWB) mobEffectInstance).MC_METHODtF())
        : null;
  }
}

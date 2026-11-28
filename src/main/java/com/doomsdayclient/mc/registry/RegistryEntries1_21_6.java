package com.doomsdayclient.mc.registry;

import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSWA;

public class RegistryEntries1_21_6 extends RegistryEntriesAdapter {
  @Override
  public Object getObject(int intValue) {
    MC_CLASSDB mobEffectSprite = MC_CLASSEB.MC_METHOD0A((MC_CLASS0A) this.createObject(intValue));
    return MC_CLASSHA.MC_METHODBA().MC_METHOD$A().MC_METHOD_A(mobEffectSprite);
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSDB blockState = MC_CLASSEB.MC_METHOD0A(((MC_CLASSWA) mobEffectInstance).MC_METHODAB());
    return MC_CLASSHA.MC_METHODBA().MC_METHOD$A().MC_METHOD_A(blockState);
  }
}

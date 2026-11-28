package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSqC;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASStA;

public class ItemCooldownQuery1_9 extends ItemCooldownQuery {
  @Override
  public int createInt(int intValue, Object itemStack) {
    MC_CLASSaA itemStack2 = (MC_CLASSaA) itemStack;
    return MC_CLASStA.MC_METHOD$A(MC_CLASSsA.MC_METHODED(intValue), itemStack2);
  }

  @Override
  public int getInt(Object enchantment) {
    return MC_CLASSsA.MC_METHODoF((MC_CLASSsA) enchantment);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSsA.MC_METHODED(intValue);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    return MC_CLASStA.MC_METHODsF((Iterable) items, (MC_CLASSqC) damageSource);
  }
}

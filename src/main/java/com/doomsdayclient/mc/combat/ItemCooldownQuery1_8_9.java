package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;

public class ItemCooldownQuery1_8_9 extends ItemCooldownQuery {
  @Override
  public int createInt(int intValue, Object itemStack) {
    MC_CLASSNA itemStack2 = (MC_CLASSNA) itemStack;
    return MC_CLASSQA.MC_METHODKA(intValue, itemStack2);
  }

  @Override
  public int getInt(Object enchantment) {
    return ((MC_CLASSPA) enchantment).MC_FIELDIA;
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSPA.MC_METHODqB(intValue);
  }

  @Override
  public int createInt(Object items2, Object damageSource) {
    MC_CLASSNA[] itemStacks = new MC_CLASSNA[4];
    java.util.Iterator<?> items = ((Iterable<?>) items2).iterator();

    for (int itemStackIndex = 0; itemStackIndex < 4 && items.hasNext(); itemStackIndex++) {
      itemStacks[itemStackIndex] = (MC_CLASSNA) items.next();
    }

    return MC_CLASSQA.MC_METHOD4B(itemStacks, (MC_CLASSMB) damageSource);
  }
}

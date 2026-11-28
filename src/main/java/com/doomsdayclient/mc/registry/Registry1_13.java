package com.doomsdayclient.mc.registry;

import com.doomsdayclient.mc.effect.PotionEffectAccess;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSvA;

public class Registry1_13 extends RegistryAccessor {
  public PotionEffectAccess potionEffectAccess = PotionEffectAccess.getPotionEffectAccess();

  @Override
  public int getInt(Object potionEffect) {
    if (potionEffect == null) {
      return -1;
    } else {
      MC_CLASStA potion;
      return (potion = ((MC_CLASSvA) potionEffect).MC_METHODqE()) == null
          ? -1
          : MC_CLASStA.MC_METHODPF(potion);
    }
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASStA potionById;
    return (potionById = MC_CLASStA.MC_METHODBB(intValue)) == null
        ? null
        : new MC_CLASSvA(potionById, 0, intValue3);
  }

  @Override
  public Object findObject(int intValue) {
    return MC_CLASStA.MC_METHODBB(intValue);
  }

  @Override
  public ProtectedString getProtectedString(int intValue) {
    MC_CLASSTA displayName = MC_CLASStA.MC_METHODBB(intValue).MC_METHODkP();
    return new ProtectedString(this.potionEffectAccess.findString(displayName));
  }

  @Override
  public Object getObject(Object value) {
    return null;
  }

  @Override
  public Object getObject(int intValue) {
    return null;
  }

  @Override
  public void applyObject(Object entityPlayer, FastArrayList fastArrayList) {
    if (entityPlayer != null) {
      Iterator iterator = ((MC_CLASSKA) entityPlayer).MC_METHODnP().entrySet().iterator();

      while (iterator.hasNext()) {
        MC_CLASStA object2;
        MC_CLASSvA effect = (MC_CLASSvA) ((Entry) iterator.next()).getValue();
        if ((effect) != null && (object2 = effect.MC_METHODqE()) != null) {
          String text = this.potionEffectAccess.findString(object2.MC_METHODkP());
          BuiltinRegistries builtinRegistries;
          (builtinRegistries = new BuiltinRegistries()).object = effect;
          builtinRegistries.object2 = object2;
          builtinRegistries.protectedString = new ProtectedString(text);
          builtinRegistries.width = effect.MC_METHODDB();
          builtinRegistries.height = effect.MC_METHODwD();
          builtinRegistries.y = MC_CLASStA.MC_METHODPF(object2);
          fastArrayList.matchesObject(builtinRegistries);
        }
      }
    }
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSvA potionEffect = new MC_CLASSvA(MC_CLASSYB.MC_FIELDuB, 1800, 1);
    MC_CLASSvA potionEffect2 = new MC_CLASSvA(MC_CLASSYB.MC_FIELDiF, 160, 2);
    MC_CLASSvA potionEffect3 = new MC_CLASSvA(MC_CLASSYB.MC_FIELDwF, 2400, 3);
    fastArrayList.matchesObject(potionEffect);
    fastArrayList.matchesObject(potionEffect2);
    fastArrayList.matchesObject(potionEffect3);
    return fastArrayList;
  }

  @Override
  public void updateObject(Object value, FastArrayList fastArrayList) {
    FastArrayList effects = this.getFastArrayList();

    for (int index = 0; index < effects.getIndex(); index++) {
      MC_CLASSvA object;
      MC_CLASStA object2 = (object = (MC_CLASSvA) effects.getObject(index)).MC_METHODqE();
      String text = this.potionEffectAccess.findString(object2.MC_METHODkP());
      BuiltinRegistries builtinRegistries;
      (builtinRegistries = new BuiltinRegistries()).object = object;
      builtinRegistries.object2 = object2;
      builtinRegistries.protectedString = new ProtectedString(text);
      builtinRegistries.width = object.MC_METHODDB();
      builtinRegistries.height = object.MC_METHODwD();
      builtinRegistries.y = this.getInt(object);
      fastArrayList.matchesObject(builtinRegistries);
    }
  }
}

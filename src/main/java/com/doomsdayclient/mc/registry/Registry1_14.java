package com.doomsdayclient.mc.registry;

import com.doomsdayclient.mc.effect.PotionEffectAccess;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSxA;

public class Registry1_14 extends RegistryAccessor {
  public PotionEffectAccess potionEffectAccess = PotionEffectAccess.getPotionEffectAccess();

  @Override
  public Object findObject(int intValue) {
    return MC_CLASSvA.MC_METHODBB(intValue);
  }

  @Override
  public int getInt(Object effectInstance) {
    return MC_CLASSvA.MC_METHOD3F(((MC_CLASSxA) effectInstance).MC_METHODaF());
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSvA effect;
    return (effect = (MC_CLASSvA) this.findObject(intValue)) == null
        ? null
        : new MC_CLASSxA(effect, intValue2, intValue3);
  }

  @Override
  public ProtectedString getProtectedString(int intValue) {
    MC_CLASSTA displayName = MC_CLASSvA.MC_METHODBB(intValue).MC_METHOD0S();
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
  public void applyObject(Object playerEntity, FastArrayList fastArrayList) {
    if (playerEntity != null) {
      Iterator iterator = ((MC_CLASSGA) playerEntity).MC_METHODAT().entrySet().iterator();

      while (iterator.hasNext()) {
        MC_CLASSvA object2;
        MC_CLASSxA effect = (MC_CLASSxA) ((Entry) iterator.next()).getValue();
        if ((effect) != null && (object2 = effect.MC_METHODaF()) != null) {
          String text = this.potionEffectAccess.findString(object2.MC_METHOD0S());
          BuiltinRegistries builtinRegistries;
          (builtinRegistries = new BuiltinRegistries()).object = effect;
          builtinRegistries.object2 = object2;
          builtinRegistries.protectedString = new ProtectedString(text);
          builtinRegistries.width = effect.MC_METHODDB();
          builtinRegistries.height = effect.MC_METHODKE();
          builtinRegistries.y = MC_CLASSvA.MC_METHOD3F(object2);
          fastArrayList.matchesObject(builtinRegistries);
        }
      }
    }
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSxA effectInstance = new MC_CLASSxA(MC_CLASSbB.MC_FIELDqB, 1800, 1);
    MC_CLASSxA effectInstance2 = new MC_CLASSxA(MC_CLASSbB.MC_FIELDaG, 160, 2);
    MC_CLASSxA effectInstance3 = new MC_CLASSxA(MC_CLASSbB.MC_FIELDqG, 2400, 3);
    fastArrayList.matchesObject(effectInstance);
    fastArrayList.matchesObject(effectInstance2);
    fastArrayList.matchesObject(effectInstance3);
    return fastArrayList;
  }

  @Override
  public void updateObject(Object value, FastArrayList fastArrayList) {
    FastArrayList effects = this.getFastArrayList();

    for (int index = 0; index < effects.getIndex(); index++) {
      MC_CLASSxA object;
      MC_CLASSvA object2 = (object = (MC_CLASSxA) effects.getObject(index)).MC_METHODaF();
      String text = this.potionEffectAccess.findString(object2.MC_METHOD0S());
      BuiltinRegistries builtinRegistries;
      (builtinRegistries = new BuiltinRegistries()).object = object;
      builtinRegistries.object2 = object2;
      builtinRegistries.protectedString = new ProtectedString(text);
      builtinRegistries.width = object.MC_METHODDB();
      builtinRegistries.height = object.MC_METHODKE();
      builtinRegistries.y = this.getInt(object);
      fastArrayList.matchesObject(builtinRegistries);
    }
  }
}

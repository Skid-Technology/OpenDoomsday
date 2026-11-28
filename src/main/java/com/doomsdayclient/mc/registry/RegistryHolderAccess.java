package com.doomsdayclient.mc.registry;

import com.doomsdayclient.mc.effect.PotionEffectAccess;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;

public abstract class RegistryHolderAccess extends RegistryAccessor {
  public final PotionEffectAccess potionEffectAccess = PotionEffectAccess.getPotionEffectAccess();

  @Override
  public void applyObject(Object player, FastArrayList fastArrayList) {
    if (player != null) {
      Iterator iterator = ((MC_CLASSkA) player).MC_METHODIN().entrySet().iterator();

      while (iterator.hasNext()) {
        MC_CLASSjB object2;
        A effect = (A) ((Entry) iterator.next()).getValue();
        if ((effect) != null && (object2 = (MC_CLASSjB) this.findObject(effect)) != null) {
          String text = this.potionEffectAccess.findString(object2.MC_METHODrQ());
          BuiltinRegistries builtinRegistries;
          (builtinRegistries = new BuiltinRegistries()).object = effect;
          builtinRegistries.object2 = object2;
          builtinRegistries.protectedString = new ProtectedString(text);
          builtinRegistries.width = effect.MC_METHOD_C();
          if (this.matchesObject(effect)) {
            builtinRegistries.height = Integer.MAX_VALUE;
          } else {
            builtinRegistries.height = effect.MC_METHODhI();
          }

          builtinRegistries.y = this.getInt(effect);
          fastArrayList.matchesObject(builtinRegistries);
        }
      }
    }
  }

  @Override
  public void updateObject(Object value, FastArrayList fastArrayList) {
    FastArrayList effects = this.getFastArrayList();

    for (int index = 0; index < effects.getIndex(); index++) {
      A object = (A) effects.getObject(index);
      MC_CLASSjB object2 = (MC_CLASSjB) this.findObject(object);
      String text = this.potionEffectAccess.findString(object2.MC_METHODrQ());
      BuiltinRegistries builtinRegistries;
      (builtinRegistries = new BuiltinRegistries()).object = object;
      builtinRegistries.object2 = object2;
      builtinRegistries.protectedString = new ProtectedString(text);
      builtinRegistries.width = object.MC_METHOD_C();
      builtinRegistries.height = object.MC_METHODhI();
      builtinRegistries.y = this.getInt(object);
      fastArrayList.matchesObject(builtinRegistries);
    }
  }

  @Override
  public boolean matchesObject(Object value) {
    return false;
  }
}

package com.doomsdayclient.mc.registry;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSUC;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;

public class LegacyRegistryLookup1_9 extends LegacyRegistryLookup {
  private final MC_CLASSUC mcUC = new MC_CLASSUC(8, MC_CLASSXC.MC_FIELDLD);
  private final MC_CLASSUC mcUC2 = new MC_CLASSUC(7, MC_CLASSXC.MC_FIELDLD);
  public boolean enabled =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_9_4);

  @Override
  public int getInt(Object potionEffect) {
    if (potionEffect == null) {
      return -1;
    } else {
      MC_CLASSuA potion;
      return (potion = ((MC_CLASSvA) potionEffect).MC_METHODbE()) == null
          ? -1
          : MC_CLASSuA.MC_METHODiE(potion);
    }
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSuA potionById;
    return (potionById = MC_CLASSuA.MC_METHODFB(intValue)) == null
        ? null
        : new MC_CLASSvA(potionById, 0, intValue3);
  }

  @Override
  public Object findObject(int intValue) {
    return MC_CLASSuA.MC_METHODFB(intValue);
  }

  @Override
  public ProtectedString getProtectedString(int intValue) {
    return new ProtectedString(
        MC_CLASSeC.MC_METHOD2E(MC_CLASSuA.MC_METHODFB(intValue).MC_METHODYO()));
  }

  @Override
  public int fromObject(Object entityPlayer) {
    return (Integer)
        ((MC_CLASSNA) entityPlayer)
            .MC_METHODgE().MC_METHODhE(this.enabled ? this.mcUC2 : this.mcUC);
  }

  @Override
  public void applyObject(Object entityPlayer, FastArrayList fastArrayList) {
    if (entityPlayer != null) {
      Iterator iterator = ((MC_CLASSNA) entityPlayer).MC_METHODfE().iterator();

      while (iterator.hasNext()) {
        MC_CLASSvA effect = (MC_CLASSvA) iterator.next();
        if ((effect) != null && this.getInt(effect) != -1) {
          String text = MC_CLASSeC.MC_METHOD2E(effect.MC_METHODRO()).trim();
          BuiltinRegistries builtinRegistries;
          (builtinRegistries = new BuiltinRegistries()).object = effect;
          builtinRegistries.object2 = effect;
          builtinRegistries.protectedString = new ProtectedString(text);
          builtinRegistries.width = effect.MC_METHODHB();
          builtinRegistries.height = effect.MC_METHODhD();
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
      MC_CLASSvA object;
      String text =
          MC_CLASSeC.MC_METHOD2E((object = (MC_CLASSvA) effects.getObject(index)).MC_METHODRO())
              .trim();
      BuiltinRegistries builtinRegistries;
      (builtinRegistries = new BuiltinRegistries()).object = object;
      builtinRegistries.object2 = object;
      builtinRegistries.protectedString = new ProtectedString(text);
      builtinRegistries.width = object.MC_METHODHB();
      builtinRegistries.height = object.MC_METHODhD();
      builtinRegistries.y = this.getInt(object);
      fastArrayList.matchesObject(builtinRegistries);
    }
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSvA potionEffect = new MC_CLASSvA(MC_CLASSWB.MC_FIELDuB, 1800, 1);
    MC_CLASSvA potionEffect2 = new MC_CLASSvA(MC_CLASSWB.MC_FIELDFF, 160, 2);
    MC_CLASSvA potionEffect3 = new MC_CLASSvA(MC_CLASSWB.MC_FIELDTF, 2400, 3);
    fastArrayList.matchesObject(potionEffect);
    fastArrayList.matchesObject(potionEffect2);
    fastArrayList.matchesObject(potionEffect3);
    return fastArrayList;
  }
}

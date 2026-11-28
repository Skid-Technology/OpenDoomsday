package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSVA;

public class LegacyRegistryLookup1_8_9 extends LegacyRegistryLookup {
  @Override
  public int getInt(Object potionEffect) {
    return potionEffect == null ? -1 : ((MC_CLASSVA) potionEffect).MC_METHODTB();
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    return new MC_CLASSVA(intValue, intValue2, intValue3);
  }

  @Override
  public Object findObject(int intValue) {
    return null;
  }

  @Override
  public ProtectedString getProtectedString(int potionTypeIndex) {
    return new ProtectedString(
        MC_CLASSKB.MC_METHODvB(MC_CLASSTA.MC_FIELDMB[potionTypeIndex].MC_METHODbH()));
  }

  @Override
  public int fromObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_METHODYB().MC_METHODZB(7);
  }

  @Override
  public void applyObject(Object value, FastArrayList fastArrayList) {
    var player = MC_CLASSAA.MC_METHODAA().MC_FIELDFA;
    if (player != null) {
      Iterator iterator = player.MC_METHODXB().iterator();

      while (iterator.hasNext()) {
        MC_CLASSVA object;
        if ((object = (MC_CLASSVA) iterator.next()) != null && this.getInt(object) != -1) {
          String text = MC_CLASSKB.MC_METHODvB(object.MC_METHODZH()).trim();
          BuiltinRegistries builtinRegistries;
          (builtinRegistries = new BuiltinRegistries()).object = object;
          builtinRegistries.object2 = object;
          builtinRegistries.protectedString = new ProtectedString(text);
          builtinRegistries.width = object.MC_METHODRA();
          builtinRegistries.height = object.MC_METHODpA();
          builtinRegistries.y = this.getInt(object);
          fastArrayList.matchesObject(builtinRegistries);
        }
      }
    }
  }

  @Override
  public void updateObject(Object value, FastArrayList fastArrayList) {
    FastArrayList effects = this.getFastArrayList();

    for (int index = 0; index < effects.getIndex(); index++) {
      MC_CLASSVA object;
      String text =
          MC_CLASSKB.MC_METHODvB((object = (MC_CLASSVA) effects.getObject(index)).MC_METHODZH())
              .trim();
      BuiltinRegistries builtinRegistries;
      (builtinRegistries = new BuiltinRegistries()).object = object;
      builtinRegistries.object2 = object;
      builtinRegistries.protectedString = new ProtectedString(text);
      builtinRegistries.width = object.MC_METHODRA();
      builtinRegistries.height = object.MC_METHODpA();
      builtinRegistries.y = this.getInt(object);
      fastArrayList.matchesObject(builtinRegistries);
    }
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSVA potionEffect = new MC_CLASSVA(MC_CLASSTA.MC_FIELDQA.MC_FIELDRC, 2400, 1);
    MC_CLASSVA potionEffect2 = new MC_CLASSVA(MC_CLASSTA.MC_FIELD0B.MC_FIELDRC, 160, 2);
    MC_CLASSVA potionEffect3 = new MC_CLASSVA(MC_CLASSTA.MC_FIELDsA.MC_FIELDRC, 600, 3);
    fastArrayList.matchesObject(potionEffect);
    fastArrayList.matchesObject(potionEffect2);
    fastArrayList.matchesObject(potionEffect3);
    return fastArrayList;
  }
}

package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSQD;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSuC;

public class AttackCooldownCalculator1_9_2 extends AttackCooldownCalculator {
  @Override
  public float getFloat(Object itemArmor) {
    return itemArmor instanceof MC_CLASSrC ? ((MC_CLASSrC) itemArmor).MC_FIELDCE : 0.0F;
  }

  @Override
  public boolean matchesObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSrC) {
      return (((MC_CLASSrC) itemArmor).MC_METHOD3F() == MC_CLASSuC.MC_FIELDcE);
    } else {
      return false;
    }
  }

  @Override
  public boolean supportsObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSrC) {
      return (((MC_CLASSrC) itemArmor).MC_METHOD3F() == MC_CLASSuC.MC_FIELDdE);
    } else {
      return false;
    }
  }

  @Override
  public boolean containsObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSrC) {
      return (((MC_CLASSrC) itemArmor).MC_METHOD3F() == MC_CLASSuC.MC_FIELDeE);
    } else {
      return false;
    }
  }

  @Override
  public boolean checkObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSrC) {
      return (((MC_CLASSrC) itemArmor).MC_METHOD3F() == MC_CLASSuC.MC_FIELDfE);
    } else {
      return false;
    }
  }

  @Override
  public boolean isValidObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSrC) {
      return (((MC_CLASSrC) itemArmor).MC_METHODRH() == MC_CLASSQD.MC_FIELD4F);
    } else {
      return false;
    }
  }
}

package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSTB;

public class AttackCooldownCalculator1_8_9 extends AttackCooldownCalculator {
  @Override
  public float getFloat(Object value) {
    return 0.0F;
  }

  @Override
  public boolean matchesObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSOB) {
      return (((MC_CLASSOB) itemArmor).MC_FIELDfB == 0);
    } else {
      return false;
    }
  }

  @Override
  public boolean supportsObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSOB) {
      return (((MC_CLASSOB) itemArmor).MC_FIELDfB == 1);
    } else {
      return false;
    }
  }

  @Override
  public boolean containsObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSOB) {
      return (((MC_CLASSOB) itemArmor).MC_FIELDfB == 2);
    } else {
      return false;
    }
  }

  @Override
  public boolean checkObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSOB) {
      return (((MC_CLASSOB) itemArmor).MC_FIELDfB == 3);
    } else {
      return false;
    }
  }

  @Override
  public boolean isValidObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASSOB) {
      return (((MC_CLASSOB) itemArmor).MC_METHODKC() == MC_CLASSTB.MC_FIELDwB);
    } else {
      return false;
    }
  }
}

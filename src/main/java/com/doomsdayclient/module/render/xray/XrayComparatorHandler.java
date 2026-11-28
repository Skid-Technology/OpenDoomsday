package com.doomsdayclient.module.render.xray;

import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Comparator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSwA;

public class XrayComparatorHandler implements Comparator {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public int createInt(MC_CLASSwA livingEntity, MC_CLASSwA livingEntity2) {
    float floatValue = getFloat(livingEntity);
    float floatValue2 = getFloat(livingEntity2);
    if (floatValue < floatValue2) {
      return -1;
    } else {
      return floatValue > floatValue2 ? 1 : 0;
    }
  }

  @Override
  public int compare(Object livingEntity, Object livingEntity2) {
    return this.createInt((MC_CLASSwA) livingEntity, (MC_CLASSwA) livingEntity2);
  }

  public static float createFloat(double doubleValue, double doubleValue2, double doubleValue3) {
    double x = mcAA.MC_FIELDFA.MC_METHODHC().MC_FIELDSA;
    double sum = mcAA.MC_FIELDFA.MC_METHODHC().MC_FIELDTA + mcAA.MC_FIELDFA.MC_METHOD_C();
    double z = mcAA.MC_FIELDFA.MC_METHODHC().MC_FIELDUA;
    float rotationYaw = mcAA.MC_FIELDFA.MC_FIELDXA;
    float floatValue =
        ModuleFactory.createFloat(x, sum, z, doubleValue, doubleValue2, doubleValue3, rotationYaw);
    float floatValue2 =
        ModuleFactory.createFloat(x, sum, z, doubleValue, doubleValue2, doubleValue3);
    float difference = mcAA.MC_FIELDFA.MC_FIELDXA - floatValue;
    float difference2 = mcAA.MC_FIELDFA.MC_FIELDyA - floatValue2;
    return (float) MathHelper.getDouble7(difference * difference + difference2 * difference2);
  }

  public static float getFloat(MC_CLASSMA vector3d) {
    double z = vector3d.MC_FIELDUA;
    double y = vector3d.MC_FIELDTA;
    double x = vector3d.MC_FIELDSA;
    return createFloat(x, y, z);
  }

  public static float getFloat(MC_CLASSwA livingEntity) {
    return getFloat(livingEntity.MC_METHODWG());
  }
}

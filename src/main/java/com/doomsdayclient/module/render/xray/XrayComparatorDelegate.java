package com.doomsdayclient.module.render.xray;

import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Comparator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSeA;

public class XrayComparatorDelegate implements Comparator {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  public int createInt(MC_CLASSeA livingEntity, MC_CLASSeA livingEntity2) {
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
    return this.createInt((MC_CLASSeA) livingEntity, (MC_CLASSeA) livingEntity2);
  }

  public static float createFloat(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSDA eyePosition;
    double x = (eyePosition = mcAA.MC_FIELDWA.MC_METHOD$B()).MC_FIELDlA;
    double y = eyePosition.MC_FIELDmA;
    double z = eyePosition.MC_FIELDnA;
    float yRot = mcAA.MC_FIELDWA.MC_METHODfB();
    float floatValue =
        ModuleFactory.createFloat(x, y, z, doubleValue, doubleValue2, doubleValue3, yRot);
    double z2 = eyePosition.MC_FIELDnA;
    double y2 = eyePosition.MC_FIELDmA;
    double x2 = eyePosition.MC_FIELDlA;
    float floatValue2 =
        ModuleFactory.createFloat(x2, y2, z2, doubleValue, doubleValue2, doubleValue3);
    float difference = mcAA.MC_FIELDWA.MC_METHODfB() - floatValue;
    float difference2 = mcAA.MC_FIELDWA.MC_METHODgB() - floatValue2;
    return (float) MathHelper.getDouble7(difference * difference + difference2 * difference2);
  }

  public static float getFloat(MC_CLASSDA vec3) {
    double z = vec3.MC_FIELDnA;
    double y = vec3.MC_FIELDmA;
    double x = vec3.MC_FIELDlA;
    return createFloat(x, y, z);
  }

  public static float getFloat(MC_CLASSeA livingEntity) {
    return getFloat(livingEntity.MC_METHODgI());
  }
}

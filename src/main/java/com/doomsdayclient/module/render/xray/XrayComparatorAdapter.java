package com.doomsdayclient.module.render.xray;

import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Comparator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSuA;

public class XrayComparatorAdapter implements Comparator {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public int createInt(MC_CLASSuA entityLivingBase, MC_CLASSuA entityLivingBase2) {
    float floatValue = getFloat(entityLivingBase);
    float floatValue2 = getFloat(entityLivingBase2);
    if (floatValue < floatValue2) {
      return -1;
    } else {
      return floatValue > floatValue2 ? 1 : 0;
    }
  }

  @Override
  public int compare(Object entityLivingBase, Object entityLivingBase2) {
    return this.createInt((MC_CLASSuA) entityLivingBase, (MC_CLASSuA) entityLivingBase2);
  }

  public static float createFloat(double doubleValue, double doubleValue2, double doubleValue3) {
    double posX = mcAA.MC_FIELDAA.MC_FIELD2A;
    double sum = mcAA.MC_FIELDAA.MC_FIELD3A + mcAA.MC_FIELDAA.MC_METHOD2C();
    double posZ = mcAA.MC_FIELDAA.MC_FIELD4A;
    float rotationYaw = mcAA.MC_FIELDAA.MC_FIELDVA;
    float floatValue =
        ModuleFactory.createFloat(
            posX, sum, posZ, doubleValue, doubleValue2, doubleValue3, rotationYaw);
    float floatValue2 =
        ModuleFactory.createFloat(posX, sum, posZ, doubleValue, doubleValue2, doubleValue3);
    float difference = mcAA.MC_FIELDAA.MC_FIELDVA - floatValue;
    float difference2 = mcAA.MC_FIELDAA.MC_FIELD5A - floatValue2;
    return (float) MathHelper.getDouble7(difference * difference + difference2 * difference2);
  }

  public static float getFloat(MC_CLASSuA entityLivingBase) {
    double posZ = entityLivingBase.MC_FIELD3D;
    double posY = entityLivingBase.MC_FIELD1D;
    double posX = entityLivingBase.MC_FIELDzD;
    return createFloat(posX, posY, posZ);
  }
}

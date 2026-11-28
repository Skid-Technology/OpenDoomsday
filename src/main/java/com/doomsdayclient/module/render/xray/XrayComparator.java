package com.doomsdayclient.module.render.xray;

import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Comparator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSZA;

public class XrayComparator implements Comparator {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public int createInt(MC_CLASSZA entityLivingBase, MC_CLASSZA entityLivingBase2) {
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
    return this.createInt((MC_CLASSZA) entityLivingBase, (MC_CLASSZA) entityLivingBase2);
  }

  public static float createFloat(double doubleValue, double doubleValue2, double doubleValue3) {
    double posX = mcAA.MC_FIELDDA.MC_FIELDoA;
    double sum = mcAA.MC_FIELDDA.MC_FIELDpA + mcAA.MC_FIELDDA.MC_METHODsC();
    double posZ = mcAA.MC_FIELDDA.MC_FIELDqA;
    float rotationYaw = mcAA.MC_FIELDDA.MC_FIELDHA;
    float floatValue =
        ModuleFactory.createFloat(
            posX, sum, posZ, doubleValue, doubleValue2, doubleValue3, rotationYaw);
    float floatValue2 =
        ModuleFactory.createFloat(posX, sum, posZ, doubleValue, doubleValue2, doubleValue3);
    float difference = mcAA.MC_FIELDDA.MC_FIELDHA - floatValue;
    float difference2 = mcAA.MC_FIELDDA.MC_FIELDrA - floatValue2;
    return (float) MathHelper.getDouble7(difference * difference + difference2 * difference2);
  }

  public static float getFloat(MC_CLASSZA entityLivingBase) {
    double posZ = entityLivingBase.MC_FIELD2D;
    double posY = entityLivingBase.MC_FIELDzD;
    double posX = entityLivingBase.MC_FIELDyD;
    return createFloat(posX, posY, posZ);
  }
}

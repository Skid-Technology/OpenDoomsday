package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSRA;

public class WeaponSwingSpeedHelper1_9 extends WeaponSwingSpeedHelper {
  @Override
  public float createFloat(float floatValue, float floatValue2, float floatValue3) {
    floatValue3 = 2.0F + floatValue3 / 4.0F;
    floatValue2 =
        MC_CLASSRA.MC_METHODrF(floatValue2 - floatValue / floatValue3, floatValue2 * 0.2F, 20.0F);
    return floatValue * (1.0F - floatValue2 / 25.0F);
  }

  @Override
  public float createFloat(float floatValue, float floatValue2) {
    floatValue2 = MC_CLASSRA.MC_METHODrF(floatValue2, 0.0F, 20.0F);
    return floatValue * (1.0F - floatValue2 / 25.0F);
  }
}

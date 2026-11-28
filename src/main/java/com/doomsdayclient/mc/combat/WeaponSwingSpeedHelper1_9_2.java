package com.doomsdayclient.mc.combat;

import net.minecraft.obf.MC_CLASSpC;

public class WeaponSwingSpeedHelper1_9_2 extends WeaponSwingSpeedHelper {
  @Override
  public float createFloat(float floatValue, float floatValue2, float floatValue3) {
    return MC_CLASSpC.MC_METHODpF(floatValue, floatValue2, floatValue3);
  }

  @Override
  public float createFloat(float floatValue, float floatValue2) {
    return MC_CLASSpC.MC_METHODqF(floatValue, floatValue2);
  }
}

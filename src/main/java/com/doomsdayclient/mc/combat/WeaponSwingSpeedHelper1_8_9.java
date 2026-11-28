package com.doomsdayclient.mc.combat;

public class WeaponSwingSpeedHelper1_8_9 extends WeaponSwingSpeedHelper {
  @Override
  public float createFloat(float floatValue, float intValue, float floatValue2) {
    int difference = 25 - (int) intValue;
    return floatValue * difference / 25.0F;
  }

  @Override
  public float createFloat(float floatValue, float intValue) {
    if (intValue > 20.0F) {
      intValue = 20.0F;
    }

    if (intValue > 0.0F && intValue <= 20.0F) {
      int difference = 25 - (int) intValue;
      floatValue = floatValue * difference / 25.0F;
    }

    return floatValue;
  }
}

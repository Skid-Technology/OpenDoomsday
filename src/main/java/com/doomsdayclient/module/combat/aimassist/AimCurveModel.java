package com.doomsdayclient.module.combat.aimassist;

public abstract class AimCurveModel {
  public abstract boolean isActive();

  public abstract AimRotationStep getAimRotationStep();
}

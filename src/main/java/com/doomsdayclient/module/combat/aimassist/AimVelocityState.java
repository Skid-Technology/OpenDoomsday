package com.doomsdayclient.module.combat.aimassist;

public final class AimVelocityState {
  private final SmoothAimSolver smoothAimSolver;

  public double x;
  public double y;
  public double z;
  public double minX;
  public double minY;
  public double minZ;
  public double maxX;
  public double maxY;
  public double maxZ;
  public double motionX;
  public double motionY;
  public double motionZ;
  public double speed;

  private AimVelocityState(SmoothAimSolver smoothAimSolver2) {
    super();
    this.smoothAimSolver = smoothAimSolver2;
  }

  public final void setAimVelocityState(AimVelocityState aimVelocityState) {
    this.x = aimVelocityState.x;
    this.y = aimVelocityState.y;
    this.z = aimVelocityState.z;
    this.minX = aimVelocityState.minX;
    this.minY = aimVelocityState.minY;
    this.minZ = aimVelocityState.minZ;
    this.maxX = aimVelocityState.maxX;
    this.maxY = aimVelocityState.maxY;
    this.maxZ = aimVelocityState.maxZ;
    this.motionX = aimVelocityState.motionX;
    this.motionY = aimVelocityState.motionY;
    this.motionZ = aimVelocityState.motionZ;
    this.speed = aimVelocityState.speed;
  }

  public final void applyAimVelocityState(AimVelocityState aimVelocityState) {
    aimVelocityState.x = this.x;
    aimVelocityState.y = this.y;
    aimVelocityState.z = this.z;
    aimVelocityState.minX = this.minX;
    aimVelocityState.minY = this.minY;
    aimVelocityState.minZ = this.minZ;
    aimVelocityState.maxX = this.maxX;
    aimVelocityState.maxY = this.maxY;
    aimVelocityState.maxZ = this.maxZ;
    aimVelocityState.motionX = this.motionX;
    aimVelocityState.motionY = this.motionY;
    aimVelocityState.motionZ = this.motionZ;
    aimVelocityState.speed = this.speed;
  }

  public AimVelocityState(SmoothAimSolver smoothAimSolver2, byte byteValue) {
    this(smoothAimSolver2);
  }
}

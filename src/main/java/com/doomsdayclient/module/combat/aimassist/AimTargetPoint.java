package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;

public final class AimTargetPoint {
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
  private double motionZ;
  private double speed;
  private double range;
  private double distance;

  public AimTargetPoint() {
    ProbeUtil probeUtil = ExperimentAimSolver.probeUtil;
    this.motionZ = this.x = MathHelper.getDouble11(probeUtil.readDouble() * 0.15);
    this.speed = this.y = MathHelper.getDouble11(probeUtil.readDouble() * 0.1);
    this.range = this.z = probeUtil.createDouble(0.93, 0.025, 0.86, 0.99);
    this.minX = probeUtil.createDouble(0.18, 0.06, 0.05, 0.35);
    this.minY = probeUtil.getDouble() < 0.7 ? 1 : -1;
    this.distance = this.minZ = probeUtil.createDouble(0.03, 0.012, 0.005, 0.07);
    this.maxX = probeUtil.createDouble(1.0, 0.2, 0.5, 1.6);
    this.maxY = probeUtil.createDouble(1.0, 0.25, 0.4, 1.8);
    this.maxZ = probeUtil.createDouble(0.45, 0.1, 0.2, 0.7);
    this.motionX = probeUtil.createDouble(1.0, 0.3, 0.3, 2.0);
    this.motionY = probeUtil.createDouble(0.15, 0.05, 0.05, 0.3);
  }

  public final void update() {
    ProbeUtil probeUtil = ExperimentAimSolver.probeUtil;
    this.x = this.x + ((this.motionZ - this.x) * 0.002 + probeUtil.readDouble() * 0.004);
    this.y = this.y + ((this.speed - this.y) * 0.002 + probeUtil.readDouble() * 0.003);
    this.z = this.z + ((this.range - this.z) * 0.002 + probeUtil.readDouble() * 0.001);
    this.minZ = this.minZ + ((this.distance - this.minZ) * 0.002 + probeUtil.readDouble() * 5.0E-4);
    if (this.minZ < 0.003) {
      this.minZ = 0.003;
    }
  }
}

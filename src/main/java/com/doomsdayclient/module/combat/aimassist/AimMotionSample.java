package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.util.math.MathHelper;

public final class AimMotionSample {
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

  public AimMotionSample() {
    ProbeUtil probeUtil = HumanAimSolver.probeUtil;
    this.x = MathHelper.getDouble11(probeUtil.readDouble() * 0.15);
    this.y = MathHelper.getDouble11(probeUtil.readDouble() * 0.1);
    this.z = probeUtil.createDouble(0.94, 0.02, 0.88, 0.99);
    this.minX = probeUtil.createDouble(0.12, 0.04, 0.03, 0.25);
    this.minY = probeUtil.getDouble() < 0.7 ? 1 : -1;
    this.minZ = probeUtil.createDouble(0.025, 0.01, 0.005, 0.05);
    this.maxX = probeUtil.createDouble(1.0, 0.2, 0.5, 1.5);
    this.maxY = probeUtil.createDouble(1.0, 0.25, 0.4, 1.6);
    this.maxZ = probeUtil.createDouble(0.85, 0.05, 0.7, 0.95);
    this.motionX = probeUtil.createDouble(0.82, 0.06, 0.65, 0.95);
    this.motionY = probeUtil.createDouble(3.0, 0.6, 2.0, 4.5);
    this.motionZ = probeUtil.createDouble(0.15, 0.05, 0.05, 0.3);
    this.speed = probeUtil.createDouble(1.0, 0.3, 0.3, 2.0);
  }
}

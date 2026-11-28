package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.platform.probe.ProbeUtil;

public final class WindNoiseState {
  public double x;
  public double y;
  public double z;
  public double minX;
  public double minY;
  public double minZ;
  public double maxX;

  public WindNoiseState() {
    ProbeUtil probeUtil = WindAimSolver.probeUtil;
    this.x = probeUtil.createDouble(210.0, 25.0, 150.0, 280.0);
    this.y = probeUtil.createDouble(0.13, 0.02, 0.08, 0.18);
    this.z = probeUtil.createDouble(0.11, 0.015, 0.07, 0.15);
    this.minX = probeUtil.createDouble(0.94, 0.02, 0.88, 0.99);
    this.minY = probeUtil.getDouble() < 0.7 ? 1 : -1;
    this.minZ = probeUtil.createDouble(0.03, 0.012, 0.005, 0.06);
    this.maxX = probeUtil.createDouble(0.04, 0.01, 0.02, 0.07);
  }
}

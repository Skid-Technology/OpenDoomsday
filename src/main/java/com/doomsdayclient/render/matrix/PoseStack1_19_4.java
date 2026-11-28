package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSaB;

public class PoseStack1_19_4 extends PoseStackProvider {
  public MC_CLASSWB mcWB = MC_CLASSWB.MC_METHODJC();
  public MC_CLASSUB mcUB = this.mcWB.MC_METHODKC();
  private final PoseStackOps poseStackOps = new PoseStackOps1_19_4(this.mcUB);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcUB.MC_METHODLC((MC_CLASSXB) mode, (MC_CLASSYB) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcWB.MC_METHODMC();
  }

  @Override
  public void update() {
    MC_CLASSaB.MC_METHODOC(this.mcUB.MC_METHODNC());
  }

  @Override
  public void tick() {
    this.mcUB.MC_METHODTC();
  }
}

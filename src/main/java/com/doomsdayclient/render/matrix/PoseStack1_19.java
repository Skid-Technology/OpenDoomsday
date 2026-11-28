package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSoA;

public class PoseStack1_19 extends PoseStackProvider {
  public MC_CLASSgA mcgA = MC_CLASSgA.MC_METHODiA();
  public MC_CLASShA mchA = this.mcgA.MC_METHODjA();
  private final PoseStackOps poseStackOps = new PoseStackOps1_19(this.mchA);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mchA.MC_METHODkA((MC_CLASSiA) mode, (MC_CLASSjA) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcgA.MC_METHOD3E();
  }

  @Override
  public void update() {
    MC_CLASSoA.MC_METHOD2F(this.mchA.MC_METHODaE());
  }

  @Override
  public void tick() {
    this.mchA.MC_METHOD3F();
  }
}

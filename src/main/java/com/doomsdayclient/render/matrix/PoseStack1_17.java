package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrB;

public class PoseStack1_17 extends PoseStackProvider {
  public MC_CLASSqB mcqB = MC_CLASSqB.MC_METHODwC();
  public MC_CLASSYA mcYA = this.mcqB.MC_METHODxC();
  private final PoseStackOps poseStackOps = new PoseStackOps1_17(this.mcYA);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcYA.MC_METHODyC((MC_CLASSrB) mode, (MC_CLASSnA) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcqB.MC_METHODzC();
  }

  @Override
  public void update() {
    this.mcYA.MC_METHODZA();
    MC_CLASSZA.MC_METHOD_B(this.mcYA);
  }

  @Override
  public void tick() {
    this.mcYA.MC_METHOD1C();
  }
}

package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSlA;

public class PoseStack1_18 extends PoseStackProvider {
  public MC_CLASSdB mcdB = MC_CLASSdB.MC_METHODdC();
  public MC_CLASSWA mcWA = this.mcdB.MC_METHODeC();
  private final PoseStackOps poseStackOps = new PoseStackOps1_18(this.mcWA);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcWA.MC_METHODfC((MC_CLASSeB) mode, (MC_CLASSlA) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcdB.MC_METHODgC();
  }

  @Override
  public void update() {
    this.mcWA.MC_METHODYA();
    MC_CLASSXA.MC_METHODrB(this.mcWA);
  }

  @Override
  public void tick() {
    this.mcWA.MC_METHODhC();
  }
}

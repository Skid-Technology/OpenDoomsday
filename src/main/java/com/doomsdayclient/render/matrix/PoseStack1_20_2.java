package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASS_A;

public class PoseStack1_20_2 extends PoseStackProvider {
  public MC_CLASSBB mcBB = MC_CLASSBB.MC_METHODQB();
  public MC_CLASS_A mc_A = this.mcBB.MC_METHODRB();
  private final PoseStackOps poseStackOps = new PoseStackOps1_20_2(this.mc_A);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mc_A.MC_METHODSB((MC_CLASSCB) mode, (MC_CLASSDB) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcBB.MC_METHODTB();
  }

  @Override
  public void update() {
    MC_CLASSFB.MC_METHODVB(this.mc_A.MC_METHODUB());
  }

  @Override
  public void tick() {
    this.mc_A.MC_METHODbB();
  }
}

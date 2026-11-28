package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOB;

public class PoseStack1_21_4 extends PoseStackProvider {
  public MC_CLASSNB mcNB = MC_CLASSNB.MC_METHODgC();
  public MC_CLASSLB mcLB;
  private final PoseStackOps1_21_4 poseStackOps1_21_4;

  public PoseStack1_21_4() {
    this.poseStackOps1_21_4 = new PoseStackOps1_21_4(this.mcLB);
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcLB = this.mcNB.MC_METHODhC((MC_CLASS1A) mode, (MC_CLASS2A) vertexFormat);
    this.poseStackOps1_21_4.mcLB = this.mcLB;
    return this.poseStackOps1_21_4;
  }

  @Override
  public void execute() {
    MC_CLASSOB meshData;
    if ((meshData = this.mcLB.MC_METHODiC()) != null) {
      MC_CLASSBA.MC_METHODjC(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSBA.MC_METHODkC(this.mcLB.MC_METHODiC());
  }

  @Override
  public void tick() {}
}

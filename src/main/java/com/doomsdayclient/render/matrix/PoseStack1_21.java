package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSjB;

public class PoseStack1_21 extends PoseStackProvider {
  public MC_CLASSJC mcJC = MC_CLASSJC.MC_METHODyE();
  public MC_CLASSIC mcIC;
  private final PoseStackOps1_21 poseStackOps1_21;

  public PoseStack1_21() {
    this.poseStackOps1_21 = new PoseStackOps1_21(this.mcIC);
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcIC = this.mcJC.MC_METHODzE((MC_CLASS5A) mode, (MC_CLASS6A) vertexFormat);
    this.poseStackOps1_21.mcIC = this.mcIC;
    return this.poseStackOps1_21;
  }

  @Override
  public void execute() {
    MC_CLASSKC meshData;
    if ((meshData = this.mcIC.MC_METHOD1E()) != null) {
      MC_CLASSjB.MC_METHOD2E(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSjB.MC_METHOD3E(this.mcIC.MC_METHOD1E());
  }

  @Override
  public void tick() {}
}

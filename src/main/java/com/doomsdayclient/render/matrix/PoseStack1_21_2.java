package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;

public class PoseStack1_21_2 extends PoseStackProvider {
  public MC_CLASSfB mcfB = MC_CLASSfB.MC_METHODCE();
  public MC_CLASSdB mcdB;
  private final PoseStackOps1_21_2 poseStackOps1_21_2;

  public PoseStack1_21_2() {
    this.poseStackOps1_21_2 = new PoseStackOps1_21_2(this.mcdB);
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object a) {
    this.mcdB = this.mcfB.MC_METHODDE((MC_CLASS0A) mode, (A) a);
    this.poseStackOps1_21_2.mcdB = this.mcdB;
    return this.poseStackOps1_21_2;
  }

  @Override
  public void execute() {
    MC_CLASSgB meshData;
    if ((meshData = this.mcdB.MC_METHODEE()) != null) {
      MC_CLASSRA.MC_METHODFE(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSRA.MC_METHODGE(this.mcdB.MC_METHODEE());
  }

  @Override
  public void tick() {}
}

package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSHB;

public class PoseStack1_20_3 extends PoseStackProvider {
  public MC_CLASSDB mcDB = MC_CLASSDB.MC_METHODMB();
  public MC_CLASSBB mcBB = this.mcDB.MC_METHODNB();
  private final PoseStackOps poseStackOps = new PoseStackOps1_20_3(this.mcBB);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcBB.MC_METHODOB((MC_CLASSEB) mode, (MC_CLASSFB) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcDB.MC_METHODPB();
  }

  @Override
  public void update() {
    MC_CLASSHB.MC_METHODRB(this.mcBB.MC_METHODQB());
  }

  @Override
  public void tick() {
    this.mcBB.MC_METHODXB();
  }
}

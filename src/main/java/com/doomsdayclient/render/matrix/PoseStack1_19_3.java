package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSbB;

public class PoseStack1_19_3 extends PoseStackProvider {
  public MC_CLASSXB mcXB = MC_CLASSXB.MC_METHODIC();
  public MC_CLASSVB mcVB = this.mcXB.MC_METHODJC();
  private final PoseStackOps poseStackOps = new PoseStackOps1_19_3(this.mcVB);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcVB.MC_METHODKC((MC_CLASSYB) mode, (MC_CLASSZB) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcXB.MC_METHODLC();
  }

  @Override
  public void update() {
    MC_CLASSbB.MC_METHODNC(this.mcVB.MC_METHODMC());
  }

  @Override
  public void tick() {
    this.mcVB.MC_METHODSC();
  }
}

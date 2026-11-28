package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSMB;

public class PoseStack1_20_5 extends PoseStackProvider {
  public MC_CLASSIB mcIB = MC_CLASSIB.MC_METHODJB();
  public MC_CLASSEA mcEA = this.mcIB.MC_METHODKB();
  private final PoseStackOps poseStackOps = new PoseStackOps1_20_5(this.mcEA);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcEA.MC_METHODLB((MC_CLASSJB) mode, (MC_CLASSKB) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcIB.MC_METHODMB();
  }

  @Override
  public void update() {
    MC_CLASSMB.MC_METHODOB(this.mcEA.MC_METHODNB());
  }

  @Override
  public void tick() {
    this.mcEA.MC_METHODIB();
  }
}

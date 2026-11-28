package com.doomsdayclient.render.matrix;

import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSNB;

public class PoseStack1_20 extends PoseStackProvider {
  public MC_CLASSJB mcJB = MC_CLASSJB.MC_METHODjB();
  public MC_CLASSHB mcHB = this.mcJB.MC_METHODkB();
  private final PoseStackOps poseStackOps = new PoseStackOps1_20(this.mcHB);

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcHB.MC_METHODlB((MC_CLASSKB) mode, (MC_CLASSLB) vertexFormat);
    return this.poseStackOps;
  }

  @Override
  public void execute() {
    this.mcJB.MC_METHODmB();
  }

  @Override
  public void update() {
    MC_CLASSNB.MC_METHODoB(this.mcHB.MC_METHODnB());
  }

  @Override
  public void tick() {
    this.mcHB.MC_METHODuB();
  }
}

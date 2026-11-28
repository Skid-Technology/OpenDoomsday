package com.doomsdayclient.mc.render;

import java.nio.Buffer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSfA;

public class WorldProjectionHelper1_17 extends WorldProjectionHelper {
  public MC_CLASSAA mcAA = new MC_CLASSAA();
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();

  @Override
  public void tick() {
    ((Buffer) super.floatBuffer).clear();
    ((Buffer) super.floatBuffer2).clear();
    MC_CLASSYA mainCamera = this.mcQA.MC_FIELDOC.MC_METHODmE();
    this.mcAA.MC_METHODrE();
    this.mcAA.MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(mainCamera.MC_METHODoE()));
    this.mcAA.MC_METHODpE(MC_CLASSBA.MC_FIELD4A.MC_METHODmB(mainCamera.MC_METHODqE() + 180.0F));
    this.mcAA.MC_METHODXA(super.floatBuffer);
    MC_CLASSfA.MC_METHOD6A().MC_METHODXA(super.floatBuffer2);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  public boolean matchesMcWA(MC_CLASSWA aabb) {
    return this.matchesDouble(
        aabb.MC_FIELDGA,
        aabb.MC_FIELDHA,
        aabb.MC_FIELDIA,
        aabb.MC_FIELDJA,
        aabb.MC_FIELDKA,
        aabb.MC_FIELDLA);
  }

  @Override
  public boolean matchesObject(Object aabb) {
    return this.matchesMcWA((MC_CLASSWA) aabb);
  }

  @Override
  public void execute() {
    MC_CLASSZA position = this.mcQA.MC_METHODYA().MC_FIELDMA.MC_METHODZA();
    this.applyDouble(position.MC_FIELDNA, position.MC_FIELDOA, position.MC_FIELDPA);
  }

  public boolean matchesMcaA(MC_CLASSaA blockPos) {
    return this.matchesDouble(
        blockPos.MC_METHODaA(),
        blockPos.MC_METHODbA(),
        blockPos.MC_METHODcA(),
        blockPos.MC_METHODaA() + 1,
        blockPos.MC_METHODbA() + 1,
        blockPos.MC_METHODcA() + 1);
  }

  @Override
  public boolean supportsObject(Object blockPos) {
    return this.matchesMcaA((MC_CLASSaA) blockPos);
  }
}

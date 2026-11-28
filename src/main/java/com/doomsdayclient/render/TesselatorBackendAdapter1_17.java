package com.doomsdayclient.render;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSfA;

public class TesselatorBackendAdapter1_17 extends GlMatrixHelperAdapter1_19_3 {
  public MC_CLASSAA mcAA2 = new MC_CLASSAA();
  public MC_CLASSBA mcBA = new MC_CLASSBA(0.0F, 0.0F, -2000.0F);

  @Override
  public void update() {
    synchronized (floatBuffer2) {
      MC_CLASSAA modelViewMatrix = MC_CLASSfA.MC_METHODnE();
      MC_CLASSAA matrix4f = new MC_CLASSAA(modelViewMatrix);
      MC_CLASSYA mainCamera = MC_CLASSQA.MC_METHODDA().MC_FIELDOC.MC_METHODmE();
      modelViewMatrix.MC_METHODrE();
      modelViewMatrix.MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(mainCamera.MC_METHODoE()));
      modelViewMatrix.MC_METHODpE(
          MC_CLASSBA.MC_FIELD4A.MC_METHODmB(mainCamera.MC_METHODqE() + 180.0F));
      MC_CLASSfA.MC_METHOD6A().MC_METHODXA(floatBuffer2);
      modelViewMatrix.MC_METHODXA(floatBuffer);
      modelViewMatrix.MC_METHODsE(matrix4f);
    }

    super.update();
  }

  @Override
  public void onUpdate() {
    this.mcAA2.MC_METHODsE(MC_CLASSfA.MC_METHODnE());
  }

  @Override
  public void dispatch() {
    MC_CLASSfA.MC_METHODnE().MC_METHODsE(this.mcAA2);
    TesselatorBackend1_17.initialize3();
  }

  @Override
  public void setFloat(float floatValue) {
    MC_CLASSfA.MC_METHODnE().MC_METHODrE();
    MC_CLASSfA.MC_METHODnE().MC_METHODuE(MC_CLASSAA.MC_METHODtE(floatValue, floatValue, 1.0F));
    MC_CLASSfA.MC_METHODnE().MC_METHODvE(this.mcBA);
    TesselatorBackend1_17.initialize3();
  }
}

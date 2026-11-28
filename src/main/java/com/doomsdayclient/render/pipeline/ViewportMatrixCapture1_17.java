package com.doomsdayclient.render.pipeline;

import java.nio.Buffer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSfA;

public class ViewportMatrixCapture1_17 extends ViewportMatrixCapture {
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public MC_CLASSAA mcAA = new MC_CLASSAA();

  private void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Buffer) super.floatBuffer2).clear();
    ((Buffer) super.floatBuffer).clear();
    DrawContextHelper.updateObject(super.floatBuffer2, floatValue);
    this.mcAA.MC_METHODrE();
    this.mcAA.MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(floatValue3));
    this.mcAA.MC_METHODpE(MC_CLASSBA.MC_FIELD4A.MC_METHODmB(floatValue2 + 180.0F));
    this.mcAA.MC_METHODXA(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void execute() {
    ((Buffer) super.floatBuffer2).clear();
    ((Buffer) super.floatBuffer).clear();
    MC_CLASSfA.MC_METHOD6A().MC_METHODXA(super.floatBuffer2);
    MC_CLASSYA mainCamera = this.mcQA.MC_FIELDOC.MC_METHODmE();
    this.mcAA.MC_METHODrE();
    this.mcAA.MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(mainCamera.MC_METHODoE()));
    this.mcAA.MC_METHODpE(MC_CLASSBA.MC_FIELD4A.MC_METHODmB(mainCamera.MC_METHODqE() + 180.0F));
    this.mcAA.MC_METHODXA(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double[] doubles) {
    if (this.mcQA.MC_METHODdA() == null) {
      doubles[0] = 0.0;
      doubles[1] = 0.0;
    } else {
      MC_CLASSZA position = this.mcQA.MC_METHODYA().MC_FIELDMA.MC_METHODZA();
      float floatValue = (float) (doubleValue - position.MC_FIELDNA);
      float floatValue2 = (float) (doubleValue2 - position.MC_FIELDOA);
      float floatValue3 = (float) (doubleValue3 - position.MC_FIELDPA);
      super.matrixCaptureHelper3.applyDouble(floatValue, floatValue2, floatValue3, 1.0);
      super.cameraViewportData.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper3, super.matrixCaptureHelper);
      super.cameraViewportData2.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper, super.matrixCaptureHelper2);
      super.matrixCaptureHelper2.update();
      double product = super.matrixCaptureHelper2.x * this.mcQA.MC_METHODeA().MC_METHODfA();
      double product2 = super.matrixCaptureHelper2.y * this.mcQA.MC_METHODeA().MC_METHODgA();
      doubles[0] = product;
      doubles[1] = this.mcQA.MC_METHODeA().MC_METHODgA() - product2;
    }
  }

  @Override
  public void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double[] doubles,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    if (this.mcQA.MC_METHODdA() == null) {
      doubles[0] = 0.0;
      doubles[1] = 0.0;
    } else {
      super.cameraViewportData3.appendCameraViewportData(super.cameraViewportData);
      super.cameraViewportData4.appendCameraViewportData(super.cameraViewportData2);
      this.applyFloat(floatValue, floatValue2, floatValue3);
      super.matrixCaptureHelper3.applyDouble(doubleValue, doubleValue2, doubleValue3, 1.0);
      super.cameraViewportData.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper3, super.matrixCaptureHelper);
      super.cameraViewportData2.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper, super.matrixCaptureHelper2);
      super.matrixCaptureHelper2.update();
      double product = super.matrixCaptureHelper2.x * this.mcQA.MC_METHODeA().MC_METHODfA();
      double product2 = super.matrixCaptureHelper2.y * this.mcQA.MC_METHODeA().MC_METHODgA();
      doubles[0] = product;
      doubles[1] = this.mcQA.MC_METHODeA().MC_METHODgA() - product2;
      super.cameraViewportData.appendCameraViewportData(super.cameraViewportData3);
      super.cameraViewportData2.appendCameraViewportData(super.cameraViewportData4);
    }
  }
}

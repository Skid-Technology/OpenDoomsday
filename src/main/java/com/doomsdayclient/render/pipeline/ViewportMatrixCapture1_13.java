package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.mc.render.CameraViewportData;
import com.doomsdayclient.mc.render.Vec3f;
import java.nio.Buffer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSzB;

public class ViewportMatrixCapture1_13 extends ViewportMatrixCapture {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public CameraViewportData cameraViewportData5 = new CameraViewportData();

  @Override
  public void execute() {
    ((Buffer) super.floatBuffer).clear();
    ((Buffer) super.floatBuffer2).clear();
    MC_CLASSPA.MC_METHODWE(2982, super.floatBuffer);
    MC_CLASSPA.MC_METHODWE(2983, super.floatBuffer2);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  private void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Buffer) super.floatBuffer2).clear();
    ((Buffer) super.floatBuffer).clear();
    double doubleValue = floatValue;
    float quotient =
        (float) this.mcAA.MC_FIELDUA.MC_METHODBE() / this.mcAA.MC_FIELDUA.MC_METHODCE();
    float product = this.mcAA.MC_FIELD0D.MC_METHODZO() * MC_CLASSgB.MC_FIELDTK;
    CameraViewportData.createCameraViewportData(doubleValue, quotient, product)
        .setFloatBuffer(super.floatBuffer2);
    ((Buffer) super.floatBuffer2).position(0);
    this.cameraViewportData5.update();
    this.cameraViewportData5.setRenderAngleState(Vec3f.vec3f.getRenderAngleState(floatValue3));
    this.cameraViewportData5.setRenderAngleState(
        Vec3f.vec3f2.getRenderAngleState(floatValue2 + 180.0F));
    this.cameraViewportData5.setFloatBuffer(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double[] doubles) {
    MC_CLASSAA instance;
    if ((instance = MC_CLASSAA.MC_METHODAA()).MC_METHODvC() == null) {
      doubles[0] = 0.0;
      doubles[1] = 0.0;
    } else {
      MC_CLASSzB renderManager = instance.MC_METHODED();
      float floatValue = (float) (doubleValue - renderManager.MC_FIELDWC);
      float floatValue2 = (float) (doubleValue2 - renderManager.MC_FIELDXC);
      float floatValue3 = (float) (doubleValue3 - renderManager.MC_FIELDYC);
      super.matrixCaptureHelper3.applyDouble(floatValue, floatValue2, floatValue3, 1.0);
      super.cameraViewportData.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper3, super.matrixCaptureHelper);
      super.cameraViewportData2.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper, super.matrixCaptureHelper2);
      super.matrixCaptureHelper2.update();
      double product = super.matrixCaptureHelper2.x * instance.MC_FIELDUA.MC_METHODBE();
      double product2 = super.matrixCaptureHelper2.y * instance.MC_FIELDUA.MC_METHODCE();
      doubles[0] = product;
      doubles[1] = instance.MC_FIELDUA.MC_METHODCE() - product2;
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
    if (this.mcAA.MC_METHODvC() == null) {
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
      double product = super.matrixCaptureHelper2.x * this.mcAA.MC_FIELDUA.MC_METHODBE();
      double product2 = super.matrixCaptureHelper2.y * this.mcAA.MC_FIELDUA.MC_METHODCE();
      doubles[0] = product;
      doubles[1] = this.mcAA.MC_FIELDUA.MC_METHODCE() - product2;
      super.cameraViewportData.appendCameraViewportData(super.cameraViewportData3);
      super.cameraViewportData2.appendCameraViewportData(super.cameraViewportData4);
    }
  }
}

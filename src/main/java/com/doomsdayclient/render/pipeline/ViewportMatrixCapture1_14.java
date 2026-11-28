package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.mc.render.CameraViewportData;
import com.doomsdayclient.mc.render.Vec3f;
import java.nio.Buffer;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSwA;

public class ViewportMatrixCapture1_14 extends ViewportMatrixCapture {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
  public CameraViewportData cameraViewportData5 = new CameraViewportData();

  @Override
  public void execute() {
    ((Buffer) super.floatBuffer).clear();
    ((Buffer) super.floatBuffer2).clear();
    MC_CLASSGA.MC_METHOD$A(2983, super.floatBuffer2);
    MC_CLASSGA.MC_METHOD$A(2982, super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  private void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Buffer) super.floatBuffer2).clear();
    ((Buffer) super.floatBuffer).clear();
    double doubleValue = floatValue;
    float quotient =
        (float) this.mcCA.MC_FIELDAA.MC_METHOD9A() / this.mcCA.MC_FIELDAA.MC_METHOD0A();
    float product = this.mcCA.MC_FIELDhB.MC_METHOD5H() * MC_CLASSQB.MC_FIELDJE;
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
    MC_CLASSCA instance;
    if ((instance = MC_CLASSCA.MC_METHODCA()).MC_METHOD6A() == null) {
      doubles[0] = 0.0;
      doubles[1] = 0.0;
    } else {
      MC_CLASSwA projectedView = instance.MC_METHOD7A().MC_FIELDZA.MC_METHOD8A();
      float floatValue = (float) (doubleValue - projectedView.MC_FIELDaA);
      float floatValue2 = (float) (doubleValue2 - projectedView.MC_FIELDbA);
      float floatValue3 = (float) (doubleValue3 - projectedView.MC_FIELDcA);
      super.matrixCaptureHelper3.applyDouble(floatValue, floatValue2, floatValue3, 1.0);
      super.cameraViewportData.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper3, super.matrixCaptureHelper);
      super.cameraViewportData2.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper, super.matrixCaptureHelper2);
      super.matrixCaptureHelper2.update();
      double product = super.matrixCaptureHelper2.x * instance.MC_FIELDAA.MC_METHOD9A();
      double product2 = super.matrixCaptureHelper2.y * instance.MC_FIELDAA.MC_METHOD0A();
      doubles[0] = product;
      doubles[1] = instance.MC_FIELDAA.MC_METHOD0A() - product2;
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
    if (this.mcCA.MC_METHOD6A() == null) {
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
      double product = super.matrixCaptureHelper2.x * this.mcCA.MC_FIELDAA.MC_METHOD9A();
      double product2 = super.matrixCaptureHelper2.y * this.mcCA.MC_FIELDAA.MC_METHOD0A();
      doubles[0] = product;
      doubles[1] = this.mcCA.MC_FIELDAA.MC_METHOD0A() - product2;
      super.cameraViewportData.appendCameraViewportData(super.cameraViewportData3);
      super.cameraViewportData2.appendCameraViewportData(super.cameraViewportData4);
    }
  }
}

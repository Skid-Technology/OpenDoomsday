package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import java.nio.Buffer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASShG;
import org.joml.Matrix4f;

public class ViewportMatrixCapture1_19_3 extends ViewportMatrixCapture {
  public Matrix4f matrix4f = new Matrix4f();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  private void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Buffer) super.floatBuffer2).clear();
    ((Buffer) super.floatBuffer).clear();
    DrawContextHelper.updateObject(super.floatBuffer2, floatValue);
    this.matrix4f.identity();
    this.matrix4f.rotate(MC_CLASShG.MC_FIELDzF.MC_METHODxL(floatValue3));
    this.matrix4f.rotate(MC_CLASShG.MC_FIELD1F.MC_METHODxL(floatValue2 + 180.0F));
    this.matrix4f.get(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void execute() {
    ((Buffer) super.floatBuffer2).clear();
    ((Buffer) super.floatBuffer).clear();
    DrawContextHelper.setObject2(super.floatBuffer2);
    MC_CLASSHA camera = (MC_CLASSHA) Vec3dAccess.getObject11();
    this.matrix4f.identity();
    this.matrix4f.rotate(MC_CLASShG.MC_FIELDzF.MC_METHODxL(camera.MC_METHODUK()));
    this.matrix4f.rotate(MC_CLASShG.MC_FIELD1F.MC_METHODxL(camera.MC_METHODVK() + 180.0F));
    this.matrix4f.get(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double[] doubles) {
    MC_CLASSHA camera = this.mcAA.MC_METHODDI().MC_FIELD8D;
    if (this.mcAA.MC_METHOD7B() != null && camera != null) {
      MC_CLASSDA position = camera.MC_METHODEI();
      float floatValue = (float) (doubleValue - position.MC_FIELDlA);
      float floatValue2 = (float) (doubleValue2 - position.MC_FIELDmA);
      float floatValue3 = (float) (doubleValue3 - position.MC_FIELDnA);
      super.matrixCaptureHelper3.applyDouble(floatValue, floatValue2, floatValue3, 1.0);
      super.cameraViewportData.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper3, super.matrixCaptureHelper);
      super.cameraViewportData2.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper, super.matrixCaptureHelper2);
      super.matrixCaptureHelper2.update();
      double product = super.matrixCaptureHelper2.x * this.mcAA.MC_METHODhB().MC_METHODqG();
      double product2 = super.matrixCaptureHelper2.y * this.mcAA.MC_METHODhB().MC_METHODrG();
      doubles[0] = product;
      doubles[1] = this.mcAA.MC_METHODhB().MC_METHODrG() - product2;
    } else {
      doubles[0] = 0.0;
      doubles[1] = 0.0;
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
    if (this.mcAA.MC_METHOD7B() == null) {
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
      double product = super.matrixCaptureHelper2.x * this.mcAA.MC_METHODhB().MC_METHODqG();
      double product2 = super.matrixCaptureHelper2.y * this.mcAA.MC_METHODhB().MC_METHODrG();
      doubles[0] = product;
      doubles[1] = this.mcAA.MC_METHODhB().MC_METHODrG() - product2;
      super.cameraViewportData.appendCameraViewportData(super.cameraViewportData3);
      super.cameraViewportData2.appendCameraViewportData(super.cameraViewportData4);
    }
  }
}

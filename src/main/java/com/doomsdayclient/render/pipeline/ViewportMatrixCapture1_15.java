package com.doomsdayclient.render.pipeline;

import java.nio.Buffer;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDD;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSiC;

public class ViewportMatrixCapture1_15 extends ViewportMatrixCapture {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSiC mciC = new MC_CLASSiC();

  public MC_CLASSiC getMciC(float floatValue) {
    MC_CLASSbA matrixStack;
    (matrixStack = new MC_CLASSbA()).MC_METHOD2E().MC_METHOD3E().MC_METHODgO();
    matrixStack
        .MC_METHOD2E()
        .MC_METHOD3E()
        .MC_METHOD6E(
            MC_CLASSiC.MC_METHODIS(
                floatValue,
                (float) this.mcAA.MC_METHODDA().MC_METHODdE()
                    / this.mcAA.MC_METHODDA().MC_METHODeE(),
                0.05F,
                this.mcAA.MC_FIELDgE.MC_METHODHS() * 4.0F));
    return matrixStack.MC_METHOD2E().MC_METHOD3E();
  }

  private void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Buffer) super.floatBuffer2).clear();
    ((Buffer) super.floatBuffer).clear();
    this.getMciC(floatValue).MC_METHOD4E(super.floatBuffer2);
    this.mciC.MC_METHODgO();
    this.mciC.MC_METHODhO(MC_CLASSDD.MC_FIELDyF.MC_METHODoH(floatValue3));
    this.mciC.MC_METHODhO(MC_CLASSDD.MC_FIELDxF.MC_METHODoH(floatValue2 + 180.0F));
    this.mciC.MC_METHOD4E(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void execute() {
    this.mciC.MC_METHODgO();
    MC_CLASS1B activeRenderInfo = this.mcAA.MC_FIELDgE.MC_METHODDH();
    this.mciC.MC_METHODhO(MC_CLASSDD.MC_FIELDyF.MC_METHODoH(activeRenderInfo.MC_METHODaD()));
    this.mciC.MC_METHODhO(
        MC_CLASSDD.MC_FIELDxF.MC_METHODoH(activeRenderInfo.MC_METHODcD() + 180.0F));
    ((Buffer) super.floatBuffer).clear();
    ((Buffer) super.floatBuffer2).clear();
    MC_CLASSZC.MC_METHODiO(2983, super.floatBuffer2);
    this.mciC.MC_METHOD4E(super.floatBuffer);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  @Override
  public void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double[] doubles) {
    if (this.mcAA.MC_METHOD9C() == null) {
      doubles[0] = 0.0;
      doubles[1] = 0.0;
    } else {
      MC_CLASSMA projectedView = this.mcAA.MC_METHODxE().MC_FIELDBD.MC_METHODMD();
      float floatValue = (float) (doubleValue - projectedView.MC_FIELDSA);
      float floatValue2 = (float) (doubleValue2 - projectedView.MC_FIELDTA);
      float floatValue3 = (float) (doubleValue3 - projectedView.MC_FIELDUA);
      super.matrixCaptureHelper3.applyDouble(floatValue, floatValue2, floatValue3, 1.0);
      super.cameraViewportData.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper3, super.matrixCaptureHelper);
      super.cameraViewportData2.applyMatrixCaptureHelpe(
          super.matrixCaptureHelper, super.matrixCaptureHelper2);
      super.matrixCaptureHelper2.update();
      double product = super.matrixCaptureHelper2.x * this.mcAA.MC_METHODDA().MC_METHODdE();
      double product2 = super.matrixCaptureHelper2.y * this.mcAA.MC_METHODDA().MC_METHODeE();
      doubles[0] = product;
      doubles[1] = this.mcAA.MC_METHODDA().MC_METHODeE() - product2;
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
    if (this.mcAA.MC_METHOD9C() == null) {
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
      double product = super.matrixCaptureHelper2.x * this.mcAA.MC_METHODDA().MC_METHODdE();
      double product2 = super.matrixCaptureHelper2.y * this.mcAA.MC_METHODDA().MC_METHODeE();
      doubles[0] = product;
      doubles[1] = this.mcAA.MC_METHODDA().MC_METHODeE() - product2;
      super.cameraViewportData.appendCameraViewportData(super.cameraViewportData3);
      super.cameraViewportData2.appendCameraViewportData(super.cameraViewportData4);
    }
  }
}

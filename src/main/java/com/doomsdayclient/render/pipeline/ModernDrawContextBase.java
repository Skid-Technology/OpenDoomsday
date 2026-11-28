package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.shader.ProjectionMatrixAccessor;
import java.util.function.Supplier;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSgC;
import net.minecraft.obf.MC_CLASShC;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSzA;

public abstract class ModernDrawContextBase extends DrawContextHelper {
  public float x;
  public float y;

  @Override
  public Object readObject() {
    return MC_CLASS2A.MC_METHODlA();
  }

  @Override
  public void writeObject(Object supplier) {
    if (supplier instanceof Supplier) {
      MC_CLASS2A.MC_METHODmA((Supplier) supplier);
    } else {
      MC_CLASS2A.MC_METHODmA((Supplier) ProjectionMatrixAccessor.findObject(supplier));
    }
  }

  @Override
  public void dispatch() {
    MC_CLASS2A.MC_METHODWC();
  }

  @Override
  public void execute2() {
    MC_CLASS2A.MC_METHODXC();
  }

  @Override
  public void execute4() {
    MC_CLASS2A.MC_METHODYC();
  }

  @Override
  public void refresh() {
    if (this.x == 0.0F && this.y == 0.0F) {
      this.x = MC_CLASS2A.MC_METHODHB();
      this.y = MC_CLASS2A.MC_METHODIB();
    }

    MC_CLASS2A.MC_METHODJB(150.0F);
    MC_CLASS2A.MC_METHODKB(200.0F);
  }

  @Override
  public void clearState() {
    MC_CLASS2A.MC_METHODJB(this.x);
    MC_CLASS2A.MC_METHODKB(this.y);
    this.x = 0.0F;
    this.y = 0.0F;
  }

  @Override
  public void applyObject(Object shaderInstance, String text, int intValue) {
    ((MC_CLASSzA) shaderInstance).MC_METHODnA(text, intValue);
  }

  @Override
  public void applyString(String text, int intValue) {
    MC_CLASS2A.MC_METHODlA().MC_METHODnA(text, intValue);
  }

  @Override
  public void setInt(int intValue) {
    MC_CLASS2A.MC_METHOD5A(intValue, MC_CLASSLA.MC_FIELDpA);
  }

  @Override
  public void applyInt(int intValue, boolean flag) {
    MC_CLASS2A.MC_METHOD5A(intValue, flag);
  }

  @Override
  public void applyInt(int intValue, int intValue2) {
    MC_CLASS2A.MC_METHODsA(intValue, intValue2);
  }

  @Override
  public void applyInt(int intValue) {
    MC_CLASS2A.MC_METHODrA(intValue);
  }

  @Override
  public void tick() {
    MC_CLASS2A.MC_METHODnF();
  }

  @Override
  public void onUpdate() {
    MC_CLASS2A.MC_METHODoF();
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASS2A.MC_METHODpF(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void execute3() {
    MC_CLASS2A.MC_METHODqF();
  }

  @Override
  public void setDeferredRenderTask(DeferredRenderTaskQueue deferredRenderTask) {
    MC_CLASS2A.MC_METHODrF(
        (MC_CLASSlB) DeferredRenderTaskQueue.getRenderTaskCallback(deferredRenderTask));
  }

  @Override
  public void execute() {
    MC_CLASS2A.MC_METHODsF(
        MC_CLASSfC.MC_FIELDKC, MC_CLASSgC.MC_FIELDLC, MC_CLASSfC.MC_FIELDMC, MC_CLASSgC.MC_FIELDLC);
  }

  @Override
  public boolean isValid() {
    return MC_CLASS2A.MC_METHODRF();
  }

  @Override
  public void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
    MC_CLASS2A.MC_METHODBD(flag, flag2, flag3, flag4);
  }

  @Override
  public int createInt() {
    return MC_CLASS7B.MC_METHODtF();
  }

  @Override
  public void onInt(int intValue) {
    MC_CLASS7B.MC_METHODuF(intValue);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASS2A.MC_METHODJD(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute7() {
    MC_CLASShC.MC_METHODzF();
  }

  @Override
  public int readInt() {
    return 0;
  }

  @Override
  public int buildInt() {
    return 0;
  }

  @Override
  public int computeInt() {
    return 0;
  }

  @Override
  public int getInt2() {
    return 0;
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public void execute6() {
    MC_CLASS2A.MC_METHOD1F();
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MC_CLASS2A.MC_METHOD2F(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public Object getObject() {
    return null;
  }
}

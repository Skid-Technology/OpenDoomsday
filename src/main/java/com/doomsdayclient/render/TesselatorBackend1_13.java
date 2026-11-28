package com.doomsdayclient.render;

import net.minecraft.obf.MC_CLASSPA;
import org.lwjgl.opengl.GL11;

public class TesselatorBackend1_13 extends TesselatorHelper {
  @Override
  public void tick() {
    MC_CLASSPA.MC_METHOD1F();
  }

  @Override
  public void update() {
    MC_CLASSPA.MC_METHODsE();
  }

  @Override
  public void execute13() {
    MC_CLASSPA.MC_METHODjP(7425);
  }

  @Override
  public void onUpdate() {
    MC_CLASSPA.MC_METHODTF();
  }

  @Override
  public void dispatch() {
    MC_CLASSPA.MC_METHODoF();
  }

  @Override
  public void execute10() {
    MC_CLASSPA.MC_METHOD2F();
  }

  @Override
  public void execute11() {
    MC_CLASSPA.MC_METHODsF();
  }

  @Override
  public void execute8() {
    MC_CLASSPA.MC_METHODnI();
  }

  @Override
  public void execute9() {
    MC_CLASSPA.MC_METHODlI();
  }

  @Override
  public void execute6() {
    MC_CLASSPA.MC_METHODrF();
  }

  @Override
  public void execute7() {
    MC_CLASSPA.MC_METHODkI();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSPA.MC_METHODQE(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void refresh() {
    MC_CLASSPA.MC_METHODUE();
  }

  @Override
  public void clearState() {
    MC_CLASSPA.MC_METHODPE();
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSPA.MC_METHODSE(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void execute2() {
    GL11.glEnable(3089);
  }

  @Override
  public void execute3() {
    GL11.glDisable(3089);
  }

  @Override
  public void execute12() {
    MC_CLASSPA.MC_METHODVE();
  }

  @Override
  public void execute14() {
    MC_CLASSPA.MC_METHODKE();
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSPA.MC_METHODuF(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSPA.MC_METHODTE(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute4() {
    MC_CLASSPA.MC_METHODOE(5888);
    MC_CLASSPA.MC_METHODpF();
  }

  @Override
  public void execute() {
    if (super.dirty) {
      MC_CLASSPA.MC_METHODVA(0);
    }
  }

  @Override
  public void setFloat(float floatValue) {
    MC_CLASSPA.MC_METHODTE(floatValue, 1.0F, 0.0F, 0.0F);
  }

  @Override
  public void applyFloat(float floatValue) {
    MC_CLASSPA.MC_METHODTE(floatValue, -1.0F, 0.0F, 0.0F);
  }

  @Override
  public void onFloat(float floatValue) {
    MC_CLASSPA.MC_METHODTE(floatValue, 0.0F, 1.0F, 0.0F);
  }

  @Override
  public void writeFloat(float floatValue) {
    MC_CLASSPA.MC_METHODTE(floatValue, 0.0F, -1.0F, 0.0F);
  }

  @Override
  public void updateFloat(float floatValue) {
    MC_CLASSPA.MC_METHODTE(floatValue, 0.0F, 0.0F, 1.0F);
  }

  @Override
  public void setFloat2(float float2) {
    MC_CLASSPA.MC_METHODTE(float2, 0.0F, 0.0F, -1.0F);
  }
}

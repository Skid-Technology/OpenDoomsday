package com.doomsdayclient.render;

import net.minecraft.obf.MC_CLASSZC;
import org.lwjgl.opengl.GL11;

public class TesselatorBackend1_14 extends TesselatorHelper {
  @Override
  public void tick() {
    MC_CLASSZC.MC_METHODlG();
  }

  @Override
  public void update() {
    MC_CLASSZC.MC_METHODbF();
  }

  @Override
  public void execute13() {
    MC_CLASSZC.MC_METHOD8S(7425);
  }

  @Override
  public void onUpdate() {
    MC_CLASSZC.MC_METHODIG();
  }

  @Override
  public void dispatch() {
    MC_CLASSZC.MC_METHODCN();
  }

  @Override
  public void execute10() {
    MC_CLASSZC.MC_METHODnG();
  }

  @Override
  public void execute11() {
    MC_CLASSZC.MC_METHODoG();
  }

  @Override
  public void execute8() {
    MC_CLASSZC.MC_METHODDN();
  }

  @Override
  public void execute9() {
    MC_CLASSZC.MC_METHOD8N();
  }

  @Override
  public void execute6() {
    MC_CLASSZC.MC_METHODJN();
  }

  @Override
  public void execute7() {
    MC_CLASSZC.MC_METHODEN();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSZC.MC_METHODrE(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void refresh() {
    MC_CLASSZC.MC_METHODvE();
  }

  @Override
  public void clearState() {
    MC_CLASSZC.MC_METHODqE();
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSZC.MC_METHODtE(floatValue, floatValue2, floatValue3);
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
    MC_CLASSZC.MC_METHODwE();
  }

  @Override
  public void execute14() {
    MC_CLASSZC.MC_METHODlE();
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSZC.MC_METHODBO(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSZC.MC_METHODuE(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute4() {
    MC_CLASSZC.MC_METHODpE(5888);
    MC_CLASSZC.MC_METHODCO();
  }

  @Override
  public void execute() {
    if (super.dirty) {
      MC_CLASSZC.MC_METHOD0D(0);
    }
  }

  @Override
  public void setFloat(float floatValue) {
    MC_CLASSZC.MC_METHODuE(floatValue, 1.0F, 0.0F, 0.0F);
  }

  @Override
  public void applyFloat(float floatValue) {
    MC_CLASSZC.MC_METHODuE(floatValue, -1.0F, 0.0F, 0.0F);
  }

  @Override
  public void onFloat(float floatValue) {
    MC_CLASSZC.MC_METHODuE(floatValue, 0.0F, 1.0F, 0.0F);
  }

  @Override
  public void writeFloat(float floatValue) {
    MC_CLASSZC.MC_METHODuE(floatValue, 0.0F, -1.0F, 0.0F);
  }

  @Override
  public void updateFloat(float floatValue) {
    MC_CLASSZC.MC_METHODuE(floatValue, 0.0F, 0.0F, 1.0F);
  }

  @Override
  public void setFloat2(float float2) {
    MC_CLASSZC.MC_METHODuE(float2, 0.0F, 0.0F, -1.0F);
  }
}

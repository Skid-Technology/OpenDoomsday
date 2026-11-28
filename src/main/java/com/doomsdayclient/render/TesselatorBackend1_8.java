package com.doomsdayclient.render;

import net.minecraft.obf.MC_CLASSIA;
import org.lwjgl.opengl.GL11;

public class TesselatorBackend1_8 extends TesselatorHelper {
  @Override
  public void tick() {
    MC_CLASSIA.MC_METHODZF();
  }

  @Override
  public void execute13() {
    MC_CLASSIA.MC_METHODPO(7425);
  }

  @Override
  public void update() {
    MC_CLASSIA.MC_METHODdE();
  }

  @Override
  public void onUpdate() {
    MC_CLASSIA.MC_METHOD6E();
  }

  @Override
  public void dispatch() {
    MC_CLASSIA.MC_METHODOF();
  }

  @Override
  public void execute10() {
    MC_CLASSIA.MC_METHODaF();
  }

  @Override
  public void execute11() {
    MC_CLASSIA.MC_METHODSF();
  }

  @Override
  public void execute8() {
    MC_CLASSIA.MC_METHODFI();
  }

  @Override
  public void execute9() {
    MC_CLASSIA.MC_METHODEI();
  }

  @Override
  public void execute6() {
    MC_CLASSIA.MC_METHODRF();
  }

  @Override
  public void execute7() {
    MC_CLASSIA.MC_METHODDI();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSIA.MC_METHOD_D(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void refresh() {
    MC_CLASSIA.MC_METHODDE();
  }

  @Override
  public void clearState() {
    MC_CLASSIA.MC_METHOD$D();
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSIA.MC_METHODBE(floatValue, floatValue2, floatValue3);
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
    MC_CLASSIA.MC_METHODEE();
  }

  @Override
  public void execute14() {
    MC_CLASSIA.MC_METHOD7D();
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSIA.MC_METHODUF(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSIA.MC_METHODCE(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute4() {
    MC_CLASSIA.MC_METHOD0D(5888);
    MC_CLASSIA.MC_METHODPF();
  }

  @Override
  public void execute() {
    if (super.dirty) {
      MC_CLASSIA.MC_METHODaA(0);
    }
  }

  @Override
  public void setFloat(float floatValue) {
    MC_CLASSIA.MC_METHODCE(floatValue, 1.0F, 0.0F, 0.0F);
  }

  @Override
  public void applyFloat(float floatValue) {
    MC_CLASSIA.MC_METHODCE(floatValue, -1.0F, 0.0F, 0.0F);
  }

  @Override
  public void onFloat(float floatValue) {
    MC_CLASSIA.MC_METHODCE(floatValue, 0.0F, 1.0F, 0.0F);
  }

  @Override
  public void writeFloat(float floatValue) {
    MC_CLASSIA.MC_METHODCE(floatValue, 0.0F, -1.0F, 0.0F);
  }

  @Override
  public void updateFloat(float floatValue) {
    MC_CLASSIA.MC_METHODCE(floatValue, 0.0F, 0.0F, 1.0F);
  }

  @Override
  public void setFloat2(float float2) {
    MC_CLASSIA.MC_METHODCE(float2, 0.0F, 0.0F, -1.0F);
  }
}

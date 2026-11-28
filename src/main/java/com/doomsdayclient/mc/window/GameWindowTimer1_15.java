package com.doomsdayclient.mc.window;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGC;

public class GameWindowTimer1_15 extends GameWindowTimer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public Object buildObject() {
    return this.mcAA.MC_METHODDA();
  }

  @Override
  public Object getObject() {
    return this.mcAA.MC_METHODDA().MC_METHODsO();
  }

  @Override
  public Object readObject() {
    return this.mcAA.MC_METHODDA().MC_METHODsO().MC_METHODtO();
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_METHODDA().MC_METHODsO().MC_METHODwO();
  }

  @Override
  public int readInt() {
    return this.mcAA.MC_METHODDA().MC_METHODsO().MC_METHODxO();
  }

  @Override
  public long getLong() {
    return this.mcAA.MC_METHODDA().MC_METHODEA();
  }

  @Override
  public void applyObject(
      Object bufferBuilder, float floatValue, float floatValue2, int intValue, int intValue2) {
    ((MC_CLASSGC) bufferBuilder)
        .MC_METHOD_H(floatValue, floatValue2, 0.0)
        .MC_METHODQP(intValue, intValue2)
        .MC_METHODBI();
  }

  @Override
  public void applyObject(Object bufferBuilder, float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    ((MC_CLASSGC) bufferBuilder)
        .MC_METHOD_H(floatValue, floatValue2, 0.0)
        .MC_METHODAI(intValue3, intValue4, intValue, intValue2)
        .MC_METHODBI();
  }

  @Override
  public int createInt() {
    return ((MC_CLASSEA) this.buildObject()).MC_METHODeE();
  }

  @Override
  public int buildInt() {
    return ((MC_CLASSEA) this.buildObject()).MC_METHODdE();
  }

  @Override
  public float getFloat() {
    return (float) ((MC_CLASSEA) this.buildObject()).MC_METHODbA();
  }
}

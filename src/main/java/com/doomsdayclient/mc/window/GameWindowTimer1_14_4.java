package com.doomsdayclient.mc.window;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSKB;

public class GameWindowTimer1_14_4 extends GameWindowTimer {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public Object buildObject() {
    return this.mcCA.MC_FIELDAA;
  }

  @Override
  public Object getObject() {
    return this.mcCA.MC_FIELDAA.MC_METHODQG();
  }

  @Override
  public Object readObject() {
    return this.mcCA.MC_FIELDAA.MC_METHODQG().MC_METHODRG();
  }

  @Override
  public int getInt() {
    return this.mcCA.MC_FIELDAA.MC_METHODQG().MC_METHODSG();
  }

  @Override
  public int readInt() {
    return this.mcCA.MC_FIELDAA.MC_METHODQG().MC_METHODTG();
  }

  @Override
  public long getLong() {
    return this.mcCA.MC_FIELDAA.MC_METHODDA();
  }

  @Override
  public void applyObject(
      Object bufferBuilder, float floatValue, float floatValue2, int intValue, int intValue2) {
    ((MC_CLASSKB) bufferBuilder)
        .MC_METHOD5B(floatValue, floatValue2, 0.0)
        .MC_METHOD6B(intValue, intValue2)
        .MC_METHOD7B();
  }

  @Override
  public void applyObject(Object bufferBuilder, float floatValue, float floatValue2, int intValue) {
    int intValue2 = intValue >>> 24;
    int intValue3 = intValue >> 16 & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    intValue &= 255;
    ((MC_CLASSKB) bufferBuilder)
        .MC_METHOD5B(floatValue, floatValue2, 500.0)
        .MC_METHOD1F(intValue3, intValue4, intValue, intValue2)
        .MC_METHOD7B();
  }
}

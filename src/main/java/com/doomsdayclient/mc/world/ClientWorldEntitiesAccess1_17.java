package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSUA;

public class ClientWorldEntitiesAccess1_17 extends ClientWorldEntitiesAccess {
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public void applyObject(Object input, boolean flag, float floatValue) {
    ((MC_CLASSUA) input).MC_METHODoA(flag);
  }

  @Override
  public boolean supportsObject(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDbC;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void updateObject(Object input, boolean up) {
    ((MC_CLASSUA) input).MC_FIELDbC = up;
  }

  @Override
  public boolean containsObject(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDcC;
  }

  @Override
  public void writeObject(Object input, boolean down) {
    ((MC_CLASSUA) input).MC_FIELDcC = down;
  }

  @Override
  public boolean checkObject(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDdC;
  }

  @Override
  public void processObject(Object input, boolean left) {
    ((MC_CLASSUA) input).MC_FIELDdC = left;
  }

  @Override
  public boolean isValidObject(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDeC;
  }

  @Override
  public void dispatch(Object input, boolean right) {
    ((MC_CLASSUA) input).MC_FIELDeC = right;
  }

  @Override
  public boolean matchesObject2(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDEA;
  }

  @Override
  public void applyObject2(Object input, boolean jumping) {
    ((MC_CLASSUA) input).MC_FIELDEA = jumping;
  }

  @Override
  public boolean matchesObject(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDFA;
  }

  @Override
  public void applyObject(Object input, boolean shiftKeyDown) {
    ((MC_CLASSUA) input).MC_FIELDFA = shiftKeyDown;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcBA.MC_FIELDBA.MC_FIELDfC.MC_METHODJE();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object input, Object input2) {
    MC_CLASSUA input3 = (MC_CLASSUA) input;
    MC_CLASSUA input4;
    (input4 = (MC_CLASSUA) input2).MC_FIELDbC = input3.MC_FIELDbC;
    input4.MC_FIELDdC = input3.MC_FIELDdC;
    input4.MC_FIELDcC = input3.MC_FIELDcC;
    input4.MC_FIELDeC = input3.MC_FIELDeC;
    input4.MC_FIELDEA = input3.MC_FIELDEA;
    input4.MC_FIELDFA = input3.MC_FIELDFA;
  }

  @Override
  public float getFloat(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDDA;
  }

  @Override
  public float findFloat(Object input) {
    return ((MC_CLASSUA) input).MC_FIELDCA;
  }

  @Override
  public void applyObject(Object input, float forwardImpulse, float leftImpulse) {
    MC_CLASSUA input2;
    (input2 = (MC_CLASSUA) input).MC_FIELDDA = forwardImpulse;
    input2.MC_FIELDCA = leftImpulse;
  }
}

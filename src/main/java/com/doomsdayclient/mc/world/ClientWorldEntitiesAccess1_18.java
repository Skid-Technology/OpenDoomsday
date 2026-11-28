package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSTA;

public class ClientWorldEntitiesAccess1_18 extends ClientWorldEntitiesAccess {
  public MC_CLASSTA mcTA = MC_CLASSTA.MC_METHODGA();

  @Override
  public void applyObject(Object input, boolean flag, float floatValue) {
    ((MC_CLASSQA) input).MC_METHODnA(flag);
  }

  @Override
  public boolean supportsObject(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDRC;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void updateObject(Object input, boolean up) {
    ((MC_CLASSQA) input).MC_FIELDRC = up;
  }

  @Override
  public boolean containsObject(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDSC;
  }

  @Override
  public void writeObject(Object input, boolean down) {
    ((MC_CLASSQA) input).MC_FIELDSC = down;
  }

  @Override
  public boolean checkObject(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDTC;
  }

  @Override
  public void processObject(Object input, boolean left) {
    ((MC_CLASSQA) input).MC_FIELDTC = left;
  }

  @Override
  public boolean isValidObject(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDUC;
  }

  @Override
  public void dispatch(Object input, boolean right) {
    ((MC_CLASSQA) input).MC_FIELDUC = right;
  }

  @Override
  public boolean matchesObject2(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDDA;
  }

  @Override
  public void applyObject2(Object input, boolean jumping) {
    ((MC_CLASSQA) input).MC_FIELDDA = jumping;
  }

  @Override
  public boolean matchesObject(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDEA;
  }

  @Override
  public void applyObject(Object input, boolean shiftKeyDown) {
    ((MC_CLASSQA) input).MC_FIELDEA = shiftKeyDown;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcTA.MC_FIELDAA.MC_FIELDVC.MC_METHODwD();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object input, Object input2) {
    MC_CLASSQA input3 = (MC_CLASSQA) input;
    MC_CLASSQA input4;
    (input4 = (MC_CLASSQA) input2).MC_FIELDRC = input3.MC_FIELDRC;
    input4.MC_FIELDTC = input3.MC_FIELDTC;
    input4.MC_FIELDSC = input3.MC_FIELDSC;
    input4.MC_FIELDUC = input3.MC_FIELDUC;
    input4.MC_FIELDDA = input3.MC_FIELDDA;
    input4.MC_FIELDEA = input3.MC_FIELDEA;
  }

  @Override
  public float getFloat(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDCA;
  }

  @Override
  public float findFloat(Object input) {
    return ((MC_CLASSQA) input).MC_FIELDBA;
  }

  @Override
  public void applyObject(Object input, float forwardImpulse, float leftImpulse) {
    MC_CLASSQA input2;
    (input2 = (MC_CLASSQA) input).MC_FIELDCA = forwardImpulse;
    input2.MC_FIELDBA = leftImpulse;
  }
}

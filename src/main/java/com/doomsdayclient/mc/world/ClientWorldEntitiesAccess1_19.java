package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSLA;

public class ClientWorldEntitiesAccess1_19 extends ClientWorldEntitiesAccess {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  @Override
  public void applyObject(Object input, boolean flag, float floatValue) {
    ((MC_CLASSAB) input).MC_METHODFB(flag, floatValue);
  }

  @Override
  public boolean supportsObject(Object input) {
    return ((MC_CLASSAB) input).MC_FIELDwA;
  }

  @Override
  public void updateObject(Object input, boolean up) {
    ((MC_CLASSAB) input).MC_FIELDwA = up;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public boolean containsObject(Object input) {
    return ((MC_CLASSAB) input).MC_FIELD2A;
  }

  @Override
  public void writeObject(Object input, boolean down) {
    ((MC_CLASSAB) input).MC_FIELD2A = down;
  }

  @Override
  public boolean checkObject(Object input) {
    return ((MC_CLASSAB) input).MC_FIELDzA;
  }

  @Override
  public void processObject(Object input, boolean left) {
    ((MC_CLASSAB) input).MC_FIELDzA = left;
  }

  @Override
  public boolean isValidObject(Object input) {
    return ((MC_CLASSAB) input).MC_FIELD1A;
  }

  @Override
  public void dispatch(Object input, boolean right) {
    ((MC_CLASSAB) input).MC_FIELD1A = right;
  }

  @Override
  public boolean matchesObject2(Object input) {
    return ((MC_CLASSAB) input).MC_FIELD3A;
  }

  @Override
  public void applyObject2(Object input, boolean jumping) {
    ((MC_CLASSAB) input).MC_FIELD3A = jumping;
  }

  @Override
  public boolean matchesObject(Object input) {
    return ((MC_CLASSAB) input).MC_FIELDxA;
  }

  @Override
  public void applyObject(Object input, boolean shiftKeyDown) {
    ((MC_CLASSAB) input).MC_FIELDxA = shiftKeyDown;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcLA.MC_FIELD4A.MC_FIELD5A.MC_METHODGB();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object input, Object input2) {
    MC_CLASSAB input3 = (MC_CLASSAB) input;
    MC_CLASSAB input4;
    (input4 = (MC_CLASSAB) input2).MC_FIELDwA = input3.MC_FIELDwA;
    input4.MC_FIELDzA = input3.MC_FIELDzA;
    input4.MC_FIELD2A = input3.MC_FIELD2A;
    input4.MC_FIELD1A = input3.MC_FIELD1A;
    input4.MC_FIELD3A = input3.MC_FIELD3A;
    input4.MC_FIELDxA = input3.MC_FIELDxA;
  }

  @Override
  public float getFloat(Object input) {
    return ((MC_CLASSAB) input).MC_FIELDvA;
  }

  @Override
  public float findFloat(Object input) {
    return ((MC_CLASSAB) input).MC_FIELDyA;
  }

  @Override
  public void applyObject(Object input, float forwardImpulse, float leftImpulse) {
    MC_CLASSAB input2;
    (input2 = (MC_CLASSAB) input).MC_FIELDvA = forwardImpulse;
    input2.MC_FIELDyA = leftImpulse;
  }
}

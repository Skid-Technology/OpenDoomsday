package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSSA;

public class ClientWorldEntitiesAccess1_8_9 extends ClientWorldEntitiesAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyObject(Object movementInput, boolean flag, float floatValue) {
    ((MC_CLASSSA) movementInput).MC_METHOD$F();
  }

  @Override
  public boolean supportsObject(Object value) {
    return false;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void updateObject(Object value, boolean flag) {}

  @Override
  public boolean containsObject(Object value) {
    return false;
  }

  @Override
  public void writeObject(Object value, boolean flag) {}

  @Override
  public boolean checkObject(Object value) {
    return false;
  }

  @Override
  public void processObject(Object value, boolean flag) {}

  @Override
  public boolean isValidObject(Object value) {
    return false;
  }

  @Override
  public void dispatch(Object value, boolean flag) {}

  @Override
  public boolean matchesObject2(Object movementInput) {
    return ((MC_CLASSSA) movementInput).MC_FIELDZC;
  }

  @Override
  public void applyObject2(Object movementInput, boolean jump) {
    ((MC_CLASSSA) movementInput).MC_FIELDZC = jump;
  }

  @Override
  public boolean matchesObject(Object movementInput) {
    return ((MC_CLASSSA) movementInput).MC_FIELDaC;
  }

  @Override
  public void applyObject(Object movementInput, boolean sneak) {
    ((MC_CLASSSA) movementInput).MC_FIELDaC = sneak;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcAA.MC_FIELDAA.MC_FIELDYD.MC_METHODBA();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object value, Object value2) {}

  @Override
  public float getFloat(Object movementInput) {
    return ((MC_CLASSSA) movementInput).MC_FIELDOA;
  }

  @Override
  public float findFloat(Object movementInput) {
    return ((MC_CLASSSA) movementInput).MC_FIELDPA;
  }

  @Override
  public void applyObject(Object movementInput, float moveForward, float moveStrafe) {
    MC_CLASSSA movementInput2;
    (movementInput2 = (MC_CLASSSA) movementInput).MC_FIELDOA = moveForward;
    movementInput2.MC_FIELDPA = moveStrafe;
  }
}

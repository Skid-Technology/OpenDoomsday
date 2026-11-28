package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSeA;

public class ClientWorldEntitiesAccess1_14 extends ClientWorldEntitiesAccess {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  @Override
  public void applyObject(Object movementInput, boolean flag, float floatValue) {
    ((MC_CLASSeA) movementInput).MC_METHODmA(flag, false);
  }

  @Override
  public boolean supportsObject(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELDyC;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void updateObject(Object movementInput, boolean forwardKeyDown) {
    ((MC_CLASSeA) movementInput).MC_FIELDyC = forwardKeyDown;
  }

  @Override
  public boolean containsObject(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELDzC;
  }

  @Override
  public void writeObject(Object movementInput, boolean backKeyDown) {
    ((MC_CLASSeA) movementInput).MC_FIELDzC = backKeyDown;
  }

  @Override
  public boolean checkObject(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELD1C;
  }

  @Override
  public void processObject(Object movementInput, boolean leftKeyDown) {
    ((MC_CLASSeA) movementInput).MC_FIELD1C = leftKeyDown;
  }

  @Override
  public boolean isValidObject(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELD2C;
  }

  @Override
  public void dispatch(Object movementInput, boolean rightKeyDown) {
    ((MC_CLASSeA) movementInput).MC_FIELD2C = rightKeyDown;
  }

  @Override
  public boolean matchesObject2(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELD3C;
  }

  @Override
  public void applyObject2(Object movementInput, boolean jump) {
    ((MC_CLASSeA) movementInput).MC_FIELD3C = jump;
  }

  @Override
  public boolean matchesObject(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELD4C;
  }

  @Override
  public void applyObject(Object movementInput, boolean sneak) {
    ((MC_CLASSeA) movementInput).MC_FIELD4C = sneak;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcCA.MC_FIELDgA.MC_FIELD9C.MC_METHODlE();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object movementInput, Object movementInput2) {
    MC_CLASSeA movementInput3 = (MC_CLASSeA) movementInput;
    MC_CLASSeA movementInput4;
    (movementInput4 = (MC_CLASSeA) movementInput2).MC_FIELDyC = movementInput3.MC_FIELDyC;
    movementInput4.MC_FIELD1C = movementInput3.MC_FIELD1C;
    movementInput4.MC_FIELDzC = movementInput3.MC_FIELDzC;
    movementInput4.MC_FIELD2C = movementInput3.MC_FIELD2C;
    movementInput4.MC_FIELD3C = movementInput3.MC_FIELD3C;
    movementInput4.MC_FIELD4C = movementInput3.MC_FIELD4C;
  }

  @Override
  public float getFloat(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELDIC;
  }

  @Override
  public float findFloat(Object movementInput) {
    return ((MC_CLASSeA) movementInput).MC_FIELDJC;
  }

  @Override
  public void applyObject(Object movementInput, float moveForward, float moveStrafe) {
    MC_CLASSeA movementInput2;
    (movementInput2 = (MC_CLASSeA) movementInput).MC_FIELDIC = moveForward;
    movementInput2.MC_FIELDJC = moveStrafe;
  }
}

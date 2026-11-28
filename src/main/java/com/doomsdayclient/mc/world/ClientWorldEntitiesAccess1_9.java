package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;

public class ClientWorldEntitiesAccess1_9 extends ClientWorldEntitiesAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyObject(Object movementInput, boolean flag, float floatValue) {
    ((MC_CLASSHA) movementInput).MC_METHODiC();
  }

  @Override
  public boolean supportsObject(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDKA;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void updateObject(Object movementInput, boolean forwardKeyDown) {
    ((MC_CLASSHA) movementInput).MC_FIELDKA = forwardKeyDown;
  }

  @Override
  public boolean containsObject(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDMA;
  }

  @Override
  public void writeObject(Object movementInput, boolean backKeyDown) {
    ((MC_CLASSHA) movementInput).MC_FIELDMA = backKeyDown;
  }

  @Override
  public boolean checkObject(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDOA;
  }

  @Override
  public void processObject(Object movementInput, boolean leftKeyDown) {
    ((MC_CLASSHA) movementInput).MC_FIELDOA = leftKeyDown;
  }

  @Override
  public boolean isValidObject(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDQA;
  }

  @Override
  public void dispatch(Object movementInput, boolean rightKeyDown) {
    ((MC_CLASSHA) movementInput).MC_FIELDQA = rightKeyDown;
  }

  @Override
  public boolean matchesObject2(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDRA;
  }

  @Override
  public void applyObject2(Object movementInput, boolean jump) {
    ((MC_CLASSHA) movementInput).MC_FIELDRA = jump;
  }

  @Override
  public boolean matchesObject(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDSA;
  }

  @Override
  public void applyObject(Object movementInput, boolean sneak) {
    ((MC_CLASSHA) movementInput).MC_FIELDSA = sneak;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcAA.MC_FIELDAA.MC_FIELDKH.MC_METHODLA();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object movementInput, Object movementInput2) {
    MC_CLASSHA movementInput3 = (MC_CLASSHA) movementInput;
    MC_CLASSHA movementInput4;
    (movementInput4 = (MC_CLASSHA) movementInput2).MC_FIELDKA = movementInput3.MC_FIELDKA;
    movementInput4.MC_FIELDOA = movementInput3.MC_FIELDOA;
    movementInput4.MC_FIELDMA = movementInput3.MC_FIELDMA;
    movementInput4.MC_FIELDQA = movementInput3.MC_FIELDQA;
    movementInput4.MC_FIELDRA = movementInput3.MC_FIELDRA;
    movementInput4.MC_FIELDSA = movementInput3.MC_FIELDSA;
  }

  @Override
  public float getFloat(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDFA;
  }

  @Override
  public float findFloat(Object movementInput) {
    return ((MC_CLASSHA) movementInput).MC_FIELDGA;
  }

  @Override
  public void applyObject(Object movementInput, float moveForward, float moveStrafe) {
    MC_CLASSHA movementInput2;
    (movementInput2 = (MC_CLASSHA) movementInput).MC_FIELDFA = moveForward;
    movementInput2.MC_FIELDGA = moveStrafe;
  }
}

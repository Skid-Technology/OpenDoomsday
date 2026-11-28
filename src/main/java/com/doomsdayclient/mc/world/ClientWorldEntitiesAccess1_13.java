package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;

public class ClientWorldEntitiesAccess1_13 extends ClientWorldEntitiesAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyObject(Object movementInput, boolean flag, float floatValue) {
    ((MC_CLASSCA) movementInput).MC_METHODqC();
  }

  @Override
  public boolean supportsObject(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDGA;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void updateObject(Object movementInput, boolean forwardKeyDown) {
    ((MC_CLASSCA) movementInput).MC_FIELDGA = forwardKeyDown;
  }

  @Override
  public boolean containsObject(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDIA;
  }

  @Override
  public void writeObject(Object movementInput, boolean backKeyDown) {
    ((MC_CLASSCA) movementInput).MC_FIELDIA = backKeyDown;
  }

  @Override
  public boolean checkObject(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDKA;
  }

  @Override
  public void processObject(Object movementInput, boolean leftKeyDown) {
    ((MC_CLASSCA) movementInput).MC_FIELDKA = leftKeyDown;
  }

  @Override
  public boolean isValidObject(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDMA;
  }

  @Override
  public void dispatch(Object movementInput, boolean rightKeyDown) {
    ((MC_CLASSCA) movementInput).MC_FIELDMA = rightKeyDown;
  }

  @Override
  public boolean matchesObject2(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDOA;
  }

  @Override
  public void applyObject2(Object movementInput, boolean jump) {
    ((MC_CLASSCA) movementInput).MC_FIELDOA = jump;
  }

  @Override
  public boolean matchesObject(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDQA;
  }

  @Override
  public void applyObject(Object movementInput, boolean sneak) {
    ((MC_CLASSCA) movementInput).MC_FIELDQA = sneak;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcAA.MC_FIELDEA.MC_FIELDnH.MC_METHODhA();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object movementInput, Object movementInput2) {
    MC_CLASSCA movementInput3 = (MC_CLASSCA) movementInput;
    MC_CLASSCA movementInput4;
    (movementInput4 = (MC_CLASSCA) movementInput2).MC_FIELDGA = movementInput3.MC_FIELDGA;
    movementInput4.MC_FIELDKA = movementInput3.MC_FIELDKA;
    movementInput4.MC_FIELDIA = movementInput3.MC_FIELDIA;
    movementInput4.MC_FIELDMA = movementInput3.MC_FIELDMA;
    movementInput4.MC_FIELDOA = movementInput3.MC_FIELDOA;
    movementInput4.MC_FIELDQA = movementInput3.MC_FIELDQA;
  }

  @Override
  public float getFloat(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDDA;
  }

  @Override
  public float findFloat(Object movementInput) {
    return ((MC_CLASSCA) movementInput).MC_FIELDCA;
  }

  @Override
  public void applyObject(Object movementInput, float moveForward, float moveStrafe) {
    MC_CLASSCA movementInput2;
    (movementInput2 = (MC_CLASSCA) movementInput).MC_FIELDDA = moveForward;
    movementInput2.MC_FIELDCA = moveStrafe;
  }
}

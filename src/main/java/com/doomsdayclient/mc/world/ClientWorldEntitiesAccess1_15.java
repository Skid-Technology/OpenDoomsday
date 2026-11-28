package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;

public class ClientWorldEntitiesAccess1_15 extends ClientWorldEntitiesAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyObject(Object movementInput, boolean flag, float floatValue) {
    ((MC_CLASSJA) movementInput).MC_METHOD4C(flag);
  }

  @Override
  public boolean supportsObject(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDJA;
  }

  @Override
  public void updateObject(Object movementInput, boolean forwardKeyDown) {
    ((MC_CLASSJA) movementInput).MC_FIELDJA = forwardKeyDown;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public boolean containsObject(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDKA;
  }

  @Override
  public void writeObject(Object movementInput, boolean backKeyDown) {
    ((MC_CLASSJA) movementInput).MC_FIELDKA = backKeyDown;
  }

  @Override
  public boolean checkObject(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDLA;
  }

  @Override
  public void processObject(Object movementInput, boolean leftKeyDown) {
    ((MC_CLASSJA) movementInput).MC_FIELDLA = leftKeyDown;
  }

  @Override
  public boolean isValidObject(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDMA;
  }

  @Override
  public void dispatch(Object movementInput, boolean rightKeyDown) {
    ((MC_CLASSJA) movementInput).MC_FIELDMA = rightKeyDown;
  }

  @Override
  public boolean matchesObject2(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDOA;
  }

  @Override
  public void applyObject2(Object movementInput, boolean jump) {
    ((MC_CLASSJA) movementInput).MC_FIELDOA = jump;
  }

  @Override
  public boolean matchesObject(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDQA;
  }

  @Override
  public void applyObject(Object movementInput, boolean sneaking) {
    ((MC_CLASSJA) movementInput).MC_FIELDQA = sneaking;
  }

  @Override
  public boolean matchesObject3(Object value) {
    return this.mcAA.MC_FIELDAA.MC_FIELDeI.MC_METHODdA();
  }

  @Override
  public void applyObject3(Object value, boolean flag) {}

  @Override
  public void applyObject(Object movementInput, Object movementInput2) {
    MC_CLASSJA movementInput3 = (MC_CLASSJA) movementInput;
    MC_CLASSJA movementInput4;
    (movementInput4 = (MC_CLASSJA) movementInput2).MC_FIELDJA = movementInput3.MC_FIELDJA;
    movementInput4.MC_FIELDLA = movementInput3.MC_FIELDLA;
    movementInput4.MC_FIELDKA = movementInput3.MC_FIELDKA;
    movementInput4.MC_FIELDMA = movementInput3.MC_FIELDMA;
    movementInput4.MC_FIELDOA = movementInput3.MC_FIELDOA;
    movementInput4.MC_FIELDQA = movementInput3.MC_FIELDQA;
  }

  @Override
  public float getFloat(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDIA;
  }

  @Override
  public float findFloat(Object movementInput) {
    return ((MC_CLASSJA) movementInput).MC_FIELDHA;
  }

  @Override
  public void applyObject(Object movementInput, float moveForward, float moveStrafe) {
    MC_CLASSJA movementInput2;
    (movementInput2 = (MC_CLASSJA) movementInput).MC_FIELDIA = moveForward;
    movementInput2.MC_FIELDHA = moveStrafe;
  }
}

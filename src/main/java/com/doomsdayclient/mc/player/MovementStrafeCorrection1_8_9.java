package com.doomsdayclient.mc.player;

import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSSA;

public class MovementStrafeCorrection1_8_9 extends MovementStrafeCorrection {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyFastArrayList(FastArrayList fastArrayList, float moveForward, boolean sneak) {
    MC_CLASSSA movementInput;
    (movementInput = new MC_CLASSSA()).MC_FIELDOA = moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSSA()).MC_FIELDOA = moveForward;
    movementInput.MC_FIELDPA = moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSSA()).MC_FIELDOA = moveForward;
    movementInput.MC_FIELDPA = -moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSSA()).MC_FIELDOA = -moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSSA()).MC_FIELDOA = -moveForward;
    movementInput.MC_FIELDPA = moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSSA()).MC_FIELDOA = -moveForward;
    movementInput.MC_FIELDPA = -moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSSA()).MC_FIELDPA = moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSSA()).MC_FIELDPA = -moveForward;
    movementInput.MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput);
    MC_CLASSSA movementInput2;
    (movementInput2 = new MC_CLASSSA()).MC_FIELDaC = sneak;
    fastArrayList.matchesObject(movementInput2);
  }
}

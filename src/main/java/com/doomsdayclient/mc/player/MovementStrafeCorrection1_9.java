package com.doomsdayclient.mc.player;

import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;

public class MovementStrafeCorrection1_9 extends MovementStrafeCorrection {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();

  @Override
  public void applyFastArrayList(FastArrayList fastArrayList, float moveForward, boolean sneak) {
    MC_CLASSHA movementInput;
    (movementInput = new MC_CLASSHA()).MC_FIELDFA = moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSHA()).MC_FIELDFA = moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDGA = moveForward;
    movementInput.MC_FIELDOA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSHA()).MC_FIELDFA = moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDGA = -moveForward;
    movementInput.MC_FIELDQA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSHA()).MC_FIELDFA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSHA()).MC_FIELDFA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDGA = moveForward;
    movementInput.MC_FIELDOA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSHA()).MC_FIELDFA = -moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDGA = -moveForward;
    movementInput.MC_FIELDQA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSHA()).MC_FIELDGA = moveForward;
    movementInput.MC_FIELDOA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    (movementInput = new MC_CLASSHA()).MC_FIELDGA = -moveForward;
    movementInput.MC_FIELDQA = true;
    movementInput.MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput);
    MC_CLASSHA movementInput2;
    (movementInput2 = new MC_CLASSHA()).MC_FIELDSA = sneak;
    fastArrayList.matchesObject(movementInput2);
  }
}

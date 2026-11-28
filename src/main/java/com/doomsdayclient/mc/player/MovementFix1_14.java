package com.doomsdayclient.mc.player;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;

public class MovementFix1_14 extends MovementFixAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private FastArrayList fastArrayList = new FastArrayList();

  public MovementFix1_14() {
    this.applyFastArrayList(this.fastArrayList, 1.0F, false);
    this.applyFastArrayList(this.fastArrayList, 0.3F, true);
    this.applyFastArrayList(this.fastArrayList, 0.3F, false);
  }

  public void applyFastArrayList(
      FastArrayList fastArrayList2, float moveForward, boolean sneaking) {
    MC_CLASSJA movementInput;
    (movementInput = new MC_CLASSJA()).MC_FIELDIA = moveForward;
    movementInput.MC_FIELDJA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSJA()).MC_FIELDIA = moveForward;
    movementInput.MC_FIELDJA = true;
    movementInput.MC_FIELDHA = moveForward;
    movementInput.MC_FIELDLA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSJA()).MC_FIELDIA = moveForward;
    movementInput.MC_FIELDJA = true;
    movementInput.MC_FIELDHA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSJA()).MC_FIELDIA = -moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSJA()).MC_FIELDIA = -moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDHA = moveForward;
    movementInput.MC_FIELDLA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSJA()).MC_FIELDIA = -moveForward;
    movementInput.MC_FIELDJA = true;
    movementInput.MC_FIELDHA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSJA()).MC_FIELDHA = moveForward;
    movementInput.MC_FIELDLA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSJA()).MC_FIELDHA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput);
    MC_CLASSJA movementInput2;
    (movementInput2 = new MC_CLASSJA()).MC_FIELDQA = sneaking;
    fastArrayList2.matchesObject(movementInput2);
  }

  @Override
  public void applyObject(Object movementInput, Object movementInput2, float floatValue) {
    MC_CLASSJA movementInput3 = (MC_CLASSJA) movementInput;
    MC_CLASSJA movementInput4 = (MC_CLASSJA) movementInput2;
    double positiveInfinity = Double.POSITIVE_INFINITY;
    MC_CLASSJA movementInput5 = null;
    float moveForward = 0.0F;
    if (movementInput3.MC_FIELDIA != 0.0F) {
      moveForward = movementInput3.MC_FIELDIA;
    } else if (movementInput3.MC_FIELDHA != 0.0F) {
      moveForward = movementInput3.MC_FIELDHA;
    }

    if (moveForward < 0.0F) {
      moveForward = -moveForward;
    }

    float rotationPitch = this.mcAA.MC_FIELDFA.MC_FIELDyA;
    float rotationYaw = this.mcAA.MC_FIELDFA.MC_FIELDXA;
    Vec3d vec3d =
        super.moduleManager.movementInputFactory.createVec3d(
            movementInput3, rotationYaw, rotationPitch);

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MC_CLASSJA movementInput6;
      if ((movementInput6 = (MC_CLASSJA) this.fastArrayList.getObject(index)).MC_FIELDQA
          == movementInput3.MC_FIELDQA) {
        movementInput6.MC_FIELDOA = movementInput3.MC_FIELDOA;
        float rotationPitch2 = this.mcAA.MC_FIELDFA.MC_FIELDyA;
        Vec3d vec3d2 =
            super.moduleManager.movementInputFactory.createVec3d(
                movementInput6, floatValue, rotationPitch2);
        double doubleValue;
        if ((doubleValue = vec3d.getDouble(vec3d2)) <= positiveInfinity) {
          float moveForward2 = 0.0F;
          if (movementInput6.MC_FIELDIA != 0.0F) {
            moveForward2 = movementInput6.MC_FIELDIA;
          } else if (movementInput6.MC_FIELDHA != 0.0F) {
            moveForward2 = movementInput6.MC_FIELDHA;
          }

          if (moveForward2 < 0.0F) {
            moveForward2 = -moveForward2;
          }

          if (moveForward == moveForward2) {
            positiveInfinity = doubleValue;
            movementInput5 = movementInput6;
          }
        }

        movementInput6.MC_FIELDOA = false;
      }
    }

    if (movementInput5 != null
        && (movementInput4.MC_FIELDIA != movementInput5.MC_FIELDIA
            || movementInput4.MC_FIELDHA != movementInput5.MC_FIELDHA)) {
      movementInput4.MC_FIELDIA = movementInput5.MC_FIELDIA;
      movementInput4.MC_FIELDHA = movementInput5.MC_FIELDHA;
      movementInput4.MC_FIELDJA = movementInput5.MC_FIELDJA;
      movementInput4.MC_FIELDKA = movementInput5.MC_FIELDKA;
      movementInput4.MC_FIELDLA = movementInput5.MC_FIELDLA;
      movementInput4.MC_FIELDMA = movementInput5.MC_FIELDMA;
    }
  }
}

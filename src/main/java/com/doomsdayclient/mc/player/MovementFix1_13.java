package com.doomsdayclient.mc.player;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;

public class MovementFix1_13 extends MovementFixAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private FastArrayList fastArrayList = new FastArrayList();

  public MovementFix1_13() {
    this.applyFastArrayList(this.fastArrayList, 1.0F, false);
    this.applyFastArrayList(this.fastArrayList, 0.3F, true);
    this.applyFastArrayList(this.fastArrayList, 0.3F, false);
  }

  public void applyFastArrayList(FastArrayList fastArrayList2, float moveForward, boolean sneak) {
    MC_CLASSCA movementInput;
    (movementInput = new MC_CLASSCA()).MC_FIELDDA = moveForward;
    movementInput.MC_FIELDGA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSCA()).MC_FIELDDA = moveForward;
    movementInput.MC_FIELDGA = true;
    movementInput.MC_FIELDCA = moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSCA()).MC_FIELDDA = moveForward;
    movementInput.MC_FIELDGA = true;
    movementInput.MC_FIELDCA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSCA()).MC_FIELDDA = -moveForward;
    movementInput.MC_FIELDIA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSCA()).MC_FIELDDA = -moveForward;
    movementInput.MC_FIELDIA = true;
    movementInput.MC_FIELDCA = moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSCA()).MC_FIELDDA = -moveForward;
    movementInput.MC_FIELDGA = true;
    movementInput.MC_FIELDCA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSCA()).MC_FIELDCA = moveForward;
    movementInput.MC_FIELDKA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    (movementInput = new MC_CLASSCA()).MC_FIELDCA = -moveForward;
    movementInput.MC_FIELDMA = true;
    movementInput.MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput);
    MC_CLASSCA movementInput2;
    (movementInput2 = new MC_CLASSCA()).MC_FIELDQA = sneak;
    fastArrayList2.matchesObject(movementInput2);
  }

  @Override
  public void applyObject(Object movementInput, Object movementInput2, float floatValue) {
    MC_CLASSCA movementInput3 = (MC_CLASSCA) movementInput;
    MC_CLASSCA movementInput4 = (MC_CLASSCA) movementInput2;
    double positiveInfinity = Double.POSITIVE_INFINITY;
    MC_CLASSCA movementInput5 = null;
    float moveForward = 0.0F;
    if (movementInput3.MC_FIELDDA != 0.0F) {
      moveForward = movementInput3.MC_FIELDDA;
    } else if (movementInput3.MC_FIELDCA != 0.0F) {
      moveForward = movementInput3.MC_FIELDCA;
    }

    if (moveForward < 0.0F) {
      moveForward = -moveForward;
    }

    float rotationPitch = this.mcAA.MC_FIELDAA.MC_FIELD5A;
    float rotationYaw = this.mcAA.MC_FIELDAA.MC_FIELDVA;
    Vec3d vec3d =
        super.moduleManager.movementInputFactory.createVec3d(
            movementInput3, rotationYaw, rotationPitch);

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MC_CLASSCA movementInput6;
      if ((movementInput6 = (MC_CLASSCA) this.fastArrayList.getObject(index)).MC_FIELDQA
          == movementInput3.MC_FIELDQA) {
        movementInput6.MC_FIELDOA = movementInput3.MC_FIELDOA;
        float rotationPitch2 = this.mcAA.MC_FIELDAA.MC_FIELD5A;
        Vec3d vec3d2 =
            super.moduleManager.movementInputFactory.createVec3d(
                movementInput6, floatValue, rotationPitch2);
        double doubleValue;
        if ((doubleValue = vec3d.getDouble(vec3d2)) <= positiveInfinity) {
          float moveForward2 = 0.0F;
          if (movementInput6.MC_FIELDDA != 0.0F) {
            moveForward2 = movementInput6.MC_FIELDDA;
          } else if (movementInput6.MC_FIELDCA != 0.0F) {
            moveForward2 = movementInput6.MC_FIELDCA;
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
        && (movementInput4.MC_FIELDDA != movementInput5.MC_FIELDDA
            || movementInput4.MC_FIELDCA != movementInput5.MC_FIELDCA)) {
      movementInput4.MC_FIELDDA = movementInput5.MC_FIELDDA;
      movementInput4.MC_FIELDCA = movementInput5.MC_FIELDCA;
      movementInput4.MC_FIELDGA = movementInput5.MC_FIELDGA;
      movementInput4.MC_FIELDIA = movementInput5.MC_FIELDIA;
      movementInput4.MC_FIELDKA = movementInput5.MC_FIELDKA;
      movementInput4.MC_FIELDMA = movementInput5.MC_FIELDMA;
    }
  }
}

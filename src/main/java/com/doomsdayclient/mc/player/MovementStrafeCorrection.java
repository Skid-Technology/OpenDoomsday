package com.doomsdayclient.mc.player;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;

public abstract class MovementStrafeCorrection extends MovementFixAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private FastArrayList fastArrayList = new FastArrayList();

  public MovementStrafeCorrection() {
    this.applyFastArrayList(this.fastArrayList, 1.0F, false);
    this.applyFastArrayList(this.fastArrayList, 0.3F, true);
  }

  public abstract void applyFastArrayList(
      FastArrayList fastArrayList2, float floatValue, boolean flag);

  @Override
  public void applyObject(Object movementInput, Object movementInput2, float floatValue) {
    MC_CLASSHA movementInput3 = (MC_CLASSHA) movementInput;
    MC_CLASSHA movementInput4 = (MC_CLASSHA) movementInput2;
    float rotationPitch = this.mcAA.MC_FIELDDA.MC_FIELDrA;
    float rotationYaw = this.mcAA.MC_FIELDDA.MC_FIELDHA;
    Vec3d vec3d =
        super.moduleManager.movementInputFactory.createVec3d(
            movementInput3, rotationYaw, rotationPitch);
    double positiveInfinity = Double.POSITIVE_INFINITY;
    MC_CLASSHA movementInput5 = null;
    float moveForward = 0.0F;
    if (movementInput3.MC_FIELDFA != 0.0F) {
      moveForward = movementInput3.MC_FIELDFA;
    } else if (movementInput3.MC_FIELDGA != 0.0F) {
      moveForward = movementInput3.MC_FIELDGA;
    }

    if (moveForward < 0.0F) {
      moveForward = -moveForward;
    }

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MC_CLASSHA movementInput6;
      if ((movementInput6 = (MC_CLASSHA) this.fastArrayList.getObject(index)).MC_FIELDSA
          == movementInput3.MC_FIELDSA) {
        movementInput6.MC_FIELDRA = movementInput3.MC_FIELDRA;
        float rotationPitch2 = this.mcAA.MC_FIELDDA.MC_FIELDrA;
        Vec3d vec3d2 =
            super.moduleManager.movementInputFactory.createVec3d(
                movementInput6, floatValue, rotationPitch2);
        double doubleValue;
        if ((doubleValue = vec3d.getDouble(vec3d2)) <= positiveInfinity) {
          float moveForward2 = 0.0F;
          if (movementInput6.MC_FIELDFA != 0.0F) {
            moveForward2 = movementInput6.MC_FIELDFA;
          } else if (movementInput6.MC_FIELDGA != 0.0F) {
            moveForward2 = movementInput6.MC_FIELDGA;
          }

          if (moveForward2 < 0.0F) {
            moveForward2 = -moveForward2;
          }

          if (moveForward == moveForward2) {
            positiveInfinity = doubleValue;
            movementInput5 = movementInput6;
          }
        }

        movementInput6.MC_FIELDRA = false;
      }
    }

    if (movementInput5 != null
        && (movementInput4.MC_FIELDFA != movementInput5.MC_FIELDFA
            || movementInput4.MC_FIELDGA != movementInput5.MC_FIELDGA)) {
      movementInput4.MC_FIELDFA = movementInput5.MC_FIELDFA;
      movementInput4.MC_FIELDGA = movementInput5.MC_FIELDGA;
    }
  }
}

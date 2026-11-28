package com.doomsdayclient.mc.player;

import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSuG;

public class MovementFix1_21_2 extends MovementFixAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private FastArrayList fastArrayList = new FastArrayList();

  public MovementFix1_21_2() {
    this.applyFastArrayList(this.fastArrayList, 1.0F, false);
    this.applyFastArrayList(this.fastArrayList, 0.3F, true);
    this.applyFastArrayList(this.fastArrayList, 0.3F, false);
  }

  public void applyFastArrayList(FastArrayList fastArrayList2, float floatValue, boolean flag) {
    MC_CLASSoB clientInput;
    MC_CLASSoB clientInput2 = clientInput = new MC_CLASSoB();
    float floatValue2 = 0.0F;
    MC_CLASSoB clientInput3 = clientInput2;
    ClientWorldEntitiesAccess.updateObject(clientInput3, floatValue, floatValue2);
    clientInput.MC_FIELDFG = new MC_CLASSuG(true, false, false, false, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    MC_CLASSoB clientInput4 = clientInput = new MC_CLASSoB();
    ClientWorldEntitiesAccess.updateObject(clientInput4, floatValue, floatValue);
    clientInput.MC_FIELDFG = new MC_CLASSuG(true, false, true, false, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    clientInput2 = clientInput = new MC_CLASSoB();
    float floatValue3 = -floatValue;
    MC_CLASSoB clientInput5 = clientInput2;
    ClientWorldEntitiesAccess.updateObject(clientInput5, floatValue, floatValue3);
    clientInput.MC_FIELDFG = new MC_CLASSuG(true, false, false, true, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    clientInput2 = clientInput = new MC_CLASSoB();
    float floatValue4 = -floatValue;
    float floatValue5 = 0.0F;
    MC_CLASSoB clientInput6 = clientInput2;
    ClientWorldEntitiesAccess.updateObject(clientInput6, floatValue4, floatValue5);
    clientInput.MC_FIELDFG = new MC_CLASSuG(false, true, false, false, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    clientInput2 = clientInput = new MC_CLASSoB();
    float floatValue6 = -floatValue;
    MC_CLASSoB clientInput7 = clientInput2;
    ClientWorldEntitiesAccess.updateObject(clientInput7, floatValue6, floatValue);
    clientInput.MC_FIELDFG = new MC_CLASSuG(false, true, true, false, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    clientInput2 = clientInput = new MC_CLASSoB();
    float floatValue7;
    float floatValue8 = floatValue7 = -floatValue;
    MC_CLASSoB clientInput8 = clientInput2;
    ClientWorldEntitiesAccess.updateObject(clientInput8, floatValue8, floatValue7);
    clientInput.MC_FIELDFG = new MC_CLASSuG(false, true, false, true, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    clientInput2 = clientInput = new MC_CLASSoB();
    float floatValue9 = 0.0F;
    MC_CLASSoB clientInput9 = clientInput2;
    ClientWorldEntitiesAccess.updateObject(clientInput9, floatValue9, floatValue);
    clientInput.MC_FIELDFG = new MC_CLASSuG(false, false, true, false, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    clientInput2 = clientInput = new MC_CLASSoB();
    float floatValue10 = -floatValue;
    float floatValue11 = 0.0F;
    ClientWorldEntitiesAccess.updateObject(clientInput2, floatValue11, floatValue10);
    clientInput.MC_FIELDFG = new MC_CLASSuG(false, false, false, true, false, flag, false);
    fastArrayList2.matchesObject(clientInput);
    MC_CLASSoB clientInput10;
    (clientInput10 = new MC_CLASSoB()).MC_FIELDFG =
        new MC_CLASSuG(false, false, false, false, false, flag, false);
    fastArrayList2.matchesObject(clientInput10);
  }

  @Override
  public void applyObject(Object clientInput, Object clientInput2, float floatValue) {
    MC_CLASSoB clientInput3 = (MC_CLASSoB) clientInput;
    MC_CLASSoB clientInput4 = (MC_CLASSoB) clientInput2;
    MovementInputFactory movementInputFactory = super.moduleManager.movementInputFactory;
    float xRot = this.mcAA.MC_FIELDWA.MC_METHODgB();
    float yRot = this.mcAA.MC_FIELDWA.MC_METHODfB();
    Vec3d vec3d = movementInputFactory.createVec3d(clientInput3, yRot, xRot);
    MC_CLASSoB clientInput5 = null;
    MC_CLASSoB clientInput6 = null;
    float floatValue2 = 0.0F;
    if (ClientWorldEntitiesAccess.fromObject(clientInput3) != 0.0F) {
      floatValue2 = ClientWorldEntitiesAccess.fromObject(clientInput3);
    } else if (ClientWorldEntitiesAccess.parseFloat(clientInput3) != 0.0F) {
      floatValue2 = ClientWorldEntitiesAccess.parseFloat(clientInput3);
    }

    if (floatValue2 < 0.0F) {
      floatValue2 = -floatValue2;
    }

    double positiveInfinity = Double.POSITIVE_INFINITY;
    double positiveInfinity2 = Double.POSITIVE_INFINITY;
    Vec3d vec3d2 = null;

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MC_CLASSoB clientInput7;
      if ((clientInput7 = (MC_CLASSoB) this.fastArrayList.getObject(index)).MC_FIELDFG.MC_METHODaM()
          == clientInput3.MC_FIELDFG.MC_METHODaM()) {
        MC_CLASSuG keyPresses = clientInput7.MC_FIELDFG;
        clientInput7.MC_FIELDFG =
            new MC_CLASSuG(
                keyPresses.MC_METHODbM(),
                keyPresses.MC_METHODcM(),
                keyPresses.MC_METHODdM(),
                keyPresses.MC_METHODeM(),
                clientInput3.MC_FIELDFG.MC_METHODfM(),
                keyPresses.MC_METHODaM(),
                keyPresses.MC_METHODgM());
        movementInputFactory = super.moduleManager.movementInputFactory;
        float xRot2 = this.mcAA.MC_FIELDWA.MC_METHODgB();
        Vec3d vec3d3 = movementInputFactory.createVec3d(clientInput7, floatValue, xRot2);
        double doubleValue;
        if ((doubleValue = vec3d.getDouble(vec3d3)) <= positiveInfinity) {
          float floatValue3 = 0.0F;
          if (ClientWorldEntitiesAccess.fromObject(clientInput7) != 0.0F) {
            floatValue3 = ClientWorldEntitiesAccess.fromObject(clientInput7);
          } else if (ClientWorldEntitiesAccess.parseFloat(clientInput7) != 0.0F) {
            floatValue3 = ClientWorldEntitiesAccess.parseFloat(clientInput7);
          }

          if (floatValue3 < 0.0F) {
            floatValue3 = -floatValue3;
          }

          if (floatValue2 == floatValue3) {
            if (positiveInfinity < positiveInfinity2) {
              positiveInfinity2 = positiveInfinity;
              clientInput6 = clientInput5;
            }

            positiveInfinity = doubleValue;
            clientInput5 = clientInput7;
            vec3d2 = vec3d3;
          }
        }

        clientInput7.MC_FIELDFG = keyPresses;
      }
    }

    if (enabled) {
      double difference = this.mcAA.MC_FIELDWA.MC_METHODvD() - vec3d2.x;
      double difference2 = this.mcAA.MC_FIELDWA.MC_METHODxD() - vec3d2.z;
      double doubleValue2 =
          MathHelper.getDouble7(difference * difference + difference2 * difference2);
      double doubleValue3;
      if (!Double.isNaN(
              doubleValue3 =
                  super.moduleManager
                      .blockStateAdapter
                      .getBlockRayResult(this.mcAA.MC_FIELDWA)
                      .getDouble())
          && doubleValue3 > 0.25
          && doubleValue3 < 0.27
          && doubleValue2 > 0.234
          && doubleValue2 < 0.247) {
        clientInput5 = clientInput6;
      }
    }

    if (clientInput5 != null
        && (ClientWorldEntitiesAccess.fromObject(clientInput4)
                != ClientWorldEntitiesAccess.fromObject(clientInput5)
            || ClientWorldEntitiesAccess.parseFloat(clientInput4)
                != ClientWorldEntitiesAccess.parseFloat(clientInput5))) {
      float floatValue4 = ClientWorldEntitiesAccess.parseFloat(clientInput5);
      float floatValue5 = ClientWorldEntitiesAccess.fromObject(clientInput5);
      ClientWorldEntitiesAccess.updateObject(clientInput4, floatValue5, floatValue4);
      MC_CLASSuG keyPresses2 = clientInput5.MC_FIELDFG;
      clientInput4.MC_FIELDFG =
          new MC_CLASSuG(
              keyPresses2.MC_METHODbM(),
              keyPresses2.MC_METHODcM(),
              keyPresses2.MC_METHODdM(),
              keyPresses2.MC_METHODeM(),
              clientInput4.MC_FIELDFG.MC_METHODfM(),
              keyPresses2.MC_METHODaM(),
              clientInput4.MC_FIELDFG.MC_METHODgM());
    }
  }
}

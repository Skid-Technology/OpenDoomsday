package com.doomsdayclient.mc.player;

import com.doomsdayclient.mc.block.BlockRayResult;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSLA;

public class MovementFix1_17 extends MovementFixAdapter {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  private final FastArrayList fastArrayList = new FastArrayList();

  public MovementFix1_17() {
    this.applyFastArrayList(this.fastArrayList, 1.0F, false);
    this.applyFastArrayList(this.fastArrayList, 0.3F, true);
    this.applyFastArrayList(this.fastArrayList, 0.3F, false);
  }

  public void applyFastArrayList(
      FastArrayList fastArrayList2, float forwardImpulse, boolean shiftKeyDown) {
    MC_CLASSAB input;
    (input = new MC_CLASSAB()).MC_FIELDvA = forwardImpulse;
    input.MC_FIELDwA = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    (input = new MC_CLASSAB()).MC_FIELDvA = forwardImpulse;
    input.MC_FIELDwA = true;
    input.MC_FIELDyA = forwardImpulse;
    input.MC_FIELDzA = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    (input = new MC_CLASSAB()).MC_FIELDvA = forwardImpulse;
    input.MC_FIELDwA = true;
    input.MC_FIELDyA = -forwardImpulse;
    input.MC_FIELD1A = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    (input = new MC_CLASSAB()).MC_FIELDvA = -forwardImpulse;
    input.MC_FIELD2A = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    (input = new MC_CLASSAB()).MC_FIELDvA = -forwardImpulse;
    input.MC_FIELD2A = true;
    input.MC_FIELDyA = forwardImpulse;
    input.MC_FIELDzA = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    (input = new MC_CLASSAB()).MC_FIELDvA = -forwardImpulse;
    input.MC_FIELDwA = true;
    input.MC_FIELDyA = -forwardImpulse;
    input.MC_FIELD1A = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    (input = new MC_CLASSAB()).MC_FIELDyA = forwardImpulse;
    input.MC_FIELDzA = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    (input = new MC_CLASSAB()).MC_FIELDyA = -forwardImpulse;
    input.MC_FIELD1A = true;
    input.MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input);
    MC_CLASSAB input2;
    (input2 = new MC_CLASSAB()).MC_FIELDxA = shiftKeyDown;
    fastArrayList2.matchesObject(input2);
  }

  @Override
  public void applyObject(Object minecraftValue3, Object minecraftValue22, float floatValue) {
    if (super.moduleManager.movementInputFactory != null) {
      MC_CLASSAB minecraftValue = (MC_CLASSAB) minecraftValue3;
      MC_CLASSAB minecraftValue2 = (MC_CLASSAB) minecraftValue22;
      MovementInputFactory movementInputFactory = super.moduleManager.movementInputFactory;
      float xRot = this.mcLA.MC_FIELDLA.MC_METHODCB();
      float yRot = this.mcLA.MC_FIELDLA.MC_METHODBB();
      Vec3d vec3d = movementInputFactory.createVec3d(minecraftValue, yRot, xRot);
      MC_CLASSAB input = null;
      MC_CLASSAB input2 = null;
      float forwardImpulse = 0.0F;
      if (minecraftValue.MC_FIELDvA != 0.0F) {
        forwardImpulse = minecraftValue.MC_FIELDvA;
      } else if (minecraftValue.MC_FIELDyA != 0.0F) {
        forwardImpulse = minecraftValue.MC_FIELDyA;
      }

      if (forwardImpulse < 0.0F) {
        forwardImpulse = -forwardImpulse;
      }

      double positiveInfinity = Double.POSITIVE_INFINITY;
      double positiveInfinity2 = Double.POSITIVE_INFINITY;
      Vec3d vec3d2 = null;

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        MC_CLASSAB input3;
        if ((input3 = (MC_CLASSAB) this.fastArrayList.getObject(index)).MC_FIELDxA
            == minecraftValue.MC_FIELDxA) {
          input3.MC_FIELD3A = minecraftValue.MC_FIELD3A;
          movementInputFactory = super.moduleManager.movementInputFactory;
          float xRot2 = this.mcLA.MC_FIELDLA.MC_METHODCB();
          Vec3d vec3d3 = movementInputFactory.createVec3d(input3, floatValue, xRot2);
          double doubleValue;
          if ((doubleValue = vec3d.getDouble(vec3d3)) <= positiveInfinity) {
            float forwardImpulse2 = 0.0F;
            if (input3.MC_FIELDvA != 0.0F) {
              forwardImpulse2 = input3.MC_FIELDvA;
            } else if (input3.MC_FIELDyA != 0.0F) {
              forwardImpulse2 = input3.MC_FIELDyA;
            }

            if (forwardImpulse2 < 0.0F) {
              forwardImpulse2 = -forwardImpulse2;
            }

            if (forwardImpulse == forwardImpulse2) {
              if (positiveInfinity < positiveInfinity2) {
                positiveInfinity2 = positiveInfinity;
                input2 = input;
              }

              positiveInfinity = doubleValue;
              input = input3;
              vec3d2 = vec3d3;
            }
          }

          input3.MC_FIELD3A = false;
        }
      }

      if (enabled) {
        double difference = this.mcLA.MC_FIELDLA.MC_METHODSC() - vec3d2.x;
        double difference2 = this.mcLA.MC_FIELDLA.MC_METHODTC() - vec3d2.z;
        double doubleValue2 =
            MathHelper.getDouble7(difference * difference + difference2 * difference2);
        double doubleValue3;
        BlockRayResult blockRayResult;
        if ((blockRayResult =
                    super.moduleManager.blockStateAdapter.getBlockRayResult(this.mcLA.MC_FIELDLA))
                != null
            && !Double.isNaN(doubleValue3 = blockRayResult.getDouble())
            && doubleValue3 > 0.25
            && doubleValue3 < 0.27
            && doubleValue2 > 0.234
            && doubleValue2 < 0.247) {
          input = input2;
        }
      }

      if (input != null
          && (minecraftValue2.MC_FIELDvA != input.MC_FIELDvA
              || minecraftValue2.MC_FIELDyA != input.MC_FIELDyA)) {
        minecraftValue2.MC_FIELDvA = input.MC_FIELDvA;
        minecraftValue2.MC_FIELDyA = input.MC_FIELDyA;
        minecraftValue2.MC_FIELDwA = input.MC_FIELDwA;
        minecraftValue2.MC_FIELD2A = input.MC_FIELD2A;
        minecraftValue2.MC_FIELDzA = input.MC_FIELDzA;
        minecraftValue2.MC_FIELD1A = input.MC_FIELD1A;
        minecraftValue2.MC_FIELDxA = input.MC_FIELDxA;
      }
    }
  }
}

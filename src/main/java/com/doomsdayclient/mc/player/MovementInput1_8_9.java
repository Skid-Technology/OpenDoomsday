package com.doomsdayclient.mc.player;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSUB;

public class MovementInput1_8_9 extends MovementInputFactory {
  public MC_CLASSIA mcIA;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MovementInput1_21_1 movementInput1_21_1;
  public boolean enabled;

  @Override
  public Vec3d createVec3d(Object value, float floatValue, float floatValue2) {
    return this.computeVec3d(value, floatValue, floatValue2, 1);
  }

  @Override
  public boolean matchesObject(
      Object movementInput2, float floatValue, float floatValue2, int count, Vec3d vec3d) {
    if (this.mcAA.MC_FIELDEA == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      try {
        if (this.mcIA != this.mcAA.MC_FIELDEA) {
          this.mcIA = this.mcAA.MC_FIELDEA;
          this.movementInput1_21_1 =
              new MovementInput1_21_1(
                  this.mcAA, this.mcAA.MC_FIELDFA.MC_METHODjD(), super.moduleManager);
        }

        MC_CLASSSA movementInput = (MC_CLASSSA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDFA.MC_FIELDNA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.combatStateAdapter.memberAccessorBase27.writeObject(
              this.movementInput1_21_1, 0);
        }

        this.movementInput1_21_1.index =
            super.moduleManager.combatStateAdapter.memberAccessorBase28.readInt(
                this.mcAA.MC_FIELDFA);
        this.movementInput1_21_1.applyMcSA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_21_1.tick();
        }

        vec3d.x = this.movementInput1_21_1.MC_FIELD1A;
        vec3d.y = this.movementInput1_21_1.MC_FIELD3A;
        vec3d.z = this.movementInput1_21_1.MC_FIELD5A;
        return this.movementInput1_21_1.MC_FIELDAD;
      } catch (Throwable exception) {
        if (!this.enabled) {
          super.moduleManager.doomsDay.terminal.setProtectedCharSeque(
              new ProtectedStringBuilder()
                  .appendString(exception.getMessage())
                  .appendChar(' ')
                  .appendObject(exception));
          ClientLog.applyThrowable(exception);
        }

        this.enabled = true;
        double x = this.mcAA.MC_FIELDFA.MC_FIELDcC;
        double y = this.mcAA.MC_FIELDFA.MC_FIELDdC;
        double z = this.mcAA.MC_FIELDFA.MC_FIELDeC;
        double difference = this.mcAA.MC_FIELDFA.MC_FIELDcC - this.mcAA.MC_FIELDFA.MC_FIELDsC;
        double difference2 = this.mcAA.MC_FIELDFA.MC_FIELDdC - this.mcAA.MC_FIELDFA.MC_FIELDuC;
        double difference3 = this.mcAA.MC_FIELDFA.MC_FIELDeC - this.mcAA.MC_FIELDFA.MC_FIELDwC;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference3 * difference3))
            > 0.3) {
          difference = difference / doubleValue * 0.3;
          difference3 = difference3 / doubleValue * 0.3;
        }

        x += difference;
        z += difference3;
        y += MC_CLASSUB.MC_METHOD2E(difference2, -0.43, 0.43);
        vec3d.x = x;
        vec3d.y = y;
        vec3d.z = z;
        return this.mcAA.MC_FIELDFA.MC_FIELDLA;
      }
    }
  }

  @Override
  public Vec3d createVec3d(Object movementInput2, float floatValue, float floatValue2, int count) {
    if (this.mcAA.MC_FIELDEA == null) {
      return null;
    } else {
      try {
        if (this.mcIA != this.mcAA.MC_FIELDEA) {
          this.mcIA = this.mcAA.MC_FIELDEA;
          this.movementInput1_21_1 =
              new MovementInput1_21_1(
                  this.mcAA, this.mcAA.MC_FIELDFA.MC_METHODjD(), super.moduleManager);
        }

        MC_CLASSSA movementInput = (MC_CLASSSA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDFA.MC_FIELDNA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.combatStateAdapter.memberAccessorBase27.writeObject(
              this.movementInput1_21_1, 0);
        }

        this.movementInput1_21_1.index =
            super.moduleManager.combatStateAdapter.memberAccessorBase28.readInt(
                this.mcAA.MC_FIELDFA);
        this.movementInput1_21_1.applyMcSA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_21_1.execute();
          this.movementInput1_21_1.tick();
        }

        return new Vec3d(
            this.movementInput1_21_1.MC_FIELD9C,
            this.movementInput1_21_1.MC_FIELD0C,
            this.movementInput1_21_1.MC_FIELD$C);
      } catch (Throwable exception) {
        if (!this.enabled) {
          super.moduleManager.doomsDay.terminal.setProtectedCharSeque(
              new ProtectedStringBuilder()
                  .appendString(exception.getMessage())
                  .appendChar(' ')
                  .appendObject(exception));
          ClientLog.applyThrowable(exception);
        }

        this.enabled = true;
        return null;
      }
    }
  }
}

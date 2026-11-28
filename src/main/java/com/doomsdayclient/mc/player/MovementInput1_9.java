package com.doomsdayclient.mc.player;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRA;

public class MovementInput1_9 extends MovementInputFactory {
  public MC_CLASSPA mcPA;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MovementInput1_20 movementInput1_20;
  public boolean enabled;

  @Override
  public boolean matchesObject(
      Object movementInput2, float floatValue, float floatValue2, int count, Vec3d vec3d) {
    if (this.mcAA.MC_FIELDlA == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      try {
        if (this.mcPA != this.mcAA.MC_FIELDlA) {
          this.mcPA = this.mcAA.MC_FIELDlA;
          this.movementInput1_20 =
              new MovementInput1_20(
                  this.mcAA, this.mcAA.MC_FIELDDA.MC_METHODeC(), super.moduleManager);
        }

        MC_CLASSHA movementInput = (MC_CLASSHA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.combatStateAdapter.memberAccessorBase27.writeObject(
              this.movementInput1_20, 0);
        }

        this.movementInput1_20.index =
            super.moduleManager.combatStateAdapter.memberAccessorBase28.readInt(
                this.mcAA.MC_FIELDDA);
        this.movementInput1_20.applyMcHA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_20.tick();
        }

        vec3d.x = this.movementInput1_20.MC_FIELDFD;
        vec3d.y = this.movementInput1_20.MC_FIELDGD;
        vec3d.z = this.movementInput1_20.MC_FIELDHD;
        return this.movementInput1_20.MC_FIELD3G;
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
        double x = this.mcAA.MC_FIELDDA.MC_FIELDoA;
        double y = this.mcAA.MC_FIELDDA.MC_FIELDpA;
        double z = this.mcAA.MC_FIELDDA.MC_FIELDqA;
        double difference = this.mcAA.MC_FIELDDA.MC_FIELDoA - this.mcAA.MC_FIELDDA.MC_FIELD6B;
        double difference2 = this.mcAA.MC_FIELDDA.MC_FIELDpA - this.mcAA.MC_FIELDDA.MC_FIELD5B;
        double difference3 = this.mcAA.MC_FIELDDA.MC_FIELDqA - this.mcAA.MC_FIELDDA.MC_FIELD7B;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference3 * difference3))
            > 0.3) {
          difference = difference / doubleValue * 0.3;
          difference3 = difference3 / doubleValue * 0.3;
        }

        x += difference;
        z += difference3;
        y += MC_CLASSRA.MC_METHOD9I(difference2, -0.43, 0.43);
        vec3d.x = x;
        vec3d.y = y;
        vec3d.z = z;
        return this.mcAA.MC_FIELDDA.MC_FIELD3A;
      }
    }
  }

  @Override
  public Vec3d createVec3d(Object value, float floatValue, float floatValue2) {
    return this.computeVec3d(value, floatValue, floatValue2, 1);
  }

  @Override
  public Vec3d createVec3d(Object movementInput2, float floatValue, float floatValue2, int count) {
    if (this.mcAA.MC_FIELDlA == null) {
      return null;
    } else {
      try {
        if (this.mcPA != this.mcAA.MC_FIELDlA) {
          this.mcPA = this.mcAA.MC_FIELDlA;
          this.movementInput1_20 =
              new MovementInput1_20(
                  this.mcAA, this.mcAA.MC_FIELDDA.MC_METHODeC(), super.moduleManager);
        }

        MC_CLASSHA movementInput = (MC_CLASSHA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDDA.MC_FIELDEA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.combatStateAdapter.memberAccessorBase27.writeObject(
              this.movementInput1_20, 0);
        }

        this.movementInput1_20.index =
            super.moduleManager.combatStateAdapter.memberAccessorBase28.readInt(
                this.mcAA.MC_FIELDDA);
        this.movementInput1_20.applyMcHA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_20.execute();
          this.movementInput1_20.tick();
        }

        return new Vec3d(
            this.movementInput1_20.MC_FIELDxG,
            this.movementInput1_20.MC_FIELDyG,
            this.movementInput1_20.MC_FIELDzG);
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

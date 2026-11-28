package com.doomsdayclient.mc.player;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSjA;

public class MovementInputAdapter1_13 extends MovementInputFactory {
  public MC_CLASSjA mcjA;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MovementInput1_8 movementInput1_8;
  public boolean enabled;

  @Override
  public boolean matchesObject(
      Object movementInput2, float floatValue, float floatValue2, int count, Vec3d vec3d) {
    if (this.mcAA.MC_FIELDjA == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      try {
        if (this.mcjA != this.mcAA.MC_FIELDjA) {
          this.mcjA = this.mcAA.MC_FIELDjA;
          this.movementInput1_8 =
              new MovementInput1_8(
                  this.mcAA, this.mcAA.MC_FIELDAA.MC_METHODmC(), super.moduleManager);
        }

        MC_CLASSCA movementInput = (MC_CLASSCA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.movementStateAdapter.memberAccessorBase22.writeObject(
              this.movementInput1_8, 0);
        }

        this.movementInput1_8.index =
            super.moduleManager.movementStateAdapter.memberAccessorBase23.readInt(
                this.mcAA.MC_FIELDAA);
        this.movementInput1_8.applyMcCA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_8.tick();
        }

        vec3d.x = this.movementInput1_8.MC_FIELDHD;
        vec3d.y = this.movementInput1_8.MC_FIELDID;
        vec3d.z = this.movementInput1_8.MC_FIELDJD;
        return this.movementInput1_8.MC_FIELDTH;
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
        double x = this.mcAA.MC_FIELDAA.MC_FIELD2A;
        double y = this.mcAA.MC_FIELDAA.MC_FIELD3A;
        double z = this.mcAA.MC_FIELDAA.MC_FIELD4A;
        double difference = this.mcAA.MC_FIELDAA.MC_FIELD2A - this.mcAA.MC_FIELDAA.MC_FIELD3B;
        double difference2 = this.mcAA.MC_FIELDAA.MC_FIELD3A - this.mcAA.MC_FIELDAA.MC_FIELD2B;
        double difference3 = this.mcAA.MC_FIELDAA.MC_FIELD4A - this.mcAA.MC_FIELDAA.MC_FIELD4B;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference3 * difference3))
            > 0.3) {
          difference = difference / doubleValue * 0.3;
          difference3 = difference3 / doubleValue * 0.3;
        }

        x += difference;
        z += difference3;
        y += MC_CLASSgB.MC_METHODsJ(difference2, -0.43, 0.43);
        vec3d.x = x;
        vec3d.y = y;
        vec3d.z = z;
        return this.mcAA.MC_FIELDAA.MC_FIELDrA;
      }
    }
  }

  @Override
  public Vec3d createVec3d(Object value, float floatValue, float floatValue2) {
    return this.computeVec3d(value, floatValue, floatValue2, 1);
  }

  @Override
  public Vec3d createVec3d(Object movementInput2, float floatValue, float floatValue2, int count) {
    if (this.mcAA.MC_FIELDjA == null) {
      return null;
    } else {
      try {
        if (this.mcjA != this.mcAA.MC_FIELDjA) {
          this.mcjA = this.mcAA.MC_FIELDjA;
          this.movementInput1_8 =
              new MovementInput1_8(
                  this.mcAA, this.mcAA.MC_FIELDAA.MC_METHODmC(), super.moduleManager);
        }

        MC_CLASSCA movementInput = (MC_CLASSCA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDAA.MC_FIELDBA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.movementStateAdapter.memberAccessorBase22.writeObject(
              this.movementInput1_8, 0);
        }

        this.movementInput1_8.index =
            super.moduleManager.movementStateAdapter.memberAccessorBase23.readInt(
                this.mcAA.MC_FIELDAA);
        this.movementInput1_8.applyMcCA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_8.execute();
          this.movementInput1_8.tick();
        }

        return new Vec3d(
            this.movementInput1_8.MC_FIELDOH,
            this.movementInput1_8.MC_FIELDPH,
            this.movementInput1_8.MC_FIELDQH);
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

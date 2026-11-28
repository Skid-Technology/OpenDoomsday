package com.doomsdayclient.mc.player;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSwA;

public class MovementInput1_14 extends MovementInputFactory {
  public MC_CLASSgA mcgA;
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
  public MovementInput1_13 movementInput1_13;
  public boolean enabled;

  @Override
  public Vec3d createVec3d(Object movementInput2, float floatValue, float floatValue2, int count) {
    if (this.mcCA.MC_FIELDRA == null) {
      return null;
    } else {
      try {
        if (this.mcgA != this.mcCA.MC_FIELDRA) {
          this.mcgA = this.mcCA.MC_FIELDRA;
          this.movementInput1_13 =
              new MovementInput1_13(
                  this.mcCA, this.mcCA.MC_FIELDDA.MC_METHOD1E(), super.moduleManager);
        }

        MC_CLASSeA movementInput = (MC_CLASSeA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcCA.MC_FIELDDA.MC_FIELDHC;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.worldStateAdapter.memberAccessorBase60.writeObject(
              this.movementInput1_13, 0);
        }

        this.movementInput1_13.index =
            super.moduleManager.worldStateAdapter.memberAccessorBase61.readInt(
                this.mcCA.MC_FIELDDA);
        this.movementInput1_13.applyMceA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_13.execute();
          this.movementInput1_13.tick();
        }

        MC_CLASSwA motion = this.movementInput1_13.MC_METHODtE();
        return new Vec3d(motion.MC_FIELDaA, motion.MC_FIELDbA, motion.MC_FIELDcA);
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

  @Override
  public Vec3d createVec3d(Object value, float floatValue, float floatValue2) {
    return this.computeVec3d(value, floatValue, floatValue2, 1);
  }

  @Override
  public boolean matchesObject(
      Object movementInput2, float floatValue, float floatValue2, int count, Vec3d vec3d) {
    if (this.mcCA.MC_FIELDRA == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      try {
        if (this.mcgA != this.mcCA.MC_FIELDRA) {
          this.mcgA = this.mcCA.MC_FIELDRA;
          this.movementInput1_13 =
              new MovementInput1_13(
                  this.mcCA, this.mcCA.MC_FIELDDA.MC_METHOD1E(), super.moduleManager);
        }

        MC_CLASSeA movementInput = (MC_CLASSeA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcCA.MC_FIELDDA.MC_FIELDHC;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.worldStateAdapter.memberAccessorBase60.writeObject(
              this.movementInput1_13, 0);
        }

        this.movementInput1_13.index =
            super.moduleManager.worldStateAdapter.memberAccessorBase61.readInt(
                this.mcCA.MC_FIELDDA);
        this.movementInput1_13.applyMceA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_13.tick();
        }

        MC_CLASSwA positionVec = this.movementInput1_13.MC_METHODPC();
        vec3d.x = positionVec.MC_FIELDaA;
        vec3d.y = positionVec.MC_FIELDbA;
        vec3d.z = positionVec.MC_FIELDcA;
        return this.movementInput1_13.MC_FIELDiC;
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
        double x = this.mcCA.MC_FIELDDA.MC_FIELDdA;
        double y = this.mcCA.MC_FIELDDA.MC_FIELDeA;
        double z = this.mcCA.MC_FIELDDA.MC_FIELDfA;
        double difference = this.mcCA.MC_FIELDDA.MC_FIELDdA - this.mcCA.MC_FIELDDA.MC_FIELDVC;
        double difference2 = this.mcCA.MC_FIELDDA.MC_FIELDeA - this.mcCA.MC_FIELDDA.MC_FIELDXC;
        double difference3 = this.mcCA.MC_FIELDDA.MC_FIELDfA - this.mcCA.MC_FIELDDA.MC_FIELDZC;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference3 * difference3))
            > 0.3) {
          difference = difference / doubleValue * 0.3;
          difference3 = difference3 / doubleValue * 0.3;
        }

        x += difference;
        z += difference3;
        y += MC_CLASSQB.MC_METHODfG(difference2, -0.43, 0.43);
        vec3d.x = x;
        vec3d.y = y;
        vec3d.z = z;
        return this.mcCA.MC_FIELDDA.MC_FIELDEA;
      }
    }
  }
}

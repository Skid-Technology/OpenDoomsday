package com.doomsdayclient.mc.player;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSzA;

public class MovementInput1_15 extends MovementInputFactory {
  public MC_CLASSWA mcWA;
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();
  public MovementInput1_16 movementInput1_16;
  public boolean enabled;

  @Override
  public Vec3d createVec3d(Object movementInput2, float floatValue, float floatValue2, int count) {
    if (this.mcHA.MC_FIELDEA == null) {
      return null;
    } else {
      try {
        if (this.mcWA != this.mcHA.MC_FIELDEA) {
          this.mcWA = this.mcHA.MC_FIELDEA;
          this.movementInput1_16 =
              new MovementInput1_16(
                  this.mcHA, this.mcHA.MC_FIELDCA.MC_METHODJC(), super.moduleManager);
        }

        MC_CLASSuA movementInput = (MC_CLASSuA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcHA.MC_FIELDCA.MC_FIELDUB;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.worldStateAdapter.memberAccessorBase60.writeObject(
              this.movementInput1_16, 0);
        }

        this.movementInput1_16.index =
            super.moduleManager.worldStateAdapter.memberAccessorBase61.readInt(
                this.mcHA.MC_FIELDCA);
        this.movementInput1_16.applyMcuA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_16.execute();
          this.movementInput1_16.tick();
        }

        MC_CLASSzA motion = this.movementInput1_16.MC_METHODBC();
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
    if (this.mcHA.MC_FIELDEA == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      try {
        if (this.mcWA != this.mcHA.MC_FIELDEA) {
          this.mcWA = this.mcHA.MC_FIELDEA;
          this.movementInput1_16 =
              new MovementInput1_16(
                  this.mcHA, this.mcHA.MC_FIELDCA.MC_METHODJC(), super.moduleManager);
        }

        MC_CLASSuA movementInput = (MC_CLASSuA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcHA.MC_FIELDCA.MC_FIELDUB;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.worldStateAdapter.memberAccessorBase60.writeObject(
              this.movementInput1_16, 0);
        }

        this.movementInput1_16.index =
            super.moduleManager.worldStateAdapter.memberAccessorBase61.readInt(
                this.mcHA.MC_FIELDCA);
        this.movementInput1_16.applyMcuA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_16.tick();
        }

        MC_CLASSzA positionVec = this.movementInput1_16.MC_METHODKC();
        vec3d.x = positionVec.MC_FIELDaA;
        vec3d.y = positionVec.MC_FIELDbA;
        vec3d.z = positionVec.MC_FIELDcA;
        return this.movementInput1_16.MC_FIELDxA;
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
        MC_CLASSzA positionVec2;
        double x = (positionVec2 = this.mcHA.MC_FIELDCA.MC_METHODeB()).MC_FIELDaA;
        double y = positionVec2.MC_FIELDbA;
        double z = positionVec2.MC_FIELDcA;
        double difference = positionVec2.MC_FIELDaA - this.mcHA.MC_FIELDCA.MC_FIELDjA;
        double difference2 = positionVec2.MC_FIELDbA - this.mcHA.MC_FIELDCA.MC_FIELDlA;
        double difference3 = positionVec2.MC_FIELDcA - this.mcHA.MC_FIELDCA.MC_FIELDnA;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference3 * difference3))
            > 0.3) {
          difference = difference / doubleValue * 0.3;
          difference3 = difference3 / doubleValue * 0.3;
        }

        x += difference;
        z += difference3;
        y += MC_CLASS8A.MC_METHOD5C(difference2, -0.43, 0.43);
        vec3d.x = x;
        vec3d.y = y;
        vec3d.z = z;
        return this.mcHA.MC_FIELDCA.MC_FIELDDA;
      }
    }
  }
}

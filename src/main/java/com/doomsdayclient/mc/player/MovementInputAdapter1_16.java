package com.doomsdayclient.mc.player;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSmA;

public class MovementInputAdapter1_16 extends MovementInputFactory {
  public MC_CLASSmA mcmA;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MovementInput1_19 movementInput1_19;
  public boolean enabled;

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
        if (this.mcmA != this.mcAA.MC_FIELDjA) {
          this.mcmA = this.mcAA.MC_FIELDjA;
          this.movementInput1_19 =
              new MovementInput1_19(
                  this.mcAA, this.mcAA.MC_FIELDFA.MC_METHODwC(), super.moduleManager);
          this.movementInput1_19.worldStateAdapter = super.moduleManager.worldStateAdapter;
        }

        MC_CLASSJA movementInput = (MC_CLASSJA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.worldStateAdapter.memberAccessorBase60.writeObject(
              this.movementInput1_19, 0);
        }

        this.movementInput1_19.index =
            super.moduleManager.worldStateAdapter.memberAccessorBase61.readInt(
                this.mcAA.MC_FIELDFA);
        this.movementInput1_19.applyMcJA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_19.execute();
          this.movementInput1_19.updateMcJA(movementInput, floatValue, floatValue2);
        }

        MC_CLASSMA motion = this.movementInput1_19.MC_METHODnL();
        return new Vec3d(motion.MC_FIELDSA, motion.MC_FIELDTA, motion.MC_FIELDUA);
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
  public boolean matchesObject(
      Object movementInput2, float floatValue, float floatValue2, int count, Vec3d vec3d) {
    if (this.mcAA.MC_FIELDjA == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      try {
        if (this.mcmA != this.mcAA.MC_FIELDjA) {
          this.mcmA = this.mcAA.MC_FIELDjA;
          this.movementInput1_19 =
              new MovementInput1_19(
                  this.mcAA, this.mcAA.MC_FIELDFA.MC_METHODwC(), super.moduleManager);
          this.movementInput1_19.worldStateAdapter = super.moduleManager.worldStateAdapter;
        }

        MC_CLASSJA movementInput = (MC_CLASSJA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcAA.MC_FIELDFA.MC_FIELDGA;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.worldStateAdapter.memberAccessorBase60.writeObject(
              this.movementInput1_19, 0);
        }

        this.movementInput1_19.index =
            super.moduleManager.worldStateAdapter.memberAccessorBase61.readInt(
                this.mcAA.MC_FIELDFA);
        this.movementInput1_19.applyMcJA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_19.updateMcJA(movementInput, floatValue, floatValue2);
        }

        MC_CLASSMA positionVec = this.movementInput1_19.MC_METHODyE();
        vec3d.x = positionVec.MC_FIELDSA;
        vec3d.y = positionVec.MC_FIELDTA;
        vec3d.z = positionVec.MC_FIELDUA;
        return this.movementInput1_19.MC_METHODxR();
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
        MC_CLASSMA positionVec2;
        double x = (positionVec2 = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDSA;
        double y = positionVec2.MC_FIELDTA;
        double z = positionVec2.MC_FIELDUA;
        double difference = positionVec2.MC_FIELDSA - this.mcAA.MC_FIELDFA.MC_FIELD0B;
        double difference2 = positionVec2.MC_FIELDTA - this.mcAA.MC_FIELDFA.MC_FIELD9B;
        double difference3 = positionVec2.MC_FIELDUA - this.mcAA.MC_FIELDFA.MC_FIELD$B;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference3 * difference3))
            > 0.3) {
          difference = difference / doubleValue * 0.3;
          difference3 = difference3 / doubleValue * 0.3;
        }

        x += difference;
        z += difference3;
        y += MC_CLASSkB.MC_METHOD6L(difference2, -0.43, 0.43);
        vec3d.x = x;
        vec3d.y = y;
        vec3d.z = z;
        return this.mcAA.MC_FIELDFA.MC_METHODEB();
      }
    }
  }
}

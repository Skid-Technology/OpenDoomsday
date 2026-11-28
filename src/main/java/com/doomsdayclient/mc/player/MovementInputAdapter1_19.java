package com.doomsdayclient.mc.player;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSpA;

public class MovementInputAdapter1_19 extends MovementInputFactory {
  public MC_CLASSZB mcZB;
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public MovementInput1_21_4 movementInput1_21_4;
  public boolean enabled;

  @Override
  public Vec3d createVec3d(Object value, float floatValue, float floatValue2) {
    return this.computeVec3d(value, floatValue, floatValue2, 1);
  }

  @Override
  public boolean matchesObject(
      Object movementInput2, float floatValue, float floatValue2, int count, Vec3d vec3d) {
    if (this.mcQA.MC_FIELDSB == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      try {
        if (this.mcZB != this.mcQA.MC_FIELDSB) {
          this.mcZB = this.mcQA.MC_FIELDSB;
          MovementInput1_21_4.minecraftGameBridge =
              super.moduleManager.minecraftBridge.minecraftGameBridge;
          MovementInput1_21_4.clientSessionStateAdapter =
              super.moduleManager.clientSessionStateAdapter;
          this.movementInput1_21_4 =
              new MovementInput1_21_4(
                  this.mcQA, this.mcQA.MC_FIELDVB.MC_METHODCA(), super.moduleManager);
        }

        MC_CLASSMA movementInput = (MC_CLASSMA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcQA.MC_FIELDVB.MC_FIELDMC;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.clientSessionStateAdapter.memberAccessorBase31.writeObject(
              this.movementInput1_21_4, 0);
        }

        this.movementInput1_21_4.index =
            super.moduleManager.clientSessionStateAdapter.memberAccessorBase32.readInt(
                this.mcQA.MC_FIELDVB);
        this.movementInput1_21_4.applyMcMA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_21_4.tick();
        }

        MC_CLASSZA position = this.movementInput1_21_4.MC_METHODsD();
        vec3d.x = position.MC_FIELDNA;
        vec3d.y = position.MC_FIELDOA;
        vec3d.z = position.MC_FIELDPA;
        return this.movementInput1_21_4.MC_METHODrG();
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
        MC_CLASSZA position2;
        double x = (position2 = this.mcQA.MC_FIELDVB.MC_METHOD2C()).MC_FIELDNA;
        double y = position2.MC_FIELDOA;
        double z = position2.MC_FIELDPA;
        double difference = position2.MC_FIELDNA - this.mcQA.MC_FIELDVB.MC_FIELDbB;
        double difference2 = position2.MC_FIELDOA - this.mcQA.MC_FIELDVB.MC_FIELDdB;
        double difference3 = position2.MC_FIELDPA - this.mcQA.MC_FIELDVB.MC_FIELDfB;
        double doubleValue;
        if ((doubleValue =
                MathHelper.getDouble7(difference * difference + difference3 * difference3))
            > 0.3) {
          difference = difference / doubleValue * 0.3;
          difference3 = difference3 / doubleValue * 0.3;
        }

        x += difference;
        z += difference3;
        y += MC_CLASSpA.MC_METHODqF(difference2, -0.43, 0.43);
        vec3d.x = x;
        vec3d.y = y;
        vec3d.z = z;
        return this.mcQA.MC_FIELDVB.MC_METHOD9C();
      }
    }
  }

  @Override
  public Vec3d createVec3d(Object movementInput2, float floatValue, float floatValue2, int count) {
    if (this.mcQA.MC_FIELDSB == null) {
      return null;
    } else {
      try {
        if (this.mcZB != this.mcQA.MC_FIELDSB) {
          this.mcZB = this.mcQA.MC_FIELDSB;
          MovementInput1_21_4.minecraftGameBridge =
              super.moduleManager.minecraftBridge.minecraftGameBridge;
          MovementInput1_21_4.clientSessionStateAdapter =
              super.moduleManager.clientSessionStateAdapter;
          this.movementInput1_21_4 =
              new MovementInput1_21_4(
                  this.mcQA, this.mcQA.MC_FIELDVB.MC_METHODCA(), super.moduleManager);
        }

        MC_CLASSMA movementInput = (MC_CLASSMA) movementInput2;
        if (movementInput == null) {
          movementInput = this.mcQA.MC_FIELDVB.MC_FIELDMC;
        }

        if (super.moduleManager.noJumpDelay != null
            && super.moduleManager.noJumpDelay.initialized) {
          super.moduleManager.clientSessionStateAdapter.memberAccessorBase31.writeObject(
              this.movementInput1_21_4, 0);
        }

        this.movementInput1_21_4.index =
            super.moduleManager.clientSessionStateAdapter.memberAccessorBase32.readInt(
                this.mcQA.MC_FIELDVB);
        this.movementInput1_21_4.applyMcMA(movementInput, floatValue, floatValue2);

        for (int index = 0; index < count; index++) {
          this.movementInput1_21_4.execute();
          this.movementInput1_21_4.tick();
        }

        MC_CLASSZA deltaMovement = this.movementInput1_21_4.MC_METHOD9D();
        return new Vec3d(
            deltaMovement.MC_FIELDNA, deltaMovement.MC_FIELDOA, deltaMovement.MC_FIELDPA);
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

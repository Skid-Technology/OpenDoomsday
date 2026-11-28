package com.doomsdayclient.mc.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSqA;

public class MovementInput1_17 extends MovementInputFactory {
  public MC_CLASSqA mcqA;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MovementInputAdapter movementInputAdapter;
  public boolean enabled;
  public static MinecraftGameBridge minecraftGameBridge;
  public static ClientSessionStateAdapter clientSessionStateAdapter;

  private MovementInputAdapter getMovementInputAdapt() {
    MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return (MovementInputAdapter) Reflector.getObject(MovementInput1_21_5.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (MovementInputAdapter) Reflector.getObject(MovementInput1_21_6.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
      return (MovementInputAdapter) Reflector.getObject(MovementInput1_21_8.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
      return (MovementInputAdapter) Reflector.getObject(MovementInput1_21_9.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_11)) {
      return (MovementInputAdapter) Reflector.getObject(MovementInput26_1.class);
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_1, MinecraftVersion.V26_3)
          ? (MovementInputAdapter) Reflector.getObject(MovementInputAdapter26_1.class)
          : null;
    }
  }

  @Override
  public boolean matchesObject(
      Object input, float floatValue, float floatValue2, int count, Vec3d vec3d) {
    if (this.mcAA.MC_FIELDiB == null) {
      vec3d.x = Double.NaN;
      return false;
    } else {
      if (super.moduleManager.minecraftBridge.minecraftGameBridge != null
          && super.moduleManager.clientSessionStateAdapter != null) {
        try {
          if (this.mcqA != this.mcAA.MC_FIELDiB) {
            this.mcqA = this.mcAA.MC_FIELDiB;
            minecraftGameBridge = super.moduleManager.minecraftBridge.minecraftGameBridge;
            clientSessionStateAdapter = super.moduleManager.clientSessionStateAdapter;
            this.movementInputAdapter = this.getMovementInputAdapt();
            this.movementInputAdapter.setModuleManager(super.moduleManager);
          }

          if (input == null) {
            input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
          }

          if (super.moduleManager.noJumpDelay != null
              && super.moduleManager.noJumpDelay.initialized) {
            super.moduleManager.clientSessionStateAdapter.memberAccessorBase31.writeObject(
                this.movementInputAdapter, 0);
          }

          this.movementInputAdapter.setIndex(
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase32.readInt(
                  this.mcAA.MC_FIELDWA));
          this.movementInputAdapter.applyObject(input, floatValue, floatValue2);

          for (int index = 0; index < count; index++) {
            this.movementInputAdapter.tick();
          }

          MC_CLASSDA vec3 = (MC_CLASSDA) this.movementInputAdapter.readObject();
          vec3d.x = vec3.MC_FIELDlA;
          vec3d.y = vec3.MC_FIELDmA;
          vec3d.z = vec3.MC_FIELDnA;
          return ((MC_CLASSVA) this.movementInputAdapter).MC_METHODcF();
        } catch (Throwable exception) {
          if (!this.enabled) {
            super.moduleManager.doomsDay.terminal.setProtectedCharSeque(
                new ProtectedStringBuilder()
                    .appendString(exception.getMessage())
                    .appendChar(' ')
                    .appendObject(exception));
            ClientLog.applyThrowable(exception);
            this.enabled = true;
          }
        }
      }

      MC_CLASSDA position;
      double x = (position = this.mcAA.MC_FIELDWA.MC_METHODxB()).MC_FIELDlA;
      double y = position.MC_FIELDmA;
      double z = position.MC_FIELDnA;
      double difference = position.MC_FIELDlA - this.mcAA.MC_FIELDWA.MC_FIELDxC;
      double difference2 = position.MC_FIELDmA - this.mcAA.MC_FIELDWA.MC_FIELDcC;
      double difference3 = position.MC_FIELDnA - this.mcAA.MC_FIELDWA.MC_FIELDyC;
      double doubleValue;
      if ((doubleValue = MathHelper.getDouble7(difference * difference + difference3 * difference3))
          > 0.3) {
        difference = difference / doubleValue * 0.3;
        difference3 = difference3 / doubleValue * 0.3;
      }

      x += difference;
      z += difference3;
      y += MC_CLASSBD.MC_METHODvB(difference2, -0.43, 0.43);
      vec3d.x = x;
      vec3d.y = y;
      vec3d.z = z;
      return this.mcAA.MC_FIELDWA.MC_METHOD7D();
    }
  }

  @Override
  public Vec3d createVec3d(Object value, float floatValue, float floatValue2) {
    return this.computeVec3d(value, floatValue, floatValue2, 1);
  }

  @Override
  public Vec3d createVec3d(Object input, float floatValue, float floatValue2, int count) {
    if (this.mcAA.MC_FIELDiB == null) {
      return null;
    } else {
      if (super.moduleManager.minecraftBridge.minecraftGameBridge != null
          && super.moduleManager.clientSessionStateAdapter != null) {
        try {
          if (this.mcqA != this.mcAA.MC_FIELDiB) {
            this.mcqA = this.mcAA.MC_FIELDiB;
            minecraftGameBridge = super.moduleManager.minecraftBridge.minecraftGameBridge;
            clientSessionStateAdapter = super.moduleManager.clientSessionStateAdapter;
            this.movementInputAdapter = this.getMovementInputAdapt();
            this.movementInputAdapter.setModuleManager(super.moduleManager);
          }

          if (input == null) {
            input = this.mcAA.MC_FIELDWA.MC_FIELDmB;
          }

          if (super.moduleManager.noJumpDelay != null
              && super.moduleManager.noJumpDelay.initialized) {
            super.moduleManager.clientSessionStateAdapter.memberAccessorBase31.writeObject(
                this.movementInputAdapter, 0);
          }

          this.movementInputAdapter.setIndex(
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase32.readInt(
                  this.mcAA.MC_FIELDWA));
          this.movementInputAdapter.applyObject(input, floatValue, floatValue2);

          for (int index = 0; index < count; index++) {
            this.movementInputAdapter.execute();
            this.movementInputAdapter.tick();
          }

          MC_CLASSDA vec3 = (MC_CLASSDA) this.movementInputAdapter.getObject();
          return new Vec3d(vec3.MC_FIELDlA, vec3.MC_FIELDmA, vec3.MC_FIELDnA);
        } catch (Throwable exception) {
          if (!this.enabled) {
            super.moduleManager.doomsDay.terminal.setProtectedCharSeque(
                new ProtectedStringBuilder()
                    .appendString(exception.getMessage())
                    .appendChar(' ')
                    .appendObject(exception));
            ClientLog.applyThrowable(exception);
            this.enabled = true;
          }
        }
      }

      return null;
    }
  }
}

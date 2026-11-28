package com.doomsdayclient.mc.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class MovementInputFactory {
  public ModuleManager moduleManager;

  public static MovementInputFactory getMovementInputFacto(ModuleManager moduleManager2) {
    MovementInputFactory movementInputFacto = null;
    MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        movementInputFacto = (MovementInputFactory) Reflector.getObject(MovementInput1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        movementInputFacto = (MovementInputFactory) Reflector.getObject(MovementInput1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        movementInputFacto =
            (MovementInputFactory) Reflector.getObject(MovementInputAdapter1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        movementInputFacto = (MovementInputFactory) Reflector.getObject(MovementInput1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        movementInputFacto = (MovementInputFactory) Reflector.getObject(MovementInput1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        movementInputFacto =
            (MovementInputFactory) Reflector.getObject(MovementInputAdapter1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_19_2)) {
        movementInputFacto =
            (MovementInputFactory) Reflector.getObject(MovementInputAdapter1_19.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        movementInputFacto = (MovementInputFactory) Reflector.getObject(MovementInput1_17.class);
      }

      movementInputFacto.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MovementInputFactory.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return movementInputFacto;
  }

  public abstract Vec3d createVec3d(
      Object value, float floatValue, float floatValue2, int intValue);

  public abstract Vec3d createVec3d(Object value, float floatValue, float floatValue2);

  public final Vec3d computeVec3d(Object value, float floatValue, float floatValue2, int intValue) {
    Vec3d vec3d = new Vec3d();
    this.matchesObject(value, floatValue, floatValue2, intValue, vec3d);
    return vec3d;
  }

  public final boolean matchesObject(
      Object value, float floatValue, float floatValue2, Vec3d vec3d) {
    return this.matchesObject(value, floatValue, floatValue2, 1, vec3d);
  }

  public abstract boolean matchesObject(
      Object value, float floatValue, float floatValue2, int intValue, Vec3d vec3d);
}

package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class AttackInteractionHandler extends VersionedAccessor {
  public static AttackInteractionHandler getAttackInteractionH(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (AttackInteractionHandler) Reflector.getObject(AttackInteraction1_8.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        return (AttackInteractionHandler) Reflector.getObject(AttackInteraction1_13.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (AttackInteractionHandler) Reflector.getObject(AttackInteraction1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        return (AttackInteractionHandler) Reflector.getObject(AttackInteraction1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (AttackInteractionHandler) Reflector.getObject(AttackInteraction1_16.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        return (AttackInteractionHandler) Reflector.getObject(AttackInteraction1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V26_3)) {
        return (AttackInteractionHandler) Reflector.getObject(AttackInteraction1_18.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AttackInteractionHandler.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object createObject(Object value, Object value2);

  public abstract Object computeObject(Object value, Object value2);

  public abstract boolean matchesObject(Object value, Object value2);

  public abstract Object findObject(Object value, Object value2);
}

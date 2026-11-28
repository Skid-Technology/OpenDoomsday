package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class AttackCooldownCalculator extends VersionedAccessor {
  public static AttackCooldownCalculator getAttackCooldownCalc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        return (AttackCooldownCalculator) Reflector.getObject(AttackCooldownCalculator1_8_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_9)) {
        return (AttackCooldownCalculator) Reflector.getObject(AttackCooldownCalculator1_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9_2, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (AttackCooldownCalculator) Reflector.getObject(AttackCooldownCalculator1_9_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AttackCooldownCalculator.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract float getFloat(Object value);

  public abstract boolean matchesObject(Object value);

  public abstract boolean supportsObject(Object value);

  public abstract boolean containsObject(Object value);

  public abstract boolean checkObject(Object value);

  public abstract boolean isValidObject(Object value);
}

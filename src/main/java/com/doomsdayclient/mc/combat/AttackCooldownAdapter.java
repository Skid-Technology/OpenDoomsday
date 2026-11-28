package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.math.MathHelper;

public abstract class AttackCooldownAdapter {
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public static final int SIZE = 2;
  public ModuleManager moduleManager;
  public int index;

  public static AttackCooldownAdapter getAttackCooldownAdap(ModuleManager moduleManager2) {
    AttackCooldownAdapter attackCooldownAdap = null;
    MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        attackCooldownAdap = (AttackCooldownAdapter) Reflector.getObject(AttackCooldown1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        attackCooldownAdap = (AttackCooldownAdapter) Reflector.getObject(AttackCooldown1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        attackCooldownAdap = (AttackCooldownAdapter) Reflector.getObject(AttackCooldown1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        attackCooldownAdap = (AttackCooldownAdapter) Reflector.getObject(AttackCooldown1_17.class);
      }

      attackCooldownAdap.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AttackCooldownAdapter.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return attackCooldownAdap;
  }

  public abstract boolean isActive();

  public abstract boolean isValid();

  public boolean isReady() {
    return (!(this.isActive()));
  }

  public double getDouble() {
    double floatValue = this.moduleManager.minecraftBridge.minecraftGameBridge.getDouble();
    if (this.index == 0) {
      float floatValue2;
      float floatValue3 = floatValue2 = (float) floatValue * 0.6F + 0.2F;
      return floatValue3 * floatValue3 * floatValue2 * 8.0F;
    } else {
      double sum = floatValue * 0.6F + 0.2F;
      double product = sum * sum * sum;
      return this.isValid() ? product : product * 8.0;
    }
  }

  public double readDouble() {
    return !this.isReady() ? 0.15 : this.getDouble() * 0.15;
  }

  public float createFloat(float floatValue, long floatValue2) {
    double floatValue3 = this.getDouble();
    if (this.index == 0) {
      float product = (float) floatValue2 * (float) floatValue3;
      return (float) (floatValue + product * 0.15);
    } else {
      double product2 = floatValue2 * floatValue3;
      return this.index == 1
          ? (float) (floatValue + product2 * 0.15)
          : floatValue + (float) product2 * 0.15F;
    }
  }

  public float createFloat(float floatValue, float floatValue2) {
    if (!this.isReady()) {
      return floatValue2;
    } else {
      long longValue = MathHelper.getLong((floatValue2 - floatValue) / this.readDouble());
      return this.createFloat(floatValue, longValue);
    }
  }

  public float computeFloat(float floatValue, float floatValue2) {
    float floatValue3 = floatValue2;
    if (this.isReady()) {
      long longValue = MathHelper.getLong((floatValue2 - floatValue) / this.readDouble());
      floatValue3 = this.createFloat(floatValue, longValue);
    }

    if (floatValue3 < -90.0F) {
      return -90.0F;
    } else {
      return floatValue3 > 90.0F ? 90.0F : floatValue3;
    }
  }
}

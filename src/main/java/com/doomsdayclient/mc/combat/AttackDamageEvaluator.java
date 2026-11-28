package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public class AttackDamageEvaluator {
  public ModuleManager moduleManager;
  public MinecraftBridge minecraftBridge;

  public static AttackDamageEvaluator getAttackDamageEvalua(ModuleManager moduleManager2) {
    AttackDamageEvaluator attackDamageEvalua = null;
    MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        attackDamageEvalua =
            (AttackDamageEvaluator) Reflector.getObject(AttackDamageEvaluator1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        attackDamageEvalua =
            (AttackDamageEvaluator) Reflector.getObject(AttackDamageEvaluator1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, minecraftVersion, MinecraftVersion.V1_13_2)) {
        attackDamageEvalua =
            (AttackDamageEvaluator) Reflector.getObject(AttackDamageEvaluator1_13_1.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        attackDamageEvalua =
            (AttackDamageEvaluator) Reflector.getObject(AttackDamageEvaluator1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        attackDamageEvalua =
            (AttackDamageEvaluator) Reflector.getObject(AttackDamageEvaluator1_17.class);
      }

      if (attackDamageEvalua == null) {
        attackDamageEvalua = new AttackDamageEvaluator();
      }

      attackDamageEvalua.minecraftBridge = moduleManager2.minecraftBridge;
      attackDamageEvalua.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AttackDamageEvaluator.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return attackDamageEvalua;
  }

  public double getDouble() {
    return this.createDouble(true, true);
  }

  public double createDouble(boolean flag, boolean flag2) {
    return 0.0;
  }

  public double createDouble(Object value, boolean flag) {
    return 0.0;
  }

  public double getDouble(Object value) {
    return 1.0;
  }

  public double fromObject(Object value) {
    return 1.0;
  }

  public double findDouble(Object value) {
    return 1.0;
  }

  public double parseDouble(Object value) {
    return this.getDouble(value) * this.findDouble(value);
  }
}

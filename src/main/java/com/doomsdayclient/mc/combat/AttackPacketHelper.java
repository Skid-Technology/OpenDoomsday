package com.doomsdayclient.mc.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class AttackPacketHelper {
  public ModuleManager moduleManager;

  public abstract void execute();

  public static AttackPacketHelper getAttackPacketHelper(ModuleManager moduleManager2) {
    AttackPacketHelper attackPacketHelper = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        attackPacketHelper =
            (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        attackPacketHelper = (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        attackPacketHelper = (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        attackPacketHelper = (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        attackPacketHelper = (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        attackPacketHelper = (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        attackPacketHelper = (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_1)) {
        attackPacketHelper = (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_18.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18_2, minecraftVersion, MinecraftVersion.V26_3)) {
        attackPacketHelper =
            (AttackPacketHelper) Reflector.getObject(AttackPacketHelper1_18_2.class);
      }

      attackPacketHelper.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AttackPacketHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return attackPacketHelper;
  }

  public void tick() {
    try {
      if (this.moduleManager.waterWalk != null && this.moduleManager.waterWalk.initialized) {
        this.moduleManager.waterWalk.execute16();
      }
    } catch (Throwable exception) {
      this.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
          this.moduleManager.waterWalk, exception);
    }

    try {
      if (this.moduleManager.scaffold != null && this.moduleManager.scaffold.initialized) {
        this.moduleManager.scaffold.execute16();
        return;
      }
    } catch (Throwable exception2) {
      this.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
          this.moduleManager.scaffold, exception2);
    }
  }
}

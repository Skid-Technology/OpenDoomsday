package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.velocity.VelocityMode1_13;
import com.doomsdayclient.module.combat.velocity.VelocityMode1_14;
import com.doomsdayclient.module.combat.velocity.VelocityMode1_17;
import com.doomsdayclient.module.combat.velocity.VelocityMode1_21_2;
import com.doomsdayclient.module.combat.velocity.VelocityMode1_8;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class Velocity extends ClientModule {
  public final FloatSetting velocity;
  public final FloatSetting vertical;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Velocity getVelocity(ModuleManager moduleManager2) {
    return new Velocity(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Velocity moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Velocity) createObject(VelocityMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Velocity) createObject(VelocityMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Velocity) createObject(VelocityMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (Velocity) createObject(VelocityMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Velocity) createObject(VelocityMode1_21_2.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Velocity.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Velocity(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_VELOCITY, (byte) 3);
    FloatSetting velocity2;
    (velocity2 = this.getFloatSetting(StringTable.STR_HORIZONTAL).appendFloat(0.0F)).z = 0.0F;
    velocity2.width = 200.0F;
    velocity2.active = true;
    this.velocity = velocity2;
    FloatSetting vertical2;
    (vertical2 = this.getFloatSetting(StringTable.STR_VERTICAL).appendFloat(0.0F)).z = 0.0F;
    vertical2.width = 200.0F;
    vertical2.active = true;
    this.vertical = vertical2;
  }

  public Velocity(Velocity velocity2) {
    super(velocity2);
    FloatSetting velocity3;
    (velocity3 = this.getFloatSetting(StringTable.STR_HORIZONTAL).appendFloat(0.0F)).z = 0.0F;
    velocity3.width = 200.0F;
    velocity3.active = true;
    this.velocity = velocity3;
    FloatSetting vertical2;
    (vertical2 = this.getFloatSetting(StringTable.STR_VERTICAL).appendFloat(0.0F)).z = 0.0F;
    vertical2.width = 200.0F;
    vertical2.active = true;
    this.vertical = vertical2;
  }
}

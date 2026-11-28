package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.speed.SpeedMode1_8;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Speed extends ClientModule {
  public final ModeSetting speed2;

  public static Speed getSpeed(ModuleManager moduleManager2) {
    return new Speed(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8, MinecraftVersion.V1_12_2));
  }

  public Speed(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SPEED, (byte) 2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_MINIONGROUND, StringTable.STR_SETBACK};

    modeSetting2.protectedStrings = protectedStrings2;
    this.speed2 = modeSetting2.appendInt(0);
  }

  public Speed(Speed speed3) {
    super(speed3);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_MINIONGROUND, StringTable.STR_SETBACK};

    modeSetting2.protectedStrings = protectedStrings2;
    this.speed2 = modeSetting2.appendInt(0);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Speed moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Speed) createObject(SpeedMode1_8.class, this);
      } else if (!minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Speed.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  @Override
  public void setObject(Object object) {
    Speed speed3;
    if ((speed3 = this.append()) != null) {
      speed3.setObject(object);
    }
  }

  @Override
  public void applyObject(Object value) {
    Speed speed3;
    if ((speed3 = this.append()) != null) {
      speed3.applyObject(value);
    }
  }

  public void setObject7(Object object7) {
    Speed speed3;
    if ((speed3 = this.append()) != null) {
      speed3.setObject7(object7);
    }
  }

  public Speed append() {
    return (Speed) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

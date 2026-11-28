package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.nofall.NoFallMode1_13;
import com.doomsdayclient.module.movement.nofall.NoFallMode1_14;
import com.doomsdayclient.module.movement.nofall.NoFallMode1_17;
import com.doomsdayclient.module.movement.nofall.NoFallMode1_8;
import com.doomsdayclient.text.StringTable;

public class NoFall extends ClientModule {
  public static NoFall getNoFall(ModuleManager moduleManager2) {
    return new NoFall(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public NoFall(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOFALL, (byte) 2);
  }

  public NoFall(NoFall noFall) {
    super(noFall);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoFall moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoFall) createObject(NoFallMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoFall) createObject(NoFallMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoFall) createObject(NoFallMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoFall) createObject(NoFallMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoFall.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public NoFall append() {
    return (NoFall) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

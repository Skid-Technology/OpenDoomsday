package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.norotate.NoRotateMode1_13;
import com.doomsdayclient.module.player.norotate.NoRotateMode1_14;
import com.doomsdayclient.module.player.norotate.NoRotateMode1_17;
import com.doomsdayclient.module.player.norotate.NoRotateMode1_21_2;
import com.doomsdayclient.module.player.norotate.NoRotateMode1_8;
import com.doomsdayclient.text.StringTable;

public class NoRotate extends ClientModule {
  public NoRotate(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOROTATE, (byte) 1);
  }

  public NoRotate(NoRotate noRotate) {
    super(noRotate);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static NoRotate getNoRotate(ModuleManager moduleManager2) {
    return new NoRotate(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoRotate moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoRotate) createObject(NoRotateMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoRotate) createObject(NoRotateMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoRotate) createObject(NoRotateMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (NoRotate) createObject(NoRotateMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoRotate) createObject(NoRotateMode1_21_2.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoRotate.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}

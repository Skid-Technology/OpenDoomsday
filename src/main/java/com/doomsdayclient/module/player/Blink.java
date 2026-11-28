package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.blink.BlinkMode1_13;
import com.doomsdayclient.module.player.blink.BlinkMode1_14;
import com.doomsdayclient.module.player.blink.BlinkMode1_17;
import com.doomsdayclient.module.player.blink.BlinkMode1_8;
import com.doomsdayclient.text.StringTable;

public class Blink extends ClientModule {
  public static final int COUNT = -332211;

  public Blink(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_BLINK, (byte) 1);
  }

  public Blink(Blink blink) {
    super(blink);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Blink getBlink(ModuleManager moduleManager2) {
    return new Blink(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Blink moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Blink) createObject(BlinkMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Blink) createObject(BlinkMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Blink) createObject(BlinkMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Blink) createObject(BlinkMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Blink.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}

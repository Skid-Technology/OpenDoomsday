package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.StringTable;

public class VanishNotifier extends ClientModule {
  public VanishNotifier(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_VANISHNOTIFIER, (byte) 5);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public VanishNotifier(VanishNotifier vanishNotifier) {
    super(vanishNotifier);
  }

  public static VanishNotifier getVanishNotifier(ModuleManager moduleManager2) {
    return new VanishNotifier(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (!super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(VanishNotifier.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }
}

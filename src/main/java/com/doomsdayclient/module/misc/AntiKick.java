package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.antikick.AntiKickMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class AntiKick extends ClientModule {
  public BooleanSetting wGBypass =
      this.getBooleanSetting(StringTable.STR_ANTIKICK).appendBoolean(true);

  public AntiKick(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_WGBYPASS, (byte) 4);
  }

  public AntiKick(AntiKick antiKick) {
    super(antiKick);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8, MinecraftVersion.V1_12_2));
  }

  public static AntiKick getAntiKick(ModuleManager moduleManager2) {
    return new AntiKick(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AntiKick moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AntiKick) createObject(AntiKickMode1_8.class, this);
      } else if (!minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17, MinecraftVersion.V26_3);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AntiKick.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}

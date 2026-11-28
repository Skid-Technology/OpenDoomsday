package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.nochangehotbar.NoChangeHotbarMode1_13;
import com.doomsdayclient.module.misc.nochangehotbar.NoChangeHotbarMode1_14;
import com.doomsdayclient.module.misc.nochangehotbar.NoChangeHotbarMode1_17;
import com.doomsdayclient.module.misc.nochangehotbar.NoChangeHotbarMode1_8;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.StringTable;

public class NoChangeHotbar extends ClientModule {
  public static NoChangeHotbar getNoChangeHotbar(ModuleManager moduleManager2) {
    return new NoChangeHotbar(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoChangeHotbar moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoChangeHotbar) createObject(NoChangeHotbarMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoChangeHotbar) createObject(NoChangeHotbarMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoChangeHotbar) createObject(NoChangeHotbarMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoChangeHotbar) createObject(NoChangeHotbarMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoChangeHotbar.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private NoChangeHotbar(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOCHANGEHOTBAR, (byte) 5);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_2FE3;
    } else {
      super.protectedString3 = StringTable.STR_PREVENTS_SERVER_FROM_CHANGING_SELE;
    }
  }

  public NoChangeHotbar(NoChangeHotbar noChangeHotbar) {
    super(noChangeHotbar);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_2FE3;
    } else {
      super.protectedString3 = StringTable.STR_PREVENTS_SERVER_FROM_CHANGING_SELE;
    }
  }

  public NoChangeHotbar append() {
    return (NoChangeHotbar) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

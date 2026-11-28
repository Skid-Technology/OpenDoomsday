package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.xcarry.XCarryMode1_13;
import com.doomsdayclient.module.player.xcarry.XCarryMode1_14;
import com.doomsdayclient.module.player.xcarry.XCarryMode1_17;
import com.doomsdayclient.module.player.xcarry.XCarryMode1_8;
import com.doomsdayclient.text.StringTable;

public class XCarry extends ClientModule {
  public XCarry(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_XCARRY, (byte) 1);
  }

  public XCarry(XCarry xCarry) {
    super(xCarry);
  }

  public static XCarry getXCarry(ModuleManager moduleManager2) {
    return new XCarry(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    XCarry moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;
      if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (XCarry) createObject(XCarryMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (XCarry) createObject(XCarryMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (XCarry) createObject(XCarryMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (XCarry) createObject(XCarryMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(XCarry.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}

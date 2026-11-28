package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.portalfix.PortalFixMode1_13;
import com.doomsdayclient.module.misc.portalfix.PortalFixMode1_14;
import com.doomsdayclient.module.misc.portalfix.PortalFixMode1_17;
import com.doomsdayclient.module.misc.portalfix.PortalFixMode1_8_9;
import com.doomsdayclient.module.misc.portalfix.PortalFixMode1_9;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class PortalFix extends ClientModule {
  public final BooleanSetting portalFix =
      this.getBooleanSetting(StringTable.STR_GUI2).appendBoolean(true);
  public final BooleanSetting transparent =
      this.getBooleanSetting(StringTable.STR_TRANSPARENT).appendBoolean(true);

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  private PortalFix(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_PORTALFIX, (byte) 5);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_2B7;
    } else {
      super.protectedString3 = StringTable.STR_ALLOWS_YOU_TO_OPEN_CHAT_WHEN_YOU_A;
    }
  }

  public PortalFix(PortalFix portalFix2) {
    super(portalFix2);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_2B7;
    } else {
      super.protectedString3 = StringTable.STR_ALLOWS_YOU_TO_OPEN_CHAT_WHEN_YOU_A;
    }
  }

  public static PortalFix getPortalFix(ModuleManager moduleManager2) {
    return new PortalFix(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    PortalFix moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (PortalFix) createObject(PortalFixMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (PortalFix) createObject(PortalFixMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (PortalFix) createObject(PortalFixMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (PortalFix) createObject(PortalFixMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (PortalFix) createObject(PortalFixMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PortalFix.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean isActive() {
    return this.portalFix.isActive();
  }

  public Object[] getObjectArray(Object value) {
    PortalFix portalFix2;
    return (portalFix2 = this.append()) != null ? portalFix2.getObjectArray(value) : null;
  }

  public void setObject7(Object object7) {
    if (this.append() != null) {
      this.append().setObject7(object7);
    }
  }

  public PortalFix append() {
    return (PortalFix) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

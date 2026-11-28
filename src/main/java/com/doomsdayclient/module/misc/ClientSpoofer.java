package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_13;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_14;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_17;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_19_3;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_19_4;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_20;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_20_2;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_20_3;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_20_5;
import com.doomsdayclient.module.misc.clientspoofer.ClientSpoofer1_8;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.BlockListSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class ClientSpoofer extends ClientModule {
  public final ModeSetting clientSpoofer;
  public BlockListSetting customBrand;
  public final BooleanSetting antiForge;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  private ClientSpoofer(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_CLIENTSPOOFER, (byte) 5);
    ModeSetting clientSpoofer2 = this.getModeSetting(StringTable.STR_BRAND);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_VANILLA,
          StringTable.STR_FORGE2,
          StringTable.STR_FABRIC,
          StringTable.STR_FEATHER,
          StringTable.STR_LUNAR,
          StringTable.STR_CUSTOM
        };

    clientSpoofer2.protectedStrings = protectedStrings2;
    clientSpoofer2.initialized = true;
    clientSpoofer2.visible = true;
    this.clientSpoofer = clientSpoofer2;
    this.customBrand =
        this.getBlockListSetting(StringTable.STR_CUSTOMBRAND).build(this.clientSpoofer, 5);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_ANTIFORGE).appendBoolean(true);

    booleanSetting3.protectedString2 = StringTable.STR_ANTI_FORGE_BROKEN;
    this.antiForge = booleanSetting3.appendByte((byte) 1);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_VANILLA_FABRIC;
    } else {
      super.protectedString3 = StringTable.STR_TELLS_THE_SERVER_THAT_YOU_ARE_USIN;
    }
  }

  public ClientSpoofer(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
    ModeSetting clientSpoofer3 = this.getModeSetting(StringTable.STR_BRAND);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_VANILLA,
          StringTable.STR_FORGE2,
          StringTable.STR_FABRIC,
          StringTable.STR_FEATHER,
          StringTable.STR_LUNAR,
          StringTable.STR_CUSTOM
        };

    clientSpoofer3.protectedStrings = protectedStrings2;
    clientSpoofer3.initialized = true;
    clientSpoofer3.visible = true;
    this.clientSpoofer = clientSpoofer3;
    this.customBrand =
        this.getBlockListSetting(StringTable.STR_CUSTOMBRAND).build(this.clientSpoofer, 5);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_ANTIFORGE).appendBoolean(true);

    booleanSetting3.protectedString2 = StringTable.STR_ANTI_FORGE_BROKEN;
    this.antiForge = booleanSetting3.appendByte((byte) 1);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_VANILLA_FABRIC;
    } else {
      super.protectedString3 = StringTable.STR_TELLS_THE_SERVER_THAT_YOU_ARE_USIN;
    }
  }

  public static ClientSpoofer getClientSpoofer(ModuleManager moduleManager2) {
    return new ClientSpoofer(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ClientSpoofer moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, MinecraftVersion.V1_19_3)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_19_3.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, MinecraftVersion.V1_19_4)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_19_4.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, MinecraftVersion.V1_20_1)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_20.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, MinecraftVersion.V1_20_2)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_20_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3, MinecraftVersion.V1_20_4)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_20_3.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ClientSpoofer) createObject(ClientSpoofer1_20_5.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ClientSpoofer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void setObject7(Object object7) {
    if (this.append() != null) {
      this.append().setObject7(object7);
    }
  }

  public ClientSpoofer append() {
    return (ClientSpoofer) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

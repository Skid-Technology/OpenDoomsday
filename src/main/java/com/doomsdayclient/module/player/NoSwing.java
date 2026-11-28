package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.noswing.NoSwingMode1_13;
import com.doomsdayclient.module.player.noswing.NoSwingMode1_14;
import com.doomsdayclient.module.player.noswing.NoSwingMode1_17;
import com.doomsdayclient.module.player.noswing.NoSwingMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class NoSwing extends ClientModule {
  public final BooleanSetting noSwing = this.getBooleanSetting(StringTable.STR_SERVER2);
  public final BooleanSetting client = this.getBooleanSetting(StringTable.STR_CLIENT);

  public NoSwing(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOSWING, (byte) 1);
  }

  public NoSwing(NoSwing noSwing2) {
    super(noSwing2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static NoSwing getNoSwing(ModuleManager moduleManager2) {
    return new NoSwing(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoSwing moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoSwing) createObject(NoSwingMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoSwing) createObject(NoSwingMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoSwing) createObject(NoSwingMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoSwing) createObject(NoSwingMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoSwing.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void execute2() {
    NoSwing noSwing2;
    if ((noSwing2 = (NoSwing) this.append()) != null) {
      noSwing2.execute2();
    }
  }
}

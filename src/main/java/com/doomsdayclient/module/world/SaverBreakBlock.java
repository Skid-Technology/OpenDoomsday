package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.saverbreakblock.SaverBreakBlockMode1_13;
import com.doomsdayclient.module.world.saverbreakblock.SaverBreakBlockMode1_14;
import com.doomsdayclient.module.world.saverbreakblock.SaverBreakBlockMode1_17;
import com.doomsdayclient.module.world.saverbreakblock.SaverBreakBlockMode1_8;
import com.doomsdayclient.text.StringTable;

public class SaverBreakBlock extends ClientModule {
  public SaverBreakBlock(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SAVERBREAKBLOCK, (byte) 7);
  }

  public SaverBreakBlock(SaverBreakBlock saverBreakBlock) {
    super(saverBreakBlock);
  }

  public static SaverBreakBlock getSaverBreakBlock(ModuleManager moduleManager2) {
    return new SaverBreakBlock(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    SaverBreakBlock moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (SaverBreakBlock) createObject(SaverBreakBlockMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (SaverBreakBlock) createObject(SaverBreakBlockMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (SaverBreakBlock) createObject(SaverBreakBlockMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (SaverBreakBlock) createObject(SaverBreakBlockMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(SaverBreakBlock.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean isActive() {
    SaverBreakBlock saverBreakBlock;
    return (!((saverBreakBlock = this.append()) != null) || (saverBreakBlock.isActive()));
  }

  public SaverBreakBlock append() {
    return (SaverBreakBlock) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

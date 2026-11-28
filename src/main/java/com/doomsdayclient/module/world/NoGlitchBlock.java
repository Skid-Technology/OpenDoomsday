package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.noglitchblock.NoGlitchBlockMode1_13;
import com.doomsdayclient.module.world.noglitchblock.NoGlitchBlockMode1_14;
import com.doomsdayclient.module.world.noglitchblock.NoGlitchBlockMode1_17;
import com.doomsdayclient.module.world.noglitchblock.NoGlitchBlockMode1_8_9;
import com.doomsdayclient.module.world.noglitchblock.NoGlitchBlockMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class NoGlitchBlock extends ClientModule {
  public final BooleanSetting noGlitchBlock =
      this.getBooleanSetting(StringTable.STR_PLACE).appendBoolean(true);
  public final BooleanSetting breakSetting =
      this.getBooleanSetting(StringTable.STR_BREAK).appendBoolean(true);

  public NoGlitchBlock(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOGLITCHBLOCK, (byte) 7);
  }

  public NoGlitchBlock(NoGlitchBlock noGlitchBlock2) {
    super(noGlitchBlock2);
  }

  public static NoGlitchBlock getNoGlitchBlock(ModuleManager moduleManager2) {
    return new NoGlitchBlock(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoGlitchBlock moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (NoGlitchBlock) createObject(NoGlitchBlockMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoGlitchBlock) createObject(NoGlitchBlockMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoGlitchBlock) createObject(NoGlitchBlockMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoGlitchBlock) createObject(NoGlitchBlockMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoGlitchBlock) createObject(NoGlitchBlockMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoGlitchBlock.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Object computeObject(Object value, int intValue) {
    NoGlitchBlock noGlitchBlock2;
    return (noGlitchBlock2 = this.append()) != null
        ? noGlitchBlock2.computeObject(value, intValue)
        : null;
  }

  public boolean[] getBooleanArray(Object value) {
    NoGlitchBlock noGlitchBlock2;
    return (noGlitchBlock2 = this.append()) != null ? noGlitchBlock2.getBooleanArray(value) : null;
  }

  public NoGlitchBlock append() {
    return (NoGlitchBlock) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.antimisclick.AntiMisclickMode1_13;
import com.doomsdayclient.module.combat.antimisclick.AntiMisclickMode1_14;
import com.doomsdayclient.module.combat.antimisclick.AntiMisclickMode1_17;
import com.doomsdayclient.module.combat.antimisclick.AntiMisclickMode1_8;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class AntiMisclick extends ClientModule {
  public final FloatSetting antiMisclick;
  public final BooleanSetting swordOrAxe;
  public final BooleanSetting players;
  public final BooleanSetting mobs;
  public final BooleanSetting animals;
  public final BooleanSetting others;
  public final BooleanSetting allowBreakBlocks;

  public static AntiMisclick getAntiMisclick(ModuleManager moduleManager2) {
    return new AntiMisclick(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public boolean isActive() {
    if (super.moduleManager.triggerBot != null && super.moduleManager.triggerBot.initialized) {
      return true;
    } else {
      return (super.moduleManager.aimAssist2 != null && super.moduleManager.aimAssist2.initialized);
    }
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AntiMisclick moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AntiMisclick) createObject(AntiMisclickMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AntiMisclick) createObject(AntiMisclickMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AntiMisclick) createObject(AntiMisclickMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AntiMisclick) createObject(AntiMisclickMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AntiMisclick.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AntiMisclick(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ANTIMISCLICK, (byte) 3);
    FloatSetting antiMisclick2;
    (antiMisclick2 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(90.0F)).z = 0.0F;
    antiMisclick2.width = 100.0F;
    this.antiMisclick = antiMisclick2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SWORDORAXE);

    booleanSetting3.protectedString2 = StringTable.STR_SWORD_OR_AXE;
    this.swordOrAxe = booleanSetting3.appendBoolean(true);
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.mobs = this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(true);
    this.animals = this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(true);
    this.others = this.getBooleanSetting(StringTable.STR_OTHERS).appendBoolean(true);
    BooleanSetting allowBreakBlocks2 = this.getBooleanSetting(StringTable.STR_ALLOWBREAKBLOCKS);

    allowBreakBlocks2.protectedString2 = StringTable.STR_ALLOW_BREAK_BLOCK;
    this.allowBreakBlocks = allowBreakBlocks2;
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_A0F7;
    } else {
      super.protectedString3 = StringTable.STR_DISABLES_MISS_CLICKS_HITS_ON_PLAYE;
    }
  }

  public AntiMisclick(AntiMisclick antiMisclick2) {
    super(antiMisclick2);
    FloatSetting antiMisclick3;
    (antiMisclick3 = this.getFloatSetting(StringTable.STR_CHANCE).appendFloat(90.0F)).z = 0.0F;
    antiMisclick3.width = 100.0F;
    this.antiMisclick = antiMisclick3;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SWORDORAXE);

    booleanSetting3.protectedString2 = StringTable.STR_SWORD_OR_AXE;
    this.swordOrAxe = booleanSetting3.appendBoolean(true);
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.mobs = this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(true);
    this.animals = this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(true);
    this.others = this.getBooleanSetting(StringTable.STR_OTHERS).appendBoolean(true);
    BooleanSetting allowBreakBlocks2 = this.getBooleanSetting(StringTable.STR_ALLOWBREAKBLOCKS);

    allowBreakBlocks2.protectedString2 = StringTable.STR_ALLOW_BREAK_BLOCK;
    this.allowBreakBlocks = allowBreakBlocks2;
  }

  public boolean isActive3() {
    AntiMisclick antiMisclick2;
    return (!((antiMisclick2 = (AntiMisclick) this.append()) != null)
        || (antiMisclick2.isActive3()));
  }

  public boolean matchesBoolean(boolean flag, boolean flag2) {
    AntiMisclick antiMisclick2;
    return (antiMisclick2 = (AntiMisclick) this.append()) != null
        ? antiMisclick2.matchesBoolean(flag, flag2)
        : flag2;
  }
}

package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.noentityinteract.NoEntityInteractMode1_13;
import com.doomsdayclient.module.player.noentityinteract.NoEntityInteractMode1_14;
import com.doomsdayclient.module.player.noentityinteract.NoEntityInteractMode1_17;
import com.doomsdayclient.module.player.noentityinteract.NoEntityInteractMode1_8;
import com.doomsdayclient.module.player.noentityinteract.NoEntityInteractMode1_8_9;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class NoEntityInteract extends ClientModule {
  public final BooleanSetting noEntityInteract;
  public final BooleanSetting onlyPickaxe;
  public final BooleanSetting exceptSword;
  public final BooleanSetting exceptAxe;

  public NoEntityInteract(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOENTITYINTERACT, (byte) 1);
    BooleanSetting noEntityInteract2 = this.getBooleanSetting(StringTable.STR_ONLYBLOCKS);

    noEntityInteract2.protectedString2 = StringTable.STR_ONLY_BLOCKS;
    this.noEntityInteract = noEntityInteract2;
    BooleanSetting onlyPickaxe2 = this.getBooleanSetting(StringTable.STR_ONLYPICKAXE);

    onlyPickaxe2.protectedString2 = StringTable.STR_ONLY_PICKAXE;
    this.onlyPickaxe = onlyPickaxe2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_EXCEPTSWORD);

    booleanSetting3.protectedString2 = StringTable.STR_IGNORE_SWORD;
    this.exceptSword =
        booleanSetting3.append2(this.noEntityInteract, false).append2(this.onlyPickaxe, false);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_EXCEPTAXE);

    booleanSetting4.protectedString2 = StringTable.STR_IGNORE_AXE;
    this.exceptAxe =
        booleanSetting4.append2(this.noEntityInteract, false).append2(this.onlyPickaxe, false);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_C465;
    } else {
      super.protectedString3 = StringTable.STR_ALLOWS_YOU_TO_BREAK_AND_PLACE_BLOC;
    }
  }

  public NoEntityInteract(NoEntityInteract noEntityInteract2) {
    super(noEntityInteract2);
    BooleanSetting noEntityInteract3 = this.getBooleanSetting(StringTable.STR_ONLYBLOCKS);

    noEntityInteract3.protectedString2 = StringTable.STR_ONLY_BLOCKS;
    this.noEntityInteract = noEntityInteract3;
    BooleanSetting onlyPickaxe2 = this.getBooleanSetting(StringTable.STR_ONLYPICKAXE);

    onlyPickaxe2.protectedString2 = StringTable.STR_ONLY_PICKAXE;
    this.onlyPickaxe = onlyPickaxe2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_EXCEPTSWORD);

    booleanSetting3.protectedString2 = StringTable.STR_IGNORE_SWORD;
    this.exceptSword =
        booleanSetting3.append2(this.noEntityInteract, false).append2(this.onlyPickaxe, false);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_EXCEPTAXE);

    booleanSetting4.protectedString2 = StringTable.STR_IGNORE_AXE;
    this.exceptAxe =
        booleanSetting4.append2(this.noEntityInteract, false).append2(this.onlyPickaxe, false);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_C465;
    } else {
      super.protectedString3 = StringTable.STR_ALLOWS_YOU_TO_BREAK_AND_PLACE_BLOC;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static NoEntityInteract getNoEntityInteract(ModuleManager moduleManager2) {
    return new NoEntityInteract(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoEntityInteract moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (NoEntityInteract) createObject(NoEntityInteractMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoEntityInteract) createObject(NoEntityInteractMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoEntityInteract) createObject(NoEntityInteractMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoEntityInteract) createObject(NoEntityInteractMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoEntityInteract) createObject(NoEntityInteractMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoEntityInteract.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}

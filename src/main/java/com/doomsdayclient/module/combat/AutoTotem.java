package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.autototem.AutoTotemMode1_11;
import com.doomsdayclient.module.combat.autototem.AutoTotemMode1_13;
import com.doomsdayclient.module.combat.autototem.AutoTotemMode1_14;
import com.doomsdayclient.module.combat.autototem.AutoTotemMode1_17;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class AutoTotem extends ClientModule {
  public static int index = 0;
  public static int count = 1;
  public static int size = 2;
  public static int length = 3;
  public final ModeSetting autoTotem;
  public final IntSetting health;
  public final IntSetting delay;
  public final BooleanSetting ignoreEnchanted;
  public final FloatSetting crystalDistance;
  public final FloatSetting tntDistance;
  public final FloatSetting obsidianDist;
  public final FloatSetting bedDist;
  public final BooleanSetting useSwapHeld;
  public final BooleanSetting instantSwap;
  public final BooleanSetting autoRefillHotbar;
  public final IntSetting refillSlotsCount;
  public final IntSetting tickCooldownAfterPop;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_11));
  }

  public static AutoTotem getAutoTotem(ModuleManager moduleManager2) {
    return new AutoTotem(moduleManager2);
  }

  public boolean isActive() {
    if (super.moduleManager.autoArmor != null
        && super.moduleManager.autoArmor.initialized
        && super.moduleManager.autoArmor.isActive3()) {
      return false;
    } else {
      return (!(super.moduleManager.elytraSwap != null
          && super.moduleManager.elytraSwap.initialized
          && super.moduleManager.elytraSwap.isActive3()));
    }
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoTotem moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_11, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoTotem) createObject(AutoTotemMode1_11.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoTotem) createObject(AutoTotemMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoTotem) createObject(AutoTotemMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoTotem) createObject(AutoTotemMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoTotem.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AutoTotem(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOTOTEM, (byte) 3);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ALWAYS,
          StringTable.STR_MANUAL,
          StringTable.STR_SMART,
          StringTable.STR_HEALTH
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting autoTotem2;
    (autoTotem2 = modeSetting2.appendInt(0)).visible = true;
    autoTotem2.initialized = true;
    this.autoTotem = autoTotem2;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_HEALTH)).size = 1;
    intSetting.length = 20;
    this.health = intSetting.appendInt(8).build(this.autoTotem, 1, 2, 3);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_DELAY)).size = 50;
    intSetting2.length = 300;
    this.delay = intSetting2.appendInt(80);
    BooleanSetting ignoreEnchanted2 =
        this.getBooleanSetting(StringTable.STR_IGNOREENCHANTED).appendBoolean(true);

    ignoreEnchanted2.protectedString2 = StringTable.STR_IGNORE_ENCHANTED;
    this.ignoreEnchanted = ignoreEnchanted2;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_CRYSTALDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_CRYSTAL_DISTANCE;
    floatSetting2.z = 0.0F;
    floatSetting2.width = 12.0F;
    this.crystalDistance = floatSetting2.appendFloat(6.0F).build(this.autoTotem, 1).withFloat(0.0F);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_TNTDISTANCE);

    floatSetting4.protectedString2 = StringTable.STR_TNT_DISTANCE;
    floatSetting4.z = 0.0F;
    floatSetting4.width = 12.0F;
    this.tntDistance = floatSetting4.appendFloat(6.0F).build(this.autoTotem, 1).withFloat(0.0F);
    FloatSetting floatSetting6 = this.getFloatSetting(StringTable.STR_OBSIDIANDIST);

    floatSetting6.protectedString2 = StringTable.STR_BEDROCK_OBSIDIAN_DISTANCE;
    floatSetting6.z = 0.0F;
    floatSetting6.width = 12.0F;
    this.obsidianDist =
        floatSetting6
            .appendFloat(0.0F)
            .build(this.autoTotem, 1)
            .withFloat(0.0F)
            .appendByte((byte) 1);
    FloatSetting floatSetting8 = this.getFloatSetting(StringTable.STR_BEDDIST);

    floatSetting8.protectedString2 = StringTable.STR_BED_DISTANCE;
    floatSetting8.z = 0.0F;
    floatSetting8.width = 12.0F;
    this.bedDist =
        floatSetting8
            .appendFloat(6.0F)
            .build(this.autoTotem, 1)
            .withFloat(0.0F)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_USESWAPHELD);

    booleanSetting4.protectedString2 = StringTable.STR_USE_SWAP_HOTBAR;
    this.useSwapHeld = booleanSetting4.appendBoolean(true);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_INSTANTSWAP);

    booleanSetting6.protectedString2 = StringTable.STR_INSTANT_SWAP;
    this.instantSwap =
        booleanSetting6.appendBoolean(false).append2(this.useSwapHeld, true).appendByte((byte) 1);
    BooleanSetting booleanSetting8 = this.getBooleanSetting(StringTable.STR_AUTOREFILLHOTBAR);

    booleanSetting8.protectedString2 = StringTable.STR_AUTO_FILL_HOTBAR;
    this.autoRefillHotbar = booleanSetting8.appendBoolean(false);
    IntSetting intSetting3;
    (intSetting3 =
                this.getIntSetting(StringTable.STR_REFILLSLOTSCOUNT)
                    .withProtectedString(StringTable.STR_FILL_SLOTS_COUNT))
            .size =
        1;
    intSetting3.length = 8;
    this.refillSlotsCount = intSetting3.appendInt(3).append2(this.autoRefillHotbar, true);
    IntSetting intSetting4;
    (intSetting4 = this.getIntSetting(StringTable.STR_TICKCOOLDOWNAFTERPOP)).size = 0;
    intSetting4.length = 8;
    this.tickCooldownAfterPop =
        intSetting4
            .appendInt(0)
            .appendByte((byte) 1)
            .withProtectedString(StringTable.STR_COOLDOWN_TICKS_AFTER_POP_TOTEM);
  }

  public AutoTotem(AutoTotem autoTotem2) {
    super(autoTotem2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ALWAYS,
          StringTable.STR_MANUAL,
          StringTable.STR_SMART,
          StringTable.STR_HEALTH
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting autoTotem3;
    (autoTotem3 = modeSetting2.appendInt(0)).visible = true;
    autoTotem3.initialized = true;
    this.autoTotem = autoTotem3;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_HEALTH)).size = 1;
    intSetting.length = 20;
    this.health = intSetting.appendInt(8).build(this.autoTotem, 1, 2, 3);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_DELAY)).size = 50;
    intSetting2.length = 300;
    this.delay = intSetting2.appendInt(80);
    BooleanSetting ignoreEnchanted2 =
        this.getBooleanSetting(StringTable.STR_IGNOREENCHANTED).appendBoolean(true);

    ignoreEnchanted2.protectedString2 = StringTable.STR_IGNORE_ENCHANTED;
    this.ignoreEnchanted = ignoreEnchanted2;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_CRYSTALDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_CRYSTAL_DISTANCE;
    floatSetting2.z = 0.0F;
    floatSetting2.width = 12.0F;
    this.crystalDistance = floatSetting2.appendFloat(6.0F).build(this.autoTotem, 1).withFloat(0.0F);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_TNTDISTANCE);

    floatSetting4.protectedString2 = StringTable.STR_TNT_DISTANCE;
    floatSetting4.z = 0.0F;
    floatSetting4.width = 12.0F;
    this.tntDistance = floatSetting4.appendFloat(6.0F).build(this.autoTotem, 1).withFloat(0.0F);
    FloatSetting floatSetting6 = this.getFloatSetting(StringTable.STR_OBSIDIANDIST);

    floatSetting6.protectedString2 = StringTable.STR_BEDROCK_OBSIDIAN_DISTANCE;
    floatSetting6.z = 0.0F;
    floatSetting6.width = 12.0F;
    this.obsidianDist =
        floatSetting6
            .appendFloat(0.0F)
            .build(this.autoTotem, 1)
            .withFloat(0.0F)
            .appendByte((byte) 1);
    FloatSetting floatSetting8 = this.getFloatSetting(StringTable.STR_BEDDIST);

    floatSetting8.protectedString2 = StringTable.STR_BED_DISTANCE;
    floatSetting8.z = 0.0F;
    floatSetting8.width = 12.0F;
    this.bedDist =
        floatSetting8
            .appendFloat(6.0F)
            .build(this.autoTotem, 1)
            .withFloat(0.0F)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_USESWAPHELD);

    booleanSetting4.protectedString2 = StringTable.STR_USE_SWAP_HOTBAR;
    this.useSwapHeld = booleanSetting4.appendBoolean(true);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_INSTANTSWAP);

    booleanSetting6.protectedString2 = StringTable.STR_INSTANT_SWAP;
    this.instantSwap =
        booleanSetting6.appendBoolean(false).append2(this.useSwapHeld, true).appendByte((byte) 1);
    BooleanSetting booleanSetting8 = this.getBooleanSetting(StringTable.STR_AUTOREFILLHOTBAR);

    booleanSetting8.protectedString2 = StringTable.STR_AUTO_FILL_HOTBAR;
    this.autoRefillHotbar = booleanSetting8.appendBoolean(false);
    IntSetting intSetting3;
    (intSetting3 =
                this.getIntSetting(StringTable.STR_REFILLSLOTSCOUNT)
                    .withProtectedString(StringTable.STR_FILL_SLOTS_COUNT))
            .size =
        1;
    intSetting3.length = 8;
    this.refillSlotsCount = intSetting3.appendInt(3).append2(this.autoRefillHotbar, true);
    IntSetting intSetting4;
    (intSetting4 = this.getIntSetting(StringTable.STR_TICKCOOLDOWNAFTERPOP)).size = 0;
    intSetting4.length = 8;
    this.tickCooldownAfterPop =
        intSetting4
            .appendInt(0)
            .appendByte((byte) 1)
            .withProtectedString(StringTable.STR_COOLDOWN_TICKS_AFTER_POP_TOTEM);
  }

  public boolean isActive3() {
    AutoTotem autoTotem2;
    return (((autoTotem2 = (AutoTotem) this.append()) != null) && (autoTotem2.isActive3()));
  }

  public boolean isActive4() {
    AutoTotem autoTotem2;
    return (((autoTotem2 = (AutoTotem) this.append()) != null) && (autoTotem2.isActive4()));
  }
}

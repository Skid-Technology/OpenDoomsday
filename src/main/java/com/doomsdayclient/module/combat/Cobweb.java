package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.cobweb.CobwebMode1_13;
import com.doomsdayclient.module.combat.cobweb.CobwebMode1_14;
import com.doomsdayclient.module.combat.cobweb.CobwebMode1_17;
import com.doomsdayclient.module.combat.cobweb.CobwebMode1_8;
import com.doomsdayclient.module.combat.cobweb.CobwebMode1_8_9;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class Cobweb extends ClientModule {
  public final BooleanSetting autoSwap;
  public final BooleanSetting feetPlace;
  public final BooleanSetting instantRotate;
  public final BooleanSetting checkCollide;
  public final IntSetting placeDelay;
  public final IntSetting rotateDelay;

  public Cobweb(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.protectedString12, (byte) 3);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_AUTOSWAP).appendBoolean(false);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_SWAP;
    this.autoSwap =
        booleanSetting3.appendProtectedString(StringTable.STR_AUTOMATICALLY_SWAP_TO_COBWEB_IN_HO);
    BooleanSetting booleanSetting4 =
        this.getBooleanSetting(StringTable.STR_FEETPLACE).appendBoolean(false);

    booleanSetting4.protectedString2 = StringTable.STR_FEET_PLACE;
    this.feetPlace =
        booleanSetting4.appendProtectedString(StringTable.STR_PLACE_COBWEB_AT_PLAYER_S_FEET_EVEN);
    BooleanSetting booleanSetting5 =
        this.getBooleanSetting(StringTable.STR_INSTANTROTATE).appendBoolean(false);

    booleanSetting5.protectedString2 = StringTable.STR_INSTANT_ROTATE;
    this.instantRotate =
        booleanSetting5
            .appendProtectedString(StringTable.STR_INSTANT_PLACE_COBWEB_AT_PLAYER_S_F)
            .append2(this.feetPlace, true);
    BooleanSetting booleanSetting6 =
        this.getBooleanSetting(StringTable.STR_CHECKCOLLIDE).appendBoolean(true);

    booleanSetting6.protectedString2 = StringTable.STR_PLACE_COBWEB_ONLY_AT_PLAYER_S_FEET;
    this.checkCollide =
        booleanSetting6
            .appendProtectedString(StringTable.STR_IF_DISABLED_YOU_CAN_PLACE_COBWEB_B)
            .append2(this.feetPlace, true)
            .appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_PLACEDELAY).appendInt(1)).size = 1;
    intSetting.length = 4;
    this.placeDelay = intSetting.withProtectedString(StringTable.STR_PLACE_DELAY);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_ROTATEDELAY).appendInt(1)).size = 1;
    intSetting2.length = 5;
    this.rotateDelay = intSetting2.withProtectedString(StringTable.STR_ROTATE_DELAY);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_E9F9;
    } else {
      super.protectedString3 = StringTable.STR_ALLOWS_PLACE_COBWEBS_IN_PLAYERS;
    }
  }

  public Cobweb(Cobweb cobweb) {
    super(cobweb);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_AUTOSWAP).appendBoolean(false);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_SWAP;
    this.autoSwap =
        booleanSetting3.appendProtectedString(StringTable.STR_AUTOMATICALLY_SWAP_TO_COBWEB_IN_HO);
    BooleanSetting booleanSetting4 =
        this.getBooleanSetting(StringTable.STR_FEETPLACE).appendBoolean(false);

    booleanSetting4.protectedString2 = StringTable.STR_FEET_PLACE;
    this.feetPlace =
        booleanSetting4.appendProtectedString(StringTable.STR_PLACE_COBWEB_AT_PLAYER_S_FEET_EVEN);
    BooleanSetting booleanSetting5 =
        this.getBooleanSetting(StringTable.STR_INSTANTROTATE).appendBoolean(false);

    booleanSetting5.protectedString2 = StringTable.STR_INSTANT_ROTATE;
    this.instantRotate =
        booleanSetting5
            .appendProtectedString(StringTable.STR_INSTANT_PLACE_COBWEB_AT_PLAYER_S_F)
            .append2(this.feetPlace, true);
    BooleanSetting booleanSetting6 =
        this.getBooleanSetting(StringTable.STR_CHECKCOLLIDE).appendBoolean(true);

    booleanSetting6.protectedString2 = StringTable.STR_PLACE_COBWEB_ONLY_AT_PLAYER_S_FEET;
    this.checkCollide =
        booleanSetting6
            .appendProtectedString(StringTable.STR_IF_DISABLED_YOU_CAN_PLACE_COBWEB_B)
            .append2(this.feetPlace, true)
            .appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_PLACEDELAY).appendInt(1)).size = 1;
    intSetting.length = 4;
    this.placeDelay = intSetting.withProtectedString(StringTable.STR_PLACE_DELAY);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_ROTATEDELAY).appendInt(1)).size = 1;
    intSetting2.length = 5;
    this.rotateDelay = intSetting2.withProtectedString(StringTable.STR_ROTATE_DELAY);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_E9F9;
    } else {
      super.protectedString3 = StringTable.STR_ALLOWS_PLACE_COBWEBS_IN_PLAYERS;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Cobweb getCobweb(ModuleManager moduleManager2) {
    return new Cobweb(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Cobweb moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Cobweb) createObject(CobwebMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Cobweb) createObject(CobwebMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Cobweb) createObject(CobwebMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Cobweb) createObject(CobwebMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Cobweb) createObject(CobwebMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Cobweb.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}

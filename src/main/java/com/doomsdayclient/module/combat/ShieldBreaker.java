package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.shieldbreaker.ShieldBreakerMode1_13;
import com.doomsdayclient.module.combat.shieldbreaker.ShieldBreakerMode1_14;
import com.doomsdayclient.module.combat.shieldbreaker.ShieldBreakerMode1_17;
import com.doomsdayclient.module.combat.shieldbreaker.ShieldBreakerMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.StringTable;

public class ShieldBreaker extends ClientModule {
  public static final byte KIND = 0;
  public static final byte TAG = 1;
  public static final byte OPCODE = 2;
  public static final byte FLAGS = 3;
  public final ModeSetting shieldBreaker = this.getModeSetting();
  public final IntSetting shieldTicks;
  public final IntSetting swapDelay;
  public final FloatSetting floatSetting;
  public final BooleanSetting booleanSetting2;
  public final BooleanSetting booleanSetting3;
  public final BooleanSetting backCheck;
  public final BooleanSetting booleanSetting4;
  public final IntSetting intSetting;
  public final BooleanSetting booleanSetting5;
  public final BooleanSetting axeSpam;
  public final IntSetting spamDelay;
  private long address;
  private long handle;

  public ModeSetting getModeSetting() {
    return null;
  }

  public FloatSetting getFloatSetting() {
    return null;
  }

  public BooleanSetting readBooleanSetting() {
    return null;
  }

  public BooleanSetting buildBooleanSetting() {
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_ONLYLOOK);

    booleanSetting7.protectedString2 = StringTable.STR_ONLY_LOOKING;
    return booleanSetting7.appendProtectedString(
        StringTable.STR_SWAP_TO_AXE_ONLY_IF_YOU_LOOKING_AT);
  }

  public BooleanSetting createBooleanSetting() {
    return null;
  }

  public BooleanSetting computeBooleanSetting() {
    return null;
  }

  public IntSetting getIntSetting() {
    return null;
  }

  public static ShieldBreaker getShieldBreaker(ModuleManager moduleManager2) {
    return new ShieldBreaker(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ShieldBreaker moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ShieldBreaker) createObject(ShieldBreakerMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ShieldBreaker) createObject(ShieldBreakerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ShieldBreaker) createObject(ShieldBreakerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ShieldBreaker) createObject(ShieldBreakerMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ShieldBreaker.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private ShieldBreaker(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SHIELDBREAKER, (byte) 3);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_SHIELDTICKS).appendInt(0)).size = 0;
    intSetting2.length = 8;
    this.shieldTicks =
        intSetting2
            .withProtectedString(StringTable.STR_SHIELD_TICKS)
            .appendProtectedString(StringTable.STR_HOW_MANY_GAME_TICKS_A_PLAYER_MUST);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_SWAPDELAY).appendInt(50)).size = 0;
    intSetting3.length = 400;
    IntSetting swapDelay2 =
        intSetting3
            .withProtectedString(StringTable.STR_SWAP_DELAY)
            .appendProtectedString(StringTable.STR_DELAY_BEFORE_SWITCHING_TO_THE_AXE)
            .withInt(0);

    swapDelay2.protectedString4 = StringTable.STR_INSTANT;
    this.swapDelay = swapDelay2;
    this.floatSetting = this.getFloatSetting();
    this.booleanSetting2 = this.buildBooleanSetting();
    this.booleanSetting3 = this.readBooleanSetting();
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_BACKCHECK);

    booleanSetting7.protectedString2 = StringTable.STR_BACK_CHECK;
    this.backCheck =
        booleanSetting7
            .appendProtectedString(StringTable.STR_IF_ENABLED_SWITCH_TO_AXE_WHEN_THE)
            .appendBoolean(false)
            .appendByte((byte) 1);
    this.booleanSetting4 = this.createBooleanSetting();
    this.intSetting = this.getIntSetting();
    this.booleanSetting5 = this.computeBooleanSetting();
    BooleanSetting booleanSetting9 = this.getBooleanSetting(StringTable.STR_AXESPAM);

    booleanSetting9.protectedString2 = StringTable.STR_AXE_SPAM;
    this.axeSpam =
        booleanSetting9.appendProtectedString(StringTable.STR_HITTING_WITH_AN_AXE_UNTIL_THE_PLAY);
    IntSetting intSetting5;
    (intSetting5 = this.getIntSetting(StringTable.STR_SPAMDELAY).appendInt(100)).size = 0;
    intSetting5.length = 600;
    this.spamDelay =
        intSetting5
            .withProtectedString(StringTable.STR_SPAM_DELAY)
            .append2(this.axeSpam, true)
            .appendProtectedString(StringTable.STR_DELAY_IN_MILLISECONDS_BEETWEEN_HIT);
  }

  public int parseInt(Object value) {
    ShieldBreaker shieldBreaker2;
    return (shieldBreaker2 = (ShieldBreaker) this.append()) != null
        ? shieldBreaker2.parseInt(value)
        : 0;
  }

  public ShieldBreaker(ShieldBreaker shieldBreaker2) {
    super(shieldBreaker2);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_SHIELDTICKS).appendInt(0)).size = 0;
    intSetting2.length = 8;
    this.shieldTicks =
        intSetting2
            .withProtectedString(StringTable.STR_SHIELD_TICKS)
            .appendProtectedString(StringTable.STR_HOW_MANY_GAME_TICKS_A_PLAYER_MUST);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_SWAPDELAY).appendInt(50)).size = 0;
    intSetting3.length = 400;
    IntSetting swapDelay2 =
        intSetting3
            .withProtectedString(StringTable.STR_SWAP_DELAY)
            .appendProtectedString(StringTable.STR_DELAY_BEFORE_SWITCHING_TO_THE_AXE)
            .withInt(0);

    swapDelay2.protectedString4 = StringTable.STR_INSTANT;
    this.swapDelay = swapDelay2;
    this.floatSetting = this.getFloatSetting();
    this.booleanSetting2 = this.buildBooleanSetting();
    this.booleanSetting3 = this.readBooleanSetting();
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_BACKCHECK);

    booleanSetting7.protectedString2 = StringTable.STR_BACK_CHECK;
    this.backCheck =
        booleanSetting7
            .appendProtectedString(StringTable.STR_IF_ENABLED_SWITCH_TO_AXE_WHEN_THE)
            .appendBoolean(false)
            .appendByte((byte) 1);
    this.booleanSetting4 = this.createBooleanSetting();
    this.intSetting = this.getIntSetting();
    this.booleanSetting5 = this.computeBooleanSetting();
    BooleanSetting booleanSetting9 = this.getBooleanSetting(StringTable.STR_AXESPAM);

    booleanSetting9.protectedString2 = StringTable.STR_AXE_SPAM;
    this.axeSpam =
        booleanSetting9.appendProtectedString(StringTable.STR_HITTING_WITH_AN_AXE_UNTIL_THE_PLAY);
    IntSetting intSetting5;
    (intSetting5 = this.getIntSetting(StringTable.STR_SPAMDELAY).appendInt(100)).size = 0;
    intSetting5.length = 600;
    this.spamDelay =
        intSetting5
            .withProtectedString(StringTable.STR_SPAM_DELAY)
            .append2(this.axeSpam, true)
            .appendProtectedString(StringTable.STR_DELAY_IN_MILLISECONDS_BEETWEEN_HIT);
  }

  public void setObject7(Object object7) {
    ShieldBreaker shieldBreaker2;
    if ((shieldBreaker2 = (ShieldBreaker) this.append()) != null) {
      shieldBreaker2.setObject7(object7);
    }
  }

  public long createLong() {
    return super.moduleFactory != null
        ? ((ShieldBreaker) super.moduleFactory).address
        : this.address;
  }

  public long computeLong() {
    return super.moduleFactory != null ? ((ShieldBreaker) super.moduleFactory).handle : this.handle;
  }

  public final void clearState() {
    long address2 = this.getLong();
    if (this.isActive3()
        && this.booleanSetting4 != null
        && this.booleanSetting4.isActive()
        && address2 - this.handle < 260L) {
      this.address = address2;
    }

    this.handle = address2;
  }

  public final boolean isActive() {
    long longValue = this.computeLong();
    if (this.axeSpam.isActive()) {
      return (this.getLong() - longValue > this.spamDelay.getIndex());
    } else {
      if (this.isActive3() && this.booleanSetting4 != null && this.booleanSetting4.isActive()) {
        long longValue2;
        long difference = (longValue2 = this.getLong()) - longValue;
        long difference2 = longValue2 - this.createLong();
        int index = this.intSetting.getIndex();
        if (difference >= index && difference < 260L && difference2 > 1000L) {
          return true;
        }
      }

      return (this.getLong() - longValue > 160L);
    }
  }

  public boolean matchesObject5(Object value) {
    ShieldBreaker shieldBreaker2;
    return (((shieldBreaker2 = (ShieldBreaker) this.append()) != null)
        && (shieldBreaker2.matchesObject5(value)));
  }

  public boolean isActive3() {
    return (this.shieldBreaker != null && this.shieldBreaker.getInt() == 1);
  }

  public boolean isActive4() {
    return (!(this.shieldBreaker.getInt() != 0 && this.shieldBreaker != null));
  }

  public boolean isActive8() {
    ShieldBreaker shieldBreaker2;
    return (((shieldBreaker2 = (ShieldBreaker) this.append()) != null)
        && (shieldBreaker2.isActive8()));
  }
}

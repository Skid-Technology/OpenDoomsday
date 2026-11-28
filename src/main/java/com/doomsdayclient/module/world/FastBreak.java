package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.fastbreak.FastBreakMode1_13;
import com.doomsdayclient.module.world.fastbreak.FastBreakMode1_14;
import com.doomsdayclient.module.world.fastbreak.FastBreakMode1_17;
import com.doomsdayclient.module.world.fastbreak.FastBreakMode1_8_9;
import com.doomsdayclient.module.world.fastbreak.FastBreakMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class FastBreak extends ClientModule {
  public IntSetting fastBreak;
  public FloatSetting speed2;
  public BooleanSetting bypass;
  public BooleanSetting ignoreBed;
  public BooleanSetting ignoreEndstone;

  public FastBreak(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_FASTBREAK, (byte) 7);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_BREAKDELAY)
                    .withProtectedString(StringTable.STR_BREAK_DELAY))
            .size =
        0;
    intSetting.length = 4;
    this.fastBreak = intSetting.appendInt(0);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_SPEED)).active = true;
    floatSetting.z = 100.0F;
    floatSetting.width = 200.0F;
    this.speed2 = floatSetting.appendFloat(120.0F);
    this.bypass =
        this.getBooleanSetting(StringTable.STR_BYPASS)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_BYPASS_SOME_ANTICHEATS_FOR_BREAK_D)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_IGNOREBED);

    booleanSetting3.protectedString2 = StringTable.STR_IGNORE_BED;
    this.ignoreBed = booleanSetting3.appendByte((byte) 1);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_IGNOREENDSTONE);

    booleanSetting4.protectedString2 = StringTable.STR_IGNORE_ENDSTONE;
    this.ignoreEndstone = booleanSetting4.appendByte((byte) 1);
  }

  public FastBreak(FastBreak fastBreak2) {
    super(fastBreak2);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_BREAKDELAY)
                    .withProtectedString(StringTable.STR_BREAK_DELAY))
            .size =
        0;
    intSetting.length = 4;
    this.fastBreak = intSetting.appendInt(0);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_SPEED)).active = true;
    floatSetting.z = 100.0F;
    floatSetting.width = 200.0F;
    this.speed2 = floatSetting.appendFloat(120.0F);
    this.bypass =
        this.getBooleanSetting(StringTable.STR_BYPASS)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_BYPASS_SOME_ANTICHEATS_FOR_BREAK_D)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_IGNOREBED);

    booleanSetting3.protectedString2 = StringTable.STR_IGNORE_BED;
    this.ignoreBed = booleanSetting3.appendByte((byte) 1);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_IGNOREENDSTONE);

    booleanSetting4.protectedString2 = StringTable.STR_IGNORE_ENDSTONE;
    this.ignoreEndstone = booleanSetting4.appendByte((byte) 1);
  }

  public static FastBreak getFastBreak(ModuleManager moduleManager2) {
    return new FastBreak(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    FastBreak moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (FastBreak) createObject(FastBreakMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (FastBreak) createObject(FastBreakMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (FastBreak) createObject(FastBreakMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (FastBreak) createObject(FastBreakMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (FastBreak) createObject(FastBreakMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FastBreak.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void setObject7(Object object7) {
    FastBreak fastBreak2;
    if ((fastBreak2 = this.append()) != null) {
      fastBreak2.setObject7(object7);
    }
  }

  public FastBreak append() {
    return (FastBreak) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

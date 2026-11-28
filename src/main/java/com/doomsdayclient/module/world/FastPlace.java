package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.fastplace.FastPlaceMode1_13;
import com.doomsdayclient.module.world.fastplace.FastPlaceMode1_14;
import com.doomsdayclient.module.world.fastplace.FastPlaceMode1_17;
import com.doomsdayclient.module.world.fastplace.FastPlaceMode1_8_9;
import com.doomsdayclient.module.world.fastplace.FastPlaceMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class FastPlace extends ClientModule {
  public RangeIntSetting fastPlace;
  public BooleanSetting blocks;
  public BooleanSetting items;
  public ModeSetting mode;
  public BooleanSetting preventUnnecessaryClicks;

  public FastPlace(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_FASTPLACE, (byte) 7);
    RangeIntSetting fastPlace2;
    (fastPlace2 = this.getRangeIntSetting(StringTable.STR_DELAY).append(2, 2)).capacity = 1;
    fastPlace2.offset = 4;
    this.fastPlace = fastPlace2;
    this.blocks = this.getBooleanSetting(StringTable.STR_BLOCKS).appendBoolean(true);
    this.items = this.getBooleanSetting(StringTable.STR_ITEMS).appendBoolean(true);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_OLD, StringTable.STR_NEW};

    modeSetting2.protectedStrings = protectedStrings2;
    this.mode = modeSetting2.appendInt(1).appendByte((byte) 1);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_PREVENTUNNECESSARYCLICKS);

    booleanSetting3.protectedString2 = StringTable.STR_PREVENT_UNNECESSARY_CLICKS;
    this.preventUnnecessaryClicks =
        booleanSetting3.appendBoolean(true).appendByte((byte) 1).build(this.mode, 1);
  }

  public FastPlace(FastPlace fastPlace2) {
    super(fastPlace2);
    RangeIntSetting fastPlace3;
    (fastPlace3 = this.getRangeIntSetting(StringTable.STR_DELAY).append(2, 2)).capacity = 1;
    fastPlace3.offset = 4;
    this.fastPlace = fastPlace3;
    this.blocks = this.getBooleanSetting(StringTable.STR_BLOCKS).appendBoolean(true);
    this.items = this.getBooleanSetting(StringTable.STR_ITEMS).appendBoolean(true);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_OLD, StringTable.STR_NEW};

    modeSetting2.protectedStrings = protectedStrings2;
    this.mode = modeSetting2.appendInt(1).appendByte((byte) 1);
    BooleanSetting booleanSetting3 =
        this.getBooleanSetting(StringTable.STR_PREVENTUNNECESSARYCLICKS);

    booleanSetting3.protectedString2 = StringTable.STR_PREVENT_UNNECESSARY_CLICKS;
    this.preventUnnecessaryClicks =
        booleanSetting3.appendBoolean(true).appendByte((byte) 1).build(this.mode, 1);
  }

  public static FastPlace getFastPlace(ModuleManager moduleManager2) {
    return new FastPlace(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    FastPlace moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (FastPlace) createObject(FastPlaceMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (FastPlace) createObject(FastPlaceMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (FastPlace) createObject(FastPlaceMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (FastPlace) createObject(FastPlaceMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (FastPlace) createObject(FastPlaceMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FastPlace.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void setObject7(Object object7) {
    FastPlace fastPlace2;
    if ((fastPlace2 = this.append()) != null) {
      fastPlace2.setObject7(object7);
    }
  }

  public FastPlace append() {
    return (FastPlace) super.append();
  }

  public boolean matchesObject5(Object value) {
    FastPlace fastPlace2;
    return (((fastPlace2 = this.append()) != null) && (fastPlace2.matchesObject5(value)));
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

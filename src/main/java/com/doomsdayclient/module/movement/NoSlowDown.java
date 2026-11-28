package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.noslowdown.NoSlowDownMode1_13;
import com.doomsdayclient.module.movement.noslowdown.NoSlowDownMode1_14;
import com.doomsdayclient.module.movement.noslowdown.NoSlowDownMode1_15;
import com.doomsdayclient.module.movement.noslowdown.NoSlowDownMode1_17;
import com.doomsdayclient.module.movement.noslowdown.NoSlowDownMode1_8_9;
import com.doomsdayclient.module.movement.noslowdown.NoSlowDownMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class NoSlowDown extends ClientModule {
  public final BooleanSetting noSlowDown;
  public final BooleanSetting ice;
  public final BooleanSetting slime;
  public final BooleanSetting bow;
  public final BooleanSetting eat;
  public final BooleanSetting drink;
  public final BooleanSetting block;
  public final FloatSetting cobwebVSpeed;
  public final FloatSetting webHorizontalSpeed;
  public final BooleanSetting spear;
  public final BooleanSetting honey;
  public final BooleanSetting spyglass;

  public static NoSlowDown getNoSlowDown(ModuleManager moduleManager2) {
    return new NoSlowDown(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoSlowDown moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (NoSlowDown) createObject(NoSlowDownMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoSlowDown) createObject(NoSlowDownMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoSlowDown) createObject(NoSlowDownMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (NoSlowDown) createObject(NoSlowDownMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoSlowDown) createObject(NoSlowDownMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoSlowDown) createObject(NoSlowDownMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoSlowDown.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public NoSlowDown(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOSLOWDOWN, (byte) 2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SOULSAND);

    booleanSetting3.protectedString2 = StringTable.STR_SOUL_SAND;
    this.noSlowDown = booleanSetting3.appendBoolean(true);
    this.ice = this.getBooleanSetting(StringTable.STR_ICE).appendBoolean(true);
    this.slime = this.getBooleanSetting(StringTable.STR_SLIME).appendBoolean(true);
    this.bow = this.getBooleanSetting(StringTable.STR_BOW).appendBoolean(true);
    this.eat = this.getBooleanSetting(StringTable.STR_EAT).appendBoolean(true);
    this.drink = this.getBooleanSetting(StringTable.STR_DRINK).appendBoolean(true);
    this.block = this.getBooleanSetting(StringTable.STR_BLOCK).appendBoolean(true);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.protectedString39);

    floatSetting2.protectedString2 = StringTable.STR_COBWEB_VSPEED;
    floatSetting2.z = 0.05F;
    FloatSetting cobwebVSpeed2;
    (cobwebVSpeed2 = floatSetting2.appendFloat(0.05F).withFloat(0.05F)).width = 1.0F;
    this.cobwebVSpeed = cobwebVSpeed2;
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_WEBHORIZONTALSPEED);

    floatSetting4.protectedString2 = StringTable.STR_COBWEB_HSPEED;
    floatSetting4.z = 0.25F;
    FloatSetting webHorizontalSpeed2;
    (webHorizontalSpeed2 = floatSetting4.appendFloat(0.25F).withFloat(0.25F)).width = 1.0F;
    this.webHorizontalSpeed = webHorizontalSpeed2;
    if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14_4, MinecraftVersion.V26_3)) {
      this.spear = this.getBooleanSetting(StringTable.STR_SPEAR).appendBoolean(true);
    } else {
      this.spear = null;
    }

    if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_16_5, MinecraftVersion.V26_3)) {
      this.honey = this.getBooleanSetting(StringTable.STR_HONEY).appendBoolean(true);
    } else {
      this.honey = null;
    }

    if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
      this.spyglass = this.getBooleanSetting(StringTable.STR_SPYGLASS).appendBoolean(true);
    } else {
      this.spyglass = null;
    }
  }

  public NoSlowDown(NoSlowDown noSlowDown2) {
    super(noSlowDown2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SOULSAND);

    booleanSetting3.protectedString2 = StringTable.STR_SOUL_SAND;
    this.noSlowDown = booleanSetting3.appendBoolean(true);
    this.ice = this.getBooleanSetting(StringTable.STR_ICE).appendBoolean(true);
    this.slime = this.getBooleanSetting(StringTable.STR_SLIME).appendBoolean(true);
    this.bow = this.getBooleanSetting(StringTable.STR_BOW).appendBoolean(true);
    this.eat = this.getBooleanSetting(StringTable.STR_EAT).appendBoolean(true);
    this.drink = this.getBooleanSetting(StringTable.STR_DRINK).appendBoolean(true);
    this.block = this.getBooleanSetting(StringTable.STR_BLOCK).appendBoolean(true);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.protectedString39);

    floatSetting2.protectedString2 = StringTable.STR_COBWEB_VSPEED;
    floatSetting2.z = 0.05F;
    FloatSetting cobwebVSpeed2;
    (cobwebVSpeed2 = floatSetting2.appendFloat(0.05F).withFloat(0.05F)).width = 1.0F;
    this.cobwebVSpeed = cobwebVSpeed2;
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_WEBHORIZONTALSPEED);

    floatSetting4.protectedString2 = StringTable.STR_COBWEB_HSPEED;
    floatSetting4.z = 0.25F;
    FloatSetting webHorizontalSpeed2;
    (webHorizontalSpeed2 = floatSetting4.appendFloat(0.25F).withFloat(0.25F)).width = 1.0F;
    this.webHorizontalSpeed = webHorizontalSpeed2;
    if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14_4, MinecraftVersion.V26_3)) {
      this.spear = this.getBooleanSetting(StringTable.STR_SPEAR).appendBoolean(true);
    } else {
      this.spear = null;
    }

    if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_16_5, MinecraftVersion.V26_3)) {
      this.honey = this.getBooleanSetting(StringTable.STR_HONEY).appendBoolean(true);
    } else {
      this.honey = null;
    }

    if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
      this.spyglass = this.getBooleanSetting(StringTable.STR_SPYGLASS).appendBoolean(true);
    } else {
      this.spyglass = null;
    }
  }

  public boolean matchesObject5(Object value) {
    NoSlowDown noSlowDown2;
    return (((noSlowDown2 = this.append()) != null) && (noSlowDown2.matchesObject5(value)));
  }

  public void execute2() {
    NoSlowDown noSlowDown2;
    if ((noSlowDown2 = this.append()) != null) {
      noSlowDown2.execute2();
    }
  }

  public NoSlowDown append() {
    return (NoSlowDown) super.append();
  }

  public boolean supportsObject(Object value, Object value2) {
    NoSlowDown noSlowDown2;
    return (((noSlowDown2 = this.append()) != null) && (noSlowDown2.supportsObject(value, value2)));
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

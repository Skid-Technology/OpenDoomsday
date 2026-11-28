package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.scaffold.ScaffoldMode1_13_1;
import com.doomsdayclient.module.player.scaffold.ScaffoldMode1_14;
import com.doomsdayclient.module.player.scaffold.ScaffoldMode1_17;
import com.doomsdayclient.module.player.scaffold.ScaffoldMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Scaffold extends ClientModule {
  public static int index = 0;
  public static int count = 1;
  public static int size = 2;
  public static int length = 3;
  public static int capacity = 4;
  public static int offset = 5;
  public final ModeSetting scaffold;
  public final DoubleSetting distance2;
  public final BooleanSetting spoofHotbar;
  public final BooleanSetting autoHotbar;
  public final BooleanSetting safeWalk;
  public final BooleanSetting sneakDown;
  public final BooleanSetting jumpTower;
  public final BooleanSetting jumpHorizontal;
  public final BooleanSetting noSprintJump;
  public final IntSetting delay;
  public final BooleanSetting noSprint;
  public final BooleanSetting diagonalNoSprint;
  public final BooleanSetting timerSlow;
  public final FloatSetting straightTimer;
  public final FloatSetting diagonalTimer;
  public final IntSetting sneakTicks;
  public final IntSetting placeTicks;
  public final BooleanSetting sneakSafe;
  public final IntSetting placeDelay;
  public final BooleanSetting fastSneak;
  public final BooleanSetting doublePredict;
  public final BooleanSetting doubleSneak;
  public int ticks;
  public int color;

  public Scaffold(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SCAFFOLD, (byte) 1);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_NCP,
          StringTable.STR_AACJUMP,
          StringTable.STR_AAC,
          StringTable.STR_SPARTANJUMP,
          StringTable.STR_SPARTAN,
          StringTable.STR_MATRIX
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting scaffold2;
    (scaffold2 = modeSetting2.appendInt(0)).visible = true;
    this.scaffold = scaffold2;
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_DISTANCE).appendDouble(0.5)).minX = 0.0;
    doubleSetting.z = 5.0;
    this.distance2 = doubleSetting.build(this.scaffold, index);
    this.spoofHotbar = this.getBooleanSetting(StringTable.STR_SPOOFHOTBAR).appendBoolean(true);
    this.autoHotbar = this.getBooleanSetting(StringTable.STR_AUTOHOTBAR).appendBoolean(true);
    this.safeWalk =
        this.getBooleanSetting(StringTable.STR_SAFEWALK)
            .appendBoolean(true)
            .build(this.scaffold, index);
    this.sneakDown = this.getBooleanSetting(StringTable.STR_SNEAKDOWN).build(this.scaffold, index);
    this.jumpTower =
        this.getBooleanSetting(StringTable.STR_JUMPTOWER)
            .appendBoolean(true)
            .build(this.scaffold, index);
    this.jumpHorizontal =
        this.getBooleanSetting(StringTable.STR_JUMPHORIZONTAL)
            .appendBoolean(true)
            .build(this.scaffold, index, size, capacity);
    this.noSprintJump =
        this.getBooleanSetting(StringTable.STR_NOSPRINTJUMP).build(this.scaffold, index);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY).appendInt(60)).size = 40;
    intSetting.length = 150;
    this.delay = intSetting.build(this.scaffold, 0, count, length);
    this.noSprint =
        this.getBooleanSetting(StringTable.STR_NOSPRINT)
            .build(this.scaffold, count, size, length, capacity, offset);
    this.diagonalNoSprint =
        this.getBooleanSetting(StringTable.STR_DIAGONALNOSPRINT)
            .build(this.scaffold, count, size, length, capacity, offset);
    this.timerSlow =
        this.getBooleanSetting(StringTable.STR_TIMERSLOW).build(this.scaffold, count, length);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_STRAIGHTTIMER)).z = 0.2F;
    FloatSetting floatSetting2;
    (floatSetting2 = floatSetting.appendFloat(0.95F)).width = 1.0F;
    this.straightTimer = floatSetting2.build(this.scaffold, count, length);
    FloatSetting floatSetting3;
    (floatSetting3 = this.getFloatSetting(StringTable.STR_DIAGONALTIMER)).z = 0.2F;
    FloatSetting floatSetting4;
    (floatSetting4 = floatSetting3.appendFloat(0.95F)).width = 1.0F;
    this.diagonalTimer = floatSetting4.build(this.scaffold, count, length);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_SNEAKTICKS).appendInt(2)).size = 0;
    intSetting2.length = 8;
    this.sneakTicks = intSetting2.build(this.scaffold, length);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_PLACETICKS).appendInt(7)).size = 3;
    intSetting3.length = 10;
    this.placeTicks = intSetting3.build(this.scaffold, capacity);
    this.sneakSafe =
        this.getBooleanSetting(StringTable.STR_SNEAKSAFE)
            .appendBoolean(true)
            .build(this.scaffold, size, capacity);
    IntSetting intSetting4;
    (intSetting4 = this.getIntSetting(StringTable.STR_PLACEDELAY).appendInt(5)).size = 0;
    intSetting4.length = 8;
    this.placeDelay = intSetting4.build(this.scaffold, offset);
    this.fastSneak =
        this.getBooleanSetting(StringTable.STR_FASTSNEAK)
            .appendBoolean(true)
            .build(this.scaffold, offset);
    this.doublePredict =
        this.getBooleanSetting(StringTable.STR_DOUBLEPREDICT)
            .appendBoolean(true)
            .build(this.scaffold, offset);
    this.doubleSneak =
        this.getBooleanSetting(StringTable.STR_DOUBLESNEAK)
            .appendBoolean(true)
            .build(this.scaffold, offset);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public Scaffold(Scaffold scaffold2) {
    super(scaffold2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_NCP,
          StringTable.STR_AACJUMP,
          StringTable.STR_AAC,
          StringTable.STR_SPARTANJUMP,
          StringTable.STR_SPARTAN,
          StringTable.STR_MATRIX
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting scaffold3;
    (scaffold3 = modeSetting2.appendInt(0)).visible = true;
    this.scaffold = scaffold3;
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_DISTANCE).appendDouble(0.5)).minX = 0.0;
    doubleSetting.z = 5.0;
    this.distance2 = doubleSetting.build(this.scaffold, index);
    this.spoofHotbar = this.getBooleanSetting(StringTable.STR_SPOOFHOTBAR).appendBoolean(true);
    this.autoHotbar = this.getBooleanSetting(StringTable.STR_AUTOHOTBAR).appendBoolean(true);
    this.safeWalk =
        this.getBooleanSetting(StringTable.STR_SAFEWALK)
            .appendBoolean(true)
            .build(this.scaffold, index);
    this.sneakDown = this.getBooleanSetting(StringTable.STR_SNEAKDOWN).build(this.scaffold, index);
    this.jumpTower =
        this.getBooleanSetting(StringTable.STR_JUMPTOWER)
            .appendBoolean(true)
            .build(this.scaffold, index);
    this.jumpHorizontal =
        this.getBooleanSetting(StringTable.STR_JUMPHORIZONTAL)
            .appendBoolean(true)
            .build(this.scaffold, index, size, capacity);
    this.noSprintJump =
        this.getBooleanSetting(StringTable.STR_NOSPRINTJUMP).build(this.scaffold, index);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY).appendInt(60)).size = 40;
    intSetting.length = 150;
    this.delay = intSetting.build(this.scaffold, 0, count, length);
    this.noSprint =
        this.getBooleanSetting(StringTable.STR_NOSPRINT)
            .build(this.scaffold, count, size, length, capacity, offset);
    this.diagonalNoSprint =
        this.getBooleanSetting(StringTable.STR_DIAGONALNOSPRINT)
            .build(this.scaffold, count, size, length, capacity, offset);
    this.timerSlow =
        this.getBooleanSetting(StringTable.STR_TIMERSLOW).build(this.scaffold, count, length);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_STRAIGHTTIMER)).z = 0.2F;
    FloatSetting floatSetting2;
    (floatSetting2 = floatSetting.appendFloat(0.95F)).width = 1.0F;
    this.straightTimer = floatSetting2.build(this.scaffold, count, length);
    FloatSetting floatSetting3;
    (floatSetting3 = this.getFloatSetting(StringTable.STR_DIAGONALTIMER)).z = 0.2F;
    FloatSetting floatSetting4;
    (floatSetting4 = floatSetting3.appendFloat(0.95F)).width = 1.0F;
    this.diagonalTimer = floatSetting4.build(this.scaffold, count, length);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_SNEAKTICKS).appendInt(2)).size = 0;
    intSetting2.length = 8;
    this.sneakTicks = intSetting2.build(this.scaffold, length);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_PLACETICKS).appendInt(7)).size = 3;
    intSetting3.length = 10;
    this.placeTicks = intSetting3.build(this.scaffold, capacity);
    this.sneakSafe =
        this.getBooleanSetting(StringTable.STR_SNEAKSAFE)
            .appendBoolean(true)
            .build(this.scaffold, size, capacity);
    IntSetting intSetting4;
    (intSetting4 = this.getIntSetting(StringTable.STR_PLACEDELAY).appendInt(5)).size = 0;
    intSetting4.length = 8;
    this.placeDelay = intSetting4.build(this.scaffold, offset);
    this.fastSneak =
        this.getBooleanSetting(StringTable.STR_FASTSNEAK)
            .appendBoolean(true)
            .build(this.scaffold, offset);
    this.doublePredict =
        this.getBooleanSetting(StringTable.STR_DOUBLEPREDICT)
            .appendBoolean(true)
            .build(this.scaffold, offset);
    this.doubleSneak =
        this.getBooleanSetting(StringTable.STR_DOUBLESNEAK)
            .appendBoolean(true)
            .build(this.scaffold, offset);
  }

  public static Scaffold getScaffold(ModuleManager moduleManager2) {
    return new Scaffold(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Scaffold moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Scaffold) createObject(ScaffoldMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Scaffold) createObject(ScaffoldMode1_13_1.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Scaffold) createObject(ScaffoldMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Scaffold) createObject(ScaffoldMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Scaffold.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void setObject7(Object object7) {
    Scaffold scaffold2;
    if ((scaffold2 = this.append()) != null) {
      scaffold2.setObject7(object7);
    }
  }

  public boolean matchesObject5(Object value) {
    Scaffold scaffold2;
    return (((scaffold2 = this.append()) != null) && (scaffold2.matchesObject5(value)));
  }

  public Scaffold append() {
    return (Scaffold) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

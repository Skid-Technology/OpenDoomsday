package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.reach.ReachMode1_13;
import com.doomsdayclient.module.combat.reach.ReachMode1_14;
import com.doomsdayclient.module.combat.reach.ReachMode1_17;
import com.doomsdayclient.module.combat.reach.ReachMode1_8_9;
import com.doomsdayclient.module.combat.reach.ReachMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class Reach extends ClientModule {
  public final FloatSetting reach;
  public final FloatSetting entitiesReach;
  public final BooleanSetting booleanSetting2;
  public final BooleanSetting booleanSetting3;
  public final BooleanSetting booleanSetting4;
  public final FloatSetting floatSetting;
  public final FloatSetting floatSetting2;
  public final BooleanSetting onlyWhenSprint;

  public static Reach getReach(ModuleManager moduleManager2) {
    return new Reach(moduleManager2);
  }

  private BooleanSetting readBooleanSetting() {
    return this.getBooleanSetting(StringTable.STR_COMBO)
        .appendBoolean(false)
        .appendProtectedString(StringTable.STR_DO_FIRST_HIT_WITH_DEFAULT_REACH_NE);
  }

  private FloatSetting getFloatSetting() {
    return null;
  }

  private FloatSetting readFloatSetting() {
    return null;
  }

  private BooleanSetting buildBooleanSetting() {
    return null;
  }

  private BooleanSetting createBooleanSetting() {
    return null;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Reach moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Reach) createObject(ReachMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Reach) createObject(ReachMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Reach) createObject(ReachMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Reach) createObject(ReachMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Reach) createObject(ReachMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Reach.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Reach(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_REACH, (byte) 3);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_BLOCKSREACH);

    floatSetting4.protectedString2 = StringTable.STR_BLOCKS;
    FloatSetting floatSetting5;
    (floatSetting5 = floatSetting4.appendFloat(4.5F)).z = 3.0F;
    floatSetting5.width = 8.0F;
    FloatSetting reach2 = floatSetting5.withFloat(3.0F);

    reach2.protectedString4 = StringTable.STR_DEFAULT2;
    this.reach = reach2;
    FloatSetting floatSetting6 = this.getFloatSetting(StringTable.STR_ENTITIESREACH);

    floatSetting6.protectedString2 = StringTable.STR_ENTITIES;
    FloatSetting floatSetting7;
    (floatSetting7 = floatSetting6.appendFloat(3.0F)).z = 2.0F;
    floatSetting7.width = 7.0F;
    FloatSetting entitiesReach2 = floatSetting7.withFloat(2.0F);

    entitiesReach2.protectedString4 = StringTable.STR_DEFAULT2;
    this.entitiesReach = entitiesReach2;
    this.booleanSetting2 = this.readBooleanSetting();
    this.booleanSetting3 = this.buildBooleanSetting();
    this.booleanSetting4 = this.createBooleanSetting();
    this.floatSetting = this.getFloatSetting();
    this.floatSetting2 = this.readFloatSetting();
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_ONLYWHENSPRINT);

    booleanSetting6.protectedString2 = StringTable.STR_ONLY_WHEN_SPRINTING;
    this.onlyWhenSprint = booleanSetting6.appendBoolean(false);
  }

  public Reach(Reach reach2) {
    super(reach2);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_BLOCKSREACH);

    floatSetting4.protectedString2 = StringTable.STR_BLOCKS;
    FloatSetting floatSetting5;
    (floatSetting5 = floatSetting4.appendFloat(4.5F)).z = 3.0F;
    floatSetting5.width = 8.0F;
    FloatSetting reach3 = floatSetting5.withFloat(3.0F);

    reach3.protectedString4 = StringTable.STR_DEFAULT2;
    this.reach = reach3;
    FloatSetting floatSetting6 = this.getFloatSetting(StringTable.STR_ENTITIESREACH);

    floatSetting6.protectedString2 = StringTable.STR_ENTITIES;
    FloatSetting floatSetting7;
    (floatSetting7 = floatSetting6.appendFloat(3.0F)).z = 2.0F;
    floatSetting7.width = 7.0F;
    FloatSetting entitiesReach2 = floatSetting7.withFloat(2.0F);

    entitiesReach2.protectedString4 = StringTable.STR_DEFAULT2;
    this.entitiesReach = entitiesReach2;
    this.booleanSetting2 = this.readBooleanSetting();
    this.booleanSetting3 = this.buildBooleanSetting();
    this.booleanSetting4 = this.createBooleanSetting();
    this.floatSetting = this.getFloatSetting();
    this.floatSetting2 = this.readFloatSetting();
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_ONLYWHENSPRINT);

    booleanSetting6.protectedString2 = StringTable.STR_ONLY_WHEN_SPRINTING;
    this.onlyWhenSprint = booleanSetting6.appendBoolean(false);
  }

  public double getDouble(Object value) {
    Reach reach2;
    return (reach2 = (Reach) this.append()) != null ? reach2.getDouble(value) : 0.0;
  }

  @Override
  public float createFloat() {
    return 115.0F;
  }

  @Override
  public float getFloat() {
    return 115.0F;
  }

  public static double createDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      double doubleValue7,
      double doubleValue8) {
    doubleValue -= doubleValue3;
    doubleValue2 -= doubleValue4;
    doubleValue5 -= doubleValue7;
    doubleValue6 -= doubleValue8;
    double doubleValue9;
    if ((doubleValue9 =
            MathHelper.lookupDouble(
                MathHelper.getDouble10(
                    (doubleValue * doubleValue5 + doubleValue2 * doubleValue6)
                        / (MathHelper.getDouble7(
                                doubleValue * doubleValue + doubleValue2 * doubleValue2)
                            * MathHelper.getDouble7(
                                doubleValue5 * doubleValue5 + doubleValue6 * doubleValue6)))))
        > 90.0) {
      doubleValue9 -= 180.0;
    }

    return MathHelper.getDouble2(doubleValue9);
  }
}

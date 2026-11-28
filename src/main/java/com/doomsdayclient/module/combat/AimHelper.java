package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.aimhelper.AimHelperMode1_13;
import com.doomsdayclient.module.combat.aimhelper.AimHelperMode1_14;
import com.doomsdayclient.module.combat.aimhelper.AimHelperMode1_17;
import com.doomsdayclient.module.combat.aimhelper.AimHelperMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class AimHelper extends ClientModule {
  public final FloatSetting aimHelper;
  public final FloatSetting horizontalSpeed;
  public final FloatSetting verticalSlow;
  public final FloatSetting horizontalSlow;
  public final FloatSetting fov;
  public final FloatSetting range2;
  public final BooleanSetting onlyWeapon;
  public final BooleanSetting noSlowWhenFastMove;
  public final FloatSetting noSlowdownFactor;
  public final BooleanSetting players;
  public final BooleanSetting mobs;
  public final BooleanSetting animals;
  public final BooleanSetting renderTargetHitbox;

  public static AimHelper getAimHelper(ModuleManager moduleManager2) {
    return new AimHelper(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AimHelper moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AimHelper) createObject(AimHelperMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AimHelper) createObject(AimHelperMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AimHelper) createObject(AimHelperMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AimHelper) createObject(AimHelperMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AimHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AimHelper(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AIMHELPER, (byte) 3);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_VERTICALSPEED)).z = 0.0F;
    floatSetting.width = 2.0F;
    FloatSetting aimHelper2 = floatSetting.appendFloat(0.5F);

    aimHelper2.protectedString2 = StringTable.STR_VERTICAL_SPEED;
    this.aimHelper = aimHelper2;
    FloatSetting floatSetting3;
    (floatSetting3 = this.getFloatSetting(StringTable.STR_HORIZONTALSPEED)).z = 0.0F;
    floatSetting3.width = 2.0F;
    FloatSetting horizontalSpeed2 = floatSetting3.appendFloat(0.5F);

    horizontalSpeed2.protectedString2 = StringTable.STR_HORIZONTAL_SPEED;
    this.horizontalSpeed = horizontalSpeed2;
    FloatSetting floatSetting4;
    (floatSetting4 = this.getFloatSetting(StringTable.STR_VERTICALSLOW)).z = 0.0F;
    floatSetting4.width = 2.0F;
    FloatSetting verticalSlow2 = floatSetting4.appendFloat(0.5F);

    verticalSlow2.protectedString2 = StringTable.STR_VERTICAL_SLOW;
    this.verticalSlow = verticalSlow2;
    FloatSetting floatSetting5;
    (floatSetting5 = this.getFloatSetting(StringTable.STR_HORIZONTALSLOW)).z = 0.0F;
    floatSetting5.width = 2.0F;
    FloatSetting horizontalSlow2 = floatSetting5.appendFloat(0.5F);

    horizontalSlow2.protectedString2 = StringTable.STR_HORIZONTAL_SLOW;
    this.horizontalSlow = horizontalSlow2;
    FloatSetting floatSetting6;
    (floatSetting6 = this.getFloatSetting(StringTable.STR_FOV2)).z = 0.0F;
    floatSetting6.width = 360.0F;
    this.fov = floatSetting6.appendFloat(120.0F);
    FloatSetting floatSetting7;
    (floatSetting7 = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting7.width = 6.0F;
    this.range2 = floatSetting7.appendFloat(4.0F);
    BooleanSetting onlyWeapon2 =
        this.getBooleanSetting(StringTable.STR_ONLYWEAPON).appendBoolean(false);

    onlyWeapon2.protectedString2 = StringTable.STR_ONLY_WEAPON;
    this.onlyWeapon = onlyWeapon2;
    BooleanSetting booleanSetting4 =
        this.getBooleanSetting(StringTable.STR_NOSLOWWHENFASTMOVE).appendBoolean(false);

    booleanSetting4.protectedString2 = StringTable.STR_NO_SLOWDOWN_WHEN_FAST_MOUSE_MOVE;
    this.noSlowWhenFastMove = booleanSetting4.appendByte((byte) 1);
    FloatSetting floatSetting8 = this.getFloatSetting(StringTable.STR_NOSLOWDOWNFACTOR);

    floatSetting8.protectedString2 = StringTable.STR_NO_SLOWDOWN_FACTOR;
    floatSetting8.z = 2.0F;
    floatSetting8.width = 8.0F;
    this.noSlowdownFactor = floatSetting8.appendFloat(5.0F);
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.mobs = this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(false);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    BooleanSetting renderTargetHitbox2 =
        this.getBooleanSetting(StringTable.STR_RENDERTARGETHITBOX)
            .appendBoolean(false)
            .appendByte((byte) 1);

    renderTargetHitbox2.protectedString2 = StringTable.STR_RENDER_TARGET_HITBOX;
    this.renderTargetHitbox = renderTargetHitbox2;
  }

  public AimHelper(AimHelper aimHelper2) {
    super(aimHelper2);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_VERTICALSPEED)).z = 0.0F;
    floatSetting.width = 2.0F;
    FloatSetting aimHelper3 = floatSetting.appendFloat(0.5F);

    aimHelper3.protectedString2 = StringTable.STR_VERTICAL_SPEED;
    this.aimHelper = aimHelper3;
    FloatSetting floatSetting3;
    (floatSetting3 = this.getFloatSetting(StringTable.STR_HORIZONTALSPEED)).z = 0.0F;
    floatSetting3.width = 2.0F;
    FloatSetting horizontalSpeed2 = floatSetting3.appendFloat(0.5F);

    horizontalSpeed2.protectedString2 = StringTable.STR_HORIZONTAL_SPEED;
    this.horizontalSpeed = horizontalSpeed2;
    FloatSetting floatSetting4;
    (floatSetting4 = this.getFloatSetting(StringTable.STR_VERTICALSLOW)).z = 0.0F;
    floatSetting4.width = 2.0F;
    FloatSetting verticalSlow2 = floatSetting4.appendFloat(0.5F);

    verticalSlow2.protectedString2 = StringTable.STR_VERTICAL_SLOW;
    this.verticalSlow = verticalSlow2;
    FloatSetting floatSetting5;
    (floatSetting5 = this.getFloatSetting(StringTable.STR_HORIZONTALSLOW)).z = 0.0F;
    floatSetting5.width = 2.0F;
    FloatSetting horizontalSlow2 = floatSetting5.appendFloat(0.5F);

    horizontalSlow2.protectedString2 = StringTable.STR_HORIZONTAL_SLOW;
    this.horizontalSlow = horizontalSlow2;
    FloatSetting floatSetting6;
    (floatSetting6 = this.getFloatSetting(StringTable.STR_FOV2)).z = 0.0F;
    floatSetting6.width = 360.0F;
    this.fov = floatSetting6.appendFloat(120.0F);
    FloatSetting floatSetting7;
    (floatSetting7 = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting7.width = 6.0F;
    this.range2 = floatSetting7.appendFloat(4.0F);
    BooleanSetting onlyWeapon2 =
        this.getBooleanSetting(StringTable.STR_ONLYWEAPON).appendBoolean(false);

    onlyWeapon2.protectedString2 = StringTable.STR_ONLY_WEAPON;
    this.onlyWeapon = onlyWeapon2;
    BooleanSetting booleanSetting4 =
        this.getBooleanSetting(StringTable.STR_NOSLOWWHENFASTMOVE).appendBoolean(false);

    booleanSetting4.protectedString2 = StringTable.STR_NO_SLOWDOWN_WHEN_FAST_MOUSE_MOVE;
    this.noSlowWhenFastMove = booleanSetting4.appendByte((byte) 1);
    FloatSetting floatSetting8 = this.getFloatSetting(StringTable.STR_NOSLOWDOWNFACTOR);

    floatSetting8.protectedString2 = StringTable.STR_NO_SLOWDOWN_FACTOR;
    floatSetting8.z = 2.0F;
    floatSetting8.width = 8.0F;
    this.noSlowdownFactor = floatSetting8.appendFloat(5.0F);
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.mobs = this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(false);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    BooleanSetting renderTargetHitbox2 =
        this.getBooleanSetting(StringTable.STR_RENDERTARGETHITBOX)
            .appendBoolean(false)
            .appendByte((byte) 1);

    renderTargetHitbox2.protectedString2 = StringTable.STR_RENDER_TARGET_HITBOX;
    this.renderTargetHitbox = renderTargetHitbox2;
  }

  public boolean matchesObject(Object value, double doubleValue, double doubleValue2) {
    AimHelper aimHelper2;
    return (((aimHelper2 = (AimHelper) this.append()) != null)
        && (aimHelper2.matchesObject(value, doubleValue, doubleValue2)));
  }
}

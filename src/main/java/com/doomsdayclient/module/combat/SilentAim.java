package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.silentaim.SilentAimMode1_13;
import com.doomsdayclient.module.combat.silentaim.SilentAimMode1_14;
import com.doomsdayclient.module.combat.silentaim.SilentAimMode1_17;
import com.doomsdayclient.module.combat.silentaim.SilentAimMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.text.StringTable;

public class SilentAim extends ClientModule {
  public final FloatSetting silentAim;
  public final PrecisionFloatSetting fov;
  public final FloatSetting range2;
  public final BooleanSetting focusMOde;
  public final BooleanSetting onlyWeapon;
  public final BooleanSetting whenMining;
  public final BooleanSetting cancelWhenLookAtHitbox;
  public final BooleanSetting players;
  public final BooleanSetting mobs;
  public final BooleanSetting animals;
  public final BooleanSetting renderTargetHitbox;

  public static SilentAim getSilentAim(ModuleManager moduleManager2) {
    return new SilentAim(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    SilentAim moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (SilentAim) createObject(SilentAimMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (SilentAim) createObject(SilentAimMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (SilentAim) createObject(SilentAimMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (SilentAim) createObject(SilentAimMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(SilentAim.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private SilentAim(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SILENTAIM, (byte) 3);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FACTOR)).z = 1.0F;
    floatSetting.width = 4.0F;
    this.silentAim = floatSetting.appendFloat(2.8F);
    PrecisionFloatSetting precisionFloatSett;
    (precisionFloatSett = this.getPrecisionFloatSett(StringTable.STR_FOV2)).height = 20.0F;
    precisionFloatSett.yaw = 90.0F;
    this.fov = precisionFloatSett.append(50.0F, 70.0F).appendFloat(16.0F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting2.width = 6.0F;
    this.range2 = floatSetting2.appendFloat(4.0F);
    BooleanSetting focusMOde2 =
        this.getBooleanSetting(StringTable.STR_FOCUSMODE).appendBoolean(true);

    focusMOde2.protectedString2 = StringTable.STR_FOCUS_MODE;
    this.focusMOde = focusMOde2;
    BooleanSetting onlyWeapon2 =
        this.getBooleanSetting(StringTable.STR_ONLYWEAPON).appendBoolean(false);

    onlyWeapon2.protectedString2 = StringTable.STR_ONLY_WEAPON;
    this.onlyWeapon = onlyWeapon2;
    BooleanSetting whenMining2 =
        this.getBooleanSetting(StringTable.STR_WHENMINING).appendBoolean(true);

    whenMining2.protectedString2 = StringTable.STR_WHEN_MINING;
    this.whenMining = whenMining2;
    BooleanSetting cancelWhenLookAtHitbox2 =
        this.getBooleanSetting(StringTable.STR_CANCELWHENLOOKATHITBOX).appendBoolean(true);

    cancelWhenLookAtHitbox2.protectedString2 = StringTable.STR_CANCEL_WHEN_LOOK_AT_HITBOX;
    this.cancelWhenLookAtHitbox = cancelWhenLookAtHitbox2;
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

  public SilentAim(SilentAim silentAim2) {
    super(silentAim2);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FACTOR)).z = 1.0F;
    floatSetting.width = 4.0F;
    this.silentAim = floatSetting.appendFloat(2.8F);
    PrecisionFloatSetting precisionFloatSett;
    (precisionFloatSett = this.getPrecisionFloatSett(StringTable.STR_FOV2)).height = 20.0F;
    precisionFloatSett.yaw = 90.0F;
    this.fov = precisionFloatSett.append(50.0F, 70.0F).appendFloat(16.0F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_RANGE)).z = 1.0F;
    floatSetting2.width = 6.0F;
    this.range2 = floatSetting2.appendFloat(4.0F);
    BooleanSetting focusMOde2 =
        this.getBooleanSetting(StringTable.STR_FOCUSMODE).appendBoolean(true);

    focusMOde2.protectedString2 = StringTable.STR_FOCUS_MODE;
    this.focusMOde = focusMOde2;
    BooleanSetting onlyWeapon2 =
        this.getBooleanSetting(StringTable.STR_ONLYWEAPON).appendBoolean(false);

    onlyWeapon2.protectedString2 = StringTable.STR_ONLY_WEAPON;
    this.onlyWeapon = onlyWeapon2;
    BooleanSetting whenMining2 =
        this.getBooleanSetting(StringTable.STR_WHENMINING).appendBoolean(true);

    whenMining2.protectedString2 = StringTable.STR_WHEN_MINING;
    this.whenMining = whenMining2;
    BooleanSetting cancelWhenLookAtHitbox2 =
        this.getBooleanSetting(StringTable.STR_CANCELWHENLOOKATHITBOX).appendBoolean(true);

    cancelWhenLookAtHitbox2.protectedString2 = StringTable.STR_CANCEL_WHEN_LOOK_AT_HITBOX;
    this.cancelWhenLookAtHitbox = cancelWhenLookAtHitbox2;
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

  public boolean isActive() {
    SilentAim silentAim2;
    return (((silentAim2 = (SilentAim) this.append()) != null) && (silentAim2.isActive()));
  }
}

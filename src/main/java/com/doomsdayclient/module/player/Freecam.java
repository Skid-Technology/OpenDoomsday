package com.doomsdayclient.module.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.freecam.FreecamMode1_13;
import com.doomsdayclient.module.player.freecam.FreecamMode1_14;
import com.doomsdayclient.module.player.freecam.FreecamMode1_17;
import com.doomsdayclient.module.player.freecam.FreecamMode1_19_3;
import com.doomsdayclient.module.player.freecam.FreecamMode1_21_2;
import com.doomsdayclient.module.player.freecam.FreecamMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.text.StringTable;

public class Freecam extends ClientModule {
  public static final int COUNT = -112233;
  public DoubleSetting freecam;
  public DoubleSetting vSpeed;
  public BooleanSetting rotation;
  public BooleanSetting arrowMove;
  public BooleanSetting cancelMove;
  public BooleanSetting cancelInteract;
  public BooleanSetting disableOnDamage;
  public BooleanSetting disableOnDeath;
  public BooleanSetting renderSelf;
  public BooleanSetting playerTracing;
  public float height;

  public Freecam(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_FREECAM, (byte) 1);
    DoubleSetting freecam2;
    (freecam2 = this.getDoubleSetting(StringTable.STR_HSPEED).appendDouble(0.75)).minX = 0.25;
    freecam2.z = 2.0;
    this.freecam = freecam2;
    DoubleSetting vSpeed2;
    (vSpeed2 = this.getDoubleSetting(StringTable.STR_VSPEED).appendDouble(0.75)).minX = 0.25;
    vSpeed2.z = 2.0;
    this.vSpeed = vSpeed2;
    this.rotation = this.getBooleanSetting(StringTable.STR_ROTATION);
    BooleanSetting arrowMove2 = this.getBooleanSetting(StringTable.STR_ARROWMOVE);

    arrowMove2.protectedString2 = StringTable.STR_ARROW_MOVE;
    this.arrowMove = arrowMove2;
    BooleanSetting cancelMove2 = this.getBooleanSetting(StringTable.STR_CANCELMOVE);

    cancelMove2.protectedString2 = StringTable.STR_CANCEL_MOVE;
    this.cancelMove = cancelMove2;
    BooleanSetting cancelInteract2 = this.getBooleanSetting(StringTable.STR_CANCELINTERACT);

    cancelInteract2.protectedString2 = StringTable.STR_CANCEL_INTERACT;
    this.cancelInteract = cancelInteract2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_DISABLEONDAMAGE);

    booleanSetting3.protectedString2 = StringTable.STR_DISABLE_ON_DAMAGE;
    this.disableOnDamage = booleanSetting3.appendBoolean(false);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_DISABLEONDEATH);

    booleanSetting4.protectedString2 = StringTable.STR_DISABLE_ON_DEATH;
    this.disableOnDeath = booleanSetting4.appendBoolean(false);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_RENDERSELF);

    booleanSetting5.protectedString2 = StringTable.STR_RENDER_SELF;
    this.renderSelf = booleanSetting5.appendBoolean(true).appendByte((byte) 1);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_PLAYERTRACING);

    booleanSetting6.protectedString2 = StringTable.STR_PLAYER_TRACING;
    this.playerTracing = booleanSetting6.appendBoolean(false);
  }

  public Freecam(Freecam freecam2) {
    super(freecam2);
    DoubleSetting freecam3;
    (freecam3 = this.getDoubleSetting(StringTable.STR_HSPEED).appendDouble(0.75)).minX = 0.25;
    freecam3.z = 2.0;
    this.freecam = freecam3;
    DoubleSetting vSpeed2;
    (vSpeed2 = this.getDoubleSetting(StringTable.STR_VSPEED).appendDouble(0.75)).minX = 0.25;
    vSpeed2.z = 2.0;
    this.vSpeed = vSpeed2;
    this.rotation = this.getBooleanSetting(StringTable.STR_ROTATION);
    BooleanSetting arrowMove2 = this.getBooleanSetting(StringTable.STR_ARROWMOVE);

    arrowMove2.protectedString2 = StringTable.STR_ARROW_MOVE;
    this.arrowMove = arrowMove2;
    BooleanSetting cancelMove2 = this.getBooleanSetting(StringTable.STR_CANCELMOVE);

    cancelMove2.protectedString2 = StringTable.STR_CANCEL_MOVE;
    this.cancelMove = cancelMove2;
    BooleanSetting cancelInteract2 = this.getBooleanSetting(StringTable.STR_CANCELINTERACT);

    cancelInteract2.protectedString2 = StringTable.STR_CANCEL_INTERACT;
    this.cancelInteract = cancelInteract2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_DISABLEONDAMAGE);

    booleanSetting3.protectedString2 = StringTable.STR_DISABLE_ON_DAMAGE;
    this.disableOnDamage = booleanSetting3.appendBoolean(false);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_DISABLEONDEATH);

    booleanSetting4.protectedString2 = StringTable.STR_DISABLE_ON_DEATH;
    this.disableOnDeath = booleanSetting4.appendBoolean(false);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_RENDERSELF);

    booleanSetting5.protectedString2 = StringTable.STR_RENDER_SELF;
    this.renderSelf = booleanSetting5.appendBoolean(true).appendByte((byte) 1);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_PLAYERTRACING);

    booleanSetting6.protectedString2 = StringTable.STR_PLAYER_TRACING;
    this.playerTracing = booleanSetting6.appendBoolean(false);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Freecam getFreecam(ModuleManager moduleManager2) {
    return new Freecam(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Freecam moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Freecam) createObject(FreecamMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Freecam) createObject(FreecamMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Freecam) createObject(FreecamMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
        moduleFactory3 = (Freecam) createObject(FreecamMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (Freecam) createObject(FreecamMode1_19_3.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Freecam) createObject(FreecamMode1_21_2.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Freecam.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean supportsObject(Object value, Object value2) {
    Freecam freecam2;
    return (((freecam2 = this.append()) != null) && (freecam2.supportsObject(value, value2)));
  }

  public boolean matchesObject(Object value, double doubleValue, double doubleValue2) {
    Freecam freecam2;
    return (((freecam2 = this.append()) != null)
        && (freecam2.matchesObject(value, doubleValue, doubleValue2)));
  }

  public boolean[] getBooleanArray(Object value) {
    Freecam freecam2;
    return (freecam2 = this.append()) != null ? freecam2.getBooleanArray(value) : null;
  }

  public Object[] createObjectArray(Object value, Object value2) {
    Freecam freecam2;
    return (freecam2 = this.append()) != null ? freecam2.createObjectArray(value, value2) : null;
  }

  public boolean isActive() {
    Freecam freecam2;
    return (!((freecam2 = this.append()) != null) || (freecam2.isActive()));
  }

  public boolean matchesObject5(Object value) {
    Freecam freecam2;
    return (((freecam2 = this.append()) != null) && (freecam2.matchesObject5(value)));
  }

  public boolean isActive3() {
    Freecam freecam2;
    return (!((freecam2 = this.append()) != null) || (freecam2.isActive3()));
  }

  public boolean matchesObject6(Object value) {
    Freecam freecam2;
    return (((freecam2 = this.append()) != null) && (freecam2.matchesObject6(value)));
  }

  public Freecam append() {
    return (Freecam) super.append();
  }

  public boolean matchesDouble(double doubleValue, double doubleValue2) {
    Freecam freecam2;
    return (((freecam2 = this.append()) != null)
        && (freecam2.matchesDouble(doubleValue, doubleValue2)));
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

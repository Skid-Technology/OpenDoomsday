package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.hitboxes.HitboxesMode1_13;
import com.doomsdayclient.module.combat.hitboxes.HitboxesMode1_14;
import com.doomsdayclient.module.combat.hitboxes.HitboxesMode1_17;
import com.doomsdayclient.module.combat.hitboxes.HitboxesMode1_20;
import com.doomsdayclient.module.combat.hitboxes.HitboxesMode1_8_9;
import com.doomsdayclient.module.combat.hitboxes.HitboxesMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.StringTable;

public class Hitboxes extends ClientModule {
  public final FloatSetting hitboxes;
  public final FloatSetting height;
  public final BooleanSetting invisible;
  public final BooleanSetting players;
  public final BooleanSetting staticHeight;
  public final BooleanSetting mobs;
  public final BooleanSetting animals;
  public final BooleanSetting others;
  public final FloatSetting distance2;
  public final FloatSetting fov;
  public final BooleanSetting swordOrAxe;
  public final BooleanSetting backtrack;
  public final IntSetting backtrackTicks;
  public final BooleanSetting booleanSetting2;
  public final ModeSetting modeSetting;
  public final BooleanSetting booleanSetting3;
  public final BooleanSetting booleanSetting4;
  public final BooleanSetting booleanSetting5;
  public final BooleanSetting booleanSetting6;

  private BooleanSetting readBooleanSetting() {
    return null;
  }

  private ModeSetting getModeSetting() {
    return null;
  }

  private BooleanSetting buildBooleanSetting() {
    return null;
  }

  private BooleanSetting createBooleanSetting() {
    return null;
  }

  private BooleanSetting computeBooleanSetting() {
    return null;
  }

  private BooleanSetting getBooleanSetting2() {
    return null;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Hitboxes getHitboxes(ModuleManager moduleManager2) {
    return new Hitboxes(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Hitboxes moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Hitboxes) createObject(HitboxesMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Hitboxes) createObject(HitboxesMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Hitboxes) createObject(HitboxesMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Hitboxes) createObject(HitboxesMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_19_4)) {
        moduleFactory3 = (Hitboxes) createObject(HitboxesMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Hitboxes) createObject(HitboxesMode1_20.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Hitboxes.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Hitboxes(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_HITBOXES, (byte) 3);
    FloatSetting hitboxes2;
    (hitboxes2 = this.getFloatSetting(StringTable.STR_WIDTH).appendFloat(200.0F)).z = 100.0F;
    hitboxes2.width = 600.0F;
    hitboxes2.active = true;
    this.hitboxes = hitboxes2;
    FloatSetting height2;
    (height2 = this.getFloatSetting(StringTable.STR_HEIGHT).appendFloat(150.0F)).z = 100.0F;
    height2.width = 200.0F;
    height2.active = true;
    this.height = height2;
    BooleanSetting invisible2 =
        this.getBooleanSetting(StringTable.STR_INVISIBLE).appendBoolean(false);

    invisible2.protectedString2 = StringTable.STR_INVISIBLE_HB;
    this.invisible = invisible2;
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    BooleanSetting booleanSetting8 =
        this.getBooleanSetting(StringTable.STR_STATICHEIGHT)
            .appendBoolean(false)
            .append2(this.players, true);

    booleanSetting8.protectedString2 = StringTable.STR_STATIC_HEIGHT;
    this.staticHeight = booleanSetting8.appendByte((byte) 1);
    this.mobs = this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(false);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    this.others =
        this.getBooleanSetting(StringTable.STR_OTHERS).appendBoolean(false).appendByte((byte) 1);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_DISTANCE)).z = 1.5F;
    floatSetting.width = 8.0F;
    this.distance2 = floatSetting.withFloat(1.5F).appendFloat(1.5F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_FOV2)).z = 50.0F;
    floatSetting2.width = 215.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(215.0F).appendFloat(215.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.fov = floatSetting4.appendByte((byte) 1);
    BooleanSetting swordOrAxe2 =
        this.getBooleanSetting(StringTable.STR_SWORDORAXE).appendBoolean(false);

    swordOrAxe2.protectedString2 = StringTable.STR_ONLY_WEAPON;
    this.swordOrAxe = swordOrAxe2;
    this.backtrack =
        this.getBooleanSetting(StringTable.STR_BACKTRACK).appendBoolean(false).appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_BACKTRACKTICKS)
                    .withProtectedString(StringTable.STR_BACKTRACK_TICKS))
            .size =
        1;
    intSetting.length = 20;
    this.backtrackTicks =
        intSetting.appendInt(3).append2(this.backtrack, true).appendByte((byte) 1);
    this.booleanSetting2 = this.readBooleanSetting();
    this.modeSetting = this.getModeSetting();
    this.booleanSetting3 = this.computeBooleanSetting();
    this.booleanSetting4 = this.buildBooleanSetting();
    this.booleanSetting5 = this.getBooleanSetting2();
    this.booleanSetting6 = this.createBooleanSetting();
  }

  public Hitboxes(Hitboxes hitboxes2) {
    super(hitboxes2);
    FloatSetting hitboxes3;
    (hitboxes3 = this.getFloatSetting(StringTable.STR_WIDTH).appendFloat(200.0F)).z = 100.0F;
    hitboxes3.width = 600.0F;
    hitboxes3.active = true;
    this.hitboxes = hitboxes3;
    FloatSetting height2;
    (height2 = this.getFloatSetting(StringTable.STR_HEIGHT).appendFloat(150.0F)).z = 100.0F;
    height2.width = 200.0F;
    height2.active = true;
    this.height = height2;
    BooleanSetting invisible2 =
        this.getBooleanSetting(StringTable.STR_INVISIBLE).appendBoolean(false);

    invisible2.protectedString2 = StringTable.STR_INVISIBLE_HB;
    this.invisible = invisible2;
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    BooleanSetting booleanSetting8 =
        this.getBooleanSetting(StringTable.STR_STATICHEIGHT)
            .appendBoolean(false)
            .append2(this.players, true);

    booleanSetting8.protectedString2 = StringTable.STR_STATIC_HEIGHT;
    this.staticHeight = booleanSetting8.appendByte((byte) 1);
    this.mobs = this.getBooleanSetting(StringTable.STR_MOBS).appendBoolean(false);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    this.others =
        this.getBooleanSetting(StringTable.STR_OTHERS).appendBoolean(false).appendByte((byte) 1);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_DISTANCE)).z = 1.5F;
    floatSetting.width = 8.0F;
    this.distance2 = floatSetting.withFloat(1.5F).appendFloat(1.5F);
    FloatSetting floatSetting2;
    (floatSetting2 = this.getFloatSetting(StringTable.STR_FOV2)).z = 50.0F;
    floatSetting2.width = 215.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(215.0F).appendFloat(215.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.fov = floatSetting4.appendByte((byte) 1);
    BooleanSetting swordOrAxe2 =
        this.getBooleanSetting(StringTable.STR_SWORDORAXE).appendBoolean(false);

    swordOrAxe2.protectedString2 = StringTable.STR_ONLY_WEAPON;
    this.swordOrAxe = swordOrAxe2;
    this.backtrack =
        this.getBooleanSetting(StringTable.STR_BACKTRACK).appendBoolean(false).appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_BACKTRACKTICKS)
                    .withProtectedString(StringTable.STR_BACKTRACK_TICKS))
            .size =
        1;
    intSetting.length = 20;
    this.backtrackTicks =
        intSetting.appendInt(3).append2(this.backtrack, true).appendByte((byte) 1);
    this.booleanSetting2 = this.readBooleanSetting();
    this.modeSetting = this.getModeSetting();
    this.booleanSetting3 = this.computeBooleanSetting();
    this.booleanSetting4 = this.buildBooleanSetting();
    this.booleanSetting5 = this.getBooleanSetting2();
    this.booleanSetting6 = this.createBooleanSetting();
  }

  public boolean matchesObject5(Object value) {
    return ((this.append() != null) && (this.append().matchesObject5(value)));
  }

  public void applyObject(Object value, Object value2, Object value3) {
    if (this.append() != null) {
      this.append().applyObject(value, value2, value3);
    }
  }

  public float readFloat() {
    return super.moduleManager.reach != null
            && super.moduleManager.reach.initialized
            && !super.moduleManager.reach.entitiesReach.isActive()
        ? super.moduleManager.reach.entitiesReach.getX()
        : 3.0F;
  }

  public Hitboxes append() {
    return (Hitboxes) super.append();
  }

  public void execute2() {
    if (this.append() != null) {
      this.append().execute2();
    }
  }
}

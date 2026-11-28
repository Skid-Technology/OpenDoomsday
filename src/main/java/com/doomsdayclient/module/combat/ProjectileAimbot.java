package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.PickerIconDrawer;
import com.doomsdayclient.gui.component.picker.PickerLayoutMetrics;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.projectileaimbot.ProjectileAimbotMode1_13;
import com.doomsdayclient.module.combat.projectileaimbot.ProjectileAimbotMode1_14;
import com.doomsdayclient.module.combat.projectileaimbot.ProjectileAimbotMode1_17;
import com.doomsdayclient.module.combat.projectileaimbot.ProjectileAimbotMode1_21;
import com.doomsdayclient.module.combat.projectileaimbot.ProjectileAimbotMode1_8;
import com.doomsdayclient.module.render.Projectiles;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ItemFilterSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class ProjectileAimbot extends ClientModule implements PickerIconDrawer {
  public BooleanSetting projectileAimbot = this.getBooleanSetting(StringTable.STR_1_21_22);
  public BooleanSetting considerPlayerSpeed;
  public BooleanSetting predict;
  public BooleanSetting calculatePing;
  public IntSetting adjustTicks;
  public BooleanSetting calculateUp;
  public ModeSetting when;
  public FloatSetting fov;
  public ItemFilterSetting items;

  private static JsonObject getJsonObject(ProtectedString text) {
    JsonObject jsonObject;
    (jsonObject = new JsonObject()).createObject(StringTable.STR_KEY, text);
    jsonObject.createObject(StringTable.STR_SELECTED2, Boolean.TRUE);
    return jsonObject;
  }

  private static JsonArray getJsonArray() {
    JsonArray jsonArray;
    (jsonArray = new JsonArray()).matchesObject(getJsonObject(StringTable.STR_TRIDENT));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_BOW2));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_EGG));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_SNOWBALL));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_CROSSBOW2));
    return jsonArray;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static ProjectileAimbot getProjectileAimbot(ModuleManager moduleManager2) {
    return new ProjectileAimbot(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ProjectileAimbot moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ProjectileAimbot) createObject(ProjectileAimbotMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ProjectileAimbot) createObject(ProjectileAimbotMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ProjectileAimbot) createObject(ProjectileAimbotMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_20_6)) {
        moduleFactory3 = (ProjectileAimbot) createObject(ProjectileAimbotMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ProjectileAimbot) createObject(ProjectileAimbotMode1_21.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ProjectileAimbot.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private ProjectileAimbot(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_PROJECTILEAIMBOT, (byte) 3);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting3.protectedString2 = StringTable.STR_CONSIDER_YOUR_SPEED;
    this.considerPlayerSpeed = booleanSetting3.appendBoolean(true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_PREDICT);

    booleanSetting4.protectedString2 = StringTable.STR_PREDICT_PLAYERS;
    this.predict =
        booleanSetting4
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_PREDICT_OTHER_PLAYERS_MOVEMENTS);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_CALCULATEPING);

    booleanSetting5.protectedString2 = StringTable.STR_CALCULATE_PING;
    this.calculatePing = booleanSetting5.appendBoolean(false).build(this.predict, true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_ADJUSTTICKS)).size = -5;
    intSetting.length = 5;
    this.adjustTicks =
        intSetting
            .appendInt(0)
            .withProtectedString(StringTable.STR_ADJUST_TICKS)
            .build(this.predict, true);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_CALCULATEUP);

    booleanSetting6.protectedString2 = StringTable.STR_CALCULATE_UP;
    this.calculateUp = booleanSetting6.appendBoolean(false).appendByte((byte) 1);
    ModeSetting when2 = this.getModeSetting(StringTable.STR_WHEN);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ALWAYS, StringTable.STR_CHARGING, StringTable.STR_FULL_CHARGED
        };

    when2.protectedStrings = protectedStrings2;
    when2.visible = true;
    when2.initialized = true;
    this.when = when2;
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FOV2)).z = 10.0F;
    floatSetting.width = 55.0F;
    this.fov = floatSetting.appendFloat(35.0F);
    this.items =
        this.getItemFilterSetting(StringTable.STR_ITEMS)
            .append()
            .appendEntityIconRenderer(PickerLayoutMetrics.ENTITY_ICON_DRAWER)
            .appendJsonArray(getJsonArray().configure())
            .appendPickerIconDrawer(this);
  }

  public ProjectileAimbot(ProjectileAimbot projectileAimbot2) {
    super(projectileAimbot2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting3.protectedString2 = StringTable.STR_CONSIDER_YOUR_SPEED;
    this.considerPlayerSpeed = booleanSetting3.appendBoolean(true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_PREDICT);

    booleanSetting4.protectedString2 = StringTable.STR_PREDICT_PLAYERS;
    this.predict =
        booleanSetting4
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_PREDICT_OTHER_PLAYERS_MOVEMENTS);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_CALCULATEPING);

    booleanSetting5.protectedString2 = StringTable.STR_CALCULATE_PING;
    this.calculatePing = booleanSetting5.appendBoolean(false).build(this.predict, true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_ADJUSTTICKS)).size = -5;
    intSetting.length = 5;
    this.adjustTicks =
        intSetting
            .appendInt(0)
            .withProtectedString(StringTable.STR_ADJUST_TICKS)
            .build(this.predict, true);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_CALCULATEUP);

    booleanSetting6.protectedString2 = StringTable.STR_CALCULATE_UP;
    this.calculateUp = booleanSetting6.appendBoolean(false).appendByte((byte) 1);
    ModeSetting when2 = this.getModeSetting(StringTable.STR_WHEN);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ALWAYS, StringTable.STR_CHARGING, StringTable.STR_FULL_CHARGED
        };

    when2.protectedStrings = protectedStrings2;
    when2.visible = true;
    when2.initialized = true;
    this.when = when2;
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_FOV2)).z = 10.0F;
    floatSetting.width = 55.0F;
    this.fov = floatSetting.appendFloat(35.0F);
    this.items =
        this.getItemFilterSetting(StringTable.STR_ITEMS)
            .append()
            .appendEntityIconRenderer(PickerLayoutMetrics.ENTITY_ICON_DRAWER)
            .appendJsonArray(getJsonArray().configure())
            .appendPickerIconDrawer(this);
  }

  @Override
  public void applyItemPickerComponen(
      ItemPickerComponent itemPickerComponent, ItemEntryResolver itemEntryResolver) {
    this.items.getItemSelectionGroup().setItemEntryResolver(itemEntryResolver);
    if (super.initialized) {
      Projectiles projectiles;
      if ((projectiles = (Projectiles) this.append()) != null) {
        projectiles.applyItemPickerComponen(itemPickerComponent, itemEntryResolver);
      }
    }
  }

  @Override
  public void updateItemPickerComponen(
      ItemPickerComponent itemPickerComponent, ItemEntryResolver itemEntryResolver) {}
}

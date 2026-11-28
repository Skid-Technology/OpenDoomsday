package com.doomsdayclient.module.render;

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
import com.doomsdayclient.module.render.projectilehelper.ProjectileHelperAdapter1_13;
import com.doomsdayclient.module.render.projectilehelper.ProjectileHelperAdapter1_14;
import com.doomsdayclient.module.render.projectilehelper.ProjectileHelperAdapter1_17;
import com.doomsdayclient.module.render.projectilehelper.ProjectileHelperAdapter1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ItemFilterSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class ProjectileHelper extends ClientModule implements PickerIconDrawer {
  public IntSetting projectileHelper;
  public ColorSetting color;
  public ModeSetting shape;
  public BooleanSetting line;
  public BooleanSetting booleanSetting2;
  public BooleanSetting considerPlayerSpeed;
  public BooleanSetting predict;
  public BooleanSetting calculatePing;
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

  public ProjectileHelper(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_PROJECTILEHELPER, (byte) 6);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_MAXTARGETCOUNT)
                    .withProtectedString(StringTable.STR_MAX_TARGET_COUNT))
            .size =
        1;
    intSetting.length = 5;
    this.projectileHelper = intSetting.appendInt(1);
    this.color = this.getColorSetting(StringTable.STR_COLOR).append(255, 0, 0, 160);
    ModeSetting shape2 = this.getModeSetting(StringTable.STR_SHAPE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_RECTANGLE, StringTable.STR_TARGET};

    shape2.protectedStrings = protectedStrings2;
    shape2.visible = true;
    shape2.initialized = true;
    this.shape = shape2;
    this.line = this.getBooleanSetting(StringTable.STR_LINE);
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting4.protectedString2 = StringTable.STR_CONSIDER_YOUR_SPEED;
    this.considerPlayerSpeed = booleanSetting4.appendBoolean(true);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_PREDICT);

    booleanSetting6.protectedString2 = StringTable.STR_PREDICT_PLAYERS;
    this.predict =
        booleanSetting6
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_PREDICT_OTHER_PLAYERS_MOVEMENTS);
    BooleanSetting booleanSetting8 = this.getBooleanSetting(StringTable.STR_CALCULATEPING);

    booleanSetting8.protectedString2 = StringTable.STR_CALCULATE_PING;
    this.calculatePing = booleanSetting8.appendBoolean(false).build(this.predict, true);
    this.items =
        this.getItemFilterSetting(StringTable.STR_ITEMS)
            .append()
            .appendEntityIconRenderer(PickerLayoutMetrics.ENTITY_ICON_DRAWER)
            .appendJsonArray(getJsonArray().configure())
            .appendPickerIconDrawer(this);
  }

  public ProjectileHelper(ProjectileHelper projectileHelper2) {
    super(projectileHelper2);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_MAXTARGETCOUNT)
                    .withProtectedString(StringTable.STR_MAX_TARGET_COUNT))
            .size =
        1;
    intSetting.length = 5;
    this.projectileHelper = intSetting.appendInt(1);
    this.color = this.getColorSetting(StringTable.STR_COLOR).append(255, 0, 0, 160);
    ModeSetting shape2 = this.getModeSetting(StringTable.STR_SHAPE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_RECTANGLE, StringTable.STR_TARGET};

    shape2.protectedStrings = protectedStrings2;
    shape2.visible = true;
    shape2.initialized = true;
    this.shape = shape2;
    this.line = this.getBooleanSetting(StringTable.STR_LINE);
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting4.protectedString2 = StringTable.STR_CONSIDER_YOUR_SPEED;
    this.considerPlayerSpeed = booleanSetting4.appendBoolean(true);
    BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_PREDICT);

    booleanSetting6.protectedString2 = StringTable.STR_PREDICT_PLAYERS;
    this.predict =
        booleanSetting6
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_PREDICT_OTHER_PLAYERS_MOVEMENTS);
    BooleanSetting booleanSetting8 = this.getBooleanSetting(StringTable.STR_CALCULATEPING);

    booleanSetting8.protectedString2 = StringTable.STR_CALCULATE_PING;
    this.calculatePing = booleanSetting8.appendBoolean(false).build(this.predict, true);
    this.items =
        this.getItemFilterSetting(StringTable.STR_ITEMS)
            .append()
            .appendEntityIconRenderer(PickerLayoutMetrics.ENTITY_ICON_DRAWER)
            .appendJsonArray(getJsonArray().configure())
            .appendPickerIconDrawer(this);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static ProjectileHelper getProjectileHelper(ModuleManager moduleManager2) {
    return new ProjectileHelper(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ProjectileHelper moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ProjectileHelper) createObject(ProjectileHelperAdapter1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ProjectileHelper) createObject(ProjectileHelperAdapter1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ProjectileHelper) createObject(ProjectileHelperAdapter1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ProjectileHelper) createObject(ProjectileHelperAdapter1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ProjectileHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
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

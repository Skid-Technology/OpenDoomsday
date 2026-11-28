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
import com.doomsdayclient.mc.item.ItemFilterPredicate;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.projectiles.ProjectilesMode1_13;
import com.doomsdayclient.module.render.projectiles.ProjectilesMode1_14;
import com.doomsdayclient.module.render.projectiles.ProjectilesMode1_17;
import com.doomsdayclient.module.render.projectiles.ProjectilesMode1_8_9;
import com.doomsdayclient.module.render.projectiles.ProjectilesMode1_9;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ColorOpacitySetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.visitor.BlockHighlightVisitor;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Projectiles extends ClientModule implements BlockHighlightVisitor, PickerIconDrawer {
  public ModeSetting projectiles;
  public ModeSetting trajectory;
  public BooleanSetting track;
  public ColorSetting trackColor;
  public IntSetting trackTime;
  public ArgbColorSetting targetColor;
  public BooleanSetting booleanSetting2;
  public ColorOpacitySetting items;

  private static JsonObject createJsonObject(ProtectedString text, int intValue, int intValue2) {
    JsonObject jsonObject;
    (jsonObject = new JsonObject()).createObject(StringTable.STR_KEY, text);
    jsonObject.createObject(StringTable.STR_SELECTED2, Boolean.TRUE);
    jsonObject.createObject(StringTable.STR_OUTLINE2, HexCodec.getProtectedString(intValue));
    jsonObject.createObject(StringTable.STR_FILL2, HexCodec.getProtectedString(intValue2));
    return jsonObject;
  }

  private static JsonArray getJsonArray() {
    JsonArray jsonArray;
    (jsonArray = new JsonArray())
        .matchesObject(createJsonObject(StringTable.STR_TRIDENT, -16737895, -1728013927));
    jsonArray.matchesObject(createJsonObject(StringTable.STR_ARROW, -1118482, -1712394514));
    jsonArray.matchesObject(
        createJsonObject(StringTable.STR_SPECTRAL_ARROW, -1118720, -1712394752));
    jsonArray.matchesObject(createJsonObject(StringTable.STR_TIPPED_ARROW, -13395457, -1724671489));
    jsonArray.matchesObject(createJsonObject(StringTable.STR_EGG, -52, -1711276084));
    jsonArray.matchesObject(createJsonObject(StringTable.STR_ENDER_PEARL, -16724890, -1728000922));
    jsonArray.matchesObject(
        createJsonObject(StringTable.STR_EXPERIENCE_BOTTLE, -13159, -1711289191));
    jsonArray.matchesObject(createJsonObject(StringTable.STR_SPLASH_POTION, -13159, -1711289191));
    jsonArray.matchesObject(createJsonObject(StringTable.STR_SNOWBALL, -1118482, -1712394514));
    return jsonArray;
  }

  public Projectiles(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_PROJECTILES, (byte) 6);
    ModeSetting projectiles2 = this.getModeSetting(StringTable.STR_TRAJECTORYMODE);

    projectiles2.protectedString2 = StringTable.STR_MODE2;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_LINE, StringTable.STR_BOX, StringTable.STR_BOTH};
    projectiles2.protectedStrings = protectedStrings2;
    projectiles2.visible = true;
    projectiles2.initialized = true;
    this.projectiles = projectiles2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_TRAJECTORY);

    modeSetting2.protectedString2 = StringTable.STR_TRAJECTORY;
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {
          StringTable.STR_CURRENT, StringTable.STR_START, StringTable.STR_BOTH
        };
    modeSetting2.protectedStrings = protectedStrings3;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;
    this.trajectory = modeSetting2.appendByte((byte) 1);
    this.track = this.getBooleanSetting(StringTable.STR_TRACK).appendBoolean(true);
    this.trackColor =
        this.getColorSetting(StringTable.STR_TRACKCOLOR)
            .append(119, 119, 119, 255)
            .appendProtectedString2(StringTable.STR_TRACK_COLOR)
            .build(this.track, true);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_TRACKTIME)
                    .withProtectedString(StringTable.STR_TRACK_TIME))
            .size =
        0;
    intSetting.length = 4000;
    this.trackTime = intSetting.appendInt(500).build(this.track, true);
    ArgbColorSetting targetColor2 =
        this.createArgbColorSetting(
                StringTable.STR_TARGETCOLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(255, 0, 0, 255)
            .configure(255, 0, 0, 120);

    targetColor2.protectedString2 = StringTable.STR_TARGET_COLOR;
    this.targetColor = targetColor2;
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    this.items =
        this.getColorOpacitySettin(StringTable.STR_ITEMS)
            .append()
            .appendItemIconDrawer(PickerLayoutMetrics.ITEM_ICON_DRAWER)
            .withProjectiles(this)
            .appendJsonArray(getJsonArray().configure())
            .appendProjectiles(this);
  }

  public Projectiles(Projectiles projectiles2) {
    super(projectiles2);
    ModeSetting projectiles3 = this.getModeSetting(StringTable.STR_TRAJECTORYMODE);

    projectiles3.protectedString2 = StringTable.STR_MODE2;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_LINE, StringTable.STR_BOX, StringTable.STR_BOTH};
    projectiles3.protectedStrings = protectedStrings2;
    projectiles3.visible = true;
    projectiles3.initialized = true;
    this.projectiles = projectiles3;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_TRAJECTORY);

    modeSetting2.protectedString2 = StringTable.STR_TRAJECTORY;
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {
          StringTable.STR_CURRENT, StringTable.STR_START, StringTable.STR_BOTH
        };
    modeSetting2.protectedStrings = protectedStrings3;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;
    this.trajectory = modeSetting2.appendByte((byte) 1);
    this.track = this.getBooleanSetting(StringTable.STR_TRACK).appendBoolean(true);
    this.trackColor =
        this.getColorSetting(StringTable.STR_TRACKCOLOR)
            .append(119, 119, 119, 255)
            .appendProtectedString2(StringTable.STR_TRACK_COLOR)
            .build(this.track, true);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_TRACKTIME)
                    .withProtectedString(StringTable.STR_TRACK_TIME))
            .size =
        0;
    intSetting.length = 4000;
    this.trackTime = intSetting.appendInt(500).build(this.track, true);
    ArgbColorSetting targetColor2 =
        this.createArgbColorSetting(
                StringTable.STR_TARGETCOLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(255, 0, 0, 255)
            .configure(255, 0, 0, 120);

    targetColor2.protectedString2 = StringTable.STR_TARGET_COLOR;
    this.targetColor = targetColor2;
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    this.items =
        this.getColorOpacitySettin(StringTable.STR_ITEMS)
            .append()
            .appendItemIconDrawer(PickerLayoutMetrics.ITEM_ICON_DRAWER)
            .withProjectiles(this)
            .appendJsonArray(getJsonArray().configure())
            .appendProjectiles(this);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Projectiles getProjectiles(ModuleManager moduleManager2) {
    return new Projectiles(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Projectiles moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Projectiles) createObject(ProjectilesMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Projectiles) createObject(ProjectilesMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Projectiles) createObject(ProjectilesMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Projectiles) createObject(ProjectilesMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Projectiles) createObject(ProjectilesMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Projectiles.class);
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
      Projectiles projectiles2;
      if ((projectiles2 = (Projectiles) this.append()) != null) {
        projectiles2.applyItemPickerComponen(itemPickerComponent, itemEntryResolver);
      }
    }
  }

  @Override
  public void updateItemPickerComponen(
      ItemPickerComponent itemPickerComponent, ItemEntryResolver itemEntryResolver) {}

  @Override
  public void applyItemFilterPredicat(
      ItemFilterPredicate itemFilterPredicate, ColorSetting colorSetting2) {
    Projectiles projectiles2;
    if ((projectiles2 = (Projectiles) this.append()) != null) {
      projectiles2.applyItemFilterPredicat(itemFilterPredicate, colorSetting2);
    }
  }
}

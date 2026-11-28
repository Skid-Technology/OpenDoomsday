package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.PickerIconDrawer;
import com.doomsdayclient.gui.component.picker.PickerLayoutMetrics;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ItemFilterSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Trajectories extends ClientModule implements PickerIconDrawer {
  public ModeSetting trajectories;
  public BooleanSetting showTime;
  public ArgbColorSetting color;
  public ArgbColorSetting entityColor;
  public BooleanSetting self;
  public BooleanSetting otherPlayers;
  public ArgbColorSetting playerColor;
  public BooleanSetting booleanSetting2;
  public BooleanSetting considerPlayerSpeed;
  public ModeSetting shape;
  public IntSetting circleSimulateCount;
  public ItemFilterSetting items;
  public UiRenderHelper uiRenderHelper;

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
    jsonArray.matchesObject(getJsonObject(StringTable.STR_FISHING_ROD));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_ENDER_PEARL));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_EXPERIENCE_BOTTLE));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_SPLASH_POTION));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_SNOWBALL));
    jsonArray.matchesObject(getJsonObject(StringTable.STR_CROSSBOW2));
    jsonArray.matchesObject(getJsonObject(StringTable.protectedString122));
    return jsonArray;
  }

  public Trajectories(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_TRAJECTORIES, (byte) 6);
    ModeSetting trajectories2 = this.getModeSetting(StringTable.STR_TRAJECTORYMODE);

    trajectories2.protectedString2 = StringTable.STR_MODE2;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_LINE, StringTable.STR_BOX, StringTable.STR_BOTH};
    trajectories2.protectedStrings = protectedStrings2;
    trajectories2.initialized = true;
    trajectories2.visible = true;
    this.trajectories = trajectories2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_SHOWTIME);

    booleanSetting4.protectedString2 = StringTable.STR_SHOW_TIME;
    this.showTime = booleanSetting4.appendBoolean(true);
    this.color =
        this.createArgbColorSetting(
                StringTable.STR_COLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(0, 255, 0, 255)
            .configure(0, 255, 0, 120);
    this.entityColor =
        this.createArgbColorSetting(
                StringTable.STR_ENTITYCOLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(255, 0, 0, 255)
            .configure(255, 0, 0, 120);
    this.self =
        this.getBooleanSetting(StringTable.STR_SELF).appendBoolean(true).appendByte((byte) 1);
    BooleanSetting otherPlayers2 = this.getBooleanSetting(StringTable.STR_OTHERPLAYERS);

    otherPlayers2.protectedString2 = StringTable.STR_OTHER_PLAYERS;
    this.otherPlayers = otherPlayers2;
    ArgbColorSetting playerColor2 =
        this.createArgbColorSetting(
                StringTable.STR_PLAYERCOLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(255, 153, 51, 255)
            .configure(255, 153, 51, 120)
            .build(this.otherPlayers, true);

    playerColor2.protectedString2 = StringTable.STR_COLOR;
    this.playerColor = playerColor2;
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting7.protectedString2 = StringTable.STR_CONSIDER_PLAYER_SPEED;
    this.considerPlayerSpeed = booleanSetting7.appendBoolean(false);
    ModeSetting shape2 = this.getModeSetting(StringTable.STR_SHAPE);

    shape2.protectedString2 = StringTable.STR_SHAPE;
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {StringTable.STR_SQUARE, StringTable.STR_CIRCLE};
    shape2.protectedStrings = protectedStrings3;
    shape2.initialized = true;
    shape2.visible = true;
    this.shape = shape2;
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_CIRCLESIMULATECOUNT)
                    .withProtectedString(StringTable.STR_CIRCLE_SIMULATE_COUNT)
                    .appendInt(28))
            .size =
        6;
    intSetting.length = 50;
    this.circleSimulateCount = intSetting.build(this.shape, 1).appendByte((byte) 1);
    this.items =
        this.getItemFilterSetting(StringTable.STR_ITEMS)
            .append()
            .appendEntityIconRenderer(PickerLayoutMetrics.BLOCK_ICON_DRAWER)
            .appendPickerIconDrawer(this)
            .appendJsonArray(getJsonArray().configure());
  }

  public Trajectories(Trajectories trajectories2) {
    super(trajectories2);
    ModeSetting trajectories3 = this.getModeSetting(StringTable.STR_TRAJECTORYMODE);

    trajectories3.protectedString2 = StringTable.STR_MODE2;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_LINE, StringTable.STR_BOX, StringTable.STR_BOTH};
    trajectories3.protectedStrings = protectedStrings2;
    trajectories3.initialized = true;
    trajectories3.visible = true;
    this.trajectories = trajectories3;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_SHOWTIME);

    booleanSetting4.protectedString2 = StringTable.STR_SHOW_TIME;
    this.showTime = booleanSetting4.appendBoolean(true);
    this.color =
        this.createArgbColorSetting(
                StringTable.STR_COLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(0, 255, 0, 255)
            .configure(0, 255, 0, 120);
    this.entityColor =
        this.createArgbColorSetting(
                StringTable.STR_ENTITYCOLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(255, 0, 0, 255)
            .configure(255, 0, 0, 120);
    this.self =
        this.getBooleanSetting(StringTable.STR_SELF).appendBoolean(true).appendByte((byte) 1);
    BooleanSetting otherPlayers2 = this.getBooleanSetting(StringTable.STR_OTHERPLAYERS);

    otherPlayers2.protectedString2 = StringTable.STR_OTHER_PLAYERS;
    this.otherPlayers = otherPlayers2;
    ArgbColorSetting playerColor2 =
        this.createArgbColorSetting(
                StringTable.STR_PLAYERCOLOR, StringTable.STR_LINECOLOR, StringTable.STR_SIDECOLOR)
            .append(255, 153, 51, 255)
            .configure(255, 153, 51, 120)
            .build(this.otherPlayers, true);

    playerColor2.protectedString2 = StringTable.STR_COLOR;
    this.playerColor = playerColor2;
    this.booleanSetting2 = this.getBooleanSetting(StringTable.STR_1_21_22);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_CONSIDERPLAYERSPEED);

    booleanSetting7.protectedString2 = StringTable.STR_CONSIDER_PLAYER_SPEED;
    this.considerPlayerSpeed = booleanSetting7.appendBoolean(false);
    ModeSetting shape2 = this.getModeSetting(StringTable.STR_SHAPE);

    shape2.protectedString2 = StringTable.STR_SHAPE;
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {StringTable.STR_SQUARE, StringTable.STR_CIRCLE};
    shape2.protectedStrings = protectedStrings3;
    shape2.initialized = true;
    shape2.visible = true;
    this.shape = shape2;
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_CIRCLESIMULATECOUNT)
                    .withProtectedString(StringTable.STR_CIRCLE_SIMULATE_COUNT)
                    .appendInt(28))
            .size =
        6;
    intSetting.length = 50;
    this.circleSimulateCount = intSetting.build(this.shape, 1).appendByte((byte) 1);
    this.items =
        this.getItemFilterSetting(StringTable.STR_ITEMS)
            .append()
            .appendEntityIconRenderer(PickerLayoutMetrics.BLOCK_ICON_DRAWER)
            .appendPickerIconDrawer(this)
            .appendJsonArray(getJsonArray().configure());
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Trajectories getTrajectories(ModuleManager moduleManager2) {
    return new Trajectories(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Trajectories moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Trajectories) createObject(Trajectories1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Trajectories) createObject(Trajectories1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Trajectories) createObject(Trajectories1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Trajectories) createObject(Trajectories1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Trajectories.class);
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
      Trajectories trajectories2;
      if ((trajectories2 = (Trajectories) this.append()) != null) {
        trajectories2.applyItemPickerComponen(itemPickerComponent, itemEntryResolver);
      }
    }
  }

  @Override
  public void updateItemPickerComponen(
      ItemPickerComponent itemPickerComponent, ItemEntryResolver itemEntryResolver) {}
}

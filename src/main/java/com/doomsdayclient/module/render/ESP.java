package com.doomsdayclient.module.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ConfigSectionSerializable;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.esp.ESPAdapter1_13;
import com.doomsdayclient.module.render.esp.ESPAdapter1_14;
import com.doomsdayclient.module.render.esp.ESPAdapter1_15;
import com.doomsdayclient.module.render.esp.ESPAdapter1_21;
import com.doomsdayclient.module.render.esp.ESPAdapter1_21_11;
import com.doomsdayclient.module.render.esp.ESPAdapter1_21_2;
import com.doomsdayclient.module.render.esp.ESPAdapter1_21_4;
import com.doomsdayclient.module.render.esp.ESPAdapter1_21_5;
import com.doomsdayclient.module.render.esp.ESPAdapter1_21_6;
import com.doomsdayclient.module.render.esp.ESPAdapter1_21_9;
import com.doomsdayclient.module.render.esp.ESPAdapter1_8;
import com.doomsdayclient.module.render.esp.ESPAdapter26_1;
import com.doomsdayclient.module.render.esp.ESPAdapter26_2;
import com.doomsdayclient.module.render.esp.ESPAdapter26_3;
import com.doomsdayclient.module.render.esp.ESPAdapterHandler1_21;
import com.doomsdayclient.module.render.esp.ESPAdapterHandler1_21_11;
import com.doomsdayclient.module.render.esp.ESPAdapterHandler1_21_4;
import com.doomsdayclient.module.render.esp.ESPAdapterHandler26_1;
import com.doomsdayclient.module.render.esp.ESPAdapterHandler26_2;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class ESP extends ClientModule implements ConfigSectionSerializable {
  public ModeSetting eSP;
  public FloatSetting contourWidth;
  public final IntSetting fpsLimit;
  public BooleanSetting booleanSetting2;
  public BooleanSetting players;
  public BooleanSetting friends;
  public BooleanSetting monsters;
  public BooleanSetting animals;
  public BooleanSetting waterMobs;
  public BooleanSetting other;
  public BooleanSetting armorStands;
  public BooleanSetting booleanSetting3;
  public BooleanSetting ignoreSelf;
  public BooleanSetting highlightTarget;
  private final MultiSelectSetting shaderFix;
  public BooleanSetting reverse;
  public BooleanSetting renderItem;
  public MultiSelectSetting colors;
  public BooleanSetting nameColor;
  public ArgbColorSetting playersColor;
  public ArgbColorSetting friendsColor;
  public ArgbColorSetting monstersColor;
  public ArgbColorSetting animalsColor;
  public ArgbColorSetting waterMobsColor;
  public ArgbColorSetting otherColor;
  public DoubleSetting fadeDistance;
  public FloatSetting maxDistance;

  private BooleanSetting readBooleanSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_19_4)) {
      BooleanSetting booleanSetting5 =
          this.getBooleanSetting(StringTable.STR_INTERACTION)
              .appendBoolean(false)
              .appendByte((byte) 1);

      booleanSetting5.protectedString2 = StringTable.STR_INTERACTION_SERVER_CUSTOM_ENTITES;
      return booleanSetting5;
    } else {
      return null;
    }
  }

  public ESP(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ESP, (byte) 6);
    ModeSetting esp2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_BOX, StringTable.STR_SHADER_1, StringTable.STR_SHADER_2
        };

    esp2.protectedStrings = protectedStrings2;
    esp2.initialized = true;
    esp2.visible = true;
    this.eSP = esp2;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_CONTOURWIDTH);

    floatSetting2.protectedString2 = StringTable.STR_CONTOUR_WIDTH;
    floatSetting2.z = 0.5F;
    floatSetting2.width = 3.0F;
    this.contourWidth = floatSetting2.appendFloat(1.0F).build(this.eSP, 1, 2);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.fpsLimit = intSetting2.withInt(144).appendByte((byte) 1).build(this.eSP, 1, 2);
    this.booleanSetting2 = this.buildBooleanSetting();
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.friends = this.getBooleanSetting(StringTable.STR_FRIENDS).appendBoolean(true);
    this.monsters = this.getBooleanSetting(StringTable.STR_MONSTERS).appendBoolean(true);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WATERMOBS);

    booleanSetting5.protectedString2 = StringTable.STR_WATER_MOBS;
    this.waterMobs = booleanSetting5.appendBoolean(false).appendByte((byte) 1);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    this.armorStands =
        this.getBooleanSetting(StringTable.STR_ARMORSTANDS)
            .appendBoolean(false)
            .appendByte((byte) 1)
            .build(this.other, true);
    this.booleanSetting3 = this.readBooleanSetting();
    BooleanSetting ignoreSelf2 =
        this.getBooleanSetting(StringTable.STR_IGNORESELF)
            .appendBoolean(false)
            .appendByte((byte) 1);

    ignoreSelf2.protectedString2 = StringTable.STR_IGNORE_SELF;
    this.ignoreSelf = ignoreSelf2;
    BooleanSetting booleanSetting8 = this.getBooleanSetting(StringTable.protectedString19);

    booleanSetting8.protectedString2 = StringTable.STR_HIGHLIGHT_TARGET;
    this.highlightTarget = booleanSetting8.appendByte((byte) 1);
    this.shaderFix =
        this.getMultiSelectSetting(StringTable.STR_SHADERFIX)
            .appendProtectedString2(StringTable.STR_SHADER_FIX)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting10 = this.getBooleanSetting(StringTable.STR_REVERSE);

    booleanSetting10.protectedString2 = StringTable.STR_REVERSE;
    this.reverse =
        booleanSetting10
            .appendBoolean(false)
            .appendByte((byte) 1)
            .appendProtectedString(StringTable.STR_HOTFIX_IF_YOUR_ESP_ARE_DISPLAYED_U);
    BooleanSetting booleanSetting12 =
        this.getBooleanSetting(StringTable.STR_RENDERITEM).appendBoolean(true);

    booleanSetting12.protectedString2 = StringTable.STR_RENDER_ITEM;
    this.renderItem = booleanSetting12.appendByte((byte) 2).append2(this.eSP, 1, 2);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    BooleanSetting booleanSetting14 = this.getBooleanSetting(StringTable.STR_NAMECOLOR);

    booleanSetting14.protectedString2 = StringTable.STR_NAME_COLOR;
    this.nameColor = booleanSetting14.appendBoolean(false).build(this.eSP, 0).appendByte((byte) 1);
    ArgbColorSetting argbColorSetting2 =
        this.createArgbColorSetting(
                StringTable.STR_PLAYERSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 255, 255, 127)
            .configure(255, 255, 255, 255);

    argbColorSetting2.protectedString2 = StringTable.STR_PLAYER;
    argbColorSetting2.index = 1;
    this.playersColor = argbColorSetting2.append2(this.nameColor, false);
    ArgbColorSetting argbColorSetting4 =
        this.createArgbColorSetting(
                StringTable.STR_FRIENDSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 255, 25, 80)
            .configure(25, 255, 25, 255);

    argbColorSetting4.protectedString2 = StringTable.STR_FRIENDS;
    argbColorSetting4.index = 1;
    this.friendsColor = argbColorSetting4.append2(this.nameColor, false);
    ArgbColorSetting monstersColor2 =
        this.createArgbColorSetting(
                StringTable.STR_MONSTERSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 25, 25, 80)
            .configure(255, 25, 25, 255);

    monstersColor2.protectedString2 = StringTable.STR_MONSTER;
    monstersColor2.index = 1;
    this.monstersColor = monstersColor2;
    ArgbColorSetting argbColorSetting7 =
        this.createArgbColorSetting(
                StringTable.STR_ANIMALSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 255, 25, 80)
            .configure(255, 255, 25, 255);

    argbColorSetting7.protectedString2 = StringTable.STR_ANIMAL;
    argbColorSetting7.index = 1;
    this.animalsColor = argbColorSetting7.appendByte((byte) 1);
    ArgbColorSetting argbColorSetting9 =
        this.createArgbColorSetting(
                StringTable.STR_WATERMOBSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 185, 255, 80)
            .configure(25, 185, 255, 255);

    argbColorSetting9.protectedString2 = StringTable.STR_WATER_MOB;
    argbColorSetting9.index = 1;
    this.waterMobsColor = argbColorSetting9.appendByte((byte) 1);
    ArgbColorSetting argbColorSetting11 =
        this.createArgbColorSetting(
                StringTable.STR_OTHERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(175, 175, 175, 80)
            .configure(175, 175, 175, 255);

    argbColorSetting11.protectedString2 = StringTable.STR_OTHER;
    argbColorSetting11.index = 1;
    this.otherColor = argbColorSetting11.appendByte((byte) 1);
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_FADEDISTANCE).appendDouble(0.0)).minX =
        0.0;
    doubleSetting.z = 15.0;
    this.fadeDistance = doubleSetting.append2(this.eSP, 0, 1);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting4.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting4.z = 10.0F;
    floatSetting4.width = 256.0F;
    FloatSetting floatSetting6 = floatSetting4.withFloat(256.0F);

    floatSetting6.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting6.appendFloat(256.0F);
  }

  public ESP(ESP esp2) {
    super(esp2);
    ModeSetting esp3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_BOX, StringTable.STR_SHADER_1, StringTable.STR_SHADER_2
        };

    esp3.protectedStrings = protectedStrings2;
    esp3.initialized = true;
    esp3.visible = true;
    this.eSP = esp3;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_CONTOURWIDTH);

    floatSetting2.protectedString2 = StringTable.STR_CONTOUR_WIDTH;
    floatSetting2.z = 0.5F;
    floatSetting2.width = 3.0F;
    this.contourWidth = floatSetting2.appendFloat(1.0F).build(this.eSP, 1, 2);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.fpsLimit = intSetting2.withInt(144).appendByte((byte) 1).build(this.eSP, 1, 2);
    this.booleanSetting2 = this.buildBooleanSetting();
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.friends = this.getBooleanSetting(StringTable.STR_FRIENDS).appendBoolean(true);
    this.monsters = this.getBooleanSetting(StringTable.STR_MONSTERS).appendBoolean(true);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WATERMOBS);

    booleanSetting5.protectedString2 = StringTable.STR_WATER_MOBS;
    this.waterMobs = booleanSetting5.appendBoolean(false).appendByte((byte) 1);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    this.armorStands =
        this.getBooleanSetting(StringTable.STR_ARMORSTANDS)
            .appendBoolean(false)
            .appendByte((byte) 1)
            .build(this.other, true);
    this.booleanSetting3 = this.readBooleanSetting();
    BooleanSetting ignoreSelf2 =
        this.getBooleanSetting(StringTable.STR_IGNORESELF)
            .appendBoolean(false)
            .appendByte((byte) 1);

    ignoreSelf2.protectedString2 = StringTable.STR_IGNORE_SELF;
    this.ignoreSelf = ignoreSelf2;
    BooleanSetting booleanSetting8 = this.getBooleanSetting(StringTable.protectedString19);

    booleanSetting8.protectedString2 = StringTable.STR_HIGHLIGHT_TARGET;
    this.highlightTarget = booleanSetting8.appendByte((byte) 1);
    this.shaderFix =
        this.getMultiSelectSetting(StringTable.STR_SHADERFIX)
            .appendProtectedString2(StringTable.STR_SHADER_FIX)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting10 = this.getBooleanSetting(StringTable.STR_REVERSE);

    booleanSetting10.protectedString2 = StringTable.STR_REVERSE;
    this.reverse =
        booleanSetting10
            .appendBoolean(false)
            .appendByte((byte) 1)
            .appendProtectedString(StringTable.STR_HOTFIX_IF_YOUR_ESP_ARE_DISPLAYED_U);
    BooleanSetting booleanSetting12 =
        this.getBooleanSetting(StringTable.STR_RENDERITEM).appendBoolean(true);

    booleanSetting12.protectedString2 = StringTable.STR_RENDER_ITEM;
    this.renderItem = booleanSetting12.appendByte((byte) 2).append2(this.eSP, 1, 2);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    BooleanSetting booleanSetting14 = this.getBooleanSetting(StringTable.STR_NAMECOLOR);

    booleanSetting14.protectedString2 = StringTable.STR_NAME_COLOR;
    this.nameColor = booleanSetting14.appendBoolean(false).build(this.eSP, 0).appendByte((byte) 1);
    ArgbColorSetting argbColorSetting2 =
        this.createArgbColorSetting(
                StringTable.STR_PLAYERSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 255, 255, 127)
            .configure(255, 255, 255, 255);

    argbColorSetting2.protectedString2 = StringTable.STR_PLAYER;
    argbColorSetting2.index = 1;
    this.playersColor = argbColorSetting2.append2(this.nameColor, false);
    ArgbColorSetting argbColorSetting4 =
        this.createArgbColorSetting(
                StringTable.STR_FRIENDSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 255, 25, 80)
            .configure(25, 255, 25, 255);

    argbColorSetting4.protectedString2 = StringTable.STR_FRIENDS;
    argbColorSetting4.index = 1;
    this.friendsColor = argbColorSetting4.append2(this.nameColor, false);
    ArgbColorSetting monstersColor2 =
        this.createArgbColorSetting(
                StringTable.STR_MONSTERSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 25, 25, 80)
            .configure(255, 25, 25, 255);

    monstersColor2.protectedString2 = StringTable.STR_MONSTER;
    monstersColor2.index = 1;
    this.monstersColor = monstersColor2;
    ArgbColorSetting argbColorSetting7 =
        this.createArgbColorSetting(
                StringTable.STR_ANIMALSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 255, 25, 80)
            .configure(255, 255, 25, 255);

    argbColorSetting7.protectedString2 = StringTable.STR_ANIMAL;
    argbColorSetting7.index = 1;
    this.animalsColor = argbColorSetting7.appendByte((byte) 1);
    ArgbColorSetting argbColorSetting9 =
        this.createArgbColorSetting(
                StringTable.STR_WATERMOBSCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 185, 255, 80)
            .configure(25, 185, 255, 255);

    argbColorSetting9.protectedString2 = StringTable.STR_WATER_MOB;
    argbColorSetting9.index = 1;
    this.waterMobsColor = argbColorSetting9.appendByte((byte) 1);
    ArgbColorSetting argbColorSetting11 =
        this.createArgbColorSetting(
                StringTable.STR_OTHERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(175, 175, 175, 80)
            .configure(175, 175, 175, 255);

    argbColorSetting11.protectedString2 = StringTable.STR_OTHER;
    argbColorSetting11.index = 1;
    this.otherColor = argbColorSetting11.appendByte((byte) 1);
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_FADEDISTANCE).appendDouble(0.0)).minX =
        0.0;
    doubleSetting.z = 15.0;
    this.fadeDistance = doubleSetting.append2(this.eSP, 0, 1);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting4.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting4.z = 10.0F;
    floatSetting4.width = 256.0F;
    FloatSetting floatSetting6 = floatSetting4.withFloat(256.0F);

    floatSetting6.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting6.appendFloat(256.0F);
  }

  private BooleanSetting buildBooleanSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_15)) {
      if (super.moduleManager.doomsDay.clientState.ready) {
        BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_FASTSHADERIRIS);

        booleanSetting5.protectedString2 = StringTable.STR_FAST_SHADER;
        return booleanSetting5.appendBoolean(false).build(this.eSP, 1, 2).appendByte((byte) 1);
      } else {
        BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_FASTSHADER);

        booleanSetting7.protectedString2 = StringTable.STR_FAST_SHADER;
        return booleanSetting7.appendBoolean(true).build(this.eSP, 1, 2).appendByte((byte) 1);
      }
    } else {
      return null;
    }
  }

  public static ESP getESP(ModuleManager moduleManager2) {
    return new ESP(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ESP moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
          moduleFactory3 = (ESP) createObject(ESPAdapterHandler1_21.class, this);
        } else {
          moduleFactory3 = (ESP) createObject(ESPAdapter1_21.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_21_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        if (ClientState.dirty) {
          moduleFactory3 = (ESP) createObject(ESPAdapterHandler1_21_4.class, this);
        } else {
          moduleFactory3 = (ESP) createObject(ESPAdapter1_21_4.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_21_5.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_21_6.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter1_21_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
        if (ClientState.dirty) {
          moduleFactory3 = (ESP) createObject(ESPAdapterHandler1_21_11.class, this);
        } else {
          moduleFactory3 = (ESP) createObject(ESPAdapter1_21_11.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
        if (ClientState.dirty) {
          moduleFactory3 = (ESP) createObject(ESPAdapterHandler26_1.class, this);
        } else {
          moduleFactory3 = (ESP) createObject(ESPAdapter26_1.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        if (RenderBackend.isValid()) {
          moduleFactory3 = (ESP) createObject(ESPAdapterHandler26_2.class, this);
        } else {
          moduleFactory3 = (ESP) createObject(ESPAdapter26_2.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ESP) createObject(ESPAdapter26_3.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ESP.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean matchesObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    ESP esp2;
    return (((esp2 = this.append()) != null)
        && (esp2.matchesObject(
            value,
            value2,
            value3,
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            floatValue5,
            floatValue6)));
  }

  @Override
  public void execute3() {
    ESP esp2;
    if ((esp2 = this.append()) != null) {
      esp2.execute3();
    }
  }

  @Override
  public boolean isValid() {
    ESP esp2;
    return (((esp2 = this.append()) != null) && (esp2.isValid()));
  }

  public boolean[] createBooleanArray(
      Object value, Object value2, double doubleValue, double doubleValue2, double doubleValue3) {
    ESP esp2;
    return (esp2 = this.append()) != null
        ? esp2.createBooleanArray(value, value2, doubleValue, doubleValue2, doubleValue3)
        : null;
  }

  @Override
  public boolean isReady() {
    ESP esp2;
    return (!((esp2 = this.append()) != null) || (esp2.isReady()));
  }

  public int createInt(Object value, int intValue) {
    int height;
    if (this.matchesObject4(value)) {
      if (this.nameColor.isActive() && this.eSP.getInt() == 0) {
        int intValue2 =
            (height = super.moduleManager.chatScreenAdapter.getInt(value)) >>> 16 & 0xFF;
        int intValue3 = height >>> 8 & 0xFF;
        height = ((height & 0xFF) << 16 | intValue3 << 8 | intValue2) & 16777215;
        if (intValue != 0) {
          height |= intValue << 24;
        } else {
          intValue = this.playersColor.colorSetting2.height >>> 24;
          height |= intValue << 24;
        }
      } else {
        height = this.friendsColor.colorSetting2.height;
        if (intValue != 0) {
          height = height & 16777215 | intValue << 24;
        }
      }
    } else if (this.matchesObject5(value)) {
      if (this.nameColor.isActive() && this.eSP.getInt() == 0) {
        int intValue4 =
            (height = super.moduleManager.chatScreenAdapter.getInt(value)) >>> 16 & 0xFF;
        int intValue5 = height >>> 8 & 0xFF;
        height = ((height & 0xFF) << 16 | intValue5 << 8 | intValue4) & 16777215;
        if (intValue != 0) {
          height |= intValue << 24;
        } else {
          intValue = this.playersColor.colorSetting2.height >>> 24;
          height |= intValue << 24;
        }
      } else {
        height = this.playersColor.colorSetting2.height;
        if (intValue != 0) {
          height = height & 16777215 | intValue << 24;
        }
      }
    } else if (this.matchesObject7(value)) {
      height = this.animalsColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject8(value)) {
      height = this.waterMobsColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject6(value)) {
      height = this.monstersColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else {
      height = this.otherColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    }

    double doubleValue;
    if (this.fadeDistance.getX() != 0.0
        && (doubleValue = MathHelper.getDouble7(this.getDouble(value)))
            < this.fadeDistance.getX()) {
      int intValue6 = height >>> 24;
      height &= 16777215;
      intValue = (int) (doubleValue / this.fadeDistance.getX() * intValue6);
      height |= intValue << 24;
    }

    return height;
  }

  public int computeInt(Object value, int intValue) {
    int height;
    if (this.matchesObject4(value)) {
      if (this.nameColor.isActive() && this.eSP.getInt() == 0) {
        int intValue2 =
            (height = super.moduleManager.chatScreenAdapter.getInt(value)) >>> 16 & 0xFF;
        int intValue3 = height >>> 8 & 0xFF;
        height = ((height & 0xFF) << 16 | intValue3 << 8 | intValue2) & 16777215;
        if (intValue != 0) {
          height |= intValue << 24;
        } else {
          intValue = this.playersColor.colorSetting.height >>> 24;
          height |= intValue << 24;
        }
      } else {
        height = this.friendsColor.colorSetting.height;
        if (intValue != 0) {
          height = height & 16777215 | intValue << 24;
        }
      }
    } else if (this.matchesObject5(value)) {
      if (this.nameColor.isActive() && this.eSP.getInt() == 0) {
        int intValue4 =
            (height = super.moduleManager.chatScreenAdapter.getInt(value)) >>> 16 & 0xFF;
        int intValue5 = height >>> 8 & 0xFF;
        height = ((height & 0xFF) << 16 | intValue5 << 8 | intValue4) & 16777215;
        if (intValue != 0) {
          height |= intValue << 24;
        } else {
          intValue = this.playersColor.colorSetting.height >>> 24;
          height |= intValue << 24;
        }
      } else {
        height = this.playersColor.colorSetting.height;
        if (intValue != 0) {
          height = height & 16777215 | intValue << 24;
        }
      }
    } else if (this.matchesObject7(value)) {
      height = this.animalsColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject8(value)) {
      height = this.waterMobsColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject6(value)) {
      height = this.monstersColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else {
      height = this.otherColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    }

    double doubleValue;
    if (this.fadeDistance.getX() != 0.0
        && (doubleValue = MathHelper.getDouble7(this.getDouble(value)))
            < this.fadeDistance.getX()) {
      int intValue6 = height >>> 24;
      height &= 16777215;
      intValue = (int) (doubleValue / this.fadeDistance.getX() * intValue6);
      height |= intValue << 24;
    }

    return height;
  }

  public double getDouble(Object value) {
    ESP esp2;
    return (esp2 = this.append()) != null ? esp2.getDouble(value) : 0.0;
  }

  public boolean matchesObject5(Object value) {
    ESP esp2;
    return (((esp2 = this.append()) != null) && (esp2.matchesObject5(value)));
  }

  public boolean matchesObject6(Object value) {
    ESP esp2;
    return (((esp2 = this.append()) != null) && (esp2.matchesObject6(value)));
  }

  public boolean matchesObject7(Object value) {
    ESP esp2;
    return (((esp2 = this.append()) != null) && (esp2.matchesObject7(value)));
  }

  public boolean matchesObject8(Object value) {
    ESP esp2;
    return (((esp2 = this.append()) != null) && (esp2.matchesObject8(value)));
  }

  public final boolean matchesObject9(Object value) {
    return MinecraftGameBridge.matchesObject33(value);
  }

  public final boolean matchesObject10(Object value) {
    if (this.matchesObject5(value)) {
      return false;
    } else if (this.matchesObject6(value)) {
      return false;
    } else if (this.matchesObject7(value)) {
      return false;
    } else {
      return (!(this.matchesObject8(value)));
    }
  }

  public ESP append() {
    return (ESP) super.append();
  }

  @Override
  public void execute2() {
    ESP esp2;
    if ((esp2 = this.append()) != null) {
      esp2.execute2();
    }
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

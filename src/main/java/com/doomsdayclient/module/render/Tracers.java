package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Tracers extends ClientModule {
  public BooleanSetting tracers =
      this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
  public BooleanSetting friends =
      this.getBooleanSetting(StringTable.STR_FRIENDS).appendBoolean(true);
  public BooleanSetting monsters =
      this.getBooleanSetting(StringTable.STR_MONSTERS).appendBoolean(true);
  public BooleanSetting animals =
      this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
  public BooleanSetting waterMobs;
  public BooleanSetting other;
  public BooleanSetting armorStands;
  public IntSetting lineWidth;
  public MultiSelectSetting colors;
  public ColorSetting playersColor;
  public ColorSetting friendsColor;
  public ColorSetting monstersColor;
  public ColorSetting animalsColor;
  public ColorSetting waterMobsColor;
  public ColorSetting otherColor;
  public FloatSetting maxDistance;
  public BooleanSetting distanceColor;
  public BooleanSetting stem;
  public ModeSetting pos;

  public Tracers(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_TRACERS, (byte) 6);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_WATERMOBS);

    booleanSetting3.protectedString2 = StringTable.STR_WATER_MOBS;
    this.waterMobs = booleanSetting3.appendBoolean(false).appendByte((byte) 1);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    this.armorStands =
        this.getBooleanSetting(StringTable.STR_ARMORSTANDS)
            .appendBoolean(false)
            .appendByte((byte) 1)
            .build(this.other, true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_LINEWIDTH).appendInt(1)).size = 1;
    intSetting.length = 4;
    this.lineWidth = intSetting.withProtectedString(StringTable.STR_LINE_WIDTH);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    ColorSetting playersColor2;
    (playersColor2 =
                this.getColorSetting(StringTable.STR_PLAYERSCOLOR)
                    .append(255, 255, 255, 255)
                    .appendProtectedString2(StringTable.STR_PLAYER))
            .color =
        1;
    this.playersColor = playersColor2;
    ColorSetting friendsColor2;
    (friendsColor2 =
                this.getColorSetting(StringTable.STR_FRIENDSCOLOR)
                    .append(25, 255, 25, 255)
                    .appendProtectedString2(StringTable.STR_FRIENDS))
            .color =
        1;
    this.friendsColor = friendsColor2;
    ColorSetting monstersColor2;
    (monstersColor2 =
                this.getColorSetting(StringTable.STR_MONSTERSCOLOR)
                    .append(255, 25, 25, 255)
                    .appendProtectedString2(StringTable.STR_MONSTER))
            .color =
        1;
    this.monstersColor = monstersColor2;
    ColorSetting colorSetting2;
    (colorSetting2 =
                this.getColorSetting(StringTable.STR_ANIMALSCOLOR)
                    .append(255, 255, 25, 255)
                    .appendProtectedString2(StringTable.STR_ANIMAL))
            .color =
        1;
    this.animalsColor = colorSetting2.appendByte((byte) 1);
    ColorSetting colorSetting3;
    (colorSetting3 =
                this.getColorSetting(StringTable.STR_WATERMOBSCOLOR)
                    .append(25, 185, 255, 255)
                    .appendProtectedString2(StringTable.STR_WATER_MOB))
            .color =
        1;
    this.waterMobsColor = colorSetting3.appendByte((byte) 1);
    ColorSetting colorSetting4;
    (colorSetting4 =
                this.getColorSetting(StringTable.STR_OTHERCOLOR)
                    .append(175, 175, 175, 255)
                    .appendProtectedString2(StringTable.STR_OTHER))
            .color =
        1;
    this.otherColor = colorSetting4.appendByte((byte) 1);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 256.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(256.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(256.0F);
    BooleanSetting distanceColor2 =
        this.getBooleanSetting(StringTable.STR_DISTANCECOLOR).appendBoolean(false);

    distanceColor2.protectedString2 = StringTable.STR_DISTANCE_COLOR;
    this.distanceColor = distanceColor2;
    this.stem = this.getBooleanSetting(StringTable.STR_STEM).appendBoolean(true);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_POS);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOTTOM, StringTable.STR_MIDDLE, StringTable.STR_TOP};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    ModeSetting pos2;
    (pos2 = modeSetting2.appendInt(0)).initialized = true;
    this.pos = pos2;
  }

  public Tracers(Tracers tracers2) {
    super(tracers2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_WATERMOBS);

    booleanSetting3.protectedString2 = StringTable.STR_WATER_MOBS;
    this.waterMobs = booleanSetting3.appendBoolean(false).appendByte((byte) 1);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    this.armorStands =
        this.getBooleanSetting(StringTable.STR_ARMORSTANDS)
            .appendBoolean(false)
            .appendByte((byte) 1)
            .build(this.other, true);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_LINEWIDTH).appendInt(1)).size = 1;
    intSetting.length = 4;
    this.lineWidth = intSetting.withProtectedString(StringTable.STR_LINE_WIDTH);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    ColorSetting playersColor2;
    (playersColor2 =
                this.getColorSetting(StringTable.STR_PLAYERSCOLOR)
                    .append(255, 255, 255, 255)
                    .appendProtectedString2(StringTable.STR_PLAYER))
            .color =
        1;
    this.playersColor = playersColor2;
    ColorSetting friendsColor2;
    (friendsColor2 =
                this.getColorSetting(StringTable.STR_FRIENDSCOLOR)
                    .append(25, 255, 25, 255)
                    .appendProtectedString2(StringTable.STR_FRIENDS))
            .color =
        1;
    this.friendsColor = friendsColor2;
    ColorSetting monstersColor2;
    (monstersColor2 =
                this.getColorSetting(StringTable.STR_MONSTERSCOLOR)
                    .append(255, 25, 25, 255)
                    .appendProtectedString2(StringTable.STR_MONSTER))
            .color =
        1;
    this.monstersColor = monstersColor2;
    ColorSetting colorSetting2;
    (colorSetting2 =
                this.getColorSetting(StringTable.STR_ANIMALSCOLOR)
                    .append(255, 255, 25, 255)
                    .appendProtectedString2(StringTable.STR_ANIMAL))
            .color =
        1;
    this.animalsColor = colorSetting2.appendByte((byte) 1);
    ColorSetting colorSetting3;
    (colorSetting3 =
                this.getColorSetting(StringTable.STR_WATERMOBSCOLOR)
                    .append(25, 185, 255, 255)
                    .appendProtectedString2(StringTable.STR_WATER_MOB))
            .color =
        1;
    this.waterMobsColor = colorSetting3.appendByte((byte) 1);
    ColorSetting colorSetting4;
    (colorSetting4 =
                this.getColorSetting(StringTable.STR_OTHERCOLOR)
                    .append(175, 175, 175, 255)
                    .appendProtectedString2(StringTable.STR_OTHER))
            .color =
        1;
    this.otherColor = colorSetting4.appendByte((byte) 1);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 256.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(256.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(256.0F);
    BooleanSetting distanceColor2 =
        this.getBooleanSetting(StringTable.STR_DISTANCECOLOR).appendBoolean(false);

    distanceColor2.protectedString2 = StringTable.STR_DISTANCE_COLOR;
    this.distanceColor = distanceColor2;
    this.stem = this.getBooleanSetting(StringTable.STR_STEM).appendBoolean(true);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_POS);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOTTOM, StringTable.STR_MIDDLE, StringTable.STR_TOP};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    ModeSetting pos2;
    (pos2 = modeSetting2.appendInt(0)).initialized = true;
    this.pos = pos2;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Tracers getTracers(ModuleManager moduleManager2) {
    return new Tracers(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Tracers moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Tracers) createObject(Tracers1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Tracers) createObject(Tracers1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Tracers) createObject(Tracers1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Tracers) createObject(Tracers1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Tracers.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }
}

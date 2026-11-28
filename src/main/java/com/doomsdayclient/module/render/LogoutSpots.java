package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.GlyphRangeFilter;
import com.doomsdayclient.text.StringTable;

public class LogoutSpots extends ClientModule {
  public ArgbColorSetting logoutSpots;
  public BooleanSetting label;
  public FloatSetting labelScale;
  public BooleanSetting health;
  public BooleanSetting time;
  public ColorSetting nameBackColor;
  public GlyphRangeFilter glyphRangeFilter;

  public LogoutSpots(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_LOGOUTSPOTS, (byte) 6);
    ArgbColorSetting logoutSpots2 =
        this.createArgbColorSetting(
                StringTable.STR_SPOTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(119, 119, 119, 153)
            .configure(119, 119, 119, 255);

    logoutSpots2.protectedString2 = StringTable.STR_COLOR;
    this.logoutSpots = logoutSpots2;
    this.label = this.getBooleanSetting(StringTable.STR_LABEL).appendBoolean(true);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_LABELSCALE)).z = 0.5F;
    floatSetting.width = 1.0F;
    FloatSetting labelScale2 = floatSetting.appendFloat(1.0F).append2(this.label, true);

    labelScale2.protectedString2 = StringTable.STR_LABEL_SCALE;
    this.labelScale = labelScale2;
    this.health =
        this.getBooleanSetting(StringTable.STR_HEALTH)
            .appendBoolean(true)
            .append2(this.label, true);
    this.time =
        this.getBooleanSetting(StringTable.STR_TIME).appendBoolean(true).append2(this.label, true);
    this.nameBackColor =
        this.getColorSetting(StringTable.STR_NAMEBACKCOLOR)
            .appendProtectedString2(StringTable.STR_NAME_BACKGROUND_COLOR)
            .append(51, 51, 51, 187)
            .appendByte((byte) 1)
            .append2(this.label, true);
    this.glyphRangeFilter = new GlyphRangeFilter();
  }

  public LogoutSpots(LogoutSpots logoutSpots2) {
    super(logoutSpots2);
    ArgbColorSetting logoutSpots3 =
        this.createArgbColorSetting(
                StringTable.STR_SPOTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(119, 119, 119, 153)
            .configure(119, 119, 119, 255);

    logoutSpots3.protectedString2 = StringTable.STR_COLOR;
    this.logoutSpots = logoutSpots3;
    this.label = this.getBooleanSetting(StringTable.STR_LABEL).appendBoolean(true);
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_LABELSCALE)).z = 0.5F;
    floatSetting.width = 1.0F;
    FloatSetting labelScale2 = floatSetting.appendFloat(1.0F).append2(this.label, true);

    labelScale2.protectedString2 = StringTable.STR_LABEL_SCALE;
    this.labelScale = labelScale2;
    this.health =
        this.getBooleanSetting(StringTable.STR_HEALTH)
            .appendBoolean(true)
            .append2(this.label, true);
    this.time =
        this.getBooleanSetting(StringTable.STR_TIME).appendBoolean(true).append2(this.label, true);
    this.nameBackColor =
        this.getColorSetting(StringTable.STR_NAMEBACKCOLOR)
            .appendProtectedString2(StringTable.STR_NAME_BACKGROUND_COLOR)
            .append(51, 51, 51, 187)
            .appendByte((byte) 1)
            .append2(this.label, true);
    this.glyphRangeFilter = new GlyphRangeFilter();
  }

  public static LogoutSpots getLogoutSpots(ModuleManager moduleManager2) {
    return new LogoutSpots(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    LogoutSpots moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (LogoutSpots) createObject(LogoutSpots1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (LogoutSpots) createObject(LogoutSpots1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (LogoutSpots) createObject(LogoutSpots1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (LogoutSpots) createObject(LogoutSpots1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(LogoutSpots.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public LogoutSpots append() {
    return (LogoutSpots) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

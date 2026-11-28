package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.teams.TeamsMode1_13;
import com.doomsdayclient.module.combat.teams.TeamsMode1_14;
import com.doomsdayclient.module.combat.teams.TeamsMode1_15;
import com.doomsdayclient.module.combat.teams.TeamsMode1_16;
import com.doomsdayclient.module.combat.teams.TeamsMode1_17;
import com.doomsdayclient.module.combat.teams.TeamsMode1_8_9;
import com.doomsdayclient.module.combat.teams.TeamsMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ChatColorSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Teams extends ClientModule {
  public final ModeSetting teams;
  public final BooleanSetting autoDetect;
  public final ChatColorSetting colors;
  public static final int[] INTS =
      new int[] {
        0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925,
        5636095, 16733525, 16733695, 16777045, 16777215
      };

  public static Teams getTeams(ModuleManager moduleManager2) {
    return new Teams(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Teams moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Teams) createObject(TeamsMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Teams) createObject(TeamsMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Teams) createObject(TeamsMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (Teams) createObject(TeamsMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)) {
        moduleFactory3 = (Teams) createObject(TeamsMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Teams) createObject(TeamsMode1_16.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Teams) createObject(TeamsMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Teams.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Teams(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_TEAMS, (byte) 3);
    ModeSetting teams2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_MC_TEAM,
          StringTable.STR_TEAM_COLOR,
          StringTable.STR_ALL_COLORS,
          StringTable.STR_NAME_COLOR,
          StringTable.STR_FIRST_COLOR
        };

    teams2.protectedStrings = protectedStrings2;
    teams2.visible = true;
    teams2.initialized = true;
    this.teams = teams2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_AUTODETECT);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_DETECT_TEAM;
    this.autoDetect = booleanSetting3.appendBoolean(true).build(this.teams, 1, 2, 3, 4, 5);
    this.colors = this.getChatColorSetting(StringTable.STR_COLORS).build(this.teams, 1, 2, 3, 4, 5);
  }

  public Teams(Teams teams2) {
    super(teams2);
    ModeSetting teams3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_MC_TEAM,
          StringTable.STR_TEAM_COLOR,
          StringTable.STR_ALL_COLORS,
          StringTable.STR_NAME_COLOR,
          StringTable.STR_FIRST_COLOR
        };

    teams3.protectedStrings = protectedStrings2;
    teams3.visible = true;
    teams3.initialized = true;
    this.teams = teams3;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_AUTODETECT);

    booleanSetting3.protectedString2 = StringTable.STR_AUTO_DETECT_TEAM;
    this.autoDetect = booleanSetting3.appendBoolean(true).build(this.teams, 1, 2, 3, 4, 5);
    this.colors = this.getChatColorSetting(StringTable.STR_COLORS).build(this.teams, 1, 2, 3, 4, 5);
  }

  public Teams append() {
    return (Teams) super.append();
  }

  public boolean matchesObject5(Object value) {
    Teams teams2;
    return ((this.isSupported() && (teams2 = this.append()) != null)
        && (teams2.matchesObject5(value)));
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}

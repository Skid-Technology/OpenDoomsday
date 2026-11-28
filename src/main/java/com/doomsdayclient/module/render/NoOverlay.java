package com.doomsdayclient.module.render;

import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.autobow.AutoBowAimHelper;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class NoOverlay extends ClientModule {
  public BooleanSetting noOverlay =
      this.getBooleanSetting(StringTable.STR_PUMPKIN).appendBoolean(true);
  public BooleanSetting scoreboard =
      this.getBooleanSetting(StringTable.STR_SCOREBOARD).appendBoolean(false);
  public BooleanSetting boss = this.getBooleanSetting(StringTable.STR_BOSS).appendBoolean(true);
  public BooleanSetting fire = this.getBooleanSetting(StringTable.STR_FIRE).appendBoolean(true);
  public BooleanSetting water = this.getBooleanSetting(StringTable.STR_WATER).appendBoolean(true);
  public BooleanSetting insideBlock;

  private NoOverlay(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOOVERLAY, (byte) 6);
    BooleanSetting insideBlock2 =
        this.getBooleanSetting(StringTable.STR_INSIDEBLOCK).appendBoolean(true);

    insideBlock2.protectedString2 = StringTable.STR_INSIDE_BLOCK;
    this.insideBlock = insideBlock2;
  }

  public NoOverlay(NoOverlay noOverlay2) {
    super(noOverlay2);
    BooleanSetting insideBlock2 =
        this.getBooleanSetting(StringTable.STR_INSIDEBLOCK).appendBoolean(true);

    insideBlock2.protectedString2 = StringTable.STR_INSIDE_BLOCK;
    this.insideBlock = insideBlock2;
  }

  public static NoOverlay getNoOverlay(ModuleManager moduleManager2) {
    return new NoOverlay(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }

  @Override
  public ModuleFactory getModuleFactory() {
    return new AutoBowAimHelper(this);
  }

  @Override
  public ClientModule append() {
    return (NoOverlay) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return (NoOverlay) super.append();
  }
}

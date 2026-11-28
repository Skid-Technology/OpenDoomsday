package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.gappleregen.GappleRegenMode1_8_9;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class GappleRegen extends ClientModule {
  public final IntSetting gappleRegen;
  public final IntSetting iterations;

  public static GappleRegen getGappleRegen(ModuleManager moduleManager2) {
    return moduleManager2.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)
        ? new GappleRegen(moduleManager2)
        : null;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8, MinecraftVersion.V1_8_9));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    GappleRegen moduleFactory3 = null;

    try {
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (GappleRegen) createObject(GappleRegenMode1_8_9.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(GappleRegen.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private GappleRegen(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_GAPPLEREGEN, (byte) 3);
    IntSetting gappleRegen2;
    (gappleRegen2 = this.getIntSetting(StringTable.STR_HEALTH).appendInt(10)).size = 1;
    gappleRegen2.length = 30;
    this.gappleRegen = gappleRegen2;
    IntSetting iterations2;
    (iterations2 = this.getIntSetting(StringTable.STR_ITERATIONS).appendInt(1)).size = 1;
    iterations2.length = 5;
    this.iterations = iterations2;
  }

  public GappleRegen(GappleRegen gappleRegen2) {
    super(gappleRegen2);
    IntSetting gappleRegen3;
    (gappleRegen3 = this.getIntSetting(StringTable.STR_HEALTH).appendInt(10)).size = 1;
    gappleRegen3.length = 30;
    this.gappleRegen = gappleRegen3;
    IntSetting iterations2;
    (iterations2 = this.getIntSetting(StringTable.STR_ITERATIONS).appendInt(1)).size = 1;
    iterations2.length = 5;
    this.iterations = iterations2;
  }
}

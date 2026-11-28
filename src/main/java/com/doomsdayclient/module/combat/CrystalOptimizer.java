package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.crystaloptimizer.CrystalOptimizerMode1_13;
import com.doomsdayclient.module.combat.crystaloptimizer.CrystalOptimizerMode1_14;
import com.doomsdayclient.module.combat.crystaloptimizer.CrystalOptimizerMode1_17_1;
import com.doomsdayclient.module.combat.crystaloptimizer.CrystalOptimizerMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class CrystalOptimizer extends ClientModule {
  public final BooleanSetting crystalOptimizer;
  public final IntSetting delay;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_9));
  }

  public static CrystalOptimizer getCrystalOptimizer(ModuleManager moduleManager2) {
    return new CrystalOptimizer(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    CrystalOptimizer moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (CrystalOptimizer) createObject(CrystalOptimizerMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (CrystalOptimizer) createObject(CrystalOptimizerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (CrystalOptimizer) createObject(CrystalOptimizerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17_1, MinecraftVersion.V26_3)) {
        moduleFactory3 = (CrystalOptimizer) createObject(CrystalOptimizerMode1_17_1.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(CrystalOptimizer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private CrystalOptimizer(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_CRYSTALOPTIMIZER, (byte) 3);
    BooleanSetting crystalOptimizer2 =
        this.getBooleanSetting(StringTable.STR_FASTPLACE).appendBoolean(false);

    crystalOptimizer2.protectedString2 = StringTable.STR_FAST_PLACE;
    this.crystalOptimizer = crystalOptimizer2;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 0;
    intSetting.length = 3;
    this.delay = intSetting.appendInt(2).append2(this.crystalOptimizer, true);
  }

  public CrystalOptimizer(CrystalOptimizer crystalOptimizer2) {
    super(crystalOptimizer2);
    BooleanSetting crystalOptimizer3 =
        this.getBooleanSetting(StringTable.STR_FASTPLACE).appendBoolean(false);

    crystalOptimizer3.protectedString2 = StringTable.STR_FAST_PLACE;
    this.crystalOptimizer = crystalOptimizer3;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 0;
    intSetting.length = 3;
    this.delay = intSetting.appendInt(2).append2(this.crystalOptimizer, true);
  }

  public void setObject7(Object object7) {
    CrystalOptimizer crystalOptimizer2;
    if ((crystalOptimizer2 = (CrystalOptimizer) this.append()) != null) {
      crystalOptimizer2.setObject7(object7);
    }
  }
}

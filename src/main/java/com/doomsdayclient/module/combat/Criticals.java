package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.criticals.CriticalsMode1_14;
import com.doomsdayclient.module.combat.criticals.CriticalsMode1_17;
import com.doomsdayclient.text.StringTable;

public class Criticals extends ClientModule {
  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Criticals getCriticals(ModuleManager moduleManager2) {
    return new Criticals(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Criticals moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (!super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          && !minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
          moduleFactory3 = (Criticals) createObject(CriticalsMode1_14.class, this);
        } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
          moduleFactory3 = (Criticals) createObject(CriticalsMode1_17.class, this);
        }
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Criticals.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Criticals(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_CRITICALS, (byte) 3);
  }

  public Criticals(Criticals criticals) {
    super(criticals);
  }

  public boolean matchesObject5(Object value) {
    Criticals criticals;
    return (((criticals = (Criticals) this.append()) != null) && (criticals.matchesObject5(value)));
  }
}

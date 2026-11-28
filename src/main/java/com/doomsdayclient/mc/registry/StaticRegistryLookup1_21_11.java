package com.doomsdayclient.mc.registry;

import com.doomsdayclient.logging.ClientLog;
import net.minecraft.obf.MC_CLASSUI;

public class StaticRegistryLookup1_21_11 extends StaticRegistryLookup {
  static {
    try {
      mc8Bs[40] = MC_CLASSUI.MC_FIELDLI;
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}

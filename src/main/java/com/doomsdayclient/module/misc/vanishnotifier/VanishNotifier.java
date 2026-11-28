package com.doomsdayclient.module.misc.vanishnotifier;

import com.doomsdayclient.module.ModuleManager;

public class VanishNotifier extends com.doomsdayclient.module.misc.VanishNotifier {
  public VanishNotifier(ModuleManager moduleManager2) {
    super(moduleManager2);
  }

  @Override
  public Object getObject(Object value) {
    return value;
  }
}

package com.doomsdayclient.mc.player;

import com.doomsdayclient.module.ModuleManager;

public interface MovementInputAdapter {
  Object getMcoB();

  void setIndex(int index);

  void applyObject(Object value, float floatValue, float floatValue2);

  void execute();

  void setModuleManager(ModuleManager moduleManager);

  void tick();

  Object getObject();

  Object readObject();
}

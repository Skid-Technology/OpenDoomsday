package com.doomsdayclient.hook.processor;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public class ModuleBackgroundThread extends ClientWorkerThread {
  private ModuleManager moduleManager;

  public ModuleBackgroundThread(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
  }

  @Override
  public void execute() {
    this.moduleManager.execute();
  }
}

package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostRenderGameOverlayHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class PostRenderGameOverlayListener extends PostRenderGameOverlayHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;

  public PostRenderGameOverlayListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay2.moduleManager;
    this.doomsDay = doomsDay2;
    this.setClientModule(moduleManager.hud);
    this.setClientModule(moduleManager.nameTags);
    this.setClientModule(moduleManager.legitCrosshair);
    postRenderGameOverlayHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.glMatrixHelper != null) {
        this.doomsDay.moduleManager.glMatrixHelper.execute();
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          clientModule.dispatch();
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception2);
        }
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}

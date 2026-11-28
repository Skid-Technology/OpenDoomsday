package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.CameraPostUpdateHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.misc.StaticFOV;
import com.doomsdayclient.util.collections.FastArrayList;

public class CameraPostUpdateListener extends CameraPostUpdateHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public StaticFOV staticFOV;

  public CameraPostUpdateListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    this.staticFOV = doomsDay2.moduleManager.staticFOV;
    cameraPostUpdateHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);

    try {
      if (this.staticFOV != null && this.staticFOV.initialized) {
        this.staticFOV.execute2();
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}

package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.RenderDebugOverlayHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.util.collections.FastArrayList;

public class RenderDebugOverlayListener extends RenderDebugOverlayHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;

  public RenderDebugOverlayListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    this.doomsDay = doomsDay2;
    renderDebugOverlayHook = this;
  }

  @Override
  public void setObject(Object object) {
    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.glMatrixHelper != null) {
        if (object == null) {
          this.doomsDay.moduleManager.glMatrixHelper.execute4();
          return;
        }

        this.doomsDay.moduleManager.glMatrixHelper.execute5();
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

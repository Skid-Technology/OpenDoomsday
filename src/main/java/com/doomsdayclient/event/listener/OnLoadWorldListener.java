package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.OnLoadWorldHook;
import com.doomsdayclient.logging.ClientLog;

public class OnLoadWorldListener extends OnLoadWorldHook {
  public DoomsDay doomsDay;
  public EventDispatchGuard eventDispatchGuard;

  public OnLoadWorldListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    onLoadWorldHook = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);

    try {
      this.doomsDay.reset3();
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}

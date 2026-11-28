package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostReceivePacketHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class PostReceivePacketListener extends PostReceivePacketHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;

  public PostReceivePacketListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay2.moduleManager;
    this.doomsDay = doomsDay2;
    this.setClientModule(moduleManager.nameProtect);
    postReceivePacketHook = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);

    try {
      try {
        if (this.doomsDay.moduleManager != null
            && this.doomsDay.moduleManager.blockStateAdapter != null) {
          this.doomsDay.moduleManager.blockStateAdapter.setObject(object);
        }

        int count = 0;

        for (int index = this.fastArrayList.getIndex(); count < index; count++) {
          ClientModule clientModule = (ClientModule) this.fastArrayList.getObject(count);

          try {
            if (clientModule.initialized) {
              clientModule.setObject6(object);
            }
          } catch (Throwable exception) {
            this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
          }
        }
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(null, exception2);
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}

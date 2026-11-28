package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostPacketSendHook;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class PostPacketSendListener extends PostPacketSendHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();

  public PostPacketSendListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.shieldBreaker);
    this.setClientModule(moduleManager.maceSwap);
    postPacketSendHook = this;
  }

  @Override
  public void applyObject(Object value, Object value2) {
    try {
      HookProfiler.setObject(this);
      int count = 0;

      for (int index = this.fastArrayList.getIndex(); count < index; count++) {
        ClientModule clientModule = (ClientModule) this.fastArrayList.getObject(count);

        try {
          if (clientModule.initialized) {
            clientModule.writeObject(value);
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    } catch (Throwable exception2) {
      this.eventDispatchGuard.applyModuleFactory(null, exception2);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}

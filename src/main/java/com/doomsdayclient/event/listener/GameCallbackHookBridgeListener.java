package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.GameCallbackHookBridge;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.util.collections.FastArrayList;

public class GameCallbackHookBridgeListener extends GameCallbackHookBridge {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;

  public GameCallbackHookBridgeListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    this.doomsDay = doomsDay2;
    gameCallbackHookBridge = this;
  }

  @Override
  public boolean matchesString(String text) {
    HookProfiler.setObject(this);
    return false;
  }
}

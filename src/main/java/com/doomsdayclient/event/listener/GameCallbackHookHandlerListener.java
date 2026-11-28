package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.GameCallbackHookHandler;
import com.doomsdayclient.util.collections.FastArrayList;

public class GameCallbackHookHandlerListener extends GameCallbackHookHandler {
  public FastArrayList fastArrayList = new FastArrayList();

  public GameCallbackHookHandlerListener(DoomsDay doomsDay) {
    gameCallbackHookHandler = this;
  }

  @Override
  public boolean isActive() {
    return false;
  }
}

package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.KeyboardIsKeyDownHook;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.util.collections.FastArrayList;

public class KeyboardIsKeyDownListener extends KeyboardIsKeyDownHook {
  public FastArrayList fastArrayList = new FastArrayList();

  public KeyboardIsKeyDownListener(DoomsDay doomsDay) {
    doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2);
    keyboardIsKeyDownHook = this;
  }

  @Override
  public Object getObject(int intValue) {
    HookProfiler.setObject(this);
    return KeyboardDevice.findObject(intValue);
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}

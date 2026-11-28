package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.MouseIsButtonDownHook;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.util.collections.FastArrayList;

public class MouseIsButtonDownListener extends MouseIsButtonDownHook {
  public FastArrayList fastArrayList = new FastArrayList();

  public MouseIsButtonDownListener(DoomsDay doomsDay) {
    doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2);
    mouseIsButtonDownHook = this;
  }

  @Override
  public Object getObject(int intValue) {
    HookProfiler.setObject(this);
    return MouseDevice.findObject(intValue);
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}

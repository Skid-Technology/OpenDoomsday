package com.doomsdayclient.cloud;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.StringTable;

public abstract class CloudResponseHandler {
  public long address = DoomsDay.getLong();
  public boolean enabled;

  public abstract void applyCloudInboundPacket(CloudInboundPacket cloudInboundPacket, Object value);

  public final void setDoomsDay(DoomsDay doomsDay) {
    try {
      if (ClientConfig.isActive()) {
        ClientConfig.initialize();
        return;
      }

      if (!WindowsEnvironmentKeys.isActive4()) {
        ClientConfig.initialize();
        return;
      }

      if (doomsDay.directoryWatcher != null
          && !doomsDay.directoryWatcher.matchesProtectedString(StringTable.STR_CFG_JSON)) {
        ClientConfig.initialize();
        return;
      }
    } catch (Throwable exception) {
    }
  }

  public int getInt() {
    return 0;
  }
}

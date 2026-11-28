package com.doomsdayclient.bridge;

import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.cloud.packet.ConfigListPacket;

public final class AsyncFlagSpec extends CloudResponseHandler {
  private final BridgeMemorySyncTask bridgeMemorySyncTask;

  public AsyncFlagSpec(BridgeMemorySyncTask bridgeMemorySyncTask2) {
    super();
    this.bridgeMemorySyncTask = bridgeMemorySyncTask2;
  }

  @Override
  public final void applyCloudInboundPacket(CloudInboundPacket configListPacket, Object value) {
    if (configListPacket instanceof ConfigListPacket) {
      ConfigListPacket configListPacket2 = (ConfigListPacket) configListPacket;
      BridgeMemorySyncTask.getDoomsDay(this.bridgeMemorySyncTask).ints2 = configListPacket2.ints;
    }
  }

  @Override
  public final int getInt() {
    return 10000;
  }
}

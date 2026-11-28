package com.doomsdayclient.bridge;

import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.cloud.packet.ModuleEntitlementPacket;

public final class KeyboardFlagSpec extends CloudResponseHandler {
  private final BridgeMemorySyncTask bridgeMemorySyncTask;

  public KeyboardFlagSpec(BridgeMemorySyncTask bridgeMemorySyncTask2) {
    super();
    this.bridgeMemorySyncTask = bridgeMemorySyncTask2;
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket moduleEntitlementPacket, Object value) {
    if (moduleEntitlementPacket instanceof ModuleEntitlementPacket) {
      ModuleEntitlementPacket moduleEntitlementPacket2 =
          (ModuleEntitlementPacket) moduleEntitlementPacket;
      BridgeMemorySyncTask.getDoomsDay(this.bridgeMemorySyncTask).protectedStrings =
          moduleEntitlementPacket2.protectedStrings;
    }
  }
}

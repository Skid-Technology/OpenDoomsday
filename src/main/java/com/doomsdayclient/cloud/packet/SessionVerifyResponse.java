package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.cloud.HardwareEnvironmentCollector;

public final class SessionVerifyResponse extends CloudResponseHandler {
  private DoomsDay doomsDay;
  private HardwareEnvironmentCollector hardwareEnvironmentCollect;

  public SessionVerifyResponse(
      DoomsDay doomsDay2, HardwareEnvironmentCollector hardwareEnvironmentCollect2) {
    this.doomsDay = doomsDay2;
    this.hardwareEnvironmentCollect = hardwareEnvironmentCollect2;
  }

  @Override
  public final void applyCloudInboundPacket(CloudInboundPacket sessionTokenPacket, Object value) {
    if (sessionTokenPacket instanceof SessionTokenPacket) {
      SessionTokenPacket sessionTokenPacket2 = (SessionTokenPacket) sessionTokenPacket;
      this.doomsDay.sessionTokenHolder = sessionTokenPacket2.sessionTokenHolder;
      this.doomsDay.sessionTokenHolder2 = sessionTokenPacket2.sessionTokenHolder2;
      this.doomsDay.color = sessionTokenPacket2.count;
      this.doomsDay.width = sessionTokenPacket2.size;
      this.doomsDay.ints = sessionTokenPacket2.ints;
    }
  }

  @Override
  public final int getInt() {
    return 25000;
  }
}

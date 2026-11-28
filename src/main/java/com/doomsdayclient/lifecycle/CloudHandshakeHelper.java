package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.cloud.packet.AuthAckPacket;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class CloudHandshakeHelper extends CloudResponseHandler {
  private final DoomsDay doomsDay;

  public CloudHandshakeHelper(DoomsDay doomsDay2) {
    super();
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void applyCloudInboundPacket(CloudInboundPacket authAckPacket, Object value) {
    if (authAckPacket instanceof AuthAckPacket) {
      this.doomsDay.loaded = ((AuthAckPacket) authAckPacket).enabled;
      this.doomsDay.ready = ((AuthAckPacket) authAckPacket).active;
      int count;
      if ((count = new ProbeUtil().getInt()) % 2 == 0) {
        count++;
      }

      if (this.doomsDay.loaded) {
        count++;
      }

      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_VBFSD).appendInt(count));
    }
  }

  @Override
  public final int getInt() {
    return 4000;
  }
}

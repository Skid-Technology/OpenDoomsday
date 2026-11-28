package com.doomsdayclient.module;

import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.cloud.packet.MessageBannerPacket;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class CloudConfigSyncHandler extends CloudResponseHandler {
  private final ModuleManager moduleManager;

  public CloudConfigSyncHandler(ModuleManager moduleManager2) {
    super();
    this.moduleManager = moduleManager2;
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket cloudInboundPacket, Object exception) {
    if (cloudInboundPacket instanceof MessageBannerPacket) {
      ClientLog.setProtectedCharSeque(StringTable.STR_SEND_CONFIG_OK);
    } else {
      ClientLog.setProtectedCharSeque(StringTable.STR_SEND_CONFIG_NOT_OK);
      if (exception != null) {
        ClientLog.applyThrowable((Throwable) exception);
      } else {
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder().appendInt(cloudInboundPacket.getInt()));
      }
    }
  }
}

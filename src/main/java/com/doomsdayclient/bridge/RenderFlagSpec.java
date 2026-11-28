package com.doomsdayclient.bridge;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.cloud.CloudResponseHandler;
import com.doomsdayclient.cloud.packet.ServerAnnouncementPacket;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.PacketReadBuffer;

public final class RenderFlagSpec extends CloudResponseHandler {
  private final BridgeMemorySyncTask bridgeMemorySyncTask;
  private final ClientConfig clientConfig;
  private final long handle;
  private final NativeBridge nativeBridge;

  public RenderFlagSpec(
      BridgeMemorySyncTask bridgeMemorySyncTask2,
      ClientConfig clientConfig2,
      long handle2,
      NativeBridge nativeBridge2) {
    super();
    this.bridgeMemorySyncTask = bridgeMemorySyncTask2;
    this.clientConfig = clientConfig2;
    this.handle = handle2;
    this.nativeBridge = nativeBridge2;
  }

  @Override
  public final void applyCloudInboundPacket(
      CloudInboundPacket serverAnnouncementPacket, Object value) {
    if (serverAnnouncementPacket instanceof ServerAnnouncementPacket) {
      ProtectedString[] protectedStrings =
          ((ServerAnnouncementPacket) serverAnnouncementPacket).protectedStrings;

      for (int protectedStringIndex = 0;
          protectedStringIndex < protectedStrings.length;
          protectedStringIndex++) {
        ProtectedString text;
        if ((text = protectedStrings[protectedStringIndex])
            .matchesProtectedCharSeque(StringTable.STR_ALLOW_DCOMLAUNCH)) {
          if (this.clientConfig.getProtectedString3() != null
              && this.handle >= 10L
              && this.nativeBridge.isActive()) {
            ClientConfig.enabled4 = true;
            ClientLog.setProtectedCharSeque(StringTable.STR_ALLOW_DCOM);
          }
        } else if (text.matchesProtectedCharSeque(StringTable.STR_ALLOW_DIAGTRACK)) {
          if (this.clientConfig.getProtectedString3() != null
              && this.handle >= 10L
              && this.nativeBridge.isActive()) {
            ClientConfig.enabled6 = true;
            ClientLog.setProtectedCharSeque(StringTable.STR_ALLOW_DIAGTRACK2);
          }
        } else if (text.matchesProtectedCharSeque(StringTable.STR_ALLOW_PCASVC)) {
          if (this.clientConfig.getProtectedString3() != null
              && this.handle >= 10L
              && this.nativeBridge.isActive()) {
            ClientConfig.enabled5 = true;
            ClientLog.setProtectedCharSeque(StringTable.STR_ALLOW_PCASVC2);
          }
        } else if (text.matchesProtectedCharSeque(StringTable.STR_ALLOW_WINMGMT)) {
          if (this.clientConfig.getProtectedString3() != null
              && this.handle >= 10L
              && this.nativeBridge.isActive()) {
            ClientConfig.enabled7 = true;
            ClientLog.setProtectedCharSeque(StringTable.STR_ALLOW_WINMGMT2);
          }
        } else if (text.matchesProtectedCharSeque(StringTable.STR_OFF_REDRST)) {
          ClientConfig.cached = false;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_ALLOW_RM)) {
          ClientConfig.pending = true;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_COMPRESS_TRUE)) {
          GlyphAtlas.visible = true;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_COMPRESS_FALSE)) {
          GlyphAtlas.visible = false;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_READPIXELS_TRUE)) {
          UiItemRenderer.enabled = true;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_READPIXELS_FALSE)) {
          UiItemRenderer.enabled = false;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_FASTCLEAR_TRUE)) {
          GlyphAtlas.initialized = true;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_FASTCLEAR_FALSE)) {
          GlyphAtlas.initialized = false;
        } else if (text.matchesProtectedCharSeque(StringTable.STR_NOKEYBOARDHOOK)) {
          ClientConfig.enabled8 = true;
        } else if (text.supportsProtectedString(StringTable.STR_ASYNC)) {
          try {
            int intValue = NumberParser.getInt(text.withInt(6));
            BridgeMemorySyncTask.getDoomsDay(this.bridgeMemorySyncTask)
                .guiFontResourceCoordinator
                .setInt(intValue);
          } catch (Throwable exception) {
            ClientLog.resetState();
          }
        } else if (text.supportsProtectedString(StringTable.STR_PREUPDATE_TRUE)) {
          ClientConfig.packetReadBuffer = PacketReadBuffer.packetReadBuffer;
        } else if (text.supportsProtectedString(StringTable.STR_PREUPDATE_FALSE)) {
          ClientConfig.packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
        }
      }
    }
  }
}

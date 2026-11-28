package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class ServerAnnouncementPacket extends CloudInboundPacket {
  public ProtectedString[] protectedStrings;

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.protectedStrings = new ProtectedString[byteBufferWriter.computeInt()];

    for (int protectedStringIndex = 0;
        protectedStringIndex < this.protectedStrings.length;
        protectedStringIndex++) {
      this.protectedStrings[protectedStringIndex] = byteBufferWriter.getProtectedString();
    }
  }

  @Override
  public final int getInt() {
    return 114;
  }
}

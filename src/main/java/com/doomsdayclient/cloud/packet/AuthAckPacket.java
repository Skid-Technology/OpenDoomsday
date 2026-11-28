package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class AuthAckPacket extends CloudInboundPacket {
  public boolean enabled;
  public boolean active;

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.enabled = byteBufferWriter.isActive();
    this.active = byteBufferWriter.isActive();
    byteBufferWriter.getLong();
    byteBufferWriter.getLong();
    byteBufferWriter.getLong();
    byteBufferWriter.getLong();
    byteBufferWriter.createInt();
  }

  @Override
  public final int getInt() {
    return 107;
  }
}

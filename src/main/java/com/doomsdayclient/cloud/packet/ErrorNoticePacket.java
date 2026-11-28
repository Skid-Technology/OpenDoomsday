package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class ErrorNoticePacket extends CloudInboundPacket {
  public ProtectedString protectedString;
  public long address;
  public long handle;
  public long timestamp;
  private long startTime;
  private byte[] bytes;

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.protectedString = byteBufferWriter.readProtectedString();
    this.address = byteBufferWriter.getLong();
    this.handle = byteBufferWriter.getLong();
    this.timestamp = byteBufferWriter.getLong();
    this.startTime = byteBufferWriter.getLong();
    this.bytes = new byte[128];
    byteBufferWriter.getInt(this.bytes);
  }

  @Override
  public final int getInt() {
    return 103;
  }
}

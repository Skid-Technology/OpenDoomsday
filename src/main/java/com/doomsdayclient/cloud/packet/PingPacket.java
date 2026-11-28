package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacket;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class PingPacket extends CloudPacket {
  private byte kind;

  public PingPacket() {}

  public PingPacket(byte kind2) {
    this.kind = kind2;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.onInt(this.kind);
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    this.kind = byteBufferWriter.getByte();
  }

  @Override
  public final int getInt() {
    return 1;
  }
}

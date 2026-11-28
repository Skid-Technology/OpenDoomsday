package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class ConfigListPacket extends CloudInboundPacket {
  public int[] ints;

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.ints = new int[byteBufferWriter.computeInt()];

    for (int intIndex = 0; intIndex < this.ints.length; intIndex++) {
      this.ints[intIndex] = byteBufferWriter.computeInt();
    }
  }

  @Override
  public final int getInt() {
    return 110;
  }
}

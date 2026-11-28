package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacket;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class DisconnectNoticePacket extends CloudPacket {
  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 3;
  }
}

package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacketEncoder;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class SessionAckPacket extends CloudPacketEncoder {
  public SessionAckPacket(CloudClient client) {
    super(client);
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    throw null;
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 19;
  }
}

package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacketEncoder;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class MemorySyncStartPacket extends CloudPacketEncoder {
  private DoomsDay doomsDay;

  public MemorySyncStartPacket(CloudClient cloudClient2) {
    super(cloudClient2);
    this.doomsDay = cloudClient2.doomsDay;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    byteBufferWriter.setLong(this.doomsDay.duration);
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 21;
  }
}

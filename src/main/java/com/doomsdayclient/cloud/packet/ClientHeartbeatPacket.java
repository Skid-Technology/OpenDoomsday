package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacketEncoder;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.mc.client.ServerBrandProvider;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class ClientHeartbeatPacket extends CloudPacketEncoder {
  private DoomsDay doomsDay;
  private boolean enabled;

  public ClientHeartbeatPacket(CloudClient cloudClient2, boolean enabled2) {
    super(cloudClient2);
    this.doomsDay = cloudClient2.doomsDay;
    this.enabled = enabled2;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    byteBufferWriter.setBoolean(this.enabled);
    byteBufferWriter.setLong(this.doomsDay.duration);
    byteBufferWriter.setLong(this.doomsDay.getHandle());
    byteBufferWriter.setLong(GuiFontResourceCoordinator.handle);
    byteBufferWriter.setDouble(ServerBrandProvider.x);
    byteBufferWriter.updateInt(ServerBrandProvider.count);
    byteBufferWriter.updateInt(ServerBrandProvider.size);
    byteBufferWriter.updateInt(ServerBrandProvider.length);
    byteBufferWriter.setLong(0L);
    byteBufferWriter.setLong(0L);
    byteBufferWriter.setLong(0L);
    byteBufferWriter.setLong(0L);
    byteBufferWriter.writeInt(0);
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 14;
  }
}

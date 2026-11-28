package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacketEncoder;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class ServerJoinPacket extends CloudPacketEncoder {
  private DoomsDay doomsDay;
  public ProtectedString protectedString;
  public int count;
  public byte[] bytes;
  public ProtectedString protectedString2;
  public ProtectedString protectedString3;
  public int size;

  public ServerJoinPacket(ClientProfileProbe clientProfileProbe) {
    super((CloudClient) clientProfileProbe.getObject());
    CloudClient cloudClient2 = (CloudClient) clientProfileProbe.getObject();
    this.doomsDay = cloudClient2.doomsDay;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    byteBufferWriter.setLong(this.doomsDay.duration);
    byteBufferWriter.setProtectedString(this.protectedString);
    byteBufferWriter.updateInt(this.count);
    if (this.bytes == null) {
      byteBufferWriter.applyInt(0);
    } else {
      byteBufferWriter.applyInt(this.bytes.length);
      byteBufferWriter.applyByteArray(this.bytes);
    }

    byteBufferWriter.setProtectedString(this.protectedString2);
    byteBufferWriter.setProtectedString(this.protectedString3);
    byteBufferWriter.updateInt(this.size);
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 18;
  }
}

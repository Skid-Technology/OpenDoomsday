package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacketEncoder;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class DownloadConfigPacket extends CloudPacketEncoder {
  private ProtectedString protectedString;

  public DownloadConfigPacket(CloudClient cloudClient2, ProtectedString protectedString2) {
    super(cloudClient2);
    this.protectedString = protectedString2;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    byteBufferWriter.setProtectedString(this.protectedString);
    byteBufferWriter.setLong(super.cloudClient.doomsDay.duration);
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 16;
  }
}

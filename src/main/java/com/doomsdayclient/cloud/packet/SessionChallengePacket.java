package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class SessionChallengePacket extends CloudInboundPacket {
  private ProtectedString protectedString;

  @Override
  public final int getInt() {
    return 101;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.protectedString = byteBufferWriter.readProtectedString();
  }

  public final ProtectedString getProtectedString() {
    return this.protectedString;
  }
}

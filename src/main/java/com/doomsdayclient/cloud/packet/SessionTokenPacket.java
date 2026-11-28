package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.lifecycle.SessionTokenHolder;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class SessionTokenPacket extends CloudInboundPacket {
  public SessionTokenHolder sessionTokenHolder;
  public SessionTokenHolder sessionTokenHolder2;
  public int count;
  public int size;
  public int[] ints;

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.sessionTokenHolder = new SessionTokenHolder();
    this.sessionTokenHolder2 = new SessionTokenHolder();
    this.sessionTokenHolder.setByteBufferWriter(byteBufferWriter);
    this.sessionTokenHolder2.setByteBufferWriter(byteBufferWriter);
    this.count = byteBufferWriter.computeInt();
    this.size = byteBufferWriter.computeInt();
    int length;
    if ((length = byteBufferWriter.computeInt()) > 0) {
      this.ints = new int[length];

      for (int intIndex = 0; intIndex < length; intIndex++) {
        this.ints[intIndex] = byteBufferWriter.computeInt();
      }
    }
  }

  @Override
  public final int getInt() {
    return 106;
  }
}

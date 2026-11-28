package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class ClientVersionPacket extends CloudHandshakePacket {
  private int count;
  private byte[] bytes;
  private byte[] bytes2;

  public ClientVersionPacket(
      CloudClient cloudClient2, ProtectedString text, ProtectedString text2) {
    super(cloudClient2, text, text2);
    this.count = cloudClient2.doomsDay.delay;
    this.bytes = cloudClient2.doomsDay.getByteArray();
    this.bytes2 = cloudClient2.doomsDay.readByteArray();
  }

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.setByteBufferWriter(byteBufferWriter);
    byteBufferWriter.updateInt(this.count);
    byteBufferWriter.writeInt(this.bytes.length);
    byteBufferWriter.setByteArray(this.bytes);
    if (this.bytes2 != null) {
      byteBufferWriter.writeInt(this.bytes2.length);
      byteBufferWriter.setByteArray(this.bytes2);
    } else {
      byteBufferWriter.writeInt(0);
    }
  }

  @Override
  public final int getInt() {
    return 9;
  }
}

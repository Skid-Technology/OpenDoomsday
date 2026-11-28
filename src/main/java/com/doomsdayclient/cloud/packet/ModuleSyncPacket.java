package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class ModuleSyncPacket extends CloudHandshakePacket {
  private byte[] bytes;
  private ProtectedString protectedString;

  public ModuleSyncPacket(
      CloudClient cloudClient2,
      ProtectedString text,
      ProtectedString text2,
      ProtectedString protectedString2) {
    super(cloudClient2, text, text2);
    this.bytes = cloudClient2.doomsDay.getByteArray();
    this.protectedString = protectedString2;
  }

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.setByteBufferWriter(byteBufferWriter);
    byteBufferWriter.writeInt(this.bytes.length);
    byteBufferWriter.setByteArray(this.bytes);
    byteBufferWriter.applyProtectedString(this.protectedString);
    byteBufferWriter.setLong(super.doomsDay.getHandle());
  }

  @Override
  public final int getInt() {
    return 7;
  }
}

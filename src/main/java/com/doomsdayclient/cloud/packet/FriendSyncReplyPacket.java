package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class FriendSyncReplyPacket extends CloudInboundPacket {
  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    int count = byteBufferWriter.computeInt();

    for (int index2 = 0; index2 < count; index2++) {
      ProtectedString text = byteBufferWriter.readProtectedString();
      ProtectedString text2 = byteBufferWriter.readProtectedString();
      ProtectedString text3 = byteBufferWriter.readProtectedString();
      ClassWriter.applyProtectedString(text, text2, text3);
    }
  }

  @Override
  public final int getInt() {
    return 112;
  }
}

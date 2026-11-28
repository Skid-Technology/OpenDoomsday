package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.crypto.HmacHelper;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class KeyExchangeConfirmPacket extends CloudInboundPacket {
  public ProtectedString protectedString;
  public long address;
  public long handle;
  public long timestamp;
  private long startTime;
  private byte[] bytes;
  private boolean enabled;
  private byte[] bytes2;
  private byte[] bytes3;
  private byte[] bytes4;
  private byte[] bytes5;
  private byte[] bytes6;
  public ProtectedString protectedString2;

  @Override
  public final void setCloudClient(CloudClient cloudClient) {
    byte[] destination = new byte[this.bytes6.length - 64];
    new HmacHelper(this.bytes2, this.bytes3)
        .applyByteArray(destination, 0, this.bytes6, 64, destination.length);
    long longValue = cloudClient.doomsDay.longs[0];
    longValue = cloudClient.doomsDay.longs[1];
    boolean enabled2 = this.enabled;
    byte[] bytes52 = this.bytes5;
    byte[] bytes42 = this.bytes4;
    cloudClient.doomsDay.applyObject(bytes42, bytes52, destination, enabled2);
    UnsafeMemory.setByteArray(this.bytes6);
    UnsafeMemory.setByteArray(destination);
  }

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.protectedString = byteBufferWriter.readProtectedString();
    this.address = byteBufferWriter.getLong();
    this.handle = byteBufferWriter.getLong();
    this.timestamp = byteBufferWriter.getLong();
    this.startTime = byteBufferWriter.getLong();
    this.bytes = new byte[128];
    byteBufferWriter.getInt(this.bytes);
    this.enabled = (byteBufferWriter.getByte() != 0);
    this.bytes2 = byteBufferWriter.getByteArray(32);
    this.bytes3 = byteBufferWriter.getByteArray(8);
    this.bytes4 = byteBufferWriter.getByteArray(128);
    this.bytes5 = byteBufferWriter.getByteArray(128);
    byteBufferWriter.setInt2(32);
    int length = byteBufferWriter.computeInt();
    this.bytes6 = new byte[length];
    byteBufferWriter.getInt(this.bytes6);
    this.protectedString2 = byteBufferWriter.buildProtectedString();
  }

  @Override
  public final int getInt() {
    return 103;
  }
}

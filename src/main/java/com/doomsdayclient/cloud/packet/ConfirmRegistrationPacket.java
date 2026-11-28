package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudPacketEncoder;
import com.doomsdayclient.crypto.CloudPayloadCipher;
import com.doomsdayclient.crypto.KeccakDigest;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class ConfirmRegistrationPacket extends CloudPacketEncoder {
  private DoomsDay doomsDay;
  private ProtectedString protectedString;
  private ProtectedString protectedString2;
  private ProtectedString protectedString3;
  private int count;
  private int size;
  private byte[] bytes;
  private byte[] bytes2;

  public ConfirmRegistrationPacket(
      CloudClient cloudClient2,
      ProtectedString protectedString4,
      ProtectedString protectedString22,
      ProtectedString protectedString32,
      int count2) {
    super(cloudClient2);
    this.doomsDay = cloudClient2.doomsDay;
    this.protectedString = protectedString4;
    this.protectedString2 = protectedString22;
    this.protectedString3 = protectedString32;
    this.count = count2;
    this.size = cloudClient2.doomsDay.delay;
    this.bytes = cloudClient2.doomsDay.getByteArray();
    this.bytes2 = cloudClient2.doomsDay.readByteArray();
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    byteBufferWriter.setProtectedString(this.protectedString);
    byteBufferWriter.updateInt(this.count);
    KeccakDigest keccakDigest = new KeccakDigest(512);
    byte[] bytes3 = this.protectedString3.getByteArray();
    keccakDigest.setByteArray(CloudPayloadCipher.getByteArray(bytes3));
    byte[] byteValues = new byte[64];
    keccakDigest.applyByteArray(byteValues);
    keccakDigest.execute();
    byteBufferWriter.setByteArray(byteValues);
    UnsafeMemory.setByteArray(bytes3);
    UnsafeMemory.setByteArray(byteValues);
    byteBufferWriter.updateInt(this.size);
    byteBufferWriter.writeInt(this.bytes.length);
    byteBufferWriter.setByteArray(this.bytes);
    if (this.bytes2 != null) {
      byteBufferWriter.writeInt(this.bytes2.length);
      byteBufferWriter.setByteArray(this.bytes2);
    } else {
      byteBufferWriter.writeInt(0);
    }

    ProbeUtil probeUtil;
    long longValue = (probeUtil = new ProbeUtil()).getLong();
    long longValue2 = probeUtil.getLong();
    long longValue3 = this.doomsDay.readLong();
    long handle = this.doomsDay.getHandle();
    byteBufferWriter.setLong(longValue3 ^ longValue);
    byteBufferWriter.setLong(handle ^ longValue2);
    byteBufferWriter.setLong(longValue ^ 3355911649863934052L);
    byteBufferWriter.setLong(longValue2 ^ 3355911649863934052L);
    byteBufferWriter.setLong(this.doomsDay.nativeBridge.buildLong());
    byteBufferWriter.updateInt(this.doomsDay.nativeBridge.computeInt());
    long longValue4 = this.doomsDay.longs[0];
    long longValue5 = this.doomsDay.longs[1];
    byteBufferWriter.setLong(longValue4 ^ longValue);
    byteBufferWriter.setLong(longValue5 ^ longValue2);
    byteBufferWriter.setLong(12345L ^ longValue);
    byteBufferWriter.setLong(54321L ^ longValue2);
    byteBufferWriter.setLong(this.doomsDay.duration);
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 11;
  }
}

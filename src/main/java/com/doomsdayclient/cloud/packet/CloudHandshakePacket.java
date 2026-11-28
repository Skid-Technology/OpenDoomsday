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

public class CloudHandshakePacket extends CloudPacketEncoder {
  public DoomsDay doomsDay;
  private ProtectedString protectedString;
  private ProtectedString protectedString2;

  public CloudHandshakePacket(
      CloudClient cloudClient2,
      ProtectedString protectedString3,
      ProtectedString protectedString22) {
    super(cloudClient2);
    this.doomsDay = cloudClient2.doomsDay;
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  @Override
  public void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    KeccakDigest keccakDigest = new KeccakDigest(512);
    byte[] bytes = this.protectedString.getByteArray();
    keccakDigest.setByteArray(bytes);
    byte[] byteValues = new byte[64];
    keccakDigest.applyByteArray(byteValues);
    keccakDigest.execute();
    byteBufferWriter.setByteArray(byteValues);
    UnsafeMemory.setByteArray(bytes);
    UnsafeMemory.setByteArray(byteValues);
    bytes = this.protectedString2.getByteArray();
    keccakDigest.setByteArray(CloudPayloadCipher.getByteArray(bytes));
    byteValues = new byte[64];
    keccakDigest.applyByteArray(byteValues);
    keccakDigest.execute();
    byteBufferWriter.setByteArray(byteValues);
    UnsafeMemory.setByteArray(bytes);
    UnsafeMemory.setByteArray(byteValues);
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
  public int getInt() {
    return 5;
  }
}

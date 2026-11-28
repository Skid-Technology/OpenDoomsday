package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.CloudInboundPacket;
import com.doomsdayclient.mc.render.TelemetryRenderState;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.ByteBufferWriter;

public final class TelemetryReplyPacket extends CloudInboundPacket {
  private int count;
  private FastArrayList fastArrayList;
  private TelemetryRenderState telemetryRenderState;
  private long address;

  @Override
  public final void setCloudClient(CloudClient cloudClient) {}

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    super.index = byteBufferWriter.computeInt();
    this.count = byteBufferWriter.getByte();
    if (this.count != 0) {
      if (this.count == 1) {
        long address2 = byteBufferWriter.getLong();
        this.address = address2;
      } else {
        if (this.count == 2) {
          long longValue = byteBufferWriter.getLong();
          ProtectedString protectedString = byteBufferWriter.readProtectedString();
          int index2 = byteBufferWriter.computeInt();
          this.telemetryRenderState = new TelemetryRenderState(longValue);
          this.telemetryRenderState.protectedString = protectedString;
          this.telemetryRenderState.index = index2;
        }
      }
    } else {
      int count2 = byteBufferWriter.computeInt();
      this.fastArrayList = new FastArrayList(count2);

      for (int index3 = 0; index3 < count2; index3++) {
        long longValue2 = byteBufferWriter.getLong();
        ProtectedString protectedString2 = byteBufferWriter.readProtectedString();
        int index4 = byteBufferWriter.computeInt();
        TelemetryRenderState telemetryRenderState2;
        (telemetryRenderState2 = new TelemetryRenderState(longValue2)).protectedString =
            protectedString2;
        telemetryRenderState2.index = index4;
        this.fastArrayList.matchesObject(telemetryRenderState2);
      }
    }
  }

  @Override
  public final int getInt() {
    return 111;
  }
}

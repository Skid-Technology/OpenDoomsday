package com.doomsdayclient.cloud;

import com.doomsdayclient.util.io.ByteBufferWriter;

public abstract class CloudPacket {
  public abstract void setCloudClient(CloudClient cloudClient);

  public abstract void setByteBufferWriter(ByteBufferWriter byteBufferWriter);

  public abstract void applyByteBufferWriter(ByteBufferWriter byteBufferWriter);

  public abstract int getInt();
}

package com.doomsdayclient.net;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class PlainSocketChannel extends AbstractByteChannel {
  private int index;
  private NativeBridge nativeBridge;
  private volatile boolean enabled;

  public PlainSocketChannel(NativeBridge nativeBridge2) {
    this.nativeBridge = nativeBridge2;
  }

  @Override
  public final void setByteArray(byte[] byteArray) {
    int[] intValues = new int[1];
    this.index = this.nativeBridge.createInt(byteArray, 53, 2, 0, intValues);
    if (this.index == -1) {
      throw new ClientRuntimeException(
          new ProtectedStringBuilder(StringTable.STR_ERROR_TO_CREATE_SOCKET)
              .appendInt(intValues[0]));
    } else {
      int index2 = this.index;
      NativeBridge nativeBridge2 = this.nativeBridge;
      Object[] request = new Object[3];
      long[] longValues = new long[] {131L};
      request[0] = longValues;
      request[1] = new long[] {index2};
      request[2] = new long[] {700L};
      nativeBridge2.doomsDay.getObject(request);
      long longValue = longValues[0];
    }
  }

  @Override
  public final int createInt(byte[] bytes, int intValue) {
    return this.nativeBridge.createInt(this.index, bytes, 0, intValue);
  }

  @Override
  public final int getInt(byte[] bytes) {
    return this.nativeBridge.computeInt(this.index, bytes, 0, 1024);
  }

  @Override
  public final void update() {
    synchronized (this) {
      if (!this.enabled) {
        this.enabled = true;
        this.nativeBridge.getInt(this.index);
      }
    }
  }
}

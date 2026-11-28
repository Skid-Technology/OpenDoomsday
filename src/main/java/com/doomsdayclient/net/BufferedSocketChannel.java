package com.doomsdayclient.net;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class BufferedSocketChannel extends AbstractSocketStream {
  private volatile int index;
  private NativeBridge nativeBridge;
  private ProtectedAppendable protectedAppendable = new ProtectedAppendable();
  private ProtectedAppendable protectedAppendable2 = new ProtectedAppendable();
  private ProtectedAppendable protectedAppendable3 = new ProtectedAppendable();
  private volatile boolean enabled;
  private int count;

  public BufferedSocketChannel(NativeBridge nativeBridge2) {
    this.nativeBridge = nativeBridge2;
  }

  @Override
  public final int getCount() {
    return this.count;
  }

  @Override
  public final void applyByteArray(byte[] bytes, int count2, int intValue) {
    int[] intValues = new int[1];
    this.count = count2;
    this.index = this.nativeBridge.createInt(bytes, count2, 1, intValue, intValues);
  }

  @Override
  public final int createInt(byte[] bytes, int intValue, int intValue2) {
    synchronized (this.protectedAppendable2) {
      return this.nativeBridge.createInt(this.index, bytes, intValue, intValue2);
    }
  }

  @Override
  public final int computeInt(byte[] bytes, int intValue, int intValue2) {
    synchronized (this.protectedAppendable) {
      if (this.enabled) {
        ClientLog.setProtectedCharSeque(StringTable.STR_READ_CLOSED);
        return -1;
      } else {
        return this.nativeBridge.computeInt(this.index, bytes, intValue, intValue2);
      }
    }
  }

  @Override
  public final int getInt(ChunkedTransferReader chunkedTransferReader) {
    try {
      if (this.enabled) {
        ClientLog.setProtectedCharSeque(StringTable.STR_RECEIVE_CLOSED);
        return -1;
      } else {
        chunkedTransferReader.execute();
        int intValue =
            this.nativeBridge.computeInt(
                this.index,
                chunkedTransferReader.getBytes(),
                chunkedTransferReader.buildInt(),
                16384);
        chunkedTransferReader.setIndex(chunkedTransferReader.buildInt() + intValue);
        return intValue;
      }
    } catch (Throwable exception) {
      UnsafeMemory.setThrowable(exception);
      return 0;
    }
  }

  @Override
  public final boolean isActive() {
    return (this.index != 0);
  }

  @Override
  public final void update() {
    synchronized (this.protectedAppendable3) {
      if (!this.enabled) {
        this.enabled = true;
        int index2 = this.index;
        this.index = 0;
        this.nativeBridge.getInt(index2);
      }
    }
  }
}

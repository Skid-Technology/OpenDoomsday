package com.doomsdayclient.jvm;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.math.MathHelper;

public final class TelemetryDataCollector {
  private long address;
  private int index;
  private int count;
  private NativeBridge nativeBridge;
  private static boolean enabled;

  public TelemetryDataCollector(NativeBridge nativeBridge2) {
    this.nativeBridge = nativeBridge2;
    Object[] request = new Object[2];
    long[] longValues = new long[] {68L};
    request[0] = longValues;
    request[1] = new long[] {1024L};
    nativeBridge2.doomsDay.getObject(request);
    this.address = longValues[0];
    this.index = 1024;
  }

  public final void setByteArray(byte[] byteArray) {
    try {
      int count2;
      if ((count2 = MathHelper.createInt(this.index - this.count, byteArray.length)) < 0) {
        count2 = 0;
      }

      if (this.nativeBridge.doomsDay.address >= 8L) {
        long sum = this.address + this.count;
        NativeBridge nativeBridge2 = this.nativeBridge;
        Object[] request = new Object[5];
        long[] longValues = new long[] {192L};
        request[0] = longValues;
        request[1] = new long[] {sum};
        request[2] = byteArray;
        request[3] = new long[] {0L};
        request[4] = new long[] {count2};
        nativeBridge2.doomsDay.getObject(request);
      } else {
        for (int byteIndex = 0; byteIndex < count2; byteIndex++) {
          this.nativeBridge.applyLong(this.address + this.count + byteIndex, byteArray[byteIndex]);
        }
      }

      this.count += count2;
    } catch (Exception exception) {
      if (!enabled) {
        enabled = true;
        ClientLog.applyThrowable(exception);
      }
    }
  }

  public final void setIntArray(int[] intArray) {
    if (this.nativeBridge.doomsDay.address >= 8L) {
      int index2 = this.index;
      long address2 = this.address;
      NativeBridge nativeBridge2 = this.nativeBridge;
      Object[] request = new Object[4];
      long[] longValues = new long[] {213L};
      request[0] = longValues;
      request[1] = new long[] {address2};
      request[2] = new long[] {index2};
      request[3] = intArray;
      nativeBridge2.doomsDay.getObject(request);
    }
  }

  public final void execute() {
    if (this.nativeBridge.doomsDay.address >= 8L) {
      int index2 = this.index;
      long address2 = this.address;
      NativeBridge nativeBridge2 = this.nativeBridge;
      Object[] request = new Object[4];
      long[] longValues = new long[] {194L};
      request[0] = longValues;
      request[1] = new long[] {address2};
      request[2] = new long[] {0L};
      request[3] = new long[] {index2};
      nativeBridge2.doomsDay.getObject(request);
    } else {
      for (int index3 = 0; index3 < this.index; index3++) {
        this.nativeBridge.applyLong(this.address + index3, (byte) 0);
      }
    }
  }

  public final void tick() {
    long address2 = this.address;
    NativeBridge nativeBridge2 = this.nativeBridge;
    Object[] request = new Object[2];
    long[] longValues = new long[] {69L};
    request[0] = longValues;
    request[1] = new long[] {address2};
    nativeBridge2.doomsDay.getObject(request);
  }

  public final boolean isActive() {
    return (this.count >= this.index);
  }
}

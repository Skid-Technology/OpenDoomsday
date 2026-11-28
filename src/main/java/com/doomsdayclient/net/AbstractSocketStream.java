package com.doomsdayclient.net;

public abstract class AbstractSocketStream {
  public final int findInt(byte[] bytes, int intValue, int intValue2) {
    int count = 0;
    int total = 0;

    while (total < intValue2) {
      int intValue3;
      if ((intValue3 = this.createInt(bytes, intValue + total, intValue2 - total)) == 0) {
        count++;
      } else {
        count = 0;
      }

      if (count > 4) {
        return total;
      }

      total += intValue3;
    }

    return total;
  }

  public final int createInt(byte[] bytes, int intValue) {
    int count = 0;
    int total = 0;

    while (total < intValue) {
      int intValue2;
      if ((intValue2 = this.computeInt(bytes, total, intValue - total)) < 0) {
        return total;
      }

      if (intValue2 == 0) {
        count++;
      } else {
        count = 0;
      }

      if (count > 4) {
        return total;
      }

      total += intValue2;
    }

    return total;
  }

  public abstract void applyByteArray(byte[] bytes, int intValue, int intValue2);

  public abstract boolean isActive();

  public abstract int createInt(byte[] bytes, int intValue, int intValue2);

  public abstract int computeInt(byte[] bytes, int intValue, int intValue2);

  public abstract int getInt(ChunkedTransferReader chunkedTransferReader);

  public abstract void update();

  public abstract int getCount();
}

package com.doomsdayclient.crypto;

public final class SessionNonceHelper {
  private int index;

  public SessionNonceHelper() {}

  public SessionNonceHelper(int index2) {
    this.index = index2;
  }

  public final synchronized int getInt() {
    return ++this.index;
  }

  public final synchronized int readInt() {
    return --this.index;
  }
}

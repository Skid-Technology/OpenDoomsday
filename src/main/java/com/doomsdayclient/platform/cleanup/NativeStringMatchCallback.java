package com.doomsdayclient.platform.cleanup;

public final class NativeStringMatchCallback {
  public final long address;
  public final byte[] bytes;

  public NativeStringMatchCallback(long address2, byte[] bytes2) {
    this.address = address2;
    this.bytes = bytes2;
  }
}

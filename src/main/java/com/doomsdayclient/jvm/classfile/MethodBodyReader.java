package com.doomsdayclient.jvm.classfile;

public final class MethodBodyReader {
  private long address;

  public MethodBodyReader(long address2) {
    this.address = address2;
  }

  public static boolean matchesLong(long longValue) {
    return ((longValue & 8L) == 8L);
  }

  public static boolean supportsLong(long longValue) {
    return ((longValue & 256L) != 0L);
  }

  public final long getAddress() {
    return this.address;
  }

  public final boolean isActive() {
    return ((this.address & 2048L) != 0L);
  }
}

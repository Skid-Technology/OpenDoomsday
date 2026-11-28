package com.doomsdayclient.text;

public final class CodecBufferThreadLocal extends ThreadLocal {
  @Override
  public final Object initialValue() {
    return new StringBuilder(64);
  }
}

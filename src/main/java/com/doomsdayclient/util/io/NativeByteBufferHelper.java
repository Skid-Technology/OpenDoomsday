package com.doomsdayclient.util.io;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public final class NativeByteBufferHelper {
  public static ByteBuffer getByteBuffer(int intValue) {
    return ByteBuffer.allocateDirect(intValue).order(ByteOrder.nativeOrder());
  }

  public static IntBuffer getIntBuffer(int intValue) {
    return getByteBuffer(intValue << 2).asIntBuffer();
  }

  public static FloatBuffer getFloatBuffer() {
    return getByteBuffer(64).asFloatBuffer();
  }
}

package com.doomsdayclient.gui.atlas;

import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.ByteBuffer;

public final class ByteAtlasPixelBuffer extends AtlasPixelBuffer {
  public final ByteBuffer byteBuffer;

  public ByteAtlasPixelBuffer(int intValue, int intValue2) {
    this(intValue, intValue2, NativeByteBufferHelper.getByteBuffer(intValue * intValue2));
  }

  private ByteAtlasPixelBuffer(int intValue, int intValue2, ByteBuffer byteBuffer2) {
    super(intValue, intValue2);
    this.byteBuffer = byteBuffer2;
  }

  public final void execute() {
    int count = 0;

    for (int index = this.byteBuffer.limit(); count < index; count++) {
      this.byteBuffer.put(count, (byte) 0);
    }
  }

  @Override
  public final Object getIntBuffer() {
    return this.byteBuffer;
  }
}

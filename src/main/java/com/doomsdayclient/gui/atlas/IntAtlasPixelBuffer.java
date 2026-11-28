package com.doomsdayclient.gui.atlas;

import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.IntBuffer;

public final class IntAtlasPixelBuffer extends AtlasPixelBuffer {
  public final IntBuffer intBuffer;

  public IntAtlasPixelBuffer(int intValue, int intValue2) {
    this(intValue, intValue2, NativeByteBufferHelper.getIntBuffer(intValue * intValue2));
  }

  private IntAtlasPixelBuffer(int intValue, int intValue2, IntBuffer intBuffer2) {
    super(intValue, intValue2);
    this.intBuffer = intBuffer2;
  }

  public final void execute() {
    int count = 0;

    for (int index = this.intBuffer.limit(); count < index; count++) {
      this.intBuffer.put(count, 0);
    }
  }

  @Override
  public final Object getIntBuffer() {
    return this.intBuffer;
  }
}

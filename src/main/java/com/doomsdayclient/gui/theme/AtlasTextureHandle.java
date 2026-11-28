package com.doomsdayclient.gui.theme;

import com.doomsdayclient.util.memory.UnsafeMemory;

public final class AtlasTextureHandle extends TextureResourceHandle {
  private int[] ints;
  private byte[] bytes;
  private TextureResourceHandle textureResourceHandle;

  public AtlasTextureHandle(int intValue, int intValue2, int intValue3) {
    super(intValue, intValue2, intValue3);
    if (intValue3 == 10) {
      this.bytes = new byte[intValue * intValue2];
      this.ints = null;
    } else {
      this.ints = new int[intValue * intValue2];
      this.bytes = null;
    }
  }

  @Override
  public final Object getObject() {
    return this.bytes != null ? this.bytes : this.ints;
  }

  @Override
  public final Object readObject() {
    return null;
  }

  @Override
  public final void execute() {
    if (this.ints != null) {
      UnsafeMemory.setIntArray(this.ints);
    }

    if (this.bytes != null) {
      UnsafeMemory.setByteArray(this.bytes);
    }
  }

  @Override
  public final TextureResourceHandle getTextureResourceHan() {
    if (this.textureResourceHandle == null) {
      byte[] bytes2 = this.bytes;
      int index = this.getIndex();
      int size = this.getSize();
      int count = this.getCount();
      this.textureResourceHandle =
          TextureResourceHandle.createTextureResourceHan(bytes2, index, count, size);
    }

    return this.textureResourceHandle;
  }
}

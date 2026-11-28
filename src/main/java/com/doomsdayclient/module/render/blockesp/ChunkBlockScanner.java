package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.render.RenderHelper;

public abstract class ChunkBlockScanner {
  public static com.doomsdayclient.module.render.BlockESP blockESP;
  public static final long ADDRESS = 67108863L;
  public static final long HANDLE = 4095L;
  public static final int INDEX = 2;
  public static final int COUNT = 4;
  public static final int SIZE = 8;
  public static final int LENGTH = 16;
  public static final int CAPACITY = 32;
  public static final int OFFSET = 64;
  public static final int DELAY = 128;
  public static final int TICKS = 256;
  public static final int COLOR = 512;
  public static final int WIDTH = 1024;
  public static final int HEIGHT = 2048;
  public static final int X = 4096;
  public static final int Y = 8192;
  public static final int Z = 16384;
  public static final int KEY_CODE = 32768;
  public static final int BUTTON = 65536;
  public static final int SLOT = 131072;
  public static final int MODE = 262144;
  public static final int[] INTS = new int[] {2, 32, 128, 8, 512, 16384};
  public final int index;
  public final int count;
  public final int size;
  public volatile int length;
  public volatile BlockEspScanCoordinator blockEspScanCoordinator;
  public boolean enabled = true;

  public ChunkBlockScanner(int index2, int count2, int size2) {
    this.index = index2;
    this.count = count2;
    this.size = size2;
  }

  public void update() {
    if (!this.enabled) {
      blockESP.setChunkBlockScanner(this);
    }

    this.enabled = true;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public final ChunkBlockScanner appendInt(int selector) {
    switch (selector) {
      case 2:
        return blockESP.createChunkBlockScanner(this.index, this.count, this.size + 1);
      case 8:
        return blockESP.createChunkBlockScanner(this.index + 1, this.count, this.size);
      case 32:
        return blockESP.createChunkBlockScanner(this.index, this.count, this.size - 1);
      case 128:
        return blockESP.createChunkBlockScanner(this.index - 1, this.count, this.size);
      case 512:
        return blockESP.createChunkBlockScanner(this.index, this.count + 1, this.size);
      case 16384:
        return blockESP.createChunkBlockScanner(this.index, this.count - 1, this.size);
      default:
        return null;
    }
  }

  public static long createLong(int intValue, int intValue2, int intValue3) {
    return (intValue & 67108863L) << 38 | (intValue3 & 67108863L) << 12 | intValue2 & 4095L;
  }

  public static int getInt(long longValue) {
    int total;
    if ((total = (int) (longValue >>> 38 & 67108863L)) > 33554431) {
      total += -67108864;
    }

    return total;
  }

  public static int findInt(long longValue) {
    int total;
    if ((total = (int) (longValue & 4095L)) > 2047) {
      total += -4096;
    }

    return total;
  }

  public static int fromLong(long longValue) {
    int total;
    if ((total = (int) (longValue >>> 12 & 67108863L)) > 33554431) {
      total += -67108864;
    }

    return total;
  }

  public final long getLong() {
    return createLong(this.index, this.count, this.size);
  }

  public abstract void setObject(Object object);

  public abstract void setBlockEspScanCoordi(BlockEspScanCoordinator blockEspScanCoordi);

  public abstract Object getMcKA();

  public abstract void applyRenderHelper(
      RenderHelper renderHelper, Object value, double doubleValue, double doubleValue2);
}

package com.doomsdayclient.crypto;

public final class HmacHelper {
  private int[] ints = new int[16];

  private static int createInt(byte[] bytes, int byteIndex) {
    return bytes[byteIndex]
        | bytes[byteIndex + 1] << 8
        | bytes[byteIndex + 2] << 16
        | bytes[byteIndex + 3] << 24;
  }

  private static int createInt(int intValue, int shift) {
    return intValue << shift | intValue >>> 32 - shift;
  }

  public HmacHelper(byte[] bytes, byte[] bytes2) {
    this.ints[0] = 1634760805;
    this.ints[1] = 857760878;
    this.ints[2] = 2036477234;
    this.ints[3] = 1797285236;
    this.ints[4] = createInt(bytes, 0);
    this.ints[5] = createInt(bytes, 4);
    this.ints[6] = createInt(bytes, 8);
    this.ints[7] = createInt(bytes, 12);
    this.ints[8] = createInt(bytes, 16);
    this.ints[9] = createInt(bytes, 20);
    this.ints[10] = createInt(bytes, 24);
    this.ints[11] = createInt(bytes, 28);
    if (bytes2.length == 12) {
      this.ints[12] = 0;
      this.ints[13] = createInt(bytes2, 0);
      this.ints[14] = createInt(bytes2, 4);
      this.ints[15] = createInt(bytes2, 8);
    } else {
      this.ints[12] = 0;
      this.ints[13] = 0;
      this.ints[14] = createInt(bytes2, 0);
      this.ints[15] = createInt(bytes2, 4);
    }
  }

  private void applyIntArray(
      int[] integers, int integerIndex, int integerIndex2, int integerIndex3, int integerIndex4) {
    integers[integerIndex] += integers[integerIndex2];
    integers[integerIndex4] = createInt(integers[integerIndex4] ^ integers[integerIndex], 16);
    integers[integerIndex3] += integers[integerIndex4];
    integers[integerIndex2] = createInt(integers[integerIndex2] ^ integers[integerIndex3], 12);
    integers[integerIndex] += integers[integerIndex2];
    integers[integerIndex4] = createInt(integers[integerIndex4] ^ integers[integerIndex], 8);
    integers[integerIndex3] += integers[integerIndex4];
    integers[integerIndex2] = createInt(integers[integerIndex2] ^ integers[integerIndex3], 7);
  }

  public final void applyByteArray(
      byte[] destination, int destinationOffset, byte[] source, int sourceOffset, int length) {
    int[] workingState = new int[16];
    int[] keyStream = new int[64];
    while (length > 0) {
      System.arraycopy(this.ints, 0, workingState, 0, workingState.length);
      for (int rounds = 20; rounds > 0; rounds -= 2) {
        this.applyIntArray(workingState, 0, 4, 8, 12);
        this.applyIntArray(workingState, 1, 5, 9, 13);
        this.applyIntArray(workingState, 2, 6, 10, 14);
        this.applyIntArray(workingState, 3, 7, 11, 15);
        this.applyIntArray(workingState, 0, 5, 10, 15);
        this.applyIntArray(workingState, 1, 6, 11, 12);
        this.applyIntArray(workingState, 2, 7, 8, 13);
        this.applyIntArray(workingState, 3, 4, 9, 14);
      }
      for (int wordIndex = 0; wordIndex < workingState.length; wordIndex++) {
        int word = workingState[wordIndex] + this.ints[wordIndex];
        int byteOffset = wordIndex * 4;
        keyStream[byteOffset] = word;
        keyStream[byteOffset + 1] = word >>> 8;
        keyStream[byteOffset + 2] = word >>> 16;
        keyStream[byteOffset + 3] = word >>> 24;
      }
      this.ints[12]++;
      if (this.ints[12] <= 0) {
        this.ints[13]++;
      }
      int blockLength = Math.min(length, keyStream.length);
      for (int byteIndex = blockLength - 1; byteIndex >= 0; byteIndex--) {
        destination[destinationOffset + byteIndex] =
            (byte) (source[sourceOffset + byteIndex] ^ keyStream[byteIndex]);
      }
      length -= blockLength;
      sourceOffset += blockLength;
      destinationOffset += blockLength;
    }
  }
}

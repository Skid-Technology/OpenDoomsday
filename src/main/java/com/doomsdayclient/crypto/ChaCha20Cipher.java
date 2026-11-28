package com.doomsdayclient.crypto;

import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ChaCha20Cipher {
  private static final ProtectedString PROTECTED_STRING = StringTable.STR_EXPAND_32_BYTE_K;
  private static final ProtectedString PROTECTED_STRING2 = StringTable.STR_EXPAND_16_BYTE_K;
  private int index = 0;
  private int[] ints = new int[16];
  private int[] ints2 = new int[16];
  private byte[] bytes = new byte[64];
  private byte[] bytes2;
  private byte[] bytes3;
  private boolean enabled = false;

  public final void applyByteArray(byte[] bytes22, byte[] bytes32) {
    this.bytes2 = bytes22;
    this.bytes3 = bytes32;
    byte[] bytes33 = this.bytes3;
    bytes32 = this.bytes2;
    this.bytes2 = bytes32;
    this.bytes3 = bytes33;
    this.index = 0;
    byte byteValue = 0;
    this.ints[1] = this.createInt(this.bytes2, 0);
    this.ints[2] = this.createInt(this.bytes2, 4);
    this.ints[3] = this.createInt(this.bytes2, 8);
    this.ints[4] = this.createInt(this.bytes2, 12);
    ProtectedString protectedString;
    if (this.bytes2.length == 32) {
      protectedString = PROTECTED_STRING;
      byteValue = 16;
    } else {
      protectedString = PROTECTED_STRING2;
    }

    this.ints[11] = this.createInt(this.bytes2, byteValue);
    this.ints[12] = this.createInt(this.bytes2, byteValue + 4);
    this.ints[13] = this.createInt(this.bytes2, byteValue + 8);
    this.ints[14] = this.createInt(this.bytes2, byteValue + 12);
    this.ints[0] = this.createInt(protectedString, 0);
    this.ints[5] = this.createInt(protectedString, 4);
    this.ints[10] = this.createInt(protectedString, 8);
    this.ints[15] = this.createInt(protectedString, 12);
    this.ints[6] = this.createInt(this.bytes3, 0);
    this.ints[7] = this.createInt(this.bytes3, 4);
    this.ints[8] = this.ints[9] = 0;
    this.enabled = true;
  }

  public final void applyByteArray(
      byte[] bytes4, int intValue, int count, byte[] bytes5, int intValue2) {
    for (int index2 = 0; index2 < count; index2++) {
      if (this.index == 0) {
        byte[] bytes6 = this.bytes;
        int[] ints3 = this.ints;
        this.applyIntArray(ints3, bytes6);
        this.ints[8]++;
        if (this.ints[8] == 0) {
          this.ints[9]++;
        }
      }

      bytes5[index2 + intValue2] = (byte) (this.bytes[this.index] ^ bytes4[index2 + intValue]);
      this.index = this.index + 1 & 63;
    }
  }

  public final byte getByte(byte byteValue) {
    if (this.index == 0) {
      byte[] bytes4 = this.bytes;
      int[] ints3 = this.ints;
      this.applyIntArray(ints3, bytes4);
      this.ints[8]++;
      if (this.ints[8] == 0) {
        this.ints[9]++;
      }
    }

    byteValue = (byte) (this.bytes[this.index] ^ byteValue);
    this.index = this.index + 1 & 63;
    return byteValue;
  }

  private void applyIntArray(int[] integers, byte[] bytes4) {
    int length = integers.length;
    int[] ints22 = this.ints2;
    WindowsEnvironmentKeys.applyIntArray(integers, 0, ints22, 0, length);

    for (int index2 = 0; index2 < 10; index2++) {
      this.ints2[4] = this.ints2[4] ^ this.createInt(this.ints2[0] + this.ints2[12], 7);
      this.ints2[8] = this.ints2[8] ^ this.createInt(this.ints2[4] + this.ints2[0], 9);
      this.ints2[12] = this.ints2[12] ^ this.createInt(this.ints2[8] + this.ints2[4], 13);
      this.ints2[0] = this.ints2[0] ^ this.createInt(this.ints2[12] + this.ints2[8], 18);
      this.ints2[9] = this.ints2[9] ^ this.createInt(this.ints2[5] + this.ints2[1], 7);
      this.ints2[13] = this.ints2[13] ^ this.createInt(this.ints2[9] + this.ints2[5], 9);
      this.ints2[1] = this.ints2[1] ^ this.createInt(this.ints2[13] + this.ints2[9], 13);
      this.ints2[5] = this.ints2[5] ^ this.createInt(this.ints2[1] + this.ints2[13], 18);
      this.ints2[14] = this.ints2[14] ^ this.createInt(this.ints2[10] + this.ints2[6], 7);
      this.ints2[2] = this.ints2[2] ^ this.createInt(this.ints2[14] + this.ints2[10], 9);
      this.ints2[6] = this.ints2[6] ^ this.createInt(this.ints2[2] + this.ints2[14], 13);
      this.ints2[10] = this.ints2[10] ^ this.createInt(this.ints2[6] + this.ints2[2], 18);
      this.ints2[3] = this.ints2[3] ^ this.createInt(this.ints2[15] + this.ints2[11], 7);
      this.ints2[7] = this.ints2[7] ^ this.createInt(this.ints2[3] + this.ints2[15], 9);
      this.ints2[11] = this.ints2[11] ^ this.createInt(this.ints2[7] + this.ints2[3], 13);
      this.ints2[15] = this.ints2[15] ^ this.createInt(this.ints2[11] + this.ints2[7], 18);
      this.ints2[1] = this.ints2[1] ^ this.createInt(this.ints2[0] + this.ints2[3], 7);
      this.ints2[2] = this.ints2[2] ^ this.createInt(this.ints2[1] + this.ints2[0], 9);
      this.ints2[3] = this.ints2[3] ^ this.createInt(this.ints2[2] + this.ints2[1], 13);
      this.ints2[0] = this.ints2[0] ^ this.createInt(this.ints2[3] + this.ints2[2], 18);
      this.ints2[6] = this.ints2[6] ^ this.createInt(this.ints2[5] + this.ints2[4], 7);
      this.ints2[7] = this.ints2[7] ^ this.createInt(this.ints2[6] + this.ints2[5], 9);
      this.ints2[4] = this.ints2[4] ^ this.createInt(this.ints2[7] + this.ints2[6], 13);
      this.ints2[5] = this.ints2[5] ^ this.createInt(this.ints2[4] + this.ints2[7], 18);
      this.ints2[11] = this.ints2[11] ^ this.createInt(this.ints2[10] + this.ints2[9], 7);
      this.ints2[8] = this.ints2[8] ^ this.createInt(this.ints2[11] + this.ints2[10], 9);
      this.ints2[9] = this.ints2[9] ^ this.createInt(this.ints2[8] + this.ints2[11], 13);
      this.ints2[10] = this.ints2[10] ^ this.createInt(this.ints2[9] + this.ints2[8], 18);
      this.ints2[12] = this.ints2[12] ^ this.createInt(this.ints2[15] + this.ints2[14], 7);
      this.ints2[13] = this.ints2[13] ^ this.createInt(this.ints2[12] + this.ints2[15], 9);
      this.ints2[14] = this.ints2[14] ^ this.createInt(this.ints2[13] + this.ints2[12], 13);
      this.ints2[15] = this.ints2[15] ^ this.createInt(this.ints2[14] + this.ints2[13], 18);
    }

    byte total = 0;

    for (int ints2Index = 0; ints2Index < 16; ints2Index++) {
      int sum = this.ints2[ints2Index] + integers[ints2Index];
      this.createByteArray(sum, bytes4, total);
      total += 4;
    }

    for (int ints2Index2 = 16; ints2Index2 < this.ints2.length; ints2Index2++) {
      int intValue = this.ints2[ints2Index2];
      this.createByteArray(intValue, bytes4, total);
      total += 4;
    }
  }

  private byte[] createByteArray(int byteValue, byte[] bytes4, int byteIndex) {
    bytes4[byteIndex] = (byte) byteValue;
    bytes4[byteIndex + 1] = (byte) (byteValue >>> 8);
    bytes4[byteIndex + 2] = (byte) (byteValue >>> 16);
    bytes4[byteIndex + 3] = (byte) (byteValue >>> 24);
    return bytes4;
  }

  private int createInt(int intValue, int shift) {
    return intValue << shift | intValue >>> -shift;
  }

  private int createInt(byte[] bytes4, int byteIndex) {
    return bytes4[byteIndex] & 0xFF
        | (bytes4[byteIndex + 1] & 0xFF) << 8
        | (bytes4[byteIndex + 2] & 0xFF) << 16
        | bytes4[byteIndex + 3] << 24;
  }

  private int createInt(ProtectedString text, int intValue) {
    return text.getChar(intValue) & 0xFF
        | (text.getChar(intValue + 1) & 0xFF) << 8
        | (text.getChar(intValue + 2) & 0xFF) << 16
        | text.getChar(intValue + 3) << 24;
  }
}

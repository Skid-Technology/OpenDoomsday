package com.doomsdayclient.crypto;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class CloudPayloadCipher {
  private static ProtectedString protectedString =
      StringTable.STR_N_5_F_YS_P2_H_MRU6M_4Z_6HR_S_AAD_N;

  public static byte[] getByteArray(byte[] bytes) {
    byte[] byteValues = new byte[bytes.length + protectedString.getInt()];
    int count = 0;

    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      byteValues[count++] = bytes[byteIndex];
    }

    for (int index = 0; index < protectedString.getInt(); index++) {
      byteValues[count++] = (byte) protectedString.getChar(index);
    }

    return byteValues;
  }
}

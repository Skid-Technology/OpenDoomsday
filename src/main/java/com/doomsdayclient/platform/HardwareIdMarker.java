package com.doomsdayclient.platform;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class HardwareIdMarker {
  public static ProtectedString getProtectedString(byte[] bytes) {
    ProtectedString text = ProtectedString.PROTECTED_STRING2;

    try {
      int byteIndex = 0;
      int count = 0;

      while (byteIndex < bytes.length) {
        byte count2 = bytes[byteIndex];
        int intValue = bytes[byteIndex + 1] & 255;
        if (count2 != 2) {
          for (byteIndex += intValue; byteIndex <= bytes.length; byteIndex++) {
            if (bytes[byteIndex] == 0 && bytes[byteIndex + 1] == 0) {
              byteIndex += 2;
              break;
            }
          }
        } else {
          count2 = bytes[byteIndex + 7];
          byteIndex += intValue;

          for (int index = 0; index < count2; index++) {
            int count3 = 0;

            while (bytes[byteIndex + count3] != 0) {
              count3++;
            }

            text = new ProtectedString(bytes, byteIndex, count3, UnsafeMemory.charset);
            byteIndex += count3 + 1;
          }
        }

        count++;
        if (count > bytes.length << 2 || count > 1048576) {
          if (WindowsEnvironmentKeys.isSupported()) {
            ClientLog.setProtectedCharSeque(StringTable.STR_SM);
            ProtectedStringBuilder builder;
            (builder = new ProtectedStringBuilder()).appendChar('{');

            for (int byteIndex2 = 0; byteIndex2 < bytes.length; byteIndex2++) {
              builder.appendInt(bytes[byteIndex2]);
              if (byteIndex2 + 1 < bytes.length) {
                builder.appendChar(',');
                builder.appendChar(' ');
              }
            }

            builder.appendChar('}');
            ClientLog.setProtectedCharSeque(builder);
          }
          break;
        }
      }
    } catch (Exception exception) {
      if (WindowsEnvironmentKeys.isSupported()) {
        ClientLog.setProtectedCharSeque(StringTable.STR_SM);
        ProtectedStringBuilder builder2;
        (builder2 = new ProtectedStringBuilder()).appendChar('{');

        for (int byteIndex3 = 0; byteIndex3 < bytes.length; byteIndex3++) {
          builder2.appendInt(bytes[byteIndex3]);
          if (byteIndex3 + 1 < bytes.length) {
            builder2.appendChar(',');
            builder2.appendChar(' ');
          }
        }

        builder2.appendChar('}');
        ClientLog.setProtectedCharSeque(builder2);
      }

      ClientLog.applyThrowable(exception);
    }

    return text;
  }
}

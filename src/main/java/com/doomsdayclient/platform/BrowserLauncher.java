package com.doomsdayclient.platform;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.awt.Desktop;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URI;

public class BrowserLauncher {
  public static final void applyProtectedString(ProtectedString text, NativeBridge nativeBridge) {
    try {
      Desktop.getDesktop().browse(new URI(text.readString()));
    } catch (Throwable exception) {
      try {
        if (WindowsEnvironmentKeys.isSupported()) {
          nativeBridge.getObject(
              new ProtectedStringBuilder(StringTable.STR_CMD_C_START)
                  .appendProtectedCharSeque(text)
                  .readString());
          return;
        }
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }
    }
  }

  public static final ProtectedString getProtectedString() {
    ProtectedString text = null;

    try {
      RandomAccessFile randomAccessFile =
          new RandomAccessFile(StringTable.STR_PROC_SELF_CMDLINE.readString(), "r");
      byte[] byteValues = new byte[8192];
      ByteBufferWriter byteBufferWriter = new ByteBufferWriter();

      int intValue;
      while ((intValue = randomAccessFile.read(byteValues)) >= 0) {
        byteBufferWriter.applyByteArray(byteValues, 0, intValue);
      }

      text =
          new ProtectedString(byteBufferWriter.getByteArray(), UnsafeMemory.charset)
              .append('\u0000', ' ');
      byteBufferWriter.tick();
      randomAccessFile.close();
    } catch (IOException iOException) {
      ClientLog.applyThrowable(iOException);
    }

    return text;
  }
}

package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmFieldAccessor;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public final class BufferedInputProbe {
  private static Object object;
  public static JvmFieldAccessor jvmFieldAccessor;

  static {
    try {
      Object value = Reflector.getObject(StringTable.STR_JAVA_IO_INPUTSTREAM);
      jvmFieldAccessor =
          Reflector.createJvmFieldAccessor(
              object = Reflector.getObject(StringTable.STR_JAVA_IO_BUFFEREDINPUTSTREAM), value);
      Reflector.createJvmMethodInvoker(object, StringTable.STR_READ, StringTable.STR_BII_I);
      Reflector.createJvmMethodInvoker(object, StringTable.STR_CLOSE, StringTable.protectedString2);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}

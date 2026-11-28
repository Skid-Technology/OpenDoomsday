package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public final class StringCharProbe {
  private static JvmMethodInvoker jvmMethodInvoker;
  private final Object object;

  static {
    try {
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(
              Reflector.getObject(StringTable.STR_JAVA_LANG_STRING),
              StringTable.STR_TOCHARARRAY,
              StringTable.STR_C2);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public StringCharProbe(Object object2) {
    this.object = object2;
  }

  public final char[] getCharArray() {
    return (char[]) jvmMethodInvoker.getObject(this.object);
  }
}

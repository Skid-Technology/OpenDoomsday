package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ZipEntryProbe {
  private static Object object;
  private static JvmMethodInvoker jvmMethodInvoker;
  private final Object object2;

  static {
    try {
      Object value = Reflector.getObject(StringTable.STR_JAVA_LANG_STRING);
      Reflector.createJvmFieldAccessor(
          object = Reflector.getObject(StringTable.STR_JAVA_UTIL_ZIP_ZIPENTRY), value);
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_GETNAME, StringTable.STR_LJAVA_LANG_STRING);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public ZipEntryProbe(Object object22) {
    this.object2 = object22;
  }

  public final ProtectedString getProtectedString() {
    String text = (String) jvmMethodInvoker.getObject(this.object2);
    return new ProtectedString(text);
  }
}

package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public final class InetAddressProbe {
  private static Object object;
  private static JvmMethodInvoker jvmMethodInvoker;
  private final Object object2;

  static {
    try {
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(
              object = Reflector.getObject(StringTable.STR_JAVA_NET_INETADDRESS),
              StringTable.STR_GETADDRESS,
              StringTable.STR_B);
      Reflector.createJvmMethodInvoker(
          object, StringTable.STR_GETHOSTADDRESS, StringTable.STR_LJAVA_LANG_STRING);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public InetAddressProbe(Object object22) {
    this.object2 = object22;
  }

  public final byte[] getByteArray() {
    Object bytes;
    return (bytes = jvmMethodInvoker.getObject(this.object2)) == null ? null : (byte[]) bytes;
  }
}

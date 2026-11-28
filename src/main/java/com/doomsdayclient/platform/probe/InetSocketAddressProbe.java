package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public final class InetSocketAddressProbe {
  private static Object object;
  private static JvmMethodInvoker jvmMethodInvoker;
  private static JvmMethodInvoker jvmMethodInvoker2;
  private final Object object2;

  static {
    try {
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(
              object = Reflector.getObject(StringTable.STR_JAVA_NET_INETSOCKETADDRESS),
              StringTable.STR_GETADDRESS,
              StringTable.STR_LJAVA_NET_INETADDRESS);
      jvmMethodInvoker2 =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_GETPORT, StringTable.STR_I);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public static final boolean matchesObject(Object value) {
    if (Reflector.createReflectionBinding(
            value.getClass(), StringTable.STR_GETADDRESS, StringTable.STR_LJAVA_NET_INETADDRESS)
        == null) {
      return false;
    } else {
      return (!(Reflector.createReflectionBinding(
              value.getClass(), StringTable.STR_GETPORT, StringTable.STR_I)
          == null));
    }
  }

  public InetSocketAddressProbe(Object object22) {
    this.object2 = object22;
  }

  public final InetAddressProbe getInetAddressProbe() {
    Object value = jvmMethodInvoker.getObject(this.object2);
    return new InetAddressProbe(value);
  }

  public final int getInt() {
    return jvmMethodInvoker2.getInt(this.object2);
  }
}

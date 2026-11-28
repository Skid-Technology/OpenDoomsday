package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmFieldAccessor;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public final class ZipInputProbe {
  private static Object object;
  private static JvmFieldAccessor jvmFieldAccessor;
  private static JvmMethodInvoker jvmMethodInvoker;
  private static JvmMethodInvoker jvmMethodInvoker2;
  private static JvmMethodInvoker jvmMethodInvoker3;
  private final Object object2;

  static {
    try {
      Object value = Reflector.getObject(StringTable.STR_JAVA_IO_INPUTSTREAM);
      jvmFieldAccessor =
          Reflector.createJvmFieldAccessor(
              object = Reflector.getObject(StringTable.STR_JAVA_UTIL_ZIP_ZIPINPUTSTREAM), value);
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_READ, StringTable.STR_BII_I);
      jvmMethodInvoker2 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_CLOSE, StringTable.protectedString2);
      jvmMethodInvoker3 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_GETNEXTENTRY, StringTable.STR_LJAVA_UTIL_ZIP_ZIPENTRY);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public ZipInputProbe(FileSystemProbe fileSystemProbe) {
    Object value = FileInputProbe.jvmFieldAccessor.getObject(fileSystemProbe.object2);
    value = BufferedInputProbe.jvmFieldAccessor.getObject(value);
    this.object2 = jvmFieldAccessor.getObject(value);
  }

  public final ZipEntryProbe getZipEntryProbe() {
    Object value;
    return (value = jvmMethodInvoker3.getObject(this.object2)) == null
        ? null
        : new ZipEntryProbe(value);
  }

  public final int getInt(byte[] bytes) {
    return jvmMethodInvoker.createInt(this.object2, bytes, 0, bytes.length);
  }

  public final void execute() {
    jvmMethodInvoker2.setObject(this.object2);
  }
}

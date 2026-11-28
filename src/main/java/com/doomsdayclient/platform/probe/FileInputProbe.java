package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmFieldAccessor;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public final class FileInputProbe {
  private static Object object;
  public static JvmFieldAccessor jvmFieldAccessor;
  private static JvmMethodInvoker jvmMethodInvoker;
  private static JvmMethodInvoker jvmMethodInvoker2;
  private final Object object2;

  static {
    try {
      Object value = Reflector.getObject(StringTable.STR_JAVA_IO_FILE);
      jvmFieldAccessor =
          Reflector.createJvmFieldAccessor(
              object = Reflector.getObject(StringTable.STR_JAVA_IO_FILEINPUTSTREAM), value);
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_READ, StringTable.STR_BII_I);
      jvmMethodInvoker2 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_CLOSE, StringTable.protectedString2);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public FileInputProbe(FileSystemProbe fileSystemProbe) {
    this.object2 = jvmFieldAccessor.getObject(fileSystemProbe.object2);
  }

  public final int getInt(byte[] bytes) {
    return jvmMethodInvoker.createInt(this.object2, bytes, 0, bytes.length);
  }

  public final int createInt(byte[] bytes, int intValue) {
    return jvmMethodInvoker.createInt(this.object2, bytes, 0, intValue);
  }

  public final void execute() {
    jvmMethodInvoker2.setObject(this.object2);
  }
}

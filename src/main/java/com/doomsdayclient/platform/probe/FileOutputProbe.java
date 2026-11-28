package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmFieldAccessor;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public final class FileOutputProbe {
  private static Object object;
  private static JvmFieldAccessor jvmFieldAccessor;
  private static JvmMethodInvoker jvmMethodInvoker;
  private static JvmMethodInvoker jvmMethodInvoker2;
  private final Object object2;

  static {
    try {
      Object value = Reflector.getObject(StringTable.STR_JAVA_IO_FILE);
      jvmFieldAccessor =
          Reflector.createJvmFieldAccessor(
              object = Reflector.getObject(StringTable.STR_JAVA_IO_FILEOUTPUTSTREAM), value);
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_WRITE, StringTable.STR_BII_V);
      jvmMethodInvoker2 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_CLOSE, StringTable.protectedString2);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public FileOutputProbe(FileSystemProbe fileSystemProbe) {
    this.object2 = jvmFieldAccessor.getObject(fileSystemProbe.object2);
  }

  public final void setByteArray(byte[] byteArray) {
    jvmMethodInvoker.createObject(this.object2, byteArray, 0, byteArray.length);
  }

  public final void execute() {
    jvmMethodInvoker2.setObject(this.object2);
  }
}

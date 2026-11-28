package com.doomsdayclient.platform.probe;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmFieldAccessor;
import com.doomsdayclient.reflect.JvmMethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class FileSystemProbe {
  private static Object object;
  private static JvmFieldAccessor jvmFieldAccessor;
  private static JvmFieldAccessor jvmFieldAccessor2;
  private static JvmFieldAccessor jvmFieldAccessor3;
  private static JvmMethodInvoker jvmMethodInvoker;
  private static JvmMethodInvoker jvmMethodInvoker2;
  private static JvmMethodInvoker jvmMethodInvoker3;
  private static JvmMethodInvoker jvmMethodInvoker4;
  private static JvmMethodInvoker jvmMethodInvoker5;
  private static JvmMethodInvoker jvmMethodInvoker6;
  private static JvmMethodInvoker jvmMethodInvoker7;
  private static JvmMethodInvoker jvmMethodInvoker8;
  private static JvmMethodInvoker jvmMethodInvoker9;
  public final Object object2;

  static {
    try {
      Object value = Reflector.getObject(StringTable.STR_JAVA_LANG_STRING);
      jvmFieldAccessor =
          Reflector.createJvmFieldAccessor(
              object = Reflector.getObject(StringTable.STR_JAVA_IO_FILE), value);
      jvmFieldAccessor2 = Reflector.createJvmFieldAccessor(object, value, value);
      jvmFieldAccessor3 = Reflector.createJvmFieldAccessor(object, object, value);
      jvmMethodInvoker =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_EXISTS, StringTable.STR_Z);
      jvmMethodInvoker2 =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_ISDIRECTORY, StringTable.STR_Z);
      jvmMethodInvoker3 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_GETABSOLUTEPATH, StringTable.STR_LJAVA_LANG_STRING);
      jvmMethodInvoker4 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_GETNAME, StringTable.STR_LJAVA_LANG_STRING);
      jvmMethodInvoker5 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_LISTFILES, StringTable.STR_LJAVA_IO_FILE2);
      jvmMethodInvoker6 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.protectedString75, StringTable.STR_J);
      jvmMethodInvoker7 =
          Reflector.createJvmMethodInvoker(
              object, StringTable.STR_GETPARENTFILE, StringTable.STR_LJAVA_IO_FILE);
      jvmMethodInvoker8 =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_DELETE2, StringTable.STR_Z);
      jvmMethodInvoker9 =
          Reflector.createJvmMethodInvoker(object, StringTable.STR_MKDIRS, StringTable.STR_Z);
      Reflector.createJvmMethodInvoker(object, StringTable.STR_MKDIR, StringTable.STR_Z);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  private FileSystemProbe(Object object22) {
    this.object2 = object22;
  }

  public FileSystemProbe(FileSystemProbe fileSystemProbe) {
    this.object2 = fileSystemProbe.object2;
  }

  public FileSystemProbe(ProtectedString text) {
    this.object2 = jvmFieldAccessor.getObject(text.readString());
  }

  public FileSystemProbe(String text) {
    this.object2 = jvmFieldAccessor.getObject(text);
  }

  public FileSystemProbe(FileSystemProbe fileSystemProbe, String text) {
    this.object2 = jvmFieldAccessor3.getObject(fileSystemProbe.object2, text);
  }

  public FileSystemProbe(FileSystemProbe fileSystemProbe, ProtectedString text) {
    this.object2 = jvmFieldAccessor3.getObject(fileSystemProbe.object2, text.readString());
  }

  public FileSystemProbe(Object value, String text) {
    this.object2 = jvmFieldAccessor3.getObject(value, text);
  }

  public FileSystemProbe(ProtectedString text, ProtectedString text2) {
    this.object2 = jvmFieldAccessor2.getObject(text.readString(), text2.readString());
  }

  public final void setByteArray(byte[] byteArray) {
    FileOutputProbe fileOutputProbe;
    (fileOutputProbe = new FileOutputProbe(this)).setByteArray(byteArray);
    fileOutputProbe.execute();
  }

  public final boolean isActive() {
    return jvmMethodInvoker.matchesObject(this.object2);
  }

  public final boolean isValid() {
    return jvmMethodInvoker2.matchesObject(this.object2);
  }

  public final ProtectedString getProtectedString() {
    String text = (String) jvmMethodInvoker3.getObject(this.object2);
    return new ProtectedString(text);
  }

  public final ProtectedString readProtectedString() {
    String text = (String) jvmMethodInvoker4.getObject(this.object2);
    return new ProtectedString(text);
  }

  public final long getLong() {
    return jvmMethodInvoker6.getLong(this.object2);
  }

  public final FileSystemProbe append() {
    Object value = jvmMethodInvoker7.getObject(this.object2);
    return new FileSystemProbe(value);
  }

  public final FileSystemProbe[] getFileSystemProbeArray() {
    Object[] arguments;
    if ((arguments = (Object[]) jvmMethodInvoker5.getObject(this.object2)) == null) {
      return null;
    } else {
      FileSystemProbe[] fileSystemProbeArray = new FileSystemProbe[arguments.length];

      for (int argumentIndex = 0; argumentIndex < arguments.length; argumentIndex++) {
        fileSystemProbeArray[argumentIndex] = new FileSystemProbe(arguments[argumentIndex]);
      }

      return fileSystemProbeArray;
    }
  }

  public final boolean isReady() {
    return jvmMethodInvoker8.matchesObject(this.object2);
  }

  public final boolean isSupported() {
    return jvmMethodInvoker9.matchesObject(this.object2);
  }

  public final void execute() {
    setFileSystemProbe(this);
  }

  private static void setFileSystemProbe(FileSystemProbe fileSystemProbe) {
    if (fileSystemProbe.isValid()) {
      FileSystemProbe[] fileSystemProbeArray;
      int count = (fileSystemProbeArray = fileSystemProbe.getFileSystemProbeArray()).length;

      for (int fileSystemProbeIndex = 0; fileSystemProbeIndex < count; fileSystemProbeIndex++) {
        setFileSystemProbe(fileSystemProbeArray[fileSystemProbeIndex]);
      }
    }

    fileSystemProbe.isReady();
  }

  private static void applyFileSystemProbe(
      FileSystemProbe fileSystemProbe, FastArrayList fastArrayList) {
    FileSystemProbe[] fileSystemProbeArray;
    if ((fileSystemProbeArray = fileSystemProbe.getFileSystemProbeArray()) != null) {
      for (int fileSystemProbeIndex = 0;
          fileSystemProbeIndex < fileSystemProbeArray.length;
          fileSystemProbeIndex++) {
        if (fileSystemProbeArray[fileSystemProbeIndex].isValid()) {
          applyFileSystemProbe(fileSystemProbeArray[fileSystemProbeIndex], fastArrayList);
        }

        fastArrayList.matchesObject(fileSystemProbeArray[fileSystemProbeIndex]);
      }
    }
  }

  public final void setFastArrayList(FastArrayList fastArrayList) {
    fastArrayList.matchesObject(this);
    if (this.isValid()) {
      applyFileSystemProbe(this, fastArrayList);
    }
  }
}

package com.doomsdayclient.reflect;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class ConstructorInvoker {
  public NativeBridge nativeBridge;

  public ConstructorInvoker(NativeBridge nativeBridge2) {
    this.nativeBridge = nativeBridge2;
  }

  public abstract MethodMappingResolver[] getMethodMappingResolArray(Object value);

  public abstract FieldMappingResolver[] getFieldMappingResolvArray(Object value);

  public abstract ProtectedString getProtectedString(Object value);

  public abstract String getString(Object value);

  public abstract ProtectedString findProtectedString(Object value);

  public abstract String findString(Object value);

  public abstract MemberDescriptorPair[] getMemberDescriptorPaArray(Object value);

  public abstract ReflectionBinding[] getReflectionBindingArray(Object value);

  public abstract MemberDescriptorPair createMemberDescriptorPa(
      Object value, ProtectedString[] texts);

  public abstract MemberDescriptorPair createMemberDescriptorPa(Object value, String text);

  public Object getObject(ProtectedString text) {
    return this.nativeBridge.createObject(text, null);
  }

  public Object createObject(ProtectedString text, Object value) {
    return this.nativeBridge.createObject(text, value);
  }

  public abstract MemberDescriptorPair createMemberDescriptorPa(Object value, ProtectedString text);

  public abstract ReflectionBinding createReflectionBinding(Object value, ProtectedString text);

  public abstract ReflectionBinding computeReflectionBinding(Object value, ProtectedString text);

  public final void setObject(Object object) {
    try {
      this.nativeBridge.createLong(
          (Object) ((Class) object), StringTable.STR_HASHCODE, StringTable.STR_I, false);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public static byte[] getByteArray(byte[] bytes) {
    int intValue = 0;

    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      if (bytes[byteIndex] == 0) {
        intValue = byteIndex;
        break;
      }
    }

    return WindowsEnvironmentKeys.createByteArray(bytes, intValue);
  }

  public static byte[] findByteArray(byte[] bytes) {
    int intValue = 0;

    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      if (bytes[byteIndex] == 0) {
        intValue = byteIndex;
        break;
      }
    }

    return WindowsEnvironmentKeys.createByteArray(bytes, intValue + 1, bytes.length);
  }
}

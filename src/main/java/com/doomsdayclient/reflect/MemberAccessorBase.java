package com.doomsdayclient.reflect;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.text.ProtectedString;

public abstract class MemberAccessorBase {
  public abstract void writeObject(Object value, Object value2);

  public abstract void writeObject(Object value, boolean flag);

  public abstract void writeObject(Object value, int intValue);

  public abstract void writeObject(Object value, long longValue);

  public abstract void writeObject(Object value, double doubleValue);

  public abstract void writeObject(Object value, float floatValue);

  public abstract Object readObject(Object value);

  public abstract boolean readBoolean(Object value);

  public abstract int readInt(Object value);

  public abstract long readLong(Object value);

  public abstract double readDouble(Object value);

  public abstract float readFloat(Object value);

  public static MemberAccessorBase createMemberAccessorBase(
      NativeBridge nativeBridge,
      Class type,
      FieldMappingResolver fieldMappingResolver,
      boolean flag) {
    try {
      return new UnsafeFieldAccessor(
          type,
          new ProtectedString(fieldMappingResolver.string),
          new ProtectedString(fieldMappingResolver.string2));
    } catch (Exception exception) {
      return new JdkFieldAccessor(
          type,
          new ProtectedString(fieldMappingResolver.string),
          new ProtectedString(fieldMappingResolver.string2));
    }
  }
}

package com.doomsdayclient.reflect;

import com.doomsdayclient.text.ProtectedString;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import sun.misc.Unsafe;

public final class UnsafeFieldAccessor extends FieldAccessorBase {
  private static Unsafe unsafe;
  private long address;
  private String string;

  static {
    try {
      Field declaredField;
      (declaredField = Unsafe.class.getDeclaredField("theUnsafe")).setAccessible(true);
      unsafe = (Unsafe) declaredField.get(null);
    } catch (Throwable exception) {
    }
  }

  public UnsafeFieldAccessor(Class type, ProtectedString text, ProtectedString text2) {
    if (unsafe == null) {
      throw new RuntimeException();
    } else {
      this.string = text.readString();
      Field field;
      if (Modifier.isStatic((field = createField(type, text, text2)).getModifiers())) {
        this.address = unsafe.staticFieldOffset(field);
      } else {
        this.address = unsafe.objectFieldOffset(field);
      }
    }
  }

  @Override
  public final void writeObject(Object value, Object value2) {
    unsafe.putObject(value, this.address, value2);
  }

  @Override
  public final void writeObject(Object value, boolean flag) {
    unsafe.putBoolean(value, this.address, flag);
  }

  @Override
  public final void writeObject(Object value, int intValue) {
    unsafe.putInt(value, this.address, intValue);
  }

  @Override
  public final void writeObject(Object value, long longValue) {
    unsafe.putLong(value, this.address, longValue);
  }

  @Override
  public final void writeObject(Object value, double doubleValue) {
    unsafe.putDouble(value, this.address, doubleValue);
  }

  @Override
  public final void writeObject(Object value, float floatValue) {
    unsafe.putFloat(value, this.address, floatValue);
  }

  @Override
  public final Object readObject(Object value) {
    return unsafe.getObject(value, this.address);
  }

  @Override
  public final boolean readBoolean(Object value) {
    return unsafe.getBoolean(value, this.address);
  }

  @Override
  public final int readInt(Object value) {
    return unsafe.getInt(value, this.address);
  }

  @Override
  public final long readLong(Object value) {
    return unsafe.getLong(value, this.address);
  }

  @Override
  public final double readDouble(Object value) {
    return unsafe.getDouble(value, this.address);
  }

  @Override
  public final float readFloat(Object value) {
    return unsafe.getFloat(value, this.address);
  }
}

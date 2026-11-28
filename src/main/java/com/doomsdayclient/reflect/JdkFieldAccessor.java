package com.doomsdayclient.reflect;

import com.doomsdayclient.text.ProtectedString;
import java.lang.reflect.Field;

public final class JdkFieldAccessor extends FieldAccessorBase {
  private Field field;
  private String string;

  public JdkFieldAccessor(Class type, ProtectedString text, ProtectedString text2) {
    this.field = createField(type, text, text2);
    this.field.setAccessible(true);
    this.string = text.readString();
  }

  @Override
  public final void writeObject(Object value, Object value2) {
    try {
      this.field.set(value, value2);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final void writeObject(Object value, boolean flag) {
    try {
      this.field.setBoolean(value, flag);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final void writeObject(Object value, int intValue) {
    try {
      this.field.setInt(value, intValue);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final void writeObject(Object value, long longValue) {
    try {
      this.field.setLong(value, longValue);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final void writeObject(Object value, double doubleValue) {
    try {
      this.field.setDouble(value, doubleValue);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final void writeObject(Object value, float floatValue) {
    try {
      this.field.setFloat(value, floatValue);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final Object readObject(Object value) {
    try {
      return this.field.get(value);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final boolean readBoolean(Object value) {
    try {
      return this.field.getBoolean(value);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final int readInt(Object value) {
    try {
      return this.field.getInt(value);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final long readLong(Object value) {
    try {
      return this.field.getLong(value);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final double readDouble(Object value) {
    try {
      return this.field.getDouble(value);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }

  @Override
  public final float readFloat(Object value) {
    try {
      return this.field.getFloat(value);
    } catch (IllegalAccessException
        | IllegalArgumentException illegalAccessExceptionIllegalArgumentException) {
      throw new RuntimeException(illegalAccessExceptionIllegalArgumentException);
    }
  }
}

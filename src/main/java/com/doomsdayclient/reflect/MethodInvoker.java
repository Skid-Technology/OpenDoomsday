package com.doomsdayclient.reflect;

public abstract class MethodInvoker {
  public static final MethodInvoker METHOD_INVOKER = new MissingMethodInvoker();

  public abstract Object createObject(Object value, Object... arguments);

  public void setObject(Object object) {
    this.createObject(object);
  }

  public void applyObject(Object value, float floatValue, int intValue) {
    this.createObject(value, floatValue, intValue);
  }

  public Object getObject(Object value) {
    return this.createObject(value);
  }

  public boolean matchesObject(Object value) {
    return (Boolean) this.createObject(value);
  }

  public int getInt(Object value) {
    return (Integer) this.createObject(value);
  }

  public long getLong(Object value) {
    return (Long) this.createObject(value);
  }

  public int createInt(Object value, Object value2, int intValue, int intValue2) {
    return (Integer) this.createObject(value, value2, intValue, intValue2);
  }
}

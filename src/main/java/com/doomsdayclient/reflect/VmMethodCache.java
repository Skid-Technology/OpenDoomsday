package com.doomsdayclient.reflect;

import com.doomsdayclient.util.collections.PooledListThreadLocal;

public final class VmMethodCache extends PooledListThreadLocal {
  private int index;
  private int count;
  private JvmMethodInvoker jvmMethodInvoker;
  private JvmFieldAccessor jvmFieldAccessor;
  private static long[] longs = new long[] {1L};
  private static long[] longs2 = new long[1];

  public VmMethodCache(int index2, JvmMethodInvoker jvmMethodInvoker2) {
    this.index = index2;
    this.count = 182;
    this.jvmMethodInvoker = jvmMethodInvoker2;
  }

  public VmMethodCache(JvmFieldAccessor jvmFieldAccessor2) {
    this.index = 26;
    this.count = 183;
    this.jvmFieldAccessor = jvmFieldAccessor2;
  }

  @Override
  public final Object[] getObject() {
    Object[] arguments = new Object[this.index];
    arguments[0] = new long[] {this.count};
    if (this.jvmMethodInvoker != null) {
      arguments[2] = new long[] {this.jvmMethodInvoker.address};
      arguments[3] = this.jvmMethodInvoker.enabled ? longs : longs2;
      arguments[4] = this.jvmMethodInvoker.bytes;
    } else {
      arguments[2] = new long[] {this.jvmFieldAccessor.address};
      arguments[3] = this.jvmFieldAccessor.bytes;
    }
    return arguments;
  }

  public final Object[] getObjectArray() {
    Object[] objectArray;
    if ((objectArray = (Object[]) super.get())[0] == null) {
      objectArray[0] = new long[] {this.count};
    } else {
      ((long[]) objectArray[0])[0] = this.count;
    }

    return objectArray;
  }

  @Override
  public final Object get() {
    return this.getObjectArray();
  }
}

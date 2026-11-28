package com.doomsdayclient.reflect;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.text.ProtectedString;

public final class JvmMethodInvoker extends MethodInvoker {
  private NativeBridge nativeBridge;
  public boolean enabled;
  public long address;
  private Class classRef;
  public byte[] bytes;
  private VmMethodCache vmMethodCache;
  private static boolean[] flags = new boolean[] {true};
  private static boolean[] flags2 = new boolean[1];

  public JvmMethodInvoker(NativeBridge nativeBridge2, Class type, String text, String text2) {
    this(nativeBridge2, type, new ProtectedString(text), new ProtectedString(text2), false);
  }

  public JvmMethodInvoker(
      NativeBridge nativeBridge2,
      Class classRef2,
      ProtectedString text,
      ProtectedString text2,
      boolean enabled2) {
    this.nativeBridge = nativeBridge2;
    this.enabled = enabled2;
    this.classRef = classRef2;
    this.address =
        nativeBridge2.createLong(
            (Object) classRef2, new ProtectedString(text), new ProtectedString(text2), enabled2);
    Type[] typeArray = Type.getTypeArray(text2);
    this.bytes = new byte[typeArray.length + 2];
    this.bytes[0] = (byte) typeArray.length;
    this.bytes[1] = (byte) Type.getType(text2).getInt();

    for (int typeIndex = 0; typeIndex < typeArray.length; typeIndex++) {
      this.bytes[typeIndex + 2] = (byte) typeArray[typeIndex].getInt();
    }

    this.vmMethodCache = new VmMethodCache(5 + typeArray.length, this);
  }

  public JvmMethodInvoker(NativeBridge nativeBridge2, ReflectionBinding reflectionBinding) {
    this.nativeBridge = nativeBridge2;
    this.enabled = reflectionBinding.enabled;
    this.classRef = reflectionBinding.classRef;
    this.address = reflectionBinding.address;
    Type[] typeArray = Type.getTypeArray(reflectionBinding.protectedString2);
    this.bytes = new byte[typeArray.length + 2];
    this.bytes[0] = (byte) typeArray.length;
    this.bytes[1] = (byte) Type.getType(reflectionBinding.protectedString2).getInt();

    for (int typeIndex = 0; typeIndex < typeArray.length; typeIndex++) {
      this.bytes[typeIndex + 2] = (byte) typeArray[typeIndex].getInt();
    }

    this.vmMethodCache = new VmMethodCache(5 + typeArray.length, this);
  }

  @Override
  public final void setObject(Object object) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = object;
    }

    this.nativeBridge.getObject(objectArray);
  }

  @Override
  public final void applyObject(Object value, float floatValue, int intValue) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = value;
    }

    objectArray[5] = new float[] {floatValue};
    objectArray[6] = new int[] {intValue};
    this.nativeBridge.getObject(objectArray);
  }

  @Override
  public final Object createObject(Object flags3, Object... arguments) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = flags3;
    }

    for (int argumentIndex = 0; argumentIndex < this.bytes[0]; argumentIndex++) {
      switch (this.bytes[argumentIndex + 2]) {
        case 1:
          if (Boolean.TRUE == arguments[argumentIndex]) {
            objectArray[argumentIndex + 5] = flags;
          } else {
            objectArray[argumentIndex + 5] = flags2;
          }
          break;
        case 2:
          Character character = (Character) arguments[argumentIndex];
          objectArray[argumentIndex + 5] = new char[] {character};
          break;
        case 3:
          Byte byteValue = (Byte) arguments[argumentIndex];
          objectArray[argumentIndex + 5] = new byte[] {byteValue};
          break;
        case 4:
          Short shortValue = (Short) arguments[argumentIndex];
          objectArray[argumentIndex + 5] = new short[] {shortValue};
          break;
        case 5:
          Integer intValue = (Integer) arguments[argumentIndex];
          objectArray[argumentIndex + 5] = new int[] {intValue};
          break;
        case 6:
          Float floatValue = (Float) arguments[argumentIndex];
          objectArray[argumentIndex + 5] = new float[] {floatValue};
          break;
        case 7:
          Long longValue = (Long) arguments[argumentIndex];
          objectArray[argumentIndex + 5] = new long[] {longValue};
          break;
        case 8:
          Double doubleValue = (Double) arguments[argumentIndex];
          objectArray[argumentIndex + 5] = new double[] {doubleValue};
          break;
        default:
          objectArray[argumentIndex + 5] = arguments[argumentIndex];
      }
    }

    flags3 = this.nativeBridge.getObject(objectArray);
    switch (this.bytes[1]) {
      case 1:
        return ((boolean[]) flags3)[0];
      case 2:
        return ((char[]) flags3)[0];
      case 3:
        return ((byte[]) flags3)[0];
      case 4:
        return ((short[]) flags3)[0];
      case 5:
        return ((int[]) flags3)[0];
      case 6:
        return ((float[]) flags3)[0];
      case 7:
        return ((long[]) flags3)[0];
      case 8:
        return ((double[]) flags3)[0];
      default:
        return flags3;
    }
  }

  @Override
  public final Object getObject(Object value) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = value;
    }

    return this.nativeBridge.getObject(objectArray);
  }

  @Override
  public final boolean matchesObject(Object value) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = value;
    }

    return ((boolean[]) this.nativeBridge.getObject(objectArray))[0];
  }

  @Override
  public final int getInt(Object value) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = value;
    }

    return ((int[]) this.nativeBridge.getObject(objectArray))[0];
  }

  @Override
  public final long getLong(Object value) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = value;
    }

    return ((long[]) this.nativeBridge.getObject(objectArray))[0];
  }

  @Override
  public final int createInt(Object value, Object value2, int intValue, int intValue2) {
    Object[] objectArray = this.vmMethodCache.getObjectArray();
    if (this.enabled) {
      objectArray[1] = this.classRef;
    } else {
      objectArray[1] = value;
    }

    objectArray[5] = value2;
    objectArray[6] = new int[] {intValue};
    objectArray[7] = new int[] {intValue2};
    return ((int[]) this.nativeBridge.getObject(objectArray))[0];
  }
}

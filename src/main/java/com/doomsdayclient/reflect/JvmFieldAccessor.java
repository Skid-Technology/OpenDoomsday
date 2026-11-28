package com.doomsdayclient.reflect;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.lib.asm.Type;

public final class JvmFieldAccessor extends FieldInvoker {
  private NativeBridge nativeBridge;
  private boolean enabled;
  public long address;
  private Class classRef;
  public byte[] bytes;
  private VmMethodCache vmMethodCache;
  private static boolean[] flags = new boolean[] {true};
  private static boolean[] flags2 = new boolean[1];

  public JvmFieldAccessor(NativeBridge nativeBridge2, ReflectionBinding reflectionBinding) {
    this.nativeBridge = nativeBridge2;
    this.enabled = false;
    this.classRef = reflectionBinding.classRef;
    this.address = reflectionBinding.address;
    Type[] typeArray = Type.getTypeArray(reflectionBinding.protectedString2);
    this.bytes = new byte[typeArray.length + 1];
    this.bytes[0] = (byte) typeArray.length;

    for (int typeIndex = 0; typeIndex < typeArray.length; typeIndex++) {
      this.bytes[typeIndex + 1] = (byte) typeArray[typeIndex].getInt();
    }

    this.vmMethodCache = new VmMethodCache(this);
  }

  @Override
  public final Object getObject(Object... arguments) {
    Object[] request;
    (request = this.vmMethodCache.getObjectArray())[1] = this.classRef;

    for (int argumentIndex = 0; argumentIndex < this.bytes[0]; argumentIndex++) {
      switch (this.bytes[argumentIndex + 1]) {
        case 1:
          if (Boolean.TRUE == arguments[argumentIndex]) {
            request[argumentIndex + 4] = flags;
          } else {
            request[argumentIndex + 4] = flags2;
          }
          break;
        case 2:
          Character character = (Character) arguments[argumentIndex];
          request[argumentIndex + 4] = new char[] {character};
          break;
        case 3:
          Byte byteValue = (Byte) arguments[argumentIndex];
          request[argumentIndex + 4] = new byte[] {byteValue};
          break;
        case 4:
          Short shortValue = (Short) arguments[argumentIndex];
          request[argumentIndex + 4] = new short[] {shortValue};
          break;
        case 5:
          Integer intValue = (Integer) arguments[argumentIndex];
          request[argumentIndex + 4] = new int[] {intValue};
          break;
        case 6:
          Float floatValue = (Float) arguments[argumentIndex];
          request[argumentIndex + 4] = new float[] {floatValue};
          break;
        case 7:
          Long longValue = (Long) arguments[argumentIndex];
          request[argumentIndex + 4] = new long[] {longValue};
          break;
        case 8:
          Double doubleValue = (Double) arguments[argumentIndex];
          request[argumentIndex + 4] = new double[] {doubleValue};
          break;
        default:
          request[argumentIndex + 4] = arguments[argumentIndex];
      }
    }

    return this.nativeBridge.doomsDay.getObject(request);
  }
}

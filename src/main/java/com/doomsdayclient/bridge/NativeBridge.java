package com.doomsdayclient.bridge;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.ShutdownHookThread;
import com.doomsdayclient.agent.ClassTransformCallback;
import com.doomsdayclient.agent.LoadedClassEntry;
import com.doomsdayclient.agent.RedefineClassSpec;
import com.doomsdayclient.crypto.Curve25519Field;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.exception.NativeSocketException;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.reflect.ReflectionBinding;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.RenderSystemSettings;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.DelegateLinkedHashMap;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.List;
import java.util.function.Function;
import org.lwjgl.glfw.GLFW.Functions;

public class NativeBridge {
  public DoomsDay doomsDay;
  private Object[] objects = new Object[4];
  private volatile byte[] bytes;
  private volatile byte[] bytes2;
  private ProtectedString protectedString;
  private static long[] longs = new long[] {1L};
  private static long[] longs2 = new long[1];
  private BridgeLockObject bridgeLockObject = new BridgeLockObject(5, 164);
  private BridgeLockObject bridgeLockObject2 = new BridgeLockObject(4, 165);
  private BridgeLockObject bridgeLockObject3 = new BridgeLockObject(5, 166);
  private BridgeLockObject bridgeLockObject4 = new BridgeLockObject(4, 167);
  private BridgeLockObject bridgeLockObject5 = new BridgeLockObject(5, 168);
  private BridgeLockObject bridgeLockObject6 = new BridgeLockObject(4, 169);
  private BridgeLockObject bridgeLockObject7 = new BridgeLockObject(5, 170);
  private BridgeLockObject bridgeLockObject8 = new BridgeLockObject(4, 171);
  private BridgeLockObject bridgeLockObject9 = new BridgeLockObject(5, 172);
  private BridgeLockObject bridgeLockObject10 = new BridgeLockObject(4, 173);
  private BridgeLockObject bridgeLockObject11 = new BridgeLockObject(5, 174);
  private BridgeLockObject bridgeLockObject12 = new BridgeLockObject(4, 175);
  private BridgeLockObject bridgeLockObject13 = new BridgeLockObject(5, 176);
  private BridgeLockObject bridgeLockObject14 = new BridgeLockObject(4, 177);
  private BridgeLockObject bridgeLockObject15 = new BridgeLockObject(5, 178);
  private BridgeLockObject bridgeLockObject16 = new BridgeLockObject(5, 179);
  private BridgeLockObject bridgeLockObject17 = new BridgeLockObject(5, 180);
  private BridgeLockObject bridgeLockObject18 = new BridgeLockObject(5, 181);
  private BridgeLockObject bridgeLockObject19 = new BridgeLockObject(3, 184);
  private BridgeLockObject bridgeLockObject20 = new BridgeLockObject(2, 185);
  private BridgeLockObject bridgeLockObject21 = new BridgeLockObject(3, 186);
  private BridgeLockObject bridgeLockObject22 = new BridgeLockObject(4, 187);
  private byte[] bytes3 = new byte[1];

  public NativeBridge(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  public final int getInt(DelegateLinkedHashMap delegateLinkedHashMap) {
    Object[] request = new Object[8];
    long[] longValues = new long[1];
    request[0] = longValues;
    request[1] = delegateLinkedHashMap;
    request[2] = RedefineClassSpec.class;
    request[3] = this.getObject();
    request[4] = LoadedClassEntry.class;
    request[5] = this.readObject();
    request[6] = ClassTransformCallback.class;
    request[7] = this.buildObject();
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  private Object getObject() {
    return new long[] {
      this.createLong(
          RedefineClassSpec.class, StringTable.STR_INIT, StringTable.STR_LJAVA_LANG_OBJECT_V, false)
    };
  }

  private Object readObject() {
    return new long[] {
      this.createLong(
          LoadedClassEntry.class, StringTable.STR_INIT, StringTable.STR_LJAVA_LANG_OBJECT_V, false)
    };
  }

  private Object buildObject() {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendChar('(');
    Class<?> classValue = RedefineClassSpec.class;
    builder.appendProtectedCharSeque(Reflector.constructorInvoker.getProtectedString(classValue));
    classValue = LoadedClassEntry.class;
    builder.appendProtectedCharSeque(Reflector.constructorInvoker.getProtectedString(classValue));
    builder.appendChar('Z');
    classValue = RedefineClassSpec.class;
    builder.appendProtectedCharSeque(Reflector.constructorInvoker.getProtectedString(classValue));
    builder.appendString("[B");
    classValue = RedefineClassSpec.class;
    builder.appendProtectedCharSeque(Reflector.constructorInvoker.getProtectedString(classValue));
    builder.appendString(")V");
    return new long[] {
      this.createLong(
          ClassTransformCallback.class, StringTable.STR_INIT, builder.getProtectedString(), false)
    };
  }

  public final int createInt(ProtectedString text, ProtectedString text2) {
    Object[] request = new Object[5];
    long[] longValues = new long[] {1L};
    byte[] bytes4 = text.computeByteArray();
    byte[] bytes5 = text2.computeByteArray();
    request[0] = longValues;
    request[1] = bytes4;
    request[2] = bytes5;
    request[3] = new long[] {0L};
    this.doomsDay.getObject(request);
    UnsafeMemory.setByteArray(bytes4);
    UnsafeMemory.setByteArray(bytes5);
    return (int) longValues[0];
  }

  public final void setList(List list) {
    try {
      Object[] request = new Object[6];
      long[] longValues = new long[] {5L};
      request[0] = longValues;
      request[1] = list;
      request[2] = Object.class;
      request[3] = List.class;
      request[5] =
          new long[] {
            this.createLong(
                List.class, StringTable.STR_ADD, StringTable.STR_LJAVA_LANG_OBJECT_Z, false)
          };
      this.doomsDay.getObject(request);
    } catch (Exception exception) {
      throw new ClientRuntimeException(exception);
    }
  }

  public final int getInt(byte[] bytes4) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {7L};
    request[0] = longValues;
    request[1] = bytes4;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final int findInt(byte[] bytes4) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {8L};
    request[0] = longValues;
    request[1] = bytes4;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final int fromByteArray(byte[] bytes4) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {11L};
    request[0] = longValues;
    request[1] = bytes4;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final Object[] createObjectArray(
      DelegateLinkedHashMap delegateLinkedHashMap,
      Object value,
      Object value2,
      byte[] bytes4,
      boolean flag) {
    Object[] objectArray;
    (objectArray = new Object[17])[1] = delegateLinkedHashMap;
    objectArray[2] = RedefineClassSpec.class;
    objectArray[3] = this.getObject();
    objectArray[4] = LoadedClassEntry.class;
    objectArray[5] = this.readObject();
    objectArray[6] = ClassTransformCallback.class;
    objectArray[7] = this.buildObject();
    Class<Curve25519Field> classValue = Curve25519Field.class;
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendChar('(');
    ProtectedString text = Reflector.constructorInvoker.getProtectedString(classValue);
    builder.appendProtectedCharSeque(text);
    builder.appendProtectedCharSeque(text);
    builder.appendProtectedCharSeque(text);
    builder.appendChar(')');
    builder.appendProtectedCharSeque(text);
    ReflectionBinding reflectionBinding =
        Reflector.createReflectionBinding(classValue, builder.getProtectedString());
    ReflectionBinding reflectionBinding2 =
        Reflector.createReflectionBinding(classValue, StringTable.STR_B);
    objectArray[8] = new long[] {reflectionBinding.address};
    objectArray[9] = new long[] {reflectionBinding2.address};
    objectArray[10] = classValue;
    objectArray[11] =
        new long[] {
          this.createLong((Object) classValue, StringTable.STR_INIT, StringTable.STR_I_B_V, false)
        };
    objectArray[12] = value;
    objectArray[13] = value2;
    objectArray[14] = bytes4;
    objectArray[15] = new long[] {12345L, 54321L};
    if (flag) {
      objectArray[16] = new Object();
    }

    return objectArray;
  }

  public final void execute() {
    for (int objectIndex = 0; objectIndex < this.objects.length; objectIndex++) {
      this.objects[objectIndex] = null;
    }
  }

  public final Object createObject(Object value, Object value2, Object value3) {
    synchronized (this.doomsDay.object4) {
      if (this.objects[0] == null) {
        this.objects[0] = new long[1];
      }

      ((long[]) this.objects[0])[0] = 13L;
      this.objects[1] = value;
      this.objects[2] = value2;
      this.objects[3] = value3;
      return this.doomsDay.getObject(this.objects);
    }
  }

  public final byte[] getByteArray(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {14L};
    request[0] = longValues;
    request[1] = value;
    return (byte[]) this.doomsDay.getObject(request);
  }

  public final int createInt(Object value, Object value2) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {15L};
    request[0] = longValues;
    request[1] = value;
    request[2] = value2;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final void setLong(long longValue) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {19L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    this.doomsDay.getObject(request);
  }

  public final Object createObject() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {21L};
    request[0] = longValues;
    return this.doomsDay.getObject(request);
  }

  public final int getInt(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {23L};
    request[0] = longValues;
    request[1] = value;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final int findInt(Object value) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {24L};
    request[0] = longValues;
    request[1] = value;
    if (value instanceof Function) {
      long longValue =
          this.createLong(
              Function.class,
              StringTable.STR_APPLY,
              StringTable.STR_LJAVA_LANG_OBJECT_LJAVA_LANG_OBJEC,
              false);
      request[2] = new long[] {longValue};
    } else {
      ReflectionBinding reflectionBinding =
          Reflector.createReflectionBinding(
              value.getClass(), StringTable.STR_LJAVA_LANG_OBJECT_LJAVA_LANG_OBJEC);
      request[2] = new long[] {reflectionBinding.address};
    }

    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final int getInt() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {25L};
    request[0] = longValues;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final int readInt() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {29L};
    request[0] = longValues;

    try {
      this.doomsDay.getObject(request);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return (int) longValues[0];
  }

  public final void applyLong(long longValue, byte byteValue) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {40L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = new long[] {byteValue};
    this.doomsDay.getObject(request);
  }

  public final int computeInt(Object value, Object value2) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {41L};
    request[0] = longValues;
    request[1] = value;
    request[2] = value2;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final long createLong(long longValue, byte[] bytes4) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {77L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = bytes4;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final long getLong(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {79L};
    request[0] = longValues;
    request[1] = value;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final int fromObject(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {87L};
    request[0] = longValues;
    request[1] = value;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final long createLong(int intValue, int intValue2) {
    Object[] request = new Object[4];
    long[] longValues = new long[] {97L};
    request[0] = longValues;
    request[1] = new long[] {intValue};
    request[2] = new long[] {0L};
    request[3] = new long[] {intValue2};
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final boolean matchesLong(long longValue) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {98L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    this.doomsDay.getObject(request);
    return (longValues[0] == 1L);
  }

  public final boolean matchesLong(
      long longValue, long longValue2, byte[] bytes4, int intValue, int[] integers) {
    Object[] request = new Object[7];
    long[] longValues = new long[] {100L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = new long[] {longValue2};
    request[3] = bytes4;
    request[4] = new long[] {0L};
    request[5] = new long[] {intValue};
    request[6] = integers;
    this.doomsDay.getObject(request);
    return (longValues[0] == 1L);
  }

  public final boolean supportsLong(
      long longValue, long longValue2, byte[] bytes4, int intValue, int[] integers) {
    Object[] request = new Object[7];
    long[] longValues = new long[] {101L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = new long[] {longValue2};
    request[3] = bytes4;
    request[4] = new long[] {0L};
    request[5] = new long[] {intValue};
    request[6] = integers;
    this.doomsDay.getObject(request);
    return (longValues[0] == 1L);
  }

  public final int createInt(long longValue, long longValue2, long[] longs3) {
    Object[] request = new Object[4];
    long[] longValues = new long[] {104L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = new long[] {longValue2};
    request[3] = longs3;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final long getLong(int intValue) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {106L};
    request[0] = longValues;
    request[1] = new long[] {24L};
    request[2] = new long[] {intValue};
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final boolean matchesLong(long longValue, long[] longs3, Object value) {
    Object[] request = new Object[4];
    long[] longValues = new long[] {107L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = longs3;
    request[3] = value;
    this.doomsDay.getObject(request);
    return (longValues[0] == 1L);
  }

  public final long createLong(String text, String text2) {
    Object[] request = new Object[4];
    long[] longValues = new long[] {125L};
    request[0] = longValues;
    request[1] = text;
    request[2] = text2;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final int createInt(long longValue, long longValue2) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {126L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = new long[] {longValue2};
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final int createInt(
      byte[] bytes4, int intValue, int intValue2, int intValue3, int[] integers) {
    Object[] request = new Object[7];
    long[] longValues = new long[] {127L};
    request[0] = longValues;
    request[1] = bytes4;
    request[2] = new long[] {intValue};
    request[3] = new long[] {intValue2};
    request[4] = new long[] {intValue3};
    request[5] = integers;
    this.doomsDay.getObject(request);
    int intValue4;
    if ((intValue4 = (int) longValues[0]) < 0) {
      throw new NativeSocketException(
          new ProtectedStringBuilder(StringTable.STR_FAILED_TO_CONNECT).appendInt(integers[0]),
          integers[0]);
    } else {
      return intValue4;
    }
  }

  public final int getInt(int intValue) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {128L};
    request[0] = longValues;
    request[1] = new long[] {intValue};
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final int createInt(int intValue, byte[] bytes4, int intValue2, int intValue3) {
    Object[] request = new Object[7];
    long[] longValues = new long[] {129L};
    int[] intValues = new int[1];
    request[0] = longValues;
    request[1] = new long[] {intValue};
    request[2] = bytes4;
    request[3] = new long[] {intValue2};
    request[4] = new long[] {intValue3};
    request[5] = new long[1];
    request[6] = intValues;
    this.doomsDay.getObject(request);
    if ((intValue = (int) longValues[0]) < 0) {
      throw new NativeSocketException(
          new ProtectedStringBuilder(StringTable.STR_FAILED_TO_SEND).appendInt(intValues[0]),
          intValues[0]);
    } else {
      return intValue;
    }
  }

  public final int computeInt(int intValue, byte[] bytes4, int intValue2, int intValue3) {
    Object[] request = new Object[7];
    long[] longValues = new long[] {130L};
    int[] intValues = new int[1];
    request[0] = longValues;
    request[1] = new long[] {intValue};
    request[2] = bytes4;
    request[3] = new long[] {intValue2};
    request[4] = new long[] {intValue3};
    request[5] = new long[1];
    request[6] = intValues;
    this.doomsDay.getObject(request);
    if ((intValue = (int) longValues[0]) < 0) {
      throw new NativeSocketException(
          new ProtectedStringBuilder(StringTable.STR_FAILED_TO_RECV).appendInt(intValues[0]),
          intValues[0]);
    } else {
      return intValue;
    }
  }

  public final synchronized byte[] getByteArray() {
    if (this.bytes == null) {
      Object[] request = new Object[1];
      long[] longValues = new long[] {132L};
      request[0] = longValues;
      Object response = this.doomsDay.getObject(request);
      if (response == null) {
        ClientLog.setProtectedCharSeque(StringTable.STR_SM_IS_NULL);
        return null;
      }

      if (response instanceof int[]) {
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_SM_ERROR).appendInt(((int[]) response)[0]));
        return null;
      }

      this.bytes = (byte[]) response;
      this.bytes2 = new byte[this.bytes.length];
      new ProbeUtil().setByteArray(this.bytes2);

      for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
        this.bytes[byteIndex] = (byte) (this.bytes[byteIndex] ^ this.bytes2[byteIndex]);
      }
    }

    byte[] byteValues = new byte[this.bytes.length];

    for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
      byteValues[byteValueIndex] =
          (byte) (this.bytes[byteValueIndex] ^ this.bytes2[byteValueIndex]);
    }

    return byteValues;
  }

  public final int getInt(List items) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {133L};
    request[0] = longValues;
    request[1] = items;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final char[] getCharArray(int intValue) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {134L};
    request[0] = longValues;
    request[1] = new long[] {intValue};
    return (char[]) this.doomsDay.getObject(request);
  }

  public final Object computeObject() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {141L};
    request[0] = longValues;
    return this.doomsDay.getObject(request);
  }

  public final int buildInt() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {144L};
    request[0] = longValues;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final Object getObject(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {151L};
    request[0] = longValues;
    request[1] = value;
    return this.doomsDay.getObject(request);
  }

  public final Object findObject(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {152L};
    request[0] = longValues;
    request[1] = value;
    value = this.doomsDay.getObject(request);
    return this.createObject(value);
  }

  public final Object parseObject(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {153L};
    request[0] = longValues;
    request[1] = value;
    value = this.doomsDay.getObject(request);
    return this.createObject(value);
  }

  private Object createObject(Object integers) {
    if (integers == null) {
      return null;
    } else if (integers instanceof long[]) {
      return integers;
    } else {
      int[] integers2;
      long[] longValues = new long[(integers2 = (int[]) integers).length];

      for (int longValueIndex = 0; longValueIndex < longValues.length; longValueIndex++) {
        longValues[longValueIndex] = integers2[longValueIndex];
      }

      return longValues;
    }
  }

  public final Object createObject(Object value, long longValue) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {155L};
    request[0] = longValues;
    request[1] = value;
    request[2] = new long[] {longValue};
    return this.doomsDay.getObject(request);
  }

  public final Object getObject(long longValue) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {156L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    return this.doomsDay.getObject(request);
  }

  public final int parseInt(Object value) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {157L};
    request[0] = longValues;
    request[1] = value;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final long getLong() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {158L};
    request[0] = longValues;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final Object getObject(String text) {
    NativeBridgeCharCodec nativeBridgeCharCodec;
    String[] texts = new String[(nativeBridgeCharCodec = new NativeBridgeCharCodec(text)).getInt()];

    for (int textIndex = 0; nativeBridgeCharCodec.isActive(); textIndex++) {
      texts[textIndex] = nativeBridgeCharCodec.getString();
    }

    Object[] request = new Object[4];
    long[] longValues = new long[] {159L};
    request[0] = longValues;
    request[1] = texts;
    request[2] = null;
    request[3] = null;
    return this.doomsDay.getObject(request);
  }

  public final int createInt() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {160L};
    request[0] = longValues;
    this.doomsDay.getObject(request);
    return (int) longValues[0];
  }

  public final ProtectedString getProtectedString() {
    if (this.protectedString == null) {
      try {
        Object[] request = new Object[1];
        long[] longValues = new long[] {161L};
        request[0] = longValues;
        String text;
        if ((text = (String) this.doomsDay.getObject(request)) != null) {
          this.protectedString = new ProtectedString(text);
        }
      } catch (Throwable exception) {
        this.protectedString = StringTable.STR_ERROR;
      }
    }

    return this.protectedString;
  }

  public final long createLong(
      Class type, ProtectedString text, ProtectedString text2, boolean flag) {
    byte[] bytes4 = text.computeByteArray();
    byte[] bytes5 = text2.computeByteArray();
    long longValue = this.createLong(type, bytes4, bytes5, flag);
    UnsafeMemory.setByteArray(bytes4);
    UnsafeMemory.setByteArray(bytes5);
    return longValue;
  }

  public final long createLong(Object value, byte[] bytes4, byte[] bytes5, boolean flag) {
    Object[] request = new Object[5];
    long[] longValues = new long[] {162L};
    request[0] = longValues;
    request[1] = value;
    request[2] = bytes4;
    request[3] = bytes5;
    request[4] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final long createLong(
      Object value, ProtectedString text, ProtectedString text2, boolean flag) {
    byte[] bytes4 = text.computeByteArray();
    byte[] bytes5 = text2.computeByteArray();
    long longValue = this.computeLong(value, bytes4, bytes5, flag);
    UnsafeMemory.setByteArray(bytes4);
    UnsafeMemory.setByteArray(bytes5);
    return longValue;
  }

  public final long computeLong(Object value, byte[] bytes4, byte[] bytes5, boolean flag) {
    Object[] request = new Object[5];
    long[] longValues = new long[] {163L};
    request[0] = longValues;
    request[1] = value;
    request[2] = bytes4;
    request[3] = bytes5;
    request[4] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final void applyObject(Object value, long longValue, Object value2, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = value2;
    request[4] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
  }

  public final Object createObject(Object value, long longValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject2.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = flag ? longs : longs2;
    return this.doomsDay.getObject(request);
  }

  public final void applyObject(Object value, long longValue, long longValue2, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject3.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = createObject(request, 3, longValue2);
    request[4] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
  }

  public final long createLong(Object value, long longValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject4.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
    return ((long[]) request[0])[0];
  }

  public final void applyObject(Object value, long longValue, int intValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject5.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    long longValue2 = intValue;
    request[3] = createObject(request, 3, longValue2);
    request[4] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
  }

  public final int createInt(Object value, long longValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject6.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
    return (int) ((long[]) request[0])[0];
  }

  public final void applyObject(Object value, long longValue, boolean flag, boolean flag2) {
    Object[] request;
    (request = this.bridgeLockObject11.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    long longValue2 = flag ? 1 : 0;
    request[3] = createObject(request, 3, longValue2);
    request[4] = flag2 ? longs : longs2;
    this.doomsDay.getObject(request);
  }

  public final boolean matchesObject(Object value, long longValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject12.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
    return (((long[]) request[0])[0] != 0L);
  }

  public final void applyObject(Object value, long longValue, double doubleValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject15.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = createObject(request, 3, doubleValue);
    request[4] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
  }

  public final double createDouble(Object value, long longValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject16.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = flag ? longs : longs2;
    double doubleValue = 0.0;
    request[4] = createObject(request, 4, doubleValue);
    this.doomsDay.getObject(request);
    return ((double[]) request[4])[0];
  }

  public final void applyObject(Object value, long longValue, float floatValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject17.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = createObject(request, 3, floatValue);
    request[4] = flag ? longs : longs2;
    this.doomsDay.getObject(request);
  }

  public final float createFloat(Object value, long longValue, boolean flag) {
    Object[] request;
    (request = this.bridgeLockObject18.getObjectArray())[1] = value;
    request[2] = createObject(request, 2, longValue);
    request[3] = flag ? longs : longs2;
    float floatValue = 0.0F;
    request[4] = createObject(request, 4, floatValue);
    this.doomsDay.getObject(request);
    return ((float[]) request[4])[0];
  }

  public final Object getObject(Object... request) {
    return this.doomsDay.getObject(request);
  }

  public final int createInt(Object value, long longValue) {
    Object[] request;
    (request = this.bridgeLockObject19.getObjectArray())[1] = value;
    request[2] = new long[] {longValue};
    this.doomsDay.getObject(request);
    return (int) ((long[]) request[0])[0];
  }

  public final int getInt(long longValue) {
    Object[] request;
    (request = this.bridgeLockObject20.getObjectArray())[1] = new long[] {longValue};
    this.doomsDay.getObject(request);
    return (int) ((long[]) request[0])[0];
  }

  public final Object computeObject(Object value, long longValue) {
    Object[] request;
    (request = this.bridgeLockObject21.getObjectArray())[1] = value;
    request[2] = new long[] {longValue};
    return this.doomsDay.getObject(request);
  }

  public final Object createObject(Object value, long longValue, Object value2) {
    Object[] request;
    (request = this.bridgeLockObject22.getObjectArray())[1] = value;
    request[2] = new long[] {longValue};
    request[3] = value2;
    return this.doomsDay.getObject(request);
  }

  public final long readLong() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {191L};
    request[0] = longValues;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final void applyLong(long longValue) {
    Object[] request = new Object[4];
    long[] longValues = new long[] {197L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = new long[] {0L};
    request[3] = new long[] {0L};
    this.doomsDay.getObject(request);
  }

  public final Object getObject(long[] longs3) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {198L};
    request[0] = longValues;
    request[1] = longs3;
    request[2] = new Class[65536];
    Class[] types = (Class[]) this.doomsDay.getObject(request);
    int intValue = (int) longValues[0];
    return WindowsEnvironmentKeys.createObjectArray(types, intValue);
  }

  public final Object createObject(long longValue, long longValue2, long longValue3) {
    Object[] request = new Object[6];
    long[] longValues = new long[] {200L};
    request[0] = longValues;
    request[1] = this.bytes3;
    request[2] = new long[] {longValue};
    request[3] = new long[] {longValue2};
    request[4] = new long[] {longValue3};
    request[5] = DoomsDay.class;
    return this.doomsDay.getObject(request);
  }

  public final long buildLong() {
    Object[] request = new Object[1];
    long[] longValues = new long[] {201L};
    request[0] = longValues;
    this.doomsDay.getObject(request);
    return longValues[0];
  }

  public final int computeInt() {
    return WindowsEnvironmentKeys.isSupported() ? 16 : 1;
  }

  public final Object createObject(Object value, Object value2) {
    Object[] request = new Object[4];
    long[] longValues = new long[] {204L};
    request[0] = longValues;
    request[1] = DoomsDay.object3;
    request[2] = value;
    request[3] = value2;
    return this.doomsDay.getObject(request);
  }

  public final Object lookupObject(Object value) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {205L};
    request[0] = longValues;
    request[1] = DoomsDay.object3;
    request[2] = value;
    return this.doomsDay.getObject(request);
  }

  public final Object getObject2(Object value) {
    Object[] request = new Object[3];
    long[] longValues = new long[] {206L};
    request[0] = longValues;
    request[1] = DoomsDay.object3;
    request[2] = value;
    return this.doomsDay.getObject(request);
  }

  public final void setShutdownHookThread(ShutdownHookThread shutdownHookThread) {
    Object[] request = new Object[2];
    long[] longValues = new long[] {208L};
    request[0] = longValues;
    request[1] = shutdownHookThread;
    this.doomsDay.getObject(request);
  }

  public final Object createObject(ProtectedString text, Object classLoader) {
    if (this.doomsDay.address >= 10L) {
      Object[] request = new Object[3];
      long[] longValues = new long[] {221L};
      request[0] = longValues;
      request[1] = text.append('.', '/').computeByteArray();
      request[2] = classLoader;
      return this.doomsDay.getObject(request);
    } else {
      String text2 = text.readString().replace('/', '.');

      try {
        return this.getClass().getClassLoader().loadClass(text2);
      } catch (Throwable exception) {
        try {
          if (classLoader != null) {
            return ((ClassLoader) classLoader).loadClass(text2);
          }
        } catch (Throwable exception2) {
        }

        return null;
      }
    }
  }

  public final boolean isActive() {
    Object[] request = new Object[2];
    long[] longValues = new long[] {222L};
    request[0] = longValues;
    return (this.doomsDay.getObject(request) != null);
  }

  public final void tick() {
    this.onLong(0L);
  }

  public final void update() {
    this.onLong(1L);
  }

  private void onLong(long longValue) {
    Object[] request = new Object[5];
    long[] longValues = new long[] {225L};
    request[0] = longValues;
    request[1] = new long[] {longValue};
    request[2] = new long[] {RenderSystemSettings.isSupported() ? 1 : 0};
    request[3] = new long[] {Functions.GetMouseButton};
    request[4] = new long[] {Functions.GetKey};
    Object longs3;
    if ((longs3 = this.doomsDay.getObject(request)) != null) {
      long[] longs4 = (long[]) longs3;
      KeyboardDevice.applyNativeBridge(this, longs4[0], 0L);
      MouseDevice.applyNativeBridge(this, longs4[1], 0L);
    }
  }

  private static Object createObject(Object[] arguments, int argumentIndex, long longValue) {
    if (arguments[argumentIndex] == null) {
      return new long[] {longValue};
    } else {
      ((long[]) arguments[argumentIndex])[0] = longValue;
      return arguments[argumentIndex];
    }
  }

  private static Object createObject(Object[] arguments, int argumentIndex, double doubleValue) {
    if (arguments[argumentIndex] == null) {
      return new double[] {doubleValue};
    } else {
      ((double[]) arguments[argumentIndex])[0] = doubleValue;
      return arguments[argumentIndex];
    }
  }

  private static Object createObject(Object[] arguments, int argumentIndex, float floatValue) {
    if (arguments[argumentIndex] == null) {
      return new float[] {floatValue};
    } else {
      ((float[]) arguments[argumentIndex])[0] = floatValue;
      return arguments[argumentIndex];
    }
  }

  public static void applyObjectArray(Object[] arguments, long longValue) {
    arguments[1] = new long[] {longValue};
  }

  public void sleep(long longValue) {
    try {
      Thread.sleep(longValue);
    } catch (Exception exception) {
    }
  }
}

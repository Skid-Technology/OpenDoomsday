package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.util.io.BytecodeStreamReader;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.text.AsmSignaturePrinter;

public final class InstanceKlassReader extends VmStructAccessor {
  private static int index = 1;
  private static int count = 2;
  private static int size = 4;
  private static int length = 8;
  private static int capacity = 16;
  private static int offset = 128;
  private static int delay = 256;
  private static int ticks = 32;
  private static int color = 1024;
  private static int width = 512;
  private static long handle = 4L;
  private static long timestamp = 2L;
  private static long startTime = 12L;
  private static long lastTime = 8L;
  private static boolean enabled = (UnsafeMemory.getInt() >= 21);

  public InstanceKlassReader(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  private int readInt() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.size;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public static long readLong(long longValue, HotSpotVmStructs hotSpotVmStructs2) {
    long sum = longValue + hotSpotVmStructs2.constMethodStruct.index;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final int getInt() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.offset;
    return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
  }

  public final ClassDumpWriter getClassDumpWriter() {
    return this.readConstantPoolRecons().readClassDumpWriter(this.buildInt());
  }

  public final ClassDumpWriter readClassDumpWriter() {
    return this.readConstantPoolRecons().readClassDumpWriter(this.createInt());
  }

  public static int readInt(long longValue, HotSpotVmStructs hotSpotVmStructs2) {
    long sum = longValue + hotSpotVmStructs2.constMethodStruct.delay;
    return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
  }

  public static int getInt(long longValue, HotSpotVmStructs hotSpotVmStructs2) {
    long sum = longValue + hotSpotVmStructs2.constMethodStruct.ticks;
    return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
  }

  public final int buildInt() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.delay;
    return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
  }

  public final int createInt() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.ticks;
    return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
  }

  private int computeInt() {
    if (super.hotSpotVmStructs.constMethodStruct.capacity != 0) {
      long sum = super.address + super.hotSpotVmStructs.constMethodStruct.capacity;
      return HotSpotVmStructs.UNSAFE.getInt(sum);
    } else {
      long sum2 = super.address + super.hotSpotVmStructs.constMethodStruct.length;
      return HotSpotVmStructs.UNSAFE.getShort(sum2);
    }
  }

  public final short readShort() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.height;
    return HotSpotVmStructs.UNSAFE.getShort(sum);
  }

  public final short getShort() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.width;
    return HotSpotVmStructs.UNSAFE.getShort(sum);
  }

  public final boolean readBoolean() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.count;
    return (HotSpotVmStructs.UNSAFE.getAddress(sum) != 0L);
  }

  public final InnerClassesAttributeWriter readInnerClassesAttrib() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.count;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new InnerClassesAttributeWriter(super.hotSpotVmStructs, address2);
  }

  public final ConstantPoolReconstructor readConstantPoolRecons() {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.index;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new ConstantPoolReconstructor(super.hotSpotVmStructs, address2);
  }

  public final void setConstantPoolRecons(ConstantPoolReconstructor constantPoolRecons) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constMethodStruct.index, constantPoolRecons.address);
  }

  public final long getLong() {
    return super.address + super.hotSpotVmStructs.constMethodStruct.z;
  }

  public final byte[] readByteArray() {
    int count2;
    byte[] byteValues = new byte[count2 = this.getInt()];

    for (int byteValueIndex = 0; byteValueIndex < count2; byteValueIndex++) {
      long sum = super.address + super.hotSpotVmStructs.constMethodStruct.z + byteValueIndex;
      byteValues[byteValueIndex] = HotSpotVmStructs.UNSAFE.getByte(sum);
    }

    return byteValues;
  }

  private long readLong() {
    int count2 = 0;
    if (this.isActive3()) {
      count2 = 1;
    }

    if (this.isActive4()) {
      count2++;
    }

    if (this.isActive6()) {
      count2++;
    }

    if (this.isActive5()) {
      count2++;
    }

    int count3 = super.hotSpotVmStructs.count;
    return this.readInt() * count3 - count2 * count3 - 2;
  }

  public final InstanceKlassReader appendConstantPoolRecons(
      ConstantPoolReconstructor constantPoolReconstructor) {
    long longValue = super.hotSpotVmStructs.getLong(this.readInt() * super.hotSpotVmStructs.count);
    super.hotSpotVmStructs.writeLong(
        super.address, longValue, this.readInt() * super.hotSpotVmStructs.count);
    InstanceKlassReader instanceKlassReader =
        new InstanceKlassReader(super.hotSpotVmStructs, longValue);
    InnerClassesAttributeWriter innerClassesAttrib;
    if ((innerClassesAttrib = this.readInnerClassesAttrib()) != null) {
      InnerClassesAttributeWriter innerClassesAttributeWriter = innerClassesAttrib.append();
      long sum =
          instanceKlassReader.address
              + instanceKlassReader.hotSpotVmStructs.constMethodStruct.count;
      instanceKlassReader.hotSpotVmStructs.writeLong(sum, innerClassesAttributeWriter.address);
    }

    if (constantPoolReconstructor != null) {
      instanceKlassReader.setConstantPoolRecons(constantPoolReconstructor);
    } else {
      instanceKlassReader.setConstantPoolRecons(this.readConstantPoolRecons().append());
    }

    InnerClassesAttributeWriter innerClassesAttrib2;
    if ((innerClassesAttrib2 = this.getInnerClassesAttrib()) != null) {
      InnerClassesAttributeWriter innerClassesAttributeWriter2 = innerClassesAttrib2.append();
      if (instanceKlassReader.isActive3()) {
        instanceKlassReader.hotSpotVmStructs.writeLong(
            instanceKlassReader.address
                + instanceKlassReader.readInt() * instanceKlassReader.hotSpotVmStructs.count
                - 1 * instanceKlassReader.hotSpotVmStructs.count,
            innerClassesAttributeWriter2.address);
      }
    }

    InnerClassesAttributeWriter innerClassesAttrib3;
    if ((innerClassesAttrib3 = this.createInnerClassesAttrib()) != null) {
      InnerClassesAttributeWriter innerClassesAttributeWriter3 = innerClassesAttrib3.append();
      if (instanceKlassReader.isActive6()) {
        instanceKlassReader.hotSpotVmStructs.writeLong(
            instanceKlassReader.address
                + instanceKlassReader.readInt() * instanceKlassReader.hotSpotVmStructs.count
                - instanceKlassReader.getInt3() * instanceKlassReader.hotSpotVmStructs.count,
            innerClassesAttributeWriter3.address);
      }
    }

    InnerClassesAttributeWriter innerClassesAttrib4;
    if ((innerClassesAttrib4 = this.buildInnerClassesAttrib()) != null) {
      InnerClassesAttributeWriter innerClassesAttributeWriter4 = innerClassesAttrib4.append();
      if (instanceKlassReader.isActive4()) {
        instanceKlassReader.hotSpotVmStructs.writeLong(
            instanceKlassReader.address
                + instanceKlassReader.readInt() * instanceKlassReader.hotSpotVmStructs.count
                - instanceKlassReader.getInt2() * instanceKlassReader.hotSpotVmStructs.count,
            innerClassesAttributeWriter4.address);
      }
    }

    InnerClassesAttributeWriter innerClassesAttrib5;
    if ((innerClassesAttrib5 = this.computeInnerClassesAttrib()) != null) {
      InnerClassesAttributeWriter innerClassesAttributeWriter5 = innerClassesAttrib5.append();
      if (instanceKlassReader.isActive5()) {
        instanceKlassReader.hotSpotVmStructs.writeLong(
            instanceKlassReader.address
                + instanceKlassReader.readInt() * instanceKlassReader.hotSpotVmStructs.count
                - instanceKlassReader.getInt4() * instanceKlassReader.hotSpotVmStructs.count,
            innerClassesAttributeWriter5.address);
      }
    }

    return instanceKlassReader;
  }

  public static int createInt(byte[] bytes, int byteIndex) {
    return 0
        + ((bytes[byteIndex + 3] & 0xFF) << 24)
        + ((bytes[byteIndex + 2] & 0xFF) << 16)
        + ((bytes[byteIndex + 1] & 0xFF) << 8)
        + (bytes[byteIndex] & 0xFF);
  }

  public final KlassDescriptorCache[] readKlassDescriptorCacArray() {
    if (!this.isActive()) {
      return null;
    } else {
      int count2;
      KlassDescriptorCache[] klassDescriptorCacArray =
          new KlassDescriptorCache[count2 = this.readInt4()];
      long longValue = this.getLong4();
      long longValue2 = this.readInt4();
      long sum = longValue - longValue2 * startTime + super.address;

      for (int klassDescriptorCacheIndex = 0;
          klassDescriptorCacheIndex < count2;
          klassDescriptorCacheIndex++) {
        long sum2 = sum + klassDescriptorCacheIndex * 12;
        short shortValue = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + klassDescriptorCacheIndex * 12 + 2L;
        short shortValue2 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + klassDescriptorCacheIndex * 12 + 4L;
        short shortValue3 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + klassDescriptorCacheIndex * 12 + 6L;
        short shortValue4 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + klassDescriptorCacheIndex * 12 + 8L;
        short shortValue5 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + klassDescriptorCacheIndex * 12 + 10L;
        short shortValue6 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        klassDescriptorCacArray[klassDescriptorCacheIndex] =
            new KlassDescriptorCache(
                shortValue, shortValue2, shortValue3, shortValue4, shortValue5, shortValue6);
      }

      return klassDescriptorCacArray;
    }
  }

  public final void setBytecodeStreamReadArray(BytecodeStreamReader[] bytecodeStreamReadArray) {
    if (bytecodeStreamReadArray.length == this.readInt3()) {
      long sum = this.computeLong() + super.address;

      for (int bytecodeStreamReadIndex = 0;
          bytecodeStreamReadIndex < bytecodeStreamReadArray.length;
          bytecodeStreamReadIndex++) {
        super.hotSpotVmStructs.writeLong(
            sum + (bytecodeStreamReadIndex << 3),
            bytecodeStreamReadArray[bytecodeStreamReadIndex].port);
        super.hotSpotVmStructs.writeLong(
            sum + (bytecodeStreamReadIndex << 3) + 2L,
            bytecodeStreamReadArray[bytecodeStreamReadIndex].code);
        super.hotSpotVmStructs.writeLong(
            sum + (bytecodeStreamReadIndex << 3) + 4L,
            bytecodeStreamReadArray[bytecodeStreamReadIndex].flags);
        super.hotSpotVmStructs.writeLong(
            sum + (bytecodeStreamReadIndex << 3) + 6L,
            bytecodeStreamReadArray[bytecodeStreamReadIndex].offset);
      }
    }
  }

  public final BytecodeStreamReader[] readBytecodeStreamReadArray() {
    if (!this.isReady()) {
      return null;
    } else {
      BytecodeStreamReader[] bytecodeStreamReadArray = new BytecodeStreamReader[this.readInt3()];
      long sum = this.computeLong() + super.address;

      for (int bytecodeStreamReaderIndex = 0;
          bytecodeStreamReaderIndex < bytecodeStreamReadArray.length;
          bytecodeStreamReaderIndex++) {
        long sum2 = sum + (bytecodeStreamReaderIndex << 3);
        short shortValue = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + (bytecodeStreamReaderIndex << 3) + 2L;
        short shortValue2 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + (bytecodeStreamReaderIndex << 3) + 4L;
        short shortValue3 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        sum2 = sum + (bytecodeStreamReaderIndex << 3) + 6L;
        short shortValue4 = HotSpotVmStructs.UNSAFE.getShort(sum2);
        bytecodeStreamReadArray[bytecodeStreamReaderIndex] =
            new BytecodeStreamReader(shortValue, shortValue2, shortValue3, shortValue4);
      }

      return bytecodeStreamReadArray;
    }
  }

  public final short[] readShortArray() {
    if (!this.isSupported()) {
      return null;
    } else {
      short[] shortArray = new short[this.readInt5()];
      long sum = this.getLong6() + super.address;

      for (int shortValueIndex = 0; shortValueIndex < shortArray.length; shortValueIndex++) {
        long sum2 = sum + (shortValueIndex << 1);
        shortArray[shortValueIndex] = HotSpotVmStructs.UNSAFE.getShort(sum2);
      }

      return shortArray;
    }
  }

  private long buildLong() {
    long baseSize = super.hotSpotVmStructs.constMethodStruct.z + this.getInt();
    CodeAttributeWriter methods =
        this.readConstantPoolRecons().readAnnotationAttribut().readCodeAttributeWrite();
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.color;
    return baseSize
        + (MethodBodyReader.supportsLong(
                methods
                    .readMethodAttributeWri(HotSpotVmStructs.UNSAFE.getShort(sum) & '\uffff')
                    .buildInt())
            ? 2 * super.hotSpotVmStructs.count
            : 0);
  }

  public final boolean isActive() {
    return ((this.computeInt() & size) != 0);
  }

  public final boolean isValid() {
    return ((this.computeInt() & index) != 0);
  }

  public final boolean isReady() {
    return ((this.computeInt() & length) != 0);
  }

  public final boolean isSupported() {
    return ((this.computeInt() & count) != 0);
  }

  private boolean canRun() {
    return ((this.computeInt() & ticks) != 0);
  }

  private boolean isActive2() {
    return ((this.computeInt() & capacity) != 0);
  }

  private boolean isActive3() {
    return ((this.computeInt() & offset) != 0);
  }

  private boolean isActive4() {
    return ((this.computeInt() & delay) != 0);
  }

  private boolean isActive5() {
    return ((this.computeInt() & color) != 0);
  }

  private boolean isActive6() {
    return ((this.computeInt() & width) != 0);
  }

  private long createLong() {
    if (this.isSupported()) {
      return this.getLong6() - 2L;
    } else if (this.canRun()) {
      return this.getLong3() - 2L;
    } else {
      return this.isActive2() ? this.readLong() - 2L : this.readLong();
    }
  }

  private long computeLong() {
    long longValue = this.createLong();
    long longValue2 = this.readInt3();
    return longValue - longValue2 * lastTime;
  }

  private long getLong2() {
    return this.isActive2() ? this.readLong() - 2L : this.readLong();
  }

  private int readInt2() {
    if (this.canRun()) {
      long sum = super.address + this.getLong2();
      return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
    } else {
      return 0;
    }
  }

  private int readInt3() {
    if (this.isReady()) {
      long sum = super.address + this.createLong();
      return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
    } else {
      return 0;
    }
  }

  private int readInt4() {
    if (this.isActive()) {
      long sum = super.address + this.getLong4();
      return HotSpotVmStructs.UNSAFE.getShort(sum) & 65535;
    } else {
      return 0;
    }
  }

  private long getLong3() {
    long longValue = this.getLong2();
    long longValue2 = this.readInt2();
    return longValue - longValue2 * handle;
  }

  private long getLong4() {
    if (this.isReady()) {
      return this.computeLong() - 2L;
    } else if (this.isSupported()) {
      return this.getLong6() - 2L;
    } else if (this.canRun()) {
      return this.getLong3() - 2L;
    } else {
      return this.isActive2() ? this.readLong() - 2L : this.readLong();
    }
  }

  private long getLong5() {
    if (this.canRun()) {
      return this.getLong3() - 2L;
    } else {
      return this.isActive2() ? this.readLong() - 2L : this.readLong();
    }
  }

  private int readInt5() {
    if (this.isSupported()) {
      long sum = super.address + this.getLong5();
      return HotSpotVmStructs.UNSAFE.getShort(sum);
    } else {
      return 0;
    }
  }

  private long getLong6() {
    long longValue = this.getLong5();
    long longValue2 = this.readInt5();
    return longValue - longValue2 * timestamp;
  }

  private int getInt2() {
    byte byteValue = 1;
    if (this.isActive3()) {
      byteValue = 2;
    }

    return byteValue;
  }

  private int getInt3() {
    int intValue = 1;
    if (this.isActive4()) {
      intValue = 1 + this.getInt2();
    }

    return intValue;
  }

  private int getInt4() {
    int intValue = 1;
    if (this.isActive6()) {
      intValue = 1 + this.getInt3();
    }

    return intValue;
  }

  public final InnerClassesAttributeWriter getInnerClassesAttrib() {
    if (!this.isActive3()) {
      return null;
    } else {
      long difference =
          super.address
              + this.readInt() * super.hotSpotVmStructs.count
              - 1 * super.hotSpotVmStructs.count;
      long address2 = HotSpotVmStructs.UNSAFE.getAddress(difference);
      return new InnerClassesAttributeWriter(super.hotSpotVmStructs, address2);
    }
  }

  public final InnerClassesAttributeWriter buildInnerClassesAttrib() {
    if (!this.isActive4()) {
      return null;
    } else {
      long difference =
          super.address
              + this.readInt() * super.hotSpotVmStructs.count
              - this.getInt2() * super.hotSpotVmStructs.count;
      long address2 = HotSpotVmStructs.UNSAFE.getAddress(difference);
      return new InnerClassesAttributeWriter(super.hotSpotVmStructs, address2);
    }
  }

  public final InnerClassesAttributeWriter createInnerClassesAttrib() {
    if (!this.isActive6()) {
      return null;
    } else {
      long difference =
          super.address
              + this.readInt() * super.hotSpotVmStructs.count
              - this.getInt3() * super.hotSpotVmStructs.count;
      long address2 = HotSpotVmStructs.UNSAFE.getAddress(difference);
      return new InnerClassesAttributeWriter(super.hotSpotVmStructs, address2);
    }
  }

  public final InnerClassesAttributeWriter computeInnerClassesAttrib() {
    if (!this.isActive5()) {
      return null;
    } else {
      long difference =
          super.address
              + this.readInt() * super.hotSpotVmStructs.count
              - this.getInt4() * super.hotSpotVmStructs.count;
      long address2 = HotSpotVmStructs.UNSAFE.getAddress(difference);
      return new InnerClassesAttributeWriter(super.hotSpotVmStructs, address2);
    }
  }

  public final void setByteArray(byte[] byteArray) {
    long sum = super.address + super.hotSpotVmStructs.constMethodStruct.z;

    for (int byteIndex = 0; byteIndex < byteArray.length; byteIndex++) {
      super.hotSpotVmStructs.writeLong(sum + byteIndex, byteArray[byteIndex]);
    }
  }

  public final ClassDumpWriter buildClassDumpWriter() {
    if (!this.isActive2()) {
      return null;
    } else {
      long sum = super.address + this.readLong();
      return this.readConstantPoolRecons()
          .readClassDumpWriter(HotSpotVmStructs.UNSAFE.getShort(sum));
    }
  }

  public final AsmSignaturePrinter[] readAsmSignaturePrinteArray() {
    if (enabled) {
      long longValue = this.buildLong();
      long sum = super.address + longValue;
      int length2 = 0;
      if (this.isValid()) {
        FrameLocalMap frameLocalMap = new FrameLocalMap(super.hotSpotVmStructs, sum);

        while (frameLocalMap.isActive()) {
          length2++;
        }
      }

      int count2 = length2;
      FrameLocalMap frameLocalMap2 = new FrameLocalMap(super.hotSpotVmStructs, sum);
      AsmSignaturePrinter[] asmSignaturePrinteArray = new AsmSignaturePrinter[length2];

      for (int asmSignaturePrinterIndex = 0;
          asmSignaturePrinterIndex < count2;
          asmSignaturePrinterIndex++) {
        frameLocalMap2.isActive();
        asmSignaturePrinteArray[asmSignaturePrinterIndex] =
            new AsmSignaturePrinter(frameLocalMap2.getCount(), frameLocalMap2.getSize());
      }

      return asmSignaturePrinteArray;
    } else {
      InstanceKlassReader instanceKlassReader = this;
      long longValue2 = this.buildLong();
      byte[] byteValues =
          new byte[(int) (this.readInt() * super.hotSpotVmStructs.count - longValue2)];

      for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
        long sum2 = instanceKlassReader.address + longValue2 + byteValueIndex;
        byteValues[byteValueIndex] = HotSpotVmStructs.UNSAFE.getByte(sum2);
      }

      int length3 = 0;
      if (this.isValid()) {
        LocalVarSlot localVarSlot = new LocalVarSlot(byteValues);

        while (localVarSlot.isActive()) {
          length3++;
        }
      }

      int count3 = length3;
      LocalVarSlot localVarSlot2 = new LocalVarSlot(byteValues);
      AsmSignaturePrinter[] asmSignaturePrinteArray2 = new AsmSignaturePrinter[length3];

      for (int asmSignaturePrinterIndex2 = 0;
          asmSignaturePrinterIndex2 < count3;
          asmSignaturePrinterIndex2++) {
        localVarSlot2.isActive();
        asmSignaturePrinteArray2[asmSignaturePrinterIndex2] =
            new AsmSignaturePrinter(localVarSlot2.getCount(), localVarSlot2.getSize());
      }

      return asmSignaturePrinteArray2;
    }
  }

  public final long readLong2() {
    if (super.hotSpotVmStructs.constMethodStruct.y != 0) {
      long sum = super.address + super.hotSpotVmStructs.constMethodStruct.y;
      return HotSpotVmStructs.UNSAFE.getAddress(sum);
    } else {
      return 0L;
    }
  }
}

package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.mapping.MethodMappingResolver;

public final class MethodAttributeWriter extends VmStructAccessor {
  private Boolean booleanRef;
  private Boolean booleanRef2;
  private Boolean booleanRef3;

  public MethodAttributeWriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  private void setInt(int intValue) {
    intValue = this.buildInt() | intValue;
    this.setInt2(intValue);
  }

  private void applyInt(int intValue) {
    intValue = this.buildInt() & ~intValue;
    this.setInt2(intValue);
  }

  private void onInt(int intValue) {
    intValue = this.readInt() & ~intValue;
    this.updateInt(intValue);
  }

  private void writeInt(int intValue) {
    intValue = this.readInt() | intValue;
    this.updateInt(intValue);
  }

  private int readInt() {
    if (super.hotSpotVmStructs.methodStruct.mode == 1) {
      long sum = super.address + super.hotSpotVmStructs.methodStruct.size;
      return HotSpotVmStructs.UNSAFE.getByte(sum) & 65535;
    } else if (super.hotSpotVmStructs.methodStruct.mode == 2) {
      long sum2 = super.address + super.hotSpotVmStructs.methodStruct.size;
      return HotSpotVmStructs.UNSAFE.getShort(sum2) & 65535;
    } else if (super.hotSpotVmStructs.methodStruct.mode == 4) {
      long sum3 = super.address + super.hotSpotVmStructs.methodStruct.size;
      return HotSpotVmStructs.UNSAFE.getInt(sum3);
    } else {
      return 0;
    }
  }

  private void updateInt(int byteValue) {
    if (super.hotSpotVmStructs.methodStruct.mode == 1) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.methodStruct.size, (byte) byteValue);
    } else if (super.hotSpotVmStructs.methodStruct.mode == 2) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.methodStruct.size, (short) byteValue);
    } else {
      if (super.hotSpotVmStructs.methodStruct.mode == 4) {
        super.hotSpotVmStructs.writeLong(
            super.address + super.hotSpotVmStructs.methodStruct.size, byteValue);
      }
    }
  }

  public final void execute() {
    if (!((this.readInt() & super.hotSpotVmStructs.methodStruct.y)
        == super.hotSpotVmStructs.methodStruct.y)) {
      this.updateInt((short) (this.readInt() ^ super.hotSpotVmStructs.methodStruct.y));
    }
  }

  public final void readValue(int shortValue) {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.index;
    long address2;
    if ((address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) != 0L) {
      super.hotSpotVmStructs.writeLong(
          address2 + super.hotSpotVmStructs.constMethodStruct.color, (short) shortValue);
    }
  }

  public final int getInt() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.index;
    long address2;
    if ((address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L) {
      return -1;
    } else {
      sum = address2 + super.hotSpotVmStructs.constMethodStruct.color;
      return HotSpotVmStructs.UNSAFE.getShort(sum);
    }
  }

  public final InstanceKlassReader readInstanceKlassReade() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.index;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new InstanceKlassReader(super.hotSpotVmStructs, address2);
  }

  public final int buildInt() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.height;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  private void setInt2(int int2) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.methodStruct.height, int2);
  }

  public final int createInt() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.width;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final void setInt3(int int3) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.methodStruct.width, int3);
  }

  private long readLong() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.index;
    long address2;
    if ((address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L) {
      return 0L;
    } else {
      long longValue;
      if ((longValue = InstanceKlassReader.readLong(address2, super.hotSpotVmStructs)) == 0L) {
        return 0L;
      } else {
        int intValue;
        return (intValue = InstanceKlassReader.readInt(address2, super.hotSpotVmStructs)) == 0
            ? 0L
            : ConstantPoolReconstructor.readLong(longValue, intValue, super.hotSpotVmStructs);
      }
    }
  }

  public final String getString() {
    long longValue;
    return (longValue = this.readLong()) == 0L
        ? null
        : ClassDumpWriter.readString(longValue, super.hotSpotVmStructs);
  }

  public final byte[] getByteArray() {
    long longValue;
    return (longValue = this.readLong()) == 0L
        ? null
        : ClassDumpWriter.readByteArray(longValue, super.hotSpotVmStructs);
  }

  public final MethodMappingResolver getMethodMappingResol() {
    InstanceKlassReader instanceKlassReade = this.readInstanceKlassReade();
    return new MethodMappingResolver(
        instanceKlassReade.getClassDumpWriter().toString(),
        instanceKlassReade.readClassDumpWriter().toString());
  }

  private long getLong() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.index;
    long address2;
    if ((address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L) {
      return 0L;
    } else {
      long longValue;
      if ((longValue = InstanceKlassReader.readLong(address2, super.hotSpotVmStructs)) == 0L) {
        return 0L;
      } else {
        int intValue;
        return (intValue = InstanceKlassReader.getInt(address2, super.hotSpotVmStructs)) == 0
            ? 0L
            : ConstantPoolReconstructor.readLong(longValue, intValue, super.hotSpotVmStructs);
      }
    }
  }

  public final String readString() {
    long longValue;
    return (longValue = this.getLong()) == 0L
        ? null
        : ClassDumpWriter.readString(longValue, super.hotSpotVmStructs);
  }

  public final byte[] readByteArray() {
    long longValue;
    return (longValue = this.getLong()) == 0L
        ? null
        : ClassDumpWriter.readByteArray(longValue, super.hotSpotVmStructs);
  }

  private ExceptionTableWriter readExceptionTableWrit() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.ticks;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new ExceptionTableWriter(address2, super.hotSpotVmStructs);
  }

  public final LineNumberTableWriter getLineNumberTableWri() {
    long longValue;
    return (longValue = this.buildLong()) != 0L
        ? new LineNumberTableWriter(super.hotSpotVmStructs, longValue)
        : null;
  }

  public final long buildLong() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.delay;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final long createLong() {
    if (super.hotSpotVmStructs.methodStruct.color != 0) {
      long sum = super.address + super.hotSpotVmStructs.methodStruct.color;
      return HotSpotVmStructs.UNSAFE.getAddress(sum);
    } else {
      return super.hotSpotVmStructs.constMethodStruct.y != 0
          ? this.readInstanceKlassReade().readLong2()
          : 0L;
    }
  }

  public final void update() {
    if (this.booleanRef == null) {
      this.booleanRef =
          super.hotSpotVmStructs.methodStruct.mode == 4
              ? (this.readInt() & 512) != 0
              : (this.buildInt() & 67108864L) != 0L;
      this.booleanRef2 =
          super.hotSpotVmStructs.methodStruct.mode == 4
              ? (this.readInt() & 256) != 0
              : (this.buildInt() & 33554432L) != 0L;
      this.booleanRef3 =
          super.hotSpotVmStructs.methodStruct.mode == 4
              ? (this.readInt() & 1024) != 0
              : (this.buildInt() & 134217728L) != 0L;
    }

    if (super.hotSpotVmStructs.methodStruct.mode == 4) {
      this.writeInt(512);
    } else {
      this.setInt(67108864);
    }

    if (super.hotSpotVmStructs.methodStruct.mode == 4) {
      this.writeInt(256);
    } else {
      this.setInt(33554432);
    }

    if (super.hotSpotVmStructs.methodStruct.mode == 4) {
      this.writeInt(1024);
    } else {
      this.setInt(134217728);
    }

    ExceptionTableWriter exceptionTableWrit;
    if ((exceptionTableWrit = this.readExceptionTableWrit()) != null) {
      exceptionTableWrit.setInt(0);
      exceptionTableWrit.applyInt(0);
    }
  }

  public final void tick() {
    if (super.hotSpotVmStructs.methodStruct.mode == 4) {
      this.onInt(512);
    } else {
      this.applyInt(67108864);
    }

    if (super.hotSpotVmStructs.methodStruct.mode == 4) {
      this.onInt(256);
    } else {
      this.applyInt(33554432);
    }

    if (super.hotSpotVmStructs.methodStruct.mode == 4) {
      this.onInt(1024);
    } else {
      this.applyInt(134217728);
    }

    ExceptionTableWriter exceptionTableWrit;
    if ((exceptionTableWrit = this.readExceptionTableWrit()) != null) {
      exceptionTableWrit.setInt(1);
      exceptionTableWrit.applyInt(1);
    }
  }

  public final long computeLong() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.capacity;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final int computeInt() {
    long sum = super.address + super.hotSpotVmStructs.methodStruct.z;
    return HotSpotVmStructs.UNSAFE.getShort(sum);
  }

  public final MethodAttributeWriter appendConstantPoolRecons(
      ConstantPoolReconstructor constantPoolReconstructor) {
    long longValue = super.hotSpotVmStructs.getLong(super.hotSpotVmStructs.methodStruct.x);
    super.hotSpotVmStructs.writeLong(
        super.address, longValue, super.hotSpotVmStructs.methodStruct.x);
    MethodAttributeWriter methodAttributeWriter =
        new MethodAttributeWriter(super.hotSpotVmStructs, longValue);
    long address2 =
        this.readInstanceKlassReade().appendConstantPoolRecons(constantPoolReconstructor).address;
    methodAttributeWriter.hotSpotVmStructs.writeLong(
        methodAttributeWriter.address + methodAttributeWriter.hotSpotVmStructs.methodStruct.index,
        address2);
    return methodAttributeWriter;
  }

  @Override
  public final boolean equals(Object other) {
    if (this == other) {
      return true;
    } else if (other == null || !(other instanceof MethodAttributeWriter)) {
      return false;
    } else {
      return (super.address == ((MethodAttributeWriter) other).address);
    }
  }
}

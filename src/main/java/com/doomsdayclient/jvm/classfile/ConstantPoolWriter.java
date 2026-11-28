package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class ConstantPoolWriter extends VmStructAccessor {
  public ConstantPoolWriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final int readInt() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheStruct.index;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final int getInt() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheStruct.capacity;
    long address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    return HotSpotVmStructs.UNSAFE.getInt(address2);
  }

  public final ConstantPoolPatcher readConstantPoolPatche(int intValue) {
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheStruct.capacity;
    long address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    return new ConstantPoolPatcher(
        super.hotSpotVmStructs,
        address2 + 8L + intValue * super.hotSpotVmStructs.resolvedIndyEntryStruct.delay);
  }

  public final MethodBytecodeRewriter getMethodBytecodeRewr(int intValue) {
    long sum =
        super.address
            + super.hotSpotVmStructs.constantPoolCacheStruct.offset
            + intValue * super.hotSpotVmStructs.constantPoolCacheEntryStru.capacity;
    return new MethodBytecodeRewriter(super.hotSpotVmStructs, sum);
  }

  public final MethodBytecodeRewriter findMethodBytecodeRewr(int intValue) {
    int count = this.readInt();

    for (int index = 0; index < count; index++) {
      if (this.readInt(index) == intValue) {
        return this.getMethodBytecodeRewr(index);
      }
    }

    return null;
  }

  public final ConstantPoolPatcher createConstantPoolPatche(int intValue, long longValue) {
    int count = this.getInt();
    ConstantPoolPatcher constantPoolPatche = null;

    for (int index = 0; index < count; index++) {
      ConstantPoolPatcher constantPoolPatche2;
      if ((constantPoolPatche2 = this.readConstantPoolPatche(index)).getInt() == intValue) {
        constantPoolPatche = constantPoolPatche2;
        if (constantPoolPatche2.readInt() == longValue) {
          break;
        }
      }
    }

    return constantPoolPatche;
  }

  public final MethodBytecodeRewriter createMethodBytecodeRewr(int intValue, long longValue) {
    int count = this.readInt();
    int intValue2 = -1;

    for (int index = 0; index < count; index++) {
      if (this.readInt(index) == intValue) {
        intValue2 = index;
        if (this.readLong(index) == longValue) {
          break;
        }
      }
    }

    return intValue2 >= 0 ? this.getMethodBytecodeRewr(intValue2) : null;
  }

  public final int readInt(int intValue) {
    long sum =
        super.address
            + super.hotSpotVmStructs.constantPoolCacheStruct.offset
            + intValue * super.hotSpotVmStructs.constantPoolCacheEntryStru.capacity;
    long sum2 = sum + super.hotSpotVmStructs.constantPoolCacheEntryStru.index;
    return (int) (HotSpotVmStructs.UNSAFE.getAddress(sum2) & 65535L);
  }

  public final long readLong(int intValue) {
    long sum =
        super.address
            + super.hotSpotVmStructs.constantPoolCacheStruct.offset
            + intValue * super.hotSpotVmStructs.constantPoolCacheEntryStru.capacity;
    long sum2 = sum + super.hotSpotVmStructs.constantPoolCacheEntryStru.size;
    return HotSpotVmStructs.UNSAFE.getAddress(sum2);
  }

  public final void applyInt(int intValue, MethodBytecodeRewriter methodBytecodeRewriter) {
    long sum =
        super.address
            + super.hotSpotVmStructs.constantPoolCacheStruct.offset
            + intValue * super.hotSpotVmStructs.constantPoolCacheEntryStru.capacity;
    super.hotSpotVmStructs.writeLong(
        methodBytecodeRewriter.address,
        sum,
        super.hotSpotVmStructs.constantPoolCacheEntryStru.capacity);
  }

  public final void setConstantPoolRecons(ConstantPoolReconstructor constantPoolRecons) {
    long address2 = constantPoolRecons.address;
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constantPoolCacheStruct.count, address2);
  }

  public final void setLong(long longValue) {
    if (super.hotSpotVmStructs.constantPoolCacheStruct.size != 0) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.constantPoolCacheStruct.size, longValue);
    }
  }

  public final long readLong() {
    if (super.hotSpotVmStructs.constantPoolCacheStruct.size != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolCacheStruct.size;
      return HotSpotVmStructs.UNSAFE.getAddress(sum);
    } else {
      return 0L;
    }
  }

  public final Object[] getObjectArray() {
    if (super.hotSpotVmStructs.constantPoolCacheStruct.size != 0) {
      long longValue;
      return (longValue = this.readLong()) == 0L
          ? null
          : (Object[]) super.hotSpotVmStructs.getObject(longValue);
    } else {
      return null;
    }
  }

  public final void setFieldAttributeWrit(FieldAttributeWriter fieldAttributeWrit) {
    if (super.hotSpotVmStructs.constantPoolCacheStruct.size != 0) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.constantPoolCacheStruct.length,
          fieldAttributeWrit.address);
    }
  }

  public final FieldAttributeWriter readFieldAttributeWrit() {
    if (super.hotSpotVmStructs.constantPoolCacheStruct.size != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolCacheStruct.length;
      long address2;
      return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
          ? null
          : new FieldAttributeWriter(super.hotSpotVmStructs, address2);
    } else {
      return null;
    }
  }

  public final ConstantPoolWriter readConstantPoolWriter() {
    long longValue =
        super.hotSpotVmStructs.getLong(
            super.hotSpotVmStructs.constantPoolCacheStruct.offset
                + this.readInt() * super.hotSpotVmStructs.constantPoolCacheEntryStru.capacity);
    super.hotSpotVmStructs.writeLong(
        super.address,
        longValue,
        super.hotSpotVmStructs.constantPoolCacheStruct.offset
            + this.readInt() * super.hotSpotVmStructs.constantPoolCacheEntryStru.capacity);
    ConstantPoolWriter constantPoolWriter =
        new ConstantPoolWriter(super.hotSpotVmStructs, longValue);
    FieldAttributeWriter fieldAttributeWrit;
    if (super.hotSpotVmStructs.constantPoolCacheStruct.length != 0
        && (fieldAttributeWrit = this.readFieldAttributeWrit()) != null) {
      fieldAttributeWrit = fieldAttributeWrit.append();
      constantPoolWriter.setFieldAttributeWrit(fieldAttributeWrit);
    }

    if (super.hotSpotVmStructs.constantPoolCacheStruct.capacity != 0) {
      int sum = 8 + this.getInt() * super.hotSpotVmStructs.resolvedIndyEntryStruct.delay;
      long longValue2 = super.hotSpotVmStructs.getLong(sum);
      long sum2 = super.address + super.hotSpotVmStructs.constantPoolCacheStruct.capacity;
      super.hotSpotVmStructs.writeLong(HotSpotVmStructs.UNSAFE.getAddress(sum2), longValue2, sum);
      constantPoolWriter.hotSpotVmStructs.writeLong(
          constantPoolWriter.address
              + constantPoolWriter.hotSpotVmStructs.constantPoolCacheStruct.capacity,
          longValue2);
    }

    return constantPoolWriter;
  }

  public final int buildInt() {
    int intValue = this.readInt();
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheStruct.count;
    ConstantPoolReconstructor constantPoolReconstructor;
    long address2;
    if (!(constantPoolReconstructor =
            (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
                ? null
                : new ConstantPoolReconstructor(super.hotSpotVmStructs, address2))
        .supportsInt(this.readInt(intValue - 1))) {
      return -1;
    } else {
      for (int index = intValue + -2; index >= 0; index += -1) {
        if (!constantPoolReconstructor.supportsInt(this.readInt(index))) {
          return index + 1;
        }
      }

      return -1;
    }
  }
}

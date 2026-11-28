package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class MethodBytecodeRewriter extends VmStructAccessor {
  public MethodBytecodeRewriter(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final long readLong() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.index;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final long getLong() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.count;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final long buildLong() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.size;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final long createLong() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.length;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final boolean isActive() {
    return (!((byte) (this.readLong() >> 16 & 255L) == 0
        && (byte) (this.readLong() >> 24 & 255L) == 0));
  }

  public final void setLong(long longValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.index, longValue);
  }

  public final void applyLong(long longValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.count, longValue);
  }

  public final long computeLong() {
    return super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.count;
  }

  public final long getLong2() {
    return super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.size;
  }

  public final void onLong(long longValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.size, longValue);
  }

  public final void writeLong(long longValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.length, longValue);
  }

  public final void setInt(int intValue) {
    long longValue = this.readLong() & -65536L | intValue;
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constantPoolCacheEntryStru.index, longValue);
  }

  public final int getInt() {
    return (int) (this.readLong() & 65535L);
  }
}

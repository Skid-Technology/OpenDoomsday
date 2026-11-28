package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class FrameAttributeParser extends AttributeSlotReader {
  public FrameAttributeParser(HotSpotVmStructs hotSpotVmStructs2, long longValue) {
    this(hotSpotVmStructs2, longValue, (byte) 0);
  }

  public FrameAttributeParser(HotSpotVmStructs hotSpotVmStructs2, long longValue, byte byteValue) {
    super(hotSpotVmStructs2, longValue);
  }

  public final byte getByte() {
    short byteValue = (short) super.hotSpotVmStructs.readInt(super.address + super.index);
    super.index++;
    return (byte) byteValue;
  }

  public final int getInt() {
    return AttributeSlotReader.getInt(this.readInt());
  }

  public final int readInt() {
    return (int)
        createLong(
            this,
            super.index,
            (reader, offset) -> ((FrameAttributeParser) reader).getShort(offset),
            (reader, offset) -> ((AttributeSlotReader) reader).setIndex(offset));
  }

  private short getShort(int intValue) {
    return (short) super.hotSpotVmStructs.readInt(super.address + intValue);
  }
}

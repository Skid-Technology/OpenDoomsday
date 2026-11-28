package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;

public class AttributeSlotReader {
  public long address;
  public int index;
  public HotSpotVmStructs hotSpotVmStructs;

  public AttributeSlotReader(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    this.address = address2;
    this.index = 0;
    this.hotSpotVmStructs = hotSpotVmStructs2;
  }

  public void setIndex(int index2) {
    this.index = index2;
  }

  public static int getInt(int intValue) {
    return intValue >>> 1 ^ -(intValue & 1);
  }

  public static long createLong(
      FrameAttributeParser frameAttributeParser,
      int intValue,
      SlotValueConsumer slotValueConsumer,
      SlotArrayConsumer slotArrayConsumer) {
    int total;
    if ((total = slotValueConsumer.getByte(frameAttributeParser, intValue) - 1) < 191) {
      slotArrayConsumer.setPosition(frameAttributeParser, intValue + 1);
      return Integer.toUnsignedLong(total);
    } else {
      byte shift = 6;

      int count;
      short shortValue;
      for (count = 1;
          (shortValue = slotValueConsumer.getByte(frameAttributeParser, intValue + count)) > 0;
          count++) {
        total += shortValue - 1 << shift;
        if (shortValue < 192 || count == 4) {
          slotArrayConsumer.setPosition(frameAttributeParser, intValue + count + 1);
          return Integer.toUnsignedLong(total);
        }

        shift += 6;
      }

      slotArrayConsumer.setPosition(frameAttributeParser, intValue + count);
      return Integer.toUnsignedLong(total);
    }
  }
}

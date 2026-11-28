package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ByteBufferWriter;
import java.util.HashMap;
import java.util.Map;

public class ConstantPoolReconstructor extends VmStructAccessor {
  public Map map = new HashMap();
  public Map map2 = new HashMap();
  public short port;
  public short code;
  private short flags;
  private short offset;
  public short length;
  private short index;
  public short count;
  public short port2;
  public short port3;
  public short port4;
  public short port5;
  public short port6;
  public short port7;
  public short port8;

  public ConstantPoolReconstructor(HotSpotVmStructs hotSpotVmStructs2, long address2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  private long getLong(int longValue) {
    return super.address
        + super.hotSpotVmStructs.constantPoolStruct.z
        + (long) longValue * super.hotSpotVmStructs.count;
  }

  private InnerClassesAttributeWriter readInnerClassesAttrib() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.index;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new InnerClassesAttributeWriter(super.hotSpotVmStructs, address2);
  }

  public final FieldAttributeWriter readFieldAttributeWrit() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.length;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new FieldAttributeWriter(super.hotSpotVmStructs, address2);
  }

  public final FieldAttributeWriter getFieldAttributeWrit() {
    if (super.hotSpotVmStructs.constantPoolStruct.offset == 0) {
      ConstantPoolWriter constantPoolWriter;
      return (constantPoolWriter = this.readConstantPoolWriter()) == null
          ? null
          : constantPoolWriter.readFieldAttributeWrit();
    } else {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.offset;
      long address2;
      return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
          ? null
          : new FieldAttributeWriter(super.hotSpotVmStructs, address2);
    }
  }

  public final boolean matchesInt(int intValue) {
    return (this.readByte(intValue) == 1);
  }

  public final long readLong() {
    if (super.hotSpotVmStructs.constantPoolStruct.capacity != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.capacity;
      return HotSpotVmStructs.UNSAFE.getAddress(sum);
    } else {
      ConstantPoolWriter constantPoolWriter;
      return (constantPoolWriter = this.readConstantPoolWriter()) == null
          ? 0L
          : constantPoolWriter.readLong();
    }
  }

  public final void setLong(long longValue) {
    if (super.hotSpotVmStructs.constantPoolStruct.capacity != 0) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.constantPoolStruct.capacity, longValue);
    } else {
      ConstantPoolWriter constantPoolWriter;
      if ((constantPoolWriter = this.readConstantPoolWriter()) != null) {
        constantPoolWriter.setLong(longValue);
      }
    }
  }

  public final Object[] getObjectArray() {
    if (super.hotSpotVmStructs.constantPoolStruct.capacity != 0) {
      long longValue;
      return (longValue = this.readLong()) == 0L
          ? null
          : (Object[]) super.hotSpotVmStructs.getObject(longValue);
    } else {
      ConstantPoolWriter constantPoolWriter;
      return (constantPoolWriter = this.readConstantPoolWriter()) == null
          ? null
          : constantPoolWriter.getObjectArray();
    }
  }

  public final boolean supportsInt(int intValue) {
    byte byteValue;
    return (!((byteValue = this.readByte(intValue)) != 18 && byteValue != 17));
  }

  public final boolean containsInt(int intValue) {
    byte byteValue;
    return (!((byteValue = this.readByte(intValue)) != 9 && byteValue != 10 && byteValue != 11));
  }

  public final void readValue(int intValue, byte byteValue) {
    long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.index;
    long address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    super.hotSpotVmStructs.writeLong(
        address2 + super.hotSpotVmStructs.byteArrayStruct.count + intValue, byteValue);
  }

  public final byte readByte(int intValue) {
    long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.index;
    long address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    sum = address2 + super.hotSpotVmStructs.byteArrayStruct.count + intValue;
    return HotSpotVmStructs.UNSAFE.getByte(sum);
  }

  public final void applyInt(int intValue, long longValue) {
    long longValue2 = this.getLong(intValue);
    super.hotSpotVmStructs.writeLong(longValue2, longValue);
  }

  public final long readLong(int intValue) {
    long longValue = this.getLong(intValue);
    return HotSpotVmStructs.UNSAFE.getAddress(longValue);
  }

  public static long readLong(long longValue, int longValue2, HotSpotVmStructs hotSpotVmStructs2) {
    long sum =
        longValue
            + hotSpotVmStructs2.constantPoolStruct.z
            + (long) longValue2 * hotSpotVmStructs2.count;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final ClassDumpWriter readClassDumpWriter(int intValue) {
    long longValue = this.getLong(intValue);
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(longValue)) == 0L
        ? null
        : new ClassDumpWriter(address2, super.hotSpotVmStructs);
  }

  public final String getString(int intValue) {
    ClassDumpWriter classDumpWriter;
    return (classDumpWriter = this.readClassDumpWriter(intValue)) != null
        ? classDumpWriter.toString()
        : null;
  }

  private int readInt(int intValue) {
    long longValue = this.getLong(intValue);
    return HotSpotVmStructs.UNSAFE.getInt(longValue);
  }

  private long findLong(int intValue) {
    long longValue = this.getLong(intValue);
    return HotSpotVmStructs.UNSAFE.getAddress(longValue);
  }

  public final ConstantPoolStringHelper getConstantPoolString(int intValue) {
    if (!this.containsInt(intValue)) {
      return null;
    } else {
      int intValue2;
      int intValue3 = (intValue2 = (int) this.findLong(intValue)) & 65535;
      intValue2 = intValue2 >> 16 & 65535;
      ClassDumpWriter classDumpWriter = this.getClassDumpWriter(intValue3);
      int intValue4;
      int intValue5 = (intValue4 = (int) this.findLong(intValue2)) & 65535;
      intValue2 = intValue4 >> 16 & 65535;
      byte byteValue = this.readByte(intValue);
      String text = classDumpWriter.toString();
      String text2 = this.getString(intValue5);
      String text3 = this.getString(intValue2);
      return new ConstantPoolStringHelper(byteValue, text, text2, text3);
    }
  }

  public final boolean checkInt(int intValue) {
    byte byteValue;
    return (!((byteValue = this.readByte(intValue)) != 7 && byteValue != 100 && byteValue != 103));
  }

  public final ClassDumpWriter getClassDumpWriter(int intValue) {
    if (!this.checkInt(intValue)) {
      return null;
    } else if (super.hotSpotVmStructs.constantPoolStruct.delay != 0) {
      int intValue2 = this.readInt(intValue) >> 16 & 65535;
      return this.readClassDumpWriter(intValue2);
    } else {
      long longValue;
      return ((longValue = this.findLong(intValue)) & 1L) == 0L
          ? new ClassFileReconstructor(longValue, super.hotSpotVmStructs).readClassDumpWriter()
          : new ClassDumpWriter(longValue ^ 1L, super.hotSpotVmStructs);
    }
  }

  public final boolean isActive() {
    return (super.hotSpotVmStructs.resolvedIndyEntryStruct != null);
  }

  public final int readInt() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.ticks;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final void setInt(int intValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.constantPoolStruct.ticks, intValue);
  }

  public final ConstantPoolWriter readConstantPoolWriter() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.count;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new ConstantPoolWriter(super.hotSpotVmStructs, address2);
  }

  public final AnnotationAttributeWriter readAnnotationAttribut() {
    long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.size;
    long address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    return new AnnotationAttributeWriter(address2, super.hotSpotVmStructs);
  }

  public final void setAnnotationAttribut(AnnotationAttributeWriter annotationAttribut) {
    AnnotationAttributeWriter annotationAttribut2 = this.readAnnotationAttribut();
    if (annotationAttribut == null) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.constantPoolStruct.size, 0L);
    } else {
      if (annotationAttribut2.address == annotationAttribut.address) {
        return;
      }

      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.constantPoolStruct.size,
          annotationAttribut.address);
    }

    BootstrapMethodsWriter bootstrapMethodsWr;
    if (super.hotSpotVmStructs.constantPoolStruct.delay != 0
        && (bootstrapMethodsWr = this.readBootstrapMethodsWr()) != null) {
      for (int index2 = 0; index2 < bootstrapMethodsWr.readInt(); index2++) {
        ClassFileReconstructor classFileReconstru;
        if ((classFileReconstru = bootstrapMethodsWr.readClassFileReconstru(index2)) != null
            && classFileReconstru.address == annotationAttribut2.address) {
          bootstrapMethodsWr.applyInt(index2, annotationAttribut);
        }
      }
    }

    int count2 = this.readInt();

    for (int index3 = 0; index3 < count2; index3++) {
      byte byteValue;
      if ((byteValue = this.readByte(index3)) == 7) {
        if (this.readLong(index3) == annotationAttribut2.address) {
          this.applyInt(index3, annotationAttribut.address);
        }
      } else if (byteValue == 100) {
        if ((this.readLong(index3) ^ 1L) == annotationAttribut2.readClassDumpWriter().address) {
          this.applyInt(index3, annotationAttribut.readClassDumpWriter().address ^ 1L);
        }
      } else if (byteValue == 1
          && this.readLong(index3) == annotationAttribut2.readClassDumpWriter().address) {
        this.applyInt(index3, annotationAttribut.readClassDumpWriter().address);
      }
    }
  }

  private BootstrapMethodsWriter readBootstrapMethodsWr() {
    if (super.hotSpotVmStructs.constantPoolStruct.delay != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.delay;
      long address2;
      return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
          ? null
          : new BootstrapMethodsWriter(super.hotSpotVmStructs, address2);
    } else {
      return null;
    }
  }

  public final short readShort() {
    if (super.hotSpotVmStructs.constantPoolStruct.color != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.color;
      return HotSpotVmStructs.UNSAFE.getShort(sum);
    } else {
      return 0;
    }
  }

  public final short getShort() {
    if (super.hotSpotVmStructs.constantPoolStruct.width != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.width;
      return HotSpotVmStructs.UNSAFE.getShort(sum);
    } else {
      return 0;
    }
  }

  private int createInt(FieldAttributeWriter fieldAttributeWriter, int intValue) {
    short shortValue = (short) fieldAttributeWriter.readInt(intValue << 1);
    short shortValue2 = (short) fieldAttributeWriter.readInt((intValue << 1) + 1);
    return shortValue2 << 16 | shortValue & 65535;
  }

  public final int getInt() {
    FieldAttributeWriter fieldAttributeWrit = this.readFieldAttributeWrit();
    int intValue = 0;
    if (fieldAttributeWrit != null) {
      intValue = this.createInt(fieldAttributeWrit, 0) / 2;
    }

    return intValue;
  }

  public final short buildShort() {
    if (super.hotSpotVmStructs.constantPoolStruct.x != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.x;
      return HotSpotVmStructs.UNSAFE.getShort(sum);
    } else {
      return 0;
    }
  }

  public final short createShort() {
    if (super.hotSpotVmStructs.constantPoolStruct.height != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.height;
      return HotSpotVmStructs.UNSAFE.getShort(sum);
    } else {
      return 0;
    }
  }

  public final void readValue(ByteBufferWriter byteBufferWriter) {
    ConstantPoolReconstructor constantPoolReconstructor = this;
    InnerClassesAttributeWriter innerClassesAttrib;
    long count2 = (innerClassesAttrib = this.readInnerClassesAttrib()).readInt();
    this.map2.clear();

    for (int index2 = 1; index2 < count2; index2++) {
      byte byteValue;
      if ((byteValue = innerClassesAttrib.readByte(index2)) == 1) {
        String text = constantPoolReconstructor.readClassDumpWriter(index2).toString();
        if (StringTable.STR_SOURCEFILE.checkString(text)) {
          constantPoolReconstructor.port = (short) index2;
        } else if (StringTable.STR_INNERCLASSES.checkString(text)) {
          constantPoolReconstructor.code = (short) index2;
        } else if (StringTable.STR_NESTHOST.checkString(text)) {
          constantPoolReconstructor.flags = (short) index2;
        } else if (StringTable.STR_NESTMEMBERS.checkString(text)) {
          constantPoolReconstructor.offset = (short) index2;
        } else if (StringTable.STR_BOOTSTRAPMETHODS.checkString(text)) {
          constantPoolReconstructor.port8 = (short) index2;
        } else if (StringTable.STR_CONSTANTVALUE.checkString(text)) {
          constantPoolReconstructor.count = (short) index2;
        } else if (StringTable.STR_SYNTHETIC.checkString(text)) {
          constantPoolReconstructor.length = (short) index2;
        } else if (StringTable.protectedString14.checkString(text)) {
          constantPoolReconstructor.index = (short) index2;
        } else if (StringTable.STR_CODE.checkString(text)) {
          constantPoolReconstructor.port2 = (short) index2;
        } else if (StringTable.STR_EXCEPTIONS.checkString(text)) {
          constantPoolReconstructor.port3 = (short) index2;
        } else if (StringTable.STR_STACKMAPTABLE.checkString(text)) {
          constantPoolReconstructor.port4 = (short) index2;
        } else if (StringTable.STR_LINENUMBERTABLE.checkString(text)) {
          constantPoolReconstructor.port5 = (short) index2;
        } else if (StringTable.STR_LOCALVARIABLETABLE.checkString(text)) {
          constantPoolReconstructor.port6 = (short) index2;
        } else if (StringTable.STR_SIGNATURE.checkString(text)) {
          constantPoolReconstructor.port7 = (short) index2;
        }

        constantPoolReconstructor.map2.put(text, (short) index2);
      } else if (byteValue == 5 || byteValue == 6) {
        index2++;
      } else if (byteValue == 7 || byteValue == 100 || byteValue == 103) {
        String text2 = constantPoolReconstructor.getClassDumpWriter(index2).toString();
        constantPoolReconstructor.map.put(text2, (short) index2);
      }
    }

    int port22;
    InnerClassesAttributeWriter innerClassesAttrib2;
    int count3 = port22 = (innerClassesAttrib2 = this.readInnerClassesAttrib()).readInt();
    if (this.port2 == 0) {
      count3++;
    }

    byteBufferWriter.writeInt((short) count3);
    int shortValue = -1;

    for (int index3 = 1; index3 < port22; index3++) {
      byte byteValue2;
      switch (byteValue2 = innerClassesAttrib2.readByte(index3)) {
        case 1:
          shortValue = index3;
          byteBufferWriter.applyInt(byteValue2);
          ClassDumpWriter classDumpWriter = this.readClassDumpWriter(index3);
          byteBufferWriter.writeInt((short) classDumpWriter.readInt());
          byteBufferWriter.setByteArray(classDumpWriter.getByteArray());
          break;
        case 3:
          byteBufferWriter.applyInt(byteValue2);
          byteBufferWriter.updateInt(this.readInt(index3));
          break;
        case 4:
          byteBufferWriter.applyInt(byteValue2);
          long longValue = this.getLong(index3);
          byteBufferWriter.setFloat(HotSpotVmStructs.UNSAFE.getFloat(longValue));
          break;
        case 5:
          byteBufferWriter.applyInt(byteValue2);
          long longValue2 = this.getLong(index3);
          long longValue3 = HotSpotVmStructs.UNSAFE.getLong(longValue2);
          index3++;
          byteBufferWriter.setLong(longValue3);
          break;
        case 6:
          byteBufferWriter.applyInt(byteValue2);
          long longValue4 = this.getLong(index3);
          byteBufferWriter.setDouble(HotSpotVmStructs.UNSAFE.getDouble(longValue4));
          index3++;
          break;
        case 7:
        case 100:
        case 103:
          byteBufferWriter.applyInt(7);
          String text3 = this.getClassDumpWriter(index3).toString();
          Short shortValue2 = (Short) this.map2.get(text3);
          byteBufferWriter.writeInt(shortValue2);
          break;
        case 8:
          byteBufferWriter.applyInt(byteValue2);
          String text4;
          Short utf8Index2;
          if ((text4 = this.getString(index3)) != null) {
            utf8Index2 = (Short) this.map2.get(text4);
          } else {
            if (shortValue == -1) {
              int intValue = (innerClassesAttrib = this.readInnerClassesAttrib()).readInt();

              short utf8Index = 0;
              for (int index = 1; index < intValue; index++) {
                if (innerClassesAttrib.readByte(index) == 1) {
                  utf8Index = (short) index;
                  break;
                }
              }
              utf8Index2 = utf8Index;
            } else {
              utf8Index2 = (short) shortValue;
            }

            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_FAILED_STRING_AT)
                    .appendInt(index3)
                    .appendChar('>')
                    .appendInt(utf8Index2));
          }

          byteBufferWriter.writeInt(utf8Index2);
          break;
        case 9:
        case 10:
        case 11:
          byteBufferWriter.applyInt(byteValue2);
          int intValue2;
          short shortValue3 = (short) (intValue2 = this.readInt(index3));
          short shortValue4 = (short) (intValue2 >> 16);
          byteBufferWriter.writeInt(shortValue3);
          byteBufferWriter.writeInt(shortValue4);
          break;
        case 12:
          byteBufferWriter.applyInt(byteValue2);
          int intValue3;
          short shortValue5 = (short) (intValue3 = this.readInt(index3));
          short shortValue6 = (short) (intValue3 >> 16);
          byteBufferWriter.writeInt(shortValue5);
          byteBufferWriter.writeInt(shortValue6);
          break;
        case 15:
          byteBufferWriter.applyInt(byteValue2);
          int intValue4;
          byte byteValue3 = (byte) ((intValue4 = this.readInt(index3)) & 65535);
          short shortValue7 = (short) (intValue4 >> 16);
          byteBufferWriter.applyInt(byteValue3);
          byteBufferWriter.writeInt(shortValue7);
          break;
        case 16:
          byteBufferWriter.applyInt(byteValue2);
          short shortValue8 = (short) this.readInt(index3);
          byteBufferWriter.writeInt(shortValue8);
          break;
        case 17:
          byteBufferWriter.applyInt(byteValue2);
          int intValue5;
          short shortValue9 = (short) (intValue5 = this.readInt(index3));
          short shortValue10 = (short) (intValue5 >> 16);
          byteBufferWriter.writeInt(shortValue9);
          byteBufferWriter.writeInt(shortValue10);
          break;
        case 18:
          byteBufferWriter.applyInt(byteValue2);
          int intValue6;
          short shortValue11 = (short) (intValue6 = this.readInt(index3));
          short shortValue12 = (short) (intValue6 >> 16);
          byteBufferWriter.writeInt(shortValue11);
          byteBufferWriter.writeInt(shortValue12);
          break;
        default:
          throw new ClientRuntimeException(
              new ProtectedStringBuilder(StringTable.STR_UNKNOWN_TAG).appendInt(byteValue2));
      }
    }

    if (count3 != port22 && this.port2 == 0) {
      this.port2 = (short) port22;
      byteBufferWriter.applyInt(1);
      byteBufferWriter.writeInt(4);
      byteBufferWriter.setByteArray("Code".getBytes());
      this.map2.put("Code", this.port2);
    }
  }

  public final int getInt(int intValue) {
    FieldAttributeWriter fieldAttributeWrit = this.readFieldAttributeWrit();
    intValue = this.createInt(fieldAttributeWrit, intValue);
    return fieldAttributeWrit.readInt(intValue + 1);
  }

  public final short[] getShortArray(int intValue) {
    FieldAttributeWriter fieldAttributeWrit;
    if ((fieldAttributeWrit = this.readFieldAttributeWrit()) == null) {
      return null;
    } else {
      int intValue2;
      int sum = (intValue2 = this.createInt(fieldAttributeWrit, intValue)) + 2;
      int intValue3 = fieldAttributeWrit.readInt(intValue2 + 1);
      short[] shortArray = new short[sum + intValue3 - intValue2];

      for (int shortValueIndex = 0; shortValueIndex < shortArray.length; shortValueIndex++) {
        shortArray[shortValueIndex] =
            (short) fieldAttributeWrit.readInt(intValue2 + shortValueIndex);
      }

      return shortArray;
    }
  }

  public final ConstantPoolReconstructor append() {
    long longValue =
        super.hotSpotVmStructs.getLong(
            super.hotSpotVmStructs.constantPoolStruct.z
                + this.readInt() * super.hotSpotVmStructs.count);
    super.hotSpotVmStructs.writeLong(
        super.address,
        longValue,
        super.hotSpotVmStructs.constantPoolStruct.z
            + this.readInt() * super.hotSpotVmStructs.count);
    InnerClassesAttributeWriter innerClassesAttributeWriter =
        this.readInnerClassesAttrib().append();
    ConstantPoolReconstructor constantPoolReconstructor;
    ConstantPoolReconstructor constantPoolReconstructor2;
    (constantPoolReconstructor =
            constantPoolReconstructor2 =
                new ConstantPoolReconstructor(super.hotSpotVmStructs, longValue))
        .hotSpotVmStructs.writeLong(
            constantPoolReconstructor.address
                + constantPoolReconstructor.hotSpotVmStructs.constantPoolStruct.index,
            innerClassesAttributeWriter.address);
    FieldAttributeWriter fieldAttributeWrit;
    if ((fieldAttributeWrit = this.readFieldAttributeWrit()) != null) {
      FieldAttributeWriter fieldAttributeWriter = fieldAttributeWrit.append();
      constantPoolReconstructor2.hotSpotVmStructs.writeLong(
          constantPoolReconstructor2.address
              + constantPoolReconstructor2.hotSpotVmStructs.constantPoolStruct.length,
          fieldAttributeWriter.address);
    }

    FieldAttributeWriter fieldAttributeWrit2;
    if (super.hotSpotVmStructs.constantPoolStruct.offset != 0
        && (fieldAttributeWrit2 = this.getFieldAttributeWrit()) != null) {
      FieldAttributeWriter fieldAttributeWriter2 = fieldAttributeWrit2.append();
      if (constantPoolReconstructor2.hotSpotVmStructs.constantPoolStruct.offset != 0) {
        constantPoolReconstructor2.hotSpotVmStructs.writeLong(
            constantPoolReconstructor2.address
                + constantPoolReconstructor2.hotSpotVmStructs.constantPoolStruct.offset,
            fieldAttributeWriter2.address);
      } else {
        ConstantPoolWriter constantPoolWriter;
        if ((constantPoolWriter = constantPoolReconstructor2.readConstantPoolWriter()) != null) {
          constantPoolWriter.setFieldAttributeWrit(fieldAttributeWriter2);
        }
      }
    }

    BootstrapMethodsWriter bootstrapMethodsWr;
    if (super.hotSpotVmStructs.constantPoolStruct.delay != 0
        && (bootstrapMethodsWr = this.readBootstrapMethodsWr()) != null) {
      BootstrapMethodsWriter bootstrapMethodsWriter = bootstrapMethodsWr.append();
      if (constantPoolReconstructor2.hotSpotVmStructs.constantPoolStruct.delay != 0) {
        constantPoolReconstructor2.hotSpotVmStructs.writeLong(
            constantPoolReconstructor2.address
                + constantPoolReconstructor2.hotSpotVmStructs.constantPoolStruct.delay,
            bootstrapMethodsWriter.address);
      }
    }

    ConstantPoolWriter constantPoolWriter2;
    if ((constantPoolWriter2 = this.readConstantPoolWriter()) != null) {
      ConstantPoolWriter constantPoolWriter3;
      (constantPoolWriter3 = constantPoolWriter2.readConstantPoolWriter())
          .setConstantPoolRecons(constantPoolReconstructor2);
      long address2 = constantPoolWriter3.address;
      constantPoolReconstructor2.hotSpotVmStructs.writeLong(
          constantPoolReconstructor2.address
              + constantPoolReconstructor2.hotSpotVmStructs.constantPoolStruct.count,
          address2);
    }

    return constantPoolReconstructor2;
  }

  public final void applyLong(long longValue) {
    if (super.hotSpotVmStructs.constantPoolStruct.y != 0) {
      super.hotSpotVmStructs.writeLong(
          super.address + super.hotSpotVmStructs.constantPoolStruct.y, longValue);
    }
  }

  public final long getLong() {
    if (super.hotSpotVmStructs.constantPoolStruct.y != 0) {
      long sum = super.address + super.hotSpotVmStructs.constantPoolStruct.y;
      return HotSpotVmStructs.UNSAFE.getAddress(sum);
    } else {
      return 0L;
    }
  }
}

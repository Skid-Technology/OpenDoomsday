package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.VmStringTable;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.io.BytecodeStreamReader;
import com.doomsdayclient.util.text.AsmSignaturePrinter;

public class AnnotationAttributeWriter extends ClassFileReconstructor {
  public static int index = 0;
  public static int count = 1;
  public static int size = 2;
  public static int length = 4;
  private int capacity = 6;
  private int offset = 4;
  private int delay = 5;
  private int ticks = 2;
  private int color = 3;
  private int width = 1;
  private int height = 0;
  private int x = 1;
  private int y = 2;
  private int z = 3;
  private int keyCode = -1;
  private int button = -1;
  private ClassFileBuffer[] classFileBuffers;

  public AnnotationAttributeWriter(Class type, HotSpotVmStructs hotSpotVmStructs2) {
    super(type, hotSpotVmStructs2);
  }

  public AnnotationAttributeWriter(long longValue, HotSpotVmStructs hotSpotVmStructs2) {
    super(longValue, hotSpotVmStructs2);
  }

  public final InnerClassesAttributeWriter readInnerClassesAttrib() {
    if (super.hotSpotVmStructs.instanceKlassFieldsStruct.color != 0) {
      long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.color;
      long address2;
      return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
          ? null
          : new InnerClassesAttributeWriter(super.hotSpotVmStructs, address2);
    } else {
      return null;
    }
  }

  private void update() {
    FrameAttributeParser frameAttributeParser =
        new FrameAttributeParser(
            super.hotSpotVmStructs, this.readInnerClassesAttrib().address + 4L);
    this.keyCode = frameAttributeParser.readInt();
    this.button = this.keyCode + frameAttributeParser.readInt();
  }

  public final int getInt() {
    if (super.hotSpotVmStructs.instanceKlassFieldsStruct.color != 0) {
      if (this.keyCode == -1) {
        this.update();
      }

      return this.keyCode;
    } else {
      long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.delay;
      return HotSpotVmStructs.UNSAFE.getShort(sum);
    }
  }

  public final void readValue() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.index;
    short shortValue =
        (short)
            (HotSpotVmStructs.UNSAFE.getShort(sum)
                & ~super.hotSpotVmStructs.instanceKlassFieldsStruct.count);
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.index, shortValue);
  }

  public final long readLong() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.flags;
    return HotSpotVmStructs.UNSAFE.getAddress(sum);
  }

  public final long getLong() {
    return super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.level;
  }

  public final CodeAttributeWriter readCodeAttributeWrite() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.length;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new CodeAttributeWriter(super.hotSpotVmStructs, address2);
  }

  public final BootstrapMethodsWriter readBootstrapMethodsWr() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.width;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new BootstrapMethodsWriter(super.hotSpotVmStructs, address2);
  }

  public final ConstantPoolReconstructor readConstantPoolRecons() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.capacity;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new ConstantPoolReconstructor(super.hotSpotVmStructs, address2);
  }

  public final void setLong(long longValue) {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.capacity, longValue);
  }

  public final int buildInt() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.button;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final int createInt() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.slot;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final MethodAttributeWriter getMethodAttributeWri(
      MethodMappingResolver methodMappingResolver) {
    String string2 = methodMappingResolver.string2;
    String string = methodMappingResolver.string;
    ConstantPoolReconstructor constantPoolRecons = this.readConstantPoolRecons();
    CodeAttributeWriter codeAttributeWrite;
    if ((codeAttributeWrite = this.readCodeAttributeWrite()) == null) {
      return null;
    } else {
      int count2 = codeAttributeWrite.readInt();

      for (int index2 = 0; index2 < count2; index2++) {
        MethodAttributeWriter methodAttributeWri;
        InstanceKlassReader instanceKlassReade;
        int intValue =
            (instanceKlassReade =
                    (methodAttributeWri = codeAttributeWrite.readMethodAttributeWri(index2))
                        .readInstanceKlassReade())
                .buildInt();
        int intValue2 = instanceKlassReade.createInt();
        if (constantPoolRecons.getString(intValue).equals(string)
            && constantPoolRecons.getString(intValue2).equals(string2)) {
          return methodAttributeWri;
        }
      }

      return null;
    }
  }

  private FieldAttributeWriter readFieldAttributeWrit() {
    if (super.hotSpotVmStructs.instanceKlassFieldsStruct.ticks == 0) {
      return null;
    } else {
      long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.ticks;
      long address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
      return new FieldAttributeWriter(super.hotSpotVmStructs, address2);
    }
  }

  private ClassFileBuffer getClassFileBuffer(int classFileBufferIndex) {
    synchronized (this) {
      if (this.classFileBuffers == null) {
        this.classFileBuffers = ClassFileBuffer.getClassFileBufferArray(this);
      }
    }

    return this.classFileBuffers[classFileBufferIndex];
  }

  public final short getShort(int intValue) {
    return super.hotSpotVmStructs.instanceKlassFieldsStruct.ticks == 0
        ? (short) this.getClassFileBuffer(intValue).getLong()
        : (short) this.readFieldAttributeWrit().readInt(intValue * this.capacity + this.height);
  }

  public final short findShort(int intValue) {
    return super.hotSpotVmStructs.instanceKlassFieldsStruct.ticks == 0
        ? (short) this.getClassFileBuffer(intValue).classFileHeaderWriter.index
        : (short) this.readFieldAttributeWrit().readInt(intValue * this.capacity + this.x);
  }

  public final short fromInt(int intValue) {
    return super.hotSpotVmStructs.instanceKlassFieldsStruct.ticks == 0
        ? (short) this.getClassFileBuffer(intValue).classFileHeaderWriter.count
        : (short) this.readFieldAttributeWrit().readInt(intValue * this.capacity + this.y);
  }

  @Override
  public final AnnotationAttributeWriter getAnnotationAttribut() {
    return this;
  }

  public final MethodResetAction readMethodResetAction() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.depth;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new MethodResetAction(super.hotSpotVmStructs, address2);
  }

  public final AnnotationAttributeWriter readAnnotationAttribut() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.step;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new AnnotationAttributeWriter(address2, super.hotSpotVmStructs);
  }

  public final void execute() {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.depth, 0L);
  }

  public final void tick() {
    super.hotSpotVmStructs.writeLong(
        super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.depth, 0L);
  }

  private boolean matchesShort(
      short shortValue, ConstantPoolReconstructor constantPoolReconstructor) {
    return (((shortValue & 4096L) != 0L) && constantPoolReconstructor.length != 0);
  }

  private void applyByteBufferWriter(
      ByteBufferWriter byteBufferWriter, ConstantPoolReconstructor constantPoolReconstructor) {
    byteBufferWriter.writeInt(constantPoolReconstructor.length);
    byteBufferWriter.updateInt(0);
  }

  private void applyString(
      String text,
      InnerClassesAttributeWriter innerClassesAttributeWriter,
      ByteBufferWriter byteBufferWriter,
      ConstantPoolReconstructor constantPoolReconstructor) {
    int count2 = innerClassesAttributeWriter.readInt();
    Short shortValue = (Short) constantPoolReconstructor.map2.get(text);
    byteBufferWriter.writeInt(shortValue);
    byteBufferWriter.updateInt(count2);

    for (int index2 = 0; index2 < count2; index2++) {
      byteBufferWriter.onInt(innerClassesAttributeWriter.readByte(index2));
    }
  }

  public final byte[] readByteArray() {
    ByteBufferWriter byteBufferWriter;
    (byteBufferWriter = new ByteBufferWriter()).updateInt(-889275714);
    short classFileVersion;
    if (super.hotSpotVmStructs.instanceKlassFieldsStruct.height != 0) {
      long sum = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.height;
      classFileVersion = HotSpotVmStructs.UNSAFE.getShort(sum);
    } else {
      classFileVersion = this.readConstantPoolRecons().readShort();
    }

    byteBufferWriter.writeInt(classFileVersion);
    if (super.hotSpotVmStructs.instanceKlassFieldsStruct.x != 0) {
      long sum2 = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.x;
      classFileVersion = HotSpotVmStructs.UNSAFE.getShort(sum2);
    } else {
      classFileVersion = this.readConstantPoolRecons().getShort();
    }

    byteBufferWriter.writeInt(classFileVersion);
    ConstantPoolReconstructor constantPoolRecons;
    (constantPoolRecons = this.readConstantPoolRecons()).readValue(byteBufferWriter);
    int shortValue = (int) (this.readInt() & 30257L);
    byteBufferWriter.writeInt((short) shortValue);
    String text = this.readClassDumpWriter().toString();
    Short shortValue2 = (Short) constantPoolRecons.map.get(text);
    byteBufferWriter.writeInt(shortValue2);
    ClassFileReconstructor classFileReconstru;
    if ((classFileReconstru = this.readClassFileReconstru()) != null) {
      String text2 = classFileReconstru.readClassDumpWriter().toString();
      Short shortValue3 = (Short) constantPoolRecons.map.get(text2);
      byteBufferWriter.writeInt(shortValue3);
    } else {
      byteBufferWriter.writeInt(0);
    }

    ConstantPoolReconstructor constantPoolReconstructor = constantPoolRecons;
    ByteBufferWriter byteBufferWriter2 = byteBufferWriter;
    BootstrapMethodsWriter bootstrapMethodsWr;
    int count2 = (bootstrapMethodsWr = this.readBootstrapMethodsWr()).readInt();
    byteBufferWriter.writeInt((short) count2);

    for (int index2 = 0; index2 < count2; index2++) {
      ClassFileReconstructor classFileReconstru2 =
          bootstrapMethodsWr.readClassFileReconstru(index2);
      Short shortValue4 =
          (Short)
              constantPoolReconstructor.map.get(
                  classFileReconstru2.readClassDumpWriter().toString());
      byteBufferWriter2.writeInt(shortValue4);
    }

    ConstantPoolReconstructor constantPoolReconstructor2 = constantPoolRecons;
    byteBufferWriter2 = byteBufferWriter;
    AnnotationAttributeWriter annotationAttributeWriter = this;
    int count3 = this.getInt();
    byteBufferWriter.writeInt((short) count3);

    for (int index3 = 0; index3 < count3; index3++) {
      int shortValue5 = annotationAttributeWriter.getShort(index3);
      int count4 = annotationAttributeWriter.findShort(index3);
      short shortValue6 = annotationAttributeWriter.fromInt(index3);
      byteBufferWriter2.writeInt(shortValue5 & 20703);
      byteBufferWriter2.writeInt(count4);
      byteBufferWriter2.writeInt(shortValue6);
      short count5 = 0;
      boolean flag;
      if (flag =
          annotationAttributeWriter.matchesShort((short) shortValue5, constantPoolReconstructor2)) {
        count5 = 1;
      }

      short shortValue7;
      if ((shortValue7 =
              annotationAttributeWriter.hotSpotVmStructs.instanceKlassFieldsStruct.ticks == 0
                  ? (short)
                      annotationAttributeWriter.getClassFileBuffer(index3)
                          .classFileHeaderWriter
                          .offset
                  : (short)
                      annotationAttributeWriter
                          .readFieldAttributeWrit()
                          .readInt(
                              index3 * annotationAttributeWriter.capacity
                                  + annotationAttributeWriter.z))
          != 0) {
        count5++;
      }

      shortValue5 = index3;
      AnnotationAttributeWriter annotationAttributeWriter2 = annotationAttributeWriter;
      int delay2;
      if (annotationAttributeWriter.hotSpotVmStructs.instanceKlassFieldsStruct.ticks == 0) {
        delay2 =
            (short)
                annotationAttributeWriter.getClassFileBuffer(index3).classFileHeaderWriter.delay;
      } else {
        {
          AnnotationAttributeWriter annotationAttributeWriter3 = annotationAttributeWriter;
          if (annotationAttributeWriter.hotSpotVmStructs.instanceKlassFieldsStruct.color != 0) {
            if (annotationAttributeWriter.button == -1) {
              annotationAttributeWriter.update();
            }

            delay2 = annotationAttributeWriter.button;
          } else {
            int total = annotationAttributeWriter.readFieldAttributeWrit().readInt();

            int count6;
            for (count6 = 0; count6 * annotationAttributeWriter3.capacity < total; count6++) {
              if (((annotationAttributeWriter3.getShort(count6) & 2048L) != 0L)) {
                total += -1;
              }
            }

            delay2 = count6;
          }

          count4 = delay2;
          int count7 = delay2 * annotationAttributeWriter.capacity;

          int signatureIndex = 0;
          for (int index4 = 0; index4 < count4; index4++) {
            short shortValue8 = annotationAttributeWriter2.getShort(index4);
            MethodBodyReader methodBodyReader = new MethodBodyReader(shortValue8);
            if (index4 == shortValue5) {
              signatureIndex =
                  methodBodyReader.isActive()
                      ? (short) annotationAttributeWriter2.readFieldAttributeWrit().readInt(count7)
                      : 0;
              break;
            }

            if (methodBodyReader.isActive()) {
              count7++;
            }
          }

          delay2 = signatureIndex;
        }
      }

      short shortValue9 = (short) delay2;
      if (delay2 != 0) {
        count5++;
      }

      byteBufferWriter2.writeInt(count5);
      if (flag) {
        annotationAttributeWriter.applyByteBufferWriter(
            byteBufferWriter2, constantPoolReconstructor2);
      }

      if (shortValue7 != 0) {
        byteBufferWriter2.writeInt(constantPoolReconstructor2.count);
        byteBufferWriter2.updateInt(2);
        byteBufferWriter2.writeInt(shortValue7);
      }

      if (shortValue9 != 0) {
        byteBufferWriter2.writeInt(constantPoolReconstructor2.port7);
        byteBufferWriter2.updateInt(2);
        byteBufferWriter2.writeInt(shortValue9);
      }
    }

    ConstantPoolReconstructor constantPoolReconstructor3 = constantPoolRecons;
    byteBufferWriter2 = byteBufferWriter;
    annotationAttributeWriter = this;
    CodeAttributeWriter codeAttributeWrite;
    int count8 = (codeAttributeWrite = this.readCodeAttributeWrite()).readInt();
    byteBufferWriter.writeInt((short) count8);

    for (int index5 = 0; index5 < count8; index5++) {
      MethodAttributeWriter methodAttributeWri = codeAttributeWrite.readMethodAttributeWri(index5);
      ByteBufferWriter byteBufferWriter3 = byteBufferWriter2;
      MethodAttributeWriter methodAttributeWriter = methodAttributeWri;
      long intValue = methodAttributeWriter.buildInt();
      InstanceKlassReader instanceKlassReade = methodAttributeWriter.readInstanceKlassReade();
      byteBufferWriter2.writeInt((short) (intValue & 7679L));
      byteBufferWriter2.writeInt((short) instanceKlassReade.buildInt());
      byteBufferWriter2.writeInt((short) instanceKlassReade.createInt());
      constantPoolReconstructor3.getString(instanceKlassReade.buildInt());
      constantPoolReconstructor3.getString(instanceKlassReade.createInt());
      boolean flag2 = MethodBodyReader.supportsLong(intValue);
      int intValue2 = (intValue & 1024L) != 0L ? 1 : 0;
      int count9 = 0;
      boolean flag3;
      if (flag3 =
          annotationAttributeWriter.matchesShort((short) intValue, constantPoolReconstructor3)) {
        count9 = 1;
      }

      boolean supported;
      if (supported = instanceKlassReade.isSupported()) {
        count9++;
      }

      if (flag2 = !flag2 && intValue2 == 0) {
        count9++;
      }

      if ((intValue2 = instanceKlassReade.buildClassDumpWriter() != null ? 1 : 0) != 0) {
        count9++;
      }

      InnerClassesAttributeWriter innerClassesAttrib;
      if ((innerClassesAttrib = instanceKlassReade.getInnerClassesAttrib()) != null) {
        count9++;
      }

      InnerClassesAttributeWriter innerClassesAttrib2;
      if ((innerClassesAttrib2 = instanceKlassReade.buildInnerClassesAttrib()) != null) {
        count9++;
      }

      InnerClassesAttributeWriter innerClassesAttrib3;
      if ((innerClassesAttrib3 = instanceKlassReade.createInnerClassesAttrib()) != null) {
        count9++;
      }

      InnerClassesAttributeWriter innerClassesAttrib4;
      if ((innerClassesAttrib4 = instanceKlassReade.computeInnerClassesAttrib()) != null) {
        count9++;
      }

      byteBufferWriter2.writeInt(count9);
      if (flag3) {
        annotationAttributeWriter.applyByteBufferWriter(
            byteBufferWriter2, constantPoolReconstructor3);
      }

      if (flag2) {
        byte[] bytes = instanceKlassReade.readByteArray();
        count9 = (short) 0;
        int codeAttributeLength = 8 + bytes.length + 2 + 2;
        boolean ready = instanceKlassReade.isReady();
        BytecodeStreamReader[] bytecodeStreamReadArray = null;
        int count10 = 0;
        if (ready) {
          count10 =
              (bytecodeStreamReadArray = instanceKlassReade.readBytecodeStreamReadArray()).length;
          codeAttributeLength += count10 << 3;
        }

        ready = instanceKlassReade.readBoolean();
        InnerClassesAttributeWriter innerClassesAttrib5 = null;
        int intValue3 = 0;
        if (ready) {
          intValue3 = (innerClassesAttrib5 = instanceKlassReade.readInnerClassesAttrib()).readInt();
          codeAttributeLength += intValue3 + 6;
          count9 = (short) 1;
        }

        boolean valid = instanceKlassReade.isValid();
        AsmSignaturePrinter[] asmSignaturePrinteArray = null;
        int intValue4 = 0;
        if (valid) {
          asmSignaturePrinteArray = instanceKlassReade.readAsmSignaturePrinteArray();
          intValue4 = 2 + (asmSignaturePrinteArray.length << 2);
          codeAttributeLength += intValue4 + 6;
          count9++;
        }

        boolean active = instanceKlassReade.isActive();
        KlassDescriptorCache[] klassDescriptorCacArray = null;
        int intValue5 = 0;
        if (active) {
          klassDescriptorCacArray = instanceKlassReade.readKlassDescriptorCacArray();
          intValue5 = 2 + klassDescriptorCacArray.length * 10;
          codeAttributeLength += intValue5 + 6;
          count9++;
        }

        new VmStringTable(constantPoolReconstructor3, bytes).execute();
        byteBufferWriter2.writeInt(constantPoolReconstructor3.port2);
        byteBufferWriter2.updateInt(codeAttributeLength);
        byteBufferWriter2.writeInt(instanceKlassReade.getShort());
        byteBufferWriter2.writeInt(instanceKlassReade.readShort());
        byteBufferWriter2.updateInt(bytes.length);
        byteBufferWriter2.setByteArray(bytes);
        byteBufferWriter2.writeInt((short) count10);
        if (count10 != 0) {
          for (int bytecodeStreamReadIndex = 0;
              bytecodeStreamReadIndex < count10;
              bytecodeStreamReadIndex++) {
            byteBufferWriter3.writeInt(bytecodeStreamReadArray[bytecodeStreamReadIndex].port);
            byteBufferWriter3.writeInt(bytecodeStreamReadArray[bytecodeStreamReadIndex].code);
            byteBufferWriter3.writeInt(bytecodeStreamReadArray[bytecodeStreamReadIndex].flags);
            byteBufferWriter3.writeInt(bytecodeStreamReadArray[bytecodeStreamReadIndex].offset);
          }
        }

        byteBufferWriter3.writeInt(count9);
        if (ready) {
          byteBufferWriter3.writeInt(constantPoolReconstructor3.port4);
          byteBufferWriter3.updateInt(intValue3);

          for (int index6 = 0; index6 < innerClassesAttrib5.readInt(); index6++) {
            byteBufferWriter3.onInt(innerClassesAttrib5.readByte(index6));
          }
        }

        if (valid) {
          byteBufferWriter3.writeInt(constantPoolReconstructor3.port5);
          byteBufferWriter3.updateInt(intValue4);
          byteBufferWriter3.writeInt((short) asmSignaturePrinteArray.length);

          for (int asmSignaturePrinteIndex = 0;
              asmSignaturePrinteIndex < asmSignaturePrinteArray.length;
              asmSignaturePrinteIndex++) {
            byteBufferWriter3.writeInt(asmSignaturePrinteArray[asmSignaturePrinteIndex].port);
            byteBufferWriter3.writeInt(asmSignaturePrinteArray[asmSignaturePrinteIndex].code);
          }
        }

        if (active) {
          byteBufferWriter3.writeInt(constantPoolReconstructor3.port6);
          byteBufferWriter3.updateInt(intValue5);
          byteBufferWriter3.writeInt((short) klassDescriptorCacArray.length);

          for (int klassDescriptorCacIndex = 0;
              klassDescriptorCacIndex < klassDescriptorCacArray.length;
              klassDescriptorCacIndex++) {
            byteBufferWriter3.writeInt(klassDescriptorCacArray[klassDescriptorCacIndex].port);
            byteBufferWriter3.writeInt(klassDescriptorCacArray[klassDescriptorCacIndex].code);
            byteBufferWriter3.writeInt(klassDescriptorCacArray[klassDescriptorCacIndex].flags);
            byteBufferWriter3.writeInt(klassDescriptorCacArray[klassDescriptorCacIndex].offset);
            byteBufferWriter3.writeInt(klassDescriptorCacArray[klassDescriptorCacIndex].index);
          }
        }
      }

      if (supported) {
        short[] shortArray = instanceKlassReade.readShortArray();
        byteBufferWriter3.writeInt(constantPoolReconstructor3.port3);
        count9 = 2 + (shortArray.length << 1);
        byteBufferWriter3.updateInt(count9);
        byteBufferWriter3.writeInt(shortArray.length);

        for (int shortIndex = 0; shortIndex < shortArray.length; shortIndex++) {
          short shortValue10 = shortArray[shortIndex];
          byteBufferWriter3.writeInt(shortValue10);
        }
      }

      if (intValue2 != 0) {
        byteBufferWriter3.writeInt(constantPoolReconstructor3.port7);
        byteBufferWriter3.updateInt(2);
        Short shortValue11 =
            (Short)
                constantPoolReconstructor3.map2.get(
                    instanceKlassReade.buildClassDumpWriter().toString());
        byteBufferWriter3.writeInt(shortValue11);
      }

      if (innerClassesAttrib4 != null) {
        annotationAttributeWriter.applyString(
            "AnnotationDefault",
            innerClassesAttrib4,
            byteBufferWriter3,
            constantPoolReconstructor3);
      }

      if (innerClassesAttrib != null) {
        annotationAttributeWriter.applyString(
            "RuntimeVisibleAnnotations",
            innerClassesAttrib,
            byteBufferWriter3,
            constantPoolReconstructor3);
      }

      if (innerClassesAttrib2 != null) {
        annotationAttributeWriter.applyString(
            "RuntimeVisibleParameterAnnotations",
            innerClassesAttrib2,
            byteBufferWriter3,
            constantPoolReconstructor3);
      }

      if (innerClassesAttrib3 != null) {
        annotationAttributeWriter.applyString(
            "RuntimeVisibleTypeAnnotations",
            innerClassesAttrib3,
            byteBufferWriter3,
            constantPoolReconstructor3);
      }
    }

    ConstantPoolReconstructor constantPoolReconstructor4 = constantPoolRecons;
    byteBufferWriter2 = byteBufferWriter;
    long shortValue12 = this.readInt();
    boolean flag4 = this.matchesShort((short) shortValue12, constantPoolRecons);
    int count11 = 0;
    if (flag4) {
      count11 = 1;
    }

    short shortValue13;
    if (super.hotSpotVmStructs.instanceKlassFieldsStruct.z != 0) {
      long sum3 = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.z;
      shortValue13 = HotSpotVmStructs.UNSAFE.getShort(sum3);
    } else {
      shortValue13 = this.readConstantPoolRecons().buildShort();
    }

    short shortValue14 = shortValue13;
    ClassDumpWriter classDumpWriter;
    if ((classDumpWriter =
            shortValue13 <= 0
                ? null
                : this.readConstantPoolRecons().readClassDumpWriter(shortValue14))
        != null) {
      count11++;
    }

    if (super.hotSpotVmStructs.instanceKlassFieldsStruct.y != 0) {
      long sum4 = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.y;
      shortValue13 = HotSpotVmStructs.UNSAFE.getShort(sum4);
    } else {
      shortValue13 = this.readConstantPoolRecons().createShort();
    }

    shortValue14 = shortValue13;
    ClassDumpWriter classDumpWriter2;
    if ((classDumpWriter2 =
            shortValue13 <= 0
                ? null
                : this.readConstantPoolRecons().readClassDumpWriter(shortValue14))
        != null) {
      count11++;
    }

    long sum5 = super.address + super.hotSpotVmStructs.instanceKlassFieldsStruct.keyCode;
    FieldAttributeWriter fieldAttributeWriter;
    int intValue6;
    long address2;
    if ((intValue6 =
            (fieldAttributeWriter =
                        (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum5)) == 0L
                            ? null
                            : new FieldAttributeWriter(super.hotSpotVmStructs, address2))
                    .readInt()
                / 4)
        != 0) {
      count11++;
    }

    int count12;
    if ((count12 = constantPoolRecons.getInt()) != 0) {
      count11++;
    }

    byteBufferWriter.writeInt(count11);
    if (flag4) {
      this.applyByteBufferWriter(byteBufferWriter, constantPoolRecons);
    }

    if (classDumpWriter != null) {
      byteBufferWriter.writeInt(constantPoolRecons.port);
      byteBufferWriter.updateInt(2);
      Short shortValue15 = (Short) constantPoolRecons.map2.get(classDumpWriter.toString());
      byteBufferWriter.writeInt(shortValue15);
    }

    if (classDumpWriter2 != null) {
      byteBufferWriter.writeInt(constantPoolRecons.port7);
      byteBufferWriter.updateInt(2);
      Short shortValue16 = (Short) constantPoolRecons.map2.get(classDumpWriter2.toString());
      byteBufferWriter.writeInt(shortValue16);
    }

    if (intValue6 != 0) {
      byteBufferWriter.writeInt(constantPoolRecons.code);
      int sum6 = 2 + (intValue6 << 3);
      byteBufferWriter.updateInt(sum6);
      byteBufferWriter.writeInt(intValue6);

      for (int index7 = 0; index7 < intValue6 << 2; index7++) {
        byteBufferWriter2.writeInt(fieldAttributeWriter.readInt(index7));
      }
    }

    if (count12 != 0) {
      byteBufferWriter2.writeInt(constantPoolRecons.port8);
      int total2 = 2;

      for (int index8 = 0; index8 < count12; index8++) {
        count11 = constantPoolReconstructor4.getInt(index8);
        total2 += 4 + (count11 << 1);
      }

      byteBufferWriter2.updateInt(total2);
      byteBufferWriter2.writeInt(count12);

      for (int index9 = 0; index9 < count12; index9++) {
        short[] shortArray2 = constantPoolReconstructor4.getShortArray(index9);

        for (int shortIndex2 = 0; shortIndex2 < shortArray2.length; shortIndex2++) {
          byteBufferWriter2.writeInt(shortArray2[shortIndex2]);
        }
      }
    }

    return byteBufferWriter.getByteArray();
  }

  public final void onUpdate() {
    CodeAttributeWriter codeAttributeWrite = this.readCodeAttributeWrite();
    int count2 = 0;

    for (int index2 = codeAttributeWrite.readInt(); count2 < index2; count2++) {
      codeAttributeWrite.readMethodAttributeWri(count2).tick();
    }
  }

  public final void dispatch() {
    CodeAttributeWriter codeAttributeWrite = this.readCodeAttributeWrite();
    int count2 = 0;

    for (int index2 = codeAttributeWrite.readInt(); count2 < index2; count2++) {
      codeAttributeWrite.readMethodAttributeWri(count2).update();
    }
  }

  public final ClassDumpWriter createClassDumpWriter(int intValue, boolean flag) {
    return flag
        ? super.hotSpotVmStructs.readClassDumpWriter(intValue)
        : this.readConstantPoolRecons().readClassDumpWriter(intValue);
  }
}

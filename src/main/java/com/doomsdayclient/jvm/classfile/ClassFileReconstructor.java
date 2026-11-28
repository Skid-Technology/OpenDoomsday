package com.doomsdayclient.jvm.classfile;

import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;

public class ClassFileReconstructor extends VmStructAccessor {
  private Class classRef;

  public ClassFileReconstructor(Class classRef2, HotSpotVmStructs hotSpotVmStructs2) {
    super(hotSpotVmStructs2);
    long mask = hotSpotVmStructs2.mask;
    super.address =
        WindowsEnvironmentKeys.isValid()
            ? HotSpotVmStructs.UNSAFE.getInt(classRef2, mask)
            : HotSpotVmStructs.UNSAFE.getLong(classRef2, mask);
    this.classRef = classRef2;
  }

  public ClassFileReconstructor(long address2, HotSpotVmStructs hotSpotVmStructs2) {
    super(hotSpotVmStructs2);
    super.address = address2;
  }

  public final boolean readBoolean(AnnotationAttributeWriter annotationAttributeWriter) {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassStruct.ticks;
    long address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    sum = annotationAttributeWriter.address + super.hotSpotVmStructs.instanceKlassStruct.ticks;
    long address3 = HotSpotVmStructs.UNSAFE.getAddress(sum);
    return (address2 == address3);
  }

  public final Object getObject() {
    return this.readJarEntryClassSourc().readObject();
  }

  public final JarEntryClassSource readJarEntryClassSourc() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassStruct.ticks;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new JarEntryClassSource(address2, super.hotSpotVmStructs);
  }

  public final Class readClassRef() {
    if (this.classRef != null) {
      return this.classRef;
    } else {
      long address2;
      if (super.hotSpotVmStructs.instanceKlassStruct.enabled) {
        long sum = super.address + super.hotSpotVmStructs.instanceKlassStruct.delay;
        address2 = HotSpotVmStructs.UNSAFE.getAddress(sum);
      } else {
        address2 = super.address + super.hotSpotVmStructs.instanceKlassStruct.delay;
      }

      if (address2 == 0L) {
        return null;
      } else {
        try {
          return (Class) super.hotSpotVmStructs.getObject(address2);
        } catch (Throwable exception) {
          exception.printStackTrace();
          return null;
        }
      }
    }
  }

  public final ClassDumpWriter readClassDumpWriter() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassStruct.index;
    long address2;
    return (address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L
        ? null
        : new ClassDumpWriter(address2, super.hotSpotVmStructs);
  }

  public final int readInt() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassStruct.offset;
    return HotSpotVmStructs.UNSAFE.getInt(sum);
  }

  public final ClassFileReconstructor readClassFileReconstru() {
    long sum = super.address + super.hotSpotVmStructs.instanceKlassStruct.count;
    long address2;
    if ((address2 = HotSpotVmStructs.UNSAFE.getAddress(sum)) == 0L) {
      return null;
    } else {
      AnnotationAttributeWriter annotationAttributeWriter;
      ClassDumpWriter classDumpWriter;
      return (ClassFileReconstructor)
          (((classDumpWriter =
                                  (annotationAttributeWriter =
                                          new AnnotationAttributeWriter(
                                              address2, super.hotSpotVmStructs))
                                      .readClassDumpWriter())
                              .readByte(0)
                          == 91
                      ? 1
                      : (classDumpWriter.readByte(0) == 76
                              && classDumpWriter.readByte(classDumpWriter.readInt() - 1) == 59
                          ? 1
                          : 0))
                  != 0
              ? new ClassFileReconstructor(address2, super.hotSpotVmStructs)
              : annotationAttributeWriter);
    }
  }

  public AnnotationAttributeWriter getAnnotationAttribut() {
    return new AnnotationAttributeWriter(super.address, super.hotSpotVmStructs);
  }
}

package com.doomsdayclient.jvm.classfile;

public final class ClassFileBuffer {
  public ClassFileHeaderWriter classFileHeaderWriter;
  private ClassDumpWriter classDumpWriter;
  private long address;
  private AttributeSectionEntry attributeSectionEntry;
  private AnnotationAttributeWriter annotationAttributeWriter;
  private AttributeOffsetTable attributeOffsetTable;
  private ClassDumpWriter classDumpWriter2;
  private ClassDumpWriter classDumpWriter3;
  private MethodBodyReader methodBodyReader;
  private int index;

  private ClassFileBuffer(
      AnnotationAttributeWriter annotationAttributeWriter2,
      int index2,
      ClassFileHeaderWriter classFileHeaderWriter2) {
    this.annotationAttributeWriter = annotationAttributeWriter2;
    this.index = index2;
    this.classFileHeaderWriter = classFileHeaderWriter2;
    this.address = classFileHeaderWriter2.size;
    this.classDumpWriter =
        annotationAttributeWriter2.createClassDumpWriter(
            classFileHeaderWriter2.index, this.isActive());
    this.classDumpWriter2 =
        annotationAttributeWriter2.createClassDumpWriter(
            classFileHeaderWriter2.count, this.isActive());
    this.attributeSectionEntry = new AttributeSectionEntry(this.classDumpWriter.toString());
    this.attributeOffsetTable = new AttributeOffsetTable(this.classDumpWriter2);
    this.methodBodyReader = new MethodBodyReader(classFileHeaderWriter2.length);
    if (supportsInt(this.classFileHeaderWriter.capacity)) {
      this.classDumpWriter3 =
          annotationAttributeWriter2.createClassDumpWriter(
              classFileHeaderWriter2.delay, this.isActive());
    }
  }

  public static ClassFileBuffer[] getClassFileBufferArray(
      AnnotationAttributeWriter annotationAttributeWriter2) {
    FrameAttributeParser frameAttributeParser;
    int intValue =
        (frameAttributeParser =
                new FrameAttributeParser(
                    annotationAttributeWriter2.hotSpotVmStructs,
                    annotationAttributeWriter2.readInnerClassesAttrib().getAddress() + 4L))
            .readInt();
    int intValue2 = frameAttributeParser.readInt();
    int count;
    ClassFileBuffer[] classFileBufferArray = new ClassFileBuffer[count = intValue + intValue2];

    for (int classFileBufferIndex = 0; classFileBufferIndex < count; classFileBufferIndex++) {
      ClassFileHeaderWriter classFileHeaderWriter2;
      (classFileHeaderWriter2 = new ClassFileHeaderWriter()).index = frameAttributeParser.readInt();
      classFileHeaderWriter2.count = frameAttributeParser.readInt();
      classFileHeaderWriter2.size = frameAttributeParser.readInt();
      classFileHeaderWriter2.length = frameAttributeParser.readInt();
      classFileHeaderWriter2.capacity = frameAttributeParser.readInt();
      if (((classFileHeaderWriter2.capacity >> AnnotationAttributeWriter.index & 1) != 0)) {
        classFileHeaderWriter2.offset = frameAttributeParser.readInt();
      }

      if (supportsInt(classFileHeaderWriter2.capacity)) {
        classFileHeaderWriter2.delay = frameAttributeParser.readInt();
      }

      if (((classFileHeaderWriter2.capacity >> AnnotationAttributeWriter.length & 1) != 0)) {
        classFileHeaderWriter2.ticks = frameAttributeParser.readInt();
      }

      classFileBufferArray[classFileBufferIndex] =
          new ClassFileBuffer(
              annotationAttributeWriter2, classFileBufferIndex, classFileHeaderWriter2);
    }

    return classFileBufferArray;
  }

  public final long getLong() {
    return this.methodBodyReader.getAddress();
  }

  private static boolean matchesInt(int intValue) {
    return ((intValue >> AnnotationAttributeWriter.count & 1) != 0);
  }

  private static boolean supportsInt(int intValue) {
    return ((intValue >> AnnotationAttributeWriter.size & 1) != 0);
  }

  private boolean isActive() {
    return matchesInt(this.classFileHeaderWriter.capacity);
  }

  @Override
  public final boolean equals(Object other2) {
    if (other2 == null) {
      return false;
    } else if (!(other2 instanceof ClassFileBuffer)) {
      return false;
    } else {
      ClassFileBuffer other = (ClassFileBuffer) other2;
      return (this.annotationAttributeWriter.equals(other.annotationAttributeWriter)
          && this.attributeSectionEntry.equals(other.attributeSectionEntry));
    }
  }

  @Override
  public final int hashCode() {
    return this.annotationAttributeWriter.hashCode() ^ this.attributeSectionEntry.hashCode();
  }
}

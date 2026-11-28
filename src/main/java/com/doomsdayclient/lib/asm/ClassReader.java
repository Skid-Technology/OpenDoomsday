package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientAssertionError;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public final class ClassReader {
  @Deprecated private byte[] bytes;
  public final int index;
  public final byte[] bytes2;
  private final int[] ints;
  private final String[] strings;
  private final ConstantDynamic[] constantDynamics;
  private final int[] ints2;
  private final int count;

  public ClassReader(byte[] classFile) {
    this(classFile, true);
  }

  private ClassReader(byte[] classFile, byte byteValue) {
    this(classFile, true);
  }

  public ClassReader(byte[] classFile, boolean checkVersion) {
    this.bytes2 = classFile;
    this.bytes = classFile;
    if (checkVersion && this.getShort(6) > 69) {
      throw new ClientIllegalArgumentException(
          new ProtectedStringBuilder(StringTable.STR_UNSUPPORTED_CLASS_FILE_MAJOR_VERSI)
              .appendInt(this.getShort(6)));
    }
    int constantPoolCount = this.fromInt(8);
    this.ints = new int[constantPoolCount];
    this.strings = new String[constantPoolCount];
    int constantPoolIndex = 1;
    int offset = 10;
    int maximumStringSize = 0;
    boolean hasBootstrapMethods = false;
    boolean hasConstantDynamic = false;
    while (constantPoolIndex < constantPoolCount) {
      this.ints[constantPoolIndex++] = offset + 1;
      int tag = classFile[offset] & 255;
      int entrySize;
      switch (tag) {
        case 3, 4, 9, 10, 11, 12 -> entrySize = 5;
        case 17 -> {
          entrySize = 5;
          hasBootstrapMethods = true;
          hasConstantDynamic = true;
        }
        case 18 -> {
          entrySize = 5;
          hasBootstrapMethods = true;
        }
        case 5, 6 -> {
          entrySize = 9;
          constantPoolIndex++;
        }
        case 1 -> {
          entrySize = 3 + this.fromInt(offset + 1);
          maximumStringSize = Math.max(maximumStringSize, entrySize);
        }
        case 15 -> entrySize = 4;
        case 7, 8, 16, 19, 20 -> entrySize = 3;
        default -> throw new ClientIllegalArgumentException();
      }
      offset += entrySize;
    }
    this.count = maximumStringSize;
    this.index = offset;
    this.constantDynamics = hasConstantDynamic ? new ConstantDynamic[constantPoolCount] : null;
    int[] bootstrapMethodOffsets = null;
    if (hasBootstrapMethods) {
      char[] characterBuffer = new char[maximumStringSize];
      int attributeOffset = this.getInt();
      int attributeCount = this.fromInt(attributeOffset - 2);
      for (int attributeIndex = 0; attributeIndex < attributeCount; attributeIndex++) {
        String attributeName = this.createString(attributeOffset, characterBuffer);
        int attributeLength = this.parseInt(attributeOffset + 2);
        attributeOffset += 6;
        if (Constants.getString5().equals(attributeName)) {
          bootstrapMethodOffsets = new int[this.fromInt(attributeOffset)];
          attributeOffset += 2;
          for (int methodIndex = 0; methodIndex < bootstrapMethodOffsets.length; methodIndex++) {
            bootstrapMethodOffsets[methodIndex] = attributeOffset;
            attributeOffset += 4 + (this.fromInt(attributeOffset + 2) << 1);
          }
          break;
        }
        attributeOffset += attributeLength;
      }
      if (bootstrapMethodOffsets == null) {
        throw new ClientIllegalArgumentException();
      }
    }
    this.ints2 = bootstrapMethodOffsets;
  }

  public ClassReader(InputStream input) throws java.io.IOException {
    this(getByteArray(input));
  }

  private static byte[] getByteArray(InputStream input) throws java.io.IOException {
    java.util.Objects.requireNonNull(input, "input");
    int available = input.available();
    int bufferSize = available < 256 ? 4096 : Math.min(available, 1048576);
    try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {
      byte[] buffer = new byte[bufferSize];
      for (int read; (read = input.read(buffer)) != -1; ) {
        if (read == 0) {
          int next = input.read();
          if (next == -1) {
            break;
          }
          output.write(next);
        } else {
          output.write(buffer, 0, read);
        }
      }
      return output.toByteArray();
    }
  }

  public final String getString() {
    int sum = this.index + 2;
    char[] characters = new char[this.count];
    return this.findString(sum, characters);
  }

  public final String readString() {
    int sum = this.index + 4;
    char[] characters = new char[this.count];
    return this.findString(sum, characters);
  }

  public final String[] getStringArray() {
    int total = this.index + 6;
    int count2;
    String[] stringArray = new String[count2 = this.fromInt(total)];
    if (count2 > 0) {
      char[] characters = new char[this.count];

      for (int textIndex = 0; textIndex < count2; textIndex++) {
        total += 2;
        stringArray[textIndex] = this.findString(total, characters);
      }
    }

    return stringArray;
  }

  public final void applyClassVisitor(ClassVisitor classVisitor, int intValue) {
    this.applyClassVisitor(classVisitor, new Attribute[0], intValue);
  }

  public final void applyClassVisitor(
      ClassVisitor classVisitor, Attribute[] attributes, int index2) {
    Context context;
    (context = new Context()).attributes = attributes;
    context.index = index2;
    context.chars = new char[this.count];
    char[] chars = context.chars;
    int total = this.index;
    int intValue = this.fromInt(total);
    int sum = total + 2;
    String text = this.findString(sum, chars);
    int sum2 = total + 4;
    String text2 = this.findString(sum2, chars);
    String[] texts = new String[this.fromInt(total + 6)];
    total += 8;

    for (int textIndex = 0; textIndex < texts.length; textIndex++) {
      texts[textIndex] = this.findString(total, chars);
      total += 2;
    }

    int intValue2 = 0;
    int intValue3 = 0;
    String text3 = null;
    String text4 = null;
    String text5 = null;
    int intValue4 = 0;
    int intValue5 = 0;
    int intValue6 = 0;
    int intValue7 = 0;
    int intValue8 = 0;
    int intValue9 = 0;
    String text6 = null;
    String text7 = null;
    int intValue10 = 0;
    int intValue11 = 0;
    int total2 = 0;
    Attribute attribute = null;
    int total3 = this.getInt();

    for (int index3 = this.fromInt(total3 - 2); index3 > 0; index3 += -1) {
      String text8 = this.createString(total3, chars);
      int length = this.parseInt(total3 + 2);
      total3 += 6;
      if ("SourceFile".equals(text8)) {
        text4 = this.createString(total3, chars);
      } else if ("InnerClasses".equals(text8)) {
        intValue2 = total3;
      } else if (Constants.getString7().equals(text8)) {
        intValue3 = total3;
      } else if (Constants.createString().equals(text8)) {
        text7 = this.findString(total3, chars);
      } else if (Constants.buildString().equals(text8)) {
        intValue10 = total3;
      } else if (Constants.readString().equals(text8)) {
        intValue11 = total3;
      } else if ("Signature".equals(text8)) {
        text3 = this.createString(total3, chars);
      } else if ("RuntimeVisibleAnnotations".equals(text8)) {
        intValue4 = total3;
      } else if ("RuntimeVisibleTypeAnnotations".equals(text8)) {
        intValue6 = total3;
      } else if ("Deprecated".equals(text8)) {
        intValue |= 131072;
      } else if ("Synthetic".equals(text8)) {
        intValue |= 4096;
      } else if (Constants.getString8().equals(text8)) {
        if (length > this.bytes2.length - total3) {
          throw new ClientIllegalArgumentException();
        }

        char[] characters = new char[length];
        text5 = this.createString(total3, length, characters);
      } else if ("RuntimeInvisibleAnnotations".equals(text8)) {
        intValue5 = total3;
      } else if ("RuntimeInvisibleTypeAnnotations".equals(text8)) {
        intValue7 = total3;
      } else if (Constants.getString().equals(text8)) {
        total2 = total3;
        intValue |= 65536;
      } else if (Constants.getString3().equals(text8)) {
        intValue8 = total3;
      } else if (Constants.computeString().equals(text8)) {
        text6 = this.findString(total3, chars);
      } else if (Constants.getString2().equals(text8)) {
        intValue9 = total3;
      } else if (!Constants.getString5().equals(text8)) {
        Attribute attribute2;
        (attribute2 = this.createAttribute(attributes, text8, total3, length)).attribute =
            attribute;
        attribute = attribute2;
      }

      total3 += length;
    }

    classVisitor.applyInt(this.parseInt(this.ints[1] - 7), intValue, text, text3, text2, texts);
    if ((index2 & 2) == 0 && (text4 != null || text5 != null)) {
      classVisitor.applyString(text4, text5);
    }

    if (intValue8 != 0) {
      this.applyClassVisitor(classVisitor, context, intValue8, intValue9, text6);
    }

    if (text7 != null) {
      classVisitor.setString(text7);
    }

    if (intValue3 != 0) {
      String text9 = this.findString(intValue3, chars);
      int intIndex = this.fromInt(intValue3 + 2);
      String text10 = intIndex == 0 ? null : this.createString(this.ints[intIndex], chars);
      String text11 = intIndex == 0 ? null : this.createString(this.ints[intIndex] + 2, chars);
      classVisitor.applyString(text9, text10, text11);
    }

    if (intValue4 != 0) {
      int count2 = this.fromInt(intValue4);
      int total4 = intValue4 + 2;

      while (count2-- > 0) {

        String text12 = this.createString(total4, chars);
        total4 += 2;
        AnnotationVisitor annotationVisitor = classVisitor.createAnnotationVisitor(text12, true);
        total4 = this.createInt(annotationVisitor, total4, true, chars);
      }
    }

    if (intValue5 != 0) {
      int count3 = this.fromInt(intValue5);
      int total5 = intValue5 + 2;

      while (count3-- > 0) {

        String text13 = this.createString(total5, chars);
        total5 += 2;
        AnnotationVisitor annotationVisitor2 = classVisitor.createAnnotationVisitor(text13, false);
        total5 = this.createInt(annotationVisitor2, total5, true, chars);
      }
    }

    if (intValue6 != 0) {
      int count4 = this.fromInt(intValue6);
      int offset = intValue6 + 2;

      while (count4-- > 0) {

        offset = this.createInt(context, offset);
        String text14 = this.createString(offset, chars);
        offset += 2;
        AnnotationVisitor annotationVisitor3 =
            classVisitor.createAnnotationVisitor(context.size, context.typePath, text14, true);
        offset = this.createInt(annotationVisitor3, offset, true, chars);
      }
    }

    if (intValue7 != 0) {
      int count5 = this.fromInt(intValue7);
      int offset2 = intValue7 + 2;

      while (count5-- > 0) {

        offset2 = this.createInt(context, offset2);
        String text15 = this.createString(offset2, chars);
        offset2 += 2;
        AnnotationVisitor annotationVisitor4 =
            classVisitor.createAnnotationVisitor(context.size, context.typePath, text15, false);
        offset2 = this.createInt(annotationVisitor4, offset2, true, chars);
      }
    }

    while (attribute != null) {
      Attribute attribute3 = attribute.attribute;
      attribute.attribute = null;
      classVisitor.setAttribute(attribute);
      attribute = attribute3;
    }

    if (intValue10 != 0) {
      int count6 = this.fromInt(intValue10);
      int total6 = intValue10 + 2;

      while (count6-- > 0) {

        classVisitor.applyString(this.findString(total6, chars));
        total6 += 2;
      }
    }

    if (intValue11 != 0) {
      int count7 = this.fromInt(intValue11);
      int total7 = intValue11 + 2;

      while (count7-- > 0) {

        classVisitor.onString(this.findString(total7, chars));
        total7 += 2;
      }
    }

    if (intValue2 != 0) {
      int count8 = this.fromInt(intValue2);
      int total8 = intValue2 + 2;

      while (count8-- > 0) {

        String innerName = this.findString(total8, chars);
        int sum3 = total8 + 2;
        String outerName = this.findString(sum3, chars);
        int sum4 = total8 + 4;
        classVisitor.applyString(
            innerName, outerName, this.createString(sum4, chars), this.fromInt(total8 + 6));
        total8 += 8;
      }
    }

    if (total2 != 0) {
      int count9 = this.fromInt(total2);
      total2 += 2;

      while (count9-- > 0) {

        total2 = this.createInt(classVisitor, context, total2);
      }
    }

    int count10 = this.fromInt(total);
    total += 2;

    while (count10-- > 0) {

      total = this.computeInt(classVisitor, context, total);
    }
    int count11 = this.fromInt(total);
    total += 2;

    while (count11-- > 0) {

      total = this.findInt(classVisitor, context, total);
    }
    return;
  }

  private void applyClassVisitor(
      ClassVisitor classVisitor, Context context, int total, int total2, String text) {
    char[] chars = context.chars;
    String text2 = this.findString(total, chars);
    int count2 = this.fromInt(total + 2);
    int sum = total + 4;
    String text3 = this.createString(sum, chars);
    total += 6;
    ModuleVisitor moduleVisitor;
    if ((moduleVisitor = classVisitor.createModuleVisitor(text2, count2, text3)) != null) {
      if (text != null) {
        moduleVisitor.setString(text);
      }

      if (total2 != 0) {
        int count3 = this.fromInt(total2);
        total2 += 2;

        while (count3-- > 0) {

          moduleVisitor.applyString(this.findString(total2, chars));
          total2 += 2;
        }
      }

      int count4 = this.fromInt(total);
      total += 2;

      while (count4-- > 0) {

        String text4 = this.findString(total, chars);
        int intValue = this.fromInt(total + 2);
        int sum2 = total + 4;
        String text5 = this.createString(sum2, chars);
        total += 6;
        moduleVisitor.applyString(text4, intValue, text5);
      }
      total2 = this.fromInt(total);
      total += 2;

      while (total2-- > 0) {

        text2 = this.findString(total, chars);
        count2 = this.fromInt(total + 2);
        int length = this.fromInt(total + 4);
        total += 6;
        String[] texts = null;
        if (length != 0) {
          texts = new String[length];

          for (int textIndex = 0; textIndex < length; textIndex++) {
            texts[textIndex] = this.findString(total, chars);
            total += 2;
          }
        }

        moduleVisitor.applyString(text2, count2, texts);
      }
      int count5 = this.fromInt(total);
      total += 2;

      while (count5-- > 0) {

        String text6 = this.findString(total, chars);
        int intValue2 = this.fromInt(total + 2);
        int length2 = this.fromInt(total + 4);
        total += 6;
        String[] texts2 = null;
        if (length2 != 0) {
          texts2 = new String[length2];

          for (int textIndex2 = 0; textIndex2 < length2; textIndex2++) {
            texts2[textIndex2] = this.findString(total, chars);
            total += 2;
          }
        }

        moduleVisitor.updateString(text6, intValue2, texts2);
      }
      count2 = this.fromInt(total);
      total += 2;

      while (count2-- > 0) {

        moduleVisitor.onString(this.findString(total, chars));
        total += 2;
      }
      int count6 = this.fromInt(total);
      total += 2;

      while (count6-- > 0) {

        text3 = this.findString(total, chars);
        int length3 = this.fromInt(total + 2);
        total += 4;
        String[] texts3 = new String[length3];

        for (int textIndex3 = 0; textIndex3 < length3; textIndex3++) {
          texts3[textIndex3] = this.findString(total, chars);
          total += 2;
        }

        moduleVisitor.applyString(text3, texts3);
      }
      return;
    }
  }

  private int createInt(ClassVisitor classVisitor, Context context, int total) {
    char[] chars = context.chars;
    String text = this.createString(total, chars);
    int sum = total + 2;
    String text2 = this.createString(sum, chars);
    total += 4;
    String text3 = null;
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    int intValue4 = 0;
    Attribute attribute = null;
    int count2 = this.fromInt(total);
    total += 2;

    while (count2-- > 0) {

      String text4 = this.createString(total, chars);
      int intValue5 = this.parseInt(total + 2);
      total += 6;
      if ("Signature".equals(text4)) {
        text3 = this.createString(total, chars);
      } else if ("RuntimeVisibleAnnotations".equals(text4)) {
        intValue = total;
      } else if ("RuntimeVisibleTypeAnnotations".equals(text4)) {
        intValue3 = total;
      } else if ("RuntimeInvisibleAnnotations".equals(text4)) {
        intValue2 = total;
      } else if ("RuntimeInvisibleTypeAnnotations".equals(text4)) {
        intValue4 = total;
      } else {
        Attribute attribute2;
        (attribute2 = this.createAttribute(context.attributes, text4, total, intValue5)).attribute =
            attribute;
        attribute = attribute2;
      }

      total += intValue5;
    }

    RecordComponentVisitor recordComponentVis;
    if ((recordComponentVis = classVisitor.createRecordComponentVis(text, text2, text3)) == null) {
      return total;
    } else {
      if (intValue != 0) {
        int count3 = this.fromInt(intValue);
        int total2 = intValue + 2;

        while (count3-- > 0) {

          String text5 = this.createString(total2, chars);
          total2 += 2;
          AnnotationVisitor annotationVisitor =
              recordComponentVis.createAnnotationVisitor(text5, true);
          total2 = this.createInt(annotationVisitor, total2, true, chars);
        }
      }

      if (intValue2 != 0) {
        int count4 = this.fromInt(intValue2);
        int total3 = intValue2 + 2;

        while (count4-- > 0) {

          String text6 = this.createString(total3, chars);
          total3 += 2;
          AnnotationVisitor annotationVisitor2 =
              recordComponentVis.createAnnotationVisitor(text6, false);
          total3 = this.createInt(annotationVisitor2, total3, true, chars);
        }
      }

      if (intValue3 != 0) {
        int count5 = this.fromInt(intValue3);
        int offset = intValue3 + 2;

        while (count5-- > 0) {

          offset = this.createInt(context, offset);
          String text7 = this.createString(offset, chars);
          offset += 2;
          AnnotationVisitor annotationVisitor3 =
              recordComponentVis.createAnnotationVisitor(
                  context.size, context.typePath, text7, true);
          offset = this.createInt(annotationVisitor3, offset, true, chars);
        }
      }

      if (intValue4 != 0) {
        int count6 = this.fromInt(intValue4);
        int offset2 = intValue4 + 2;

        while (count6-- > 0) {

          offset2 = this.createInt(context, offset2);
          String text8 = this.createString(offset2, chars);
          offset2 += 2;
          AnnotationVisitor annotationVisitor4 =
              recordComponentVis.createAnnotationVisitor(
                  context.size, context.typePath, text8, false);
          offset2 = this.createInt(annotationVisitor4, offset2, true, chars);
        }
      }

      while (attribute != null) {
        Attribute attribute3 = attribute.attribute;
        attribute.attribute = null;
        recordComponentVis.setAttribute(attribute);
        attribute = attribute3;
      }

      return total;
    }
  }

  private int computeInt(ClassVisitor classVisitor, Context context, int total) {
    char[] chars = context.chars;
    int intValue = this.fromInt(total);
    int sum = total + 2;
    String text = this.createString(sum, chars);
    int sum2 = total + 4;
    String text2 = this.createString(sum2, chars);
    total += 6;
    Object value = null;
    String text3 = null;
    int intValue2 = 0;
    int intValue3 = 0;
    int intValue4 = 0;
    int intValue5 = 0;
    Attribute attribute = null;
    int count2 = this.fromInt(total);
    total += 2;

    while (count2-- > 0) {

      String text4 = this.createString(total, chars);
      int intValue6 = this.parseInt(total + 2);
      total += 6;
      if ("ConstantValue".equals(text4)) {
        int intValue7;
        value = (intValue7 = this.fromInt(total)) == 0 ? null : this.createObject(intValue7, chars);
      } else if ("Signature".equals(text4)) {
        text3 = this.createString(total, chars);
      } else if ("Deprecated".equals(text4)) {
        intValue |= 131072;
      } else if ("Synthetic".equals(text4)) {
        intValue |= 4096;
      } else if ("RuntimeVisibleAnnotations".equals(text4)) {
        intValue2 = total;
      } else if ("RuntimeVisibleTypeAnnotations".equals(text4)) {
        intValue4 = total;
      } else if ("RuntimeInvisibleAnnotations".equals(text4)) {
        intValue3 = total;
      } else if ("RuntimeInvisibleTypeAnnotations".equals(text4)) {
        intValue5 = total;
      } else {
        Attribute attribute2;
        (attribute2 = this.createAttribute(context.attributes, text4, total, intValue6)).attribute =
            attribute;
        attribute = attribute2;
      }

      total += intValue6;
    }

    FieldVisitor fieldVisitor;
    if ((fieldVisitor = classVisitor.createFieldVisitor(intValue, text, text2, text3, value))
        == null) {
      return total;
    } else {
      if (intValue2 != 0) {
        int count3 = this.fromInt(intValue2);
        int total2 = intValue2 + 2;

        while (count3-- > 0) {

          String text5 = this.createString(total2, chars);
          total2 += 2;
          AnnotationVisitor annotationVisitor = fieldVisitor.createAnnotationVisitor(text5, true);
          total2 = this.createInt(annotationVisitor, total2, true, chars);
        }
      }

      if (intValue3 != 0) {
        int count4 = this.fromInt(intValue3);
        int total3 = intValue3 + 2;

        while (count4-- > 0) {

          String text6 = this.createString(total3, chars);
          total3 += 2;
          AnnotationVisitor annotationVisitor2 = fieldVisitor.createAnnotationVisitor(text6, false);
          total3 = this.createInt(annotationVisitor2, total3, true, chars);
        }
      }

      if (intValue4 != 0) {
        int count5 = this.fromInt(intValue4);
        int offset = intValue4 + 2;

        while (count5-- > 0) {

          offset = this.createInt(context, offset);
          String text7 = this.createString(offset, chars);
          offset += 2;
          AnnotationVisitor annotationVisitor3 =
              fieldVisitor.createAnnotationVisitor(context.size, context.typePath, text7, true);
          offset = this.createInt(annotationVisitor3, offset, true, chars);
        }
      }

      if (intValue5 != 0) {
        int count6 = this.fromInt(intValue5);
        int offset2 = intValue5 + 2;

        while (count6-- > 0) {

          offset2 = this.createInt(context, offset2);
          String text8 = this.createString(offset2, chars);
          offset2 += 2;
          AnnotationVisitor annotationVisitor4 =
              fieldVisitor.createAnnotationVisitor(context.size, context.typePath, text8, false);
          offset2 = this.createInt(annotationVisitor4, offset2, true, chars);
        }
      }

      while (attribute != null) {
        Attribute attribute3 = attribute.attribute;
        attribute.attribute = null;
        fieldVisitor.setAttribute(attribute);
        attribute = attribute3;
      }

      return total;
    }
  }

  private int findInt(ClassVisitor classVisitor, Context context, int intValue) {
    char[] chars = context.chars;
    context.count = this.fromInt(intValue);
    int sum = intValue + 2;
    context.string = this.createString(sum, chars);
    int sum2 = intValue + 4;
    context.string2 = this.createString(sum2, chars);
    int total = intValue + 6;
    int intValue2 = 0;
    int exceptionsOffset = 0;
    String[] texts = null;
    byte byteValue = 0;
    int signatureIndex = 0;
    int intValue3 = 0;
    int intValue4 = 0;
    int intValue5 = 0;
    int intValue6 = 0;
    int intValue7 = 0;
    int intValue8 = 0;
    int intValue9 = 0;
    int intValue10 = 0;
    Attribute attribute = null;
    int count2 = this.fromInt(total);
    total += 2;

    while (count2-- > 0) {

      String text = this.createString(total, chars);
      int intValue11 = this.parseInt(total + 2);
      total += 6;
      if ("Code".equals(text)) {
        if ((context.index & 1) == 0) {
          intValue2 = total;
        }
      } else if ("Exceptions".equals(text)) {
        exceptionsOffset = total;
        texts = new String[this.fromInt(total)];
        int total2 = total + 2;

        for (int textIndex = 0; textIndex < texts.length; textIndex++) {
          texts[textIndex] = this.findString(total2, chars);
          total2 += 2;
        }
      } else if ("Signature".equals(text)) {
        signatureIndex = this.fromInt(total);
      } else if ("Deprecated".equals(text)) {
        context.count |= 131072;
      } else if ("RuntimeVisibleAnnotations".equals(text)) {
        intValue3 = total;
      } else if ("RuntimeVisibleTypeAnnotations".equals(text)) {
        intValue7 = total;
      } else if (Constants.getString6().equals(text)) {
        intValue9 = total;
      } else if ("Synthetic".equals(text)) {
        byteValue = 1;
        context.count |= 4096;
      } else if ("RuntimeInvisibleAnnotations".equals(text)) {
        intValue4 = total;
      } else if ("RuntimeInvisibleTypeAnnotations".equals(text)) {
        intValue8 = total;
      } else if ("RuntimeVisibleParameterAnnotations".equals(text)) {
        intValue5 = total;
      } else if ("RuntimeInvisibleParameterAnnotations".equals(text)) {
        intValue6 = total;
      } else if (Constants.getString4().equals(text)) {
        intValue10 = total;
      } else {
        Attribute attribute2;
        (attribute2 = this.createAttribute(context.attributes, text, total, intValue11)).attribute =
            attribute;
        attribute = attribute2;
      }

      total += intValue11;
    }
    MethodVisitor methodVisitor;
    if ((methodVisitor =
            classVisitor.createMethodVisitor(
                context.count,
                context.string,
                context.string2,
                signatureIndex == 0 ? null : this.computeString(signatureIndex, chars),
                texts))
        == null) {
      return total;
    }

    if (methodVisitor instanceof MethodWriter) {
      MethodWriter methodWriter;
      MethodWriter methodWriter2 = methodWriter = (MethodWriter) methodVisitor;
      int intValue12 = (context.count & 131072) != 0 ? 1 : 0;
      int descriptorIndex = this.fromInt(intValue + 4);
      if (methodWriter2.matchesClassReader(
          this,
          (byteValue != 0),
          (intValue12 != 0),
          descriptorIndex,
          signatureIndex,
          exceptionsOffset)) {
        methodWriter.applyInt3(intValue, total - intValue);
        return total;
      }
    }

    if (intValue10 != 0 && (context.index & 2) == 0) {
      int count3 = this.findInt(intValue10);
      int total3 = intValue10 + 1;

      while (count3-- > 0) {

        methodVisitor.applyString(this.createString(total3, chars), this.fromInt(total3 + 2));
        total3 += 4;
      }
    }

    if (intValue9 != 0) {
      AnnotationVisitor annotationVisitor = methodVisitor.getAnnotationVisitor();
      Object text2 = null;
      this.createInt(annotationVisitor, intValue9, (String) text2, chars);
      if (annotationVisitor != null) {
        annotationVisitor.execute();
      }
    }

    if (intValue3 != 0) {
      int count4 = this.fromInt(intValue3);
      int total4 = intValue3 + 2;

      while (count4-- > 0) {

        String text3 = this.createString(total4, chars);
        total4 += 2;
        AnnotationVisitor annotationVisitor2 = methodVisitor.createAnnotationVisitor(text3, true);
        total4 = this.createInt(annotationVisitor2, total4, true, chars);
      }
    }

    if (intValue4 != 0) {
      int count5 = this.fromInt(intValue4);
      int total5 = intValue4 + 2;

      while (count5-- > 0) {

        String text4 = this.createString(total5, chars);
        total5 += 2;
        AnnotationVisitor annotationVisitor3 = methodVisitor.createAnnotationVisitor(text4, false);
        total5 = this.createInt(annotationVisitor3, total5, true, chars);
      }
    }

    if (intValue7 != 0) {
      int count6 = this.fromInt(intValue7);
      int offset = intValue7 + 2;

      while (count6-- > 0) {

        offset = this.createInt(context, offset);
        String text5 = this.createString(offset, chars);
        offset += 2;
        AnnotationVisitor annotationVisitor4 =
            methodVisitor.createAnnotationVisitor(context.size, context.typePath, text5, true);
        offset = this.createInt(annotationVisitor4, offset, true, chars);
      }
    }

    if (intValue8 != 0) {
      int count7 = this.fromInt(intValue8);
      int offset2 = intValue8 + 2;

      while (count7-- > 0) {

        offset2 = this.createInt(context, offset2);
        String text6 = this.createString(offset2, chars);
        offset2 += 2;
        AnnotationVisitor annotationVisitor5 =
            methodVisitor.createAnnotationVisitor(context.size, context.typePath, text6, false);
        offset2 = this.createInt(annotationVisitor5, offset2, true, chars);
      }
    }

    if (intValue5 != 0) {
      this.applyMethodVisitor(methodVisitor, context, intValue5, true);
    }

    if (intValue6 != 0) {
      this.applyMethodVisitor(methodVisitor, context, intValue6, false);
    }

    while (attribute != null) {
      Attribute attribute3 = attribute.attribute;
      attribute.attribute = null;
      methodVisitor.setAttribute(attribute);
      attribute = attribute3;
    }

    if (intValue2 != 0) {
      this.applyMethodVisitor(methodVisitor, context, intValue2);
    }

    methodVisitor.execute();
    return total;
  }

  private void applyMethodVisitor(MethodVisitor methodVisitor, Context context, int intValue) {
    byte[] bytes22 = this.bytes2;
    char[] chars = context.chars;
    int length = this.fromInt(intValue);
    int length2 = this.fromInt(intValue + 2);
    int labelIndex = this.parseInt(intValue + 4);
    int bytes2Index = intValue + 8;
    if (labelIndex > this.bytes2.length - bytes2Index) {
      throw new ClientIllegalArgumentException();
    } else {
      int intValue2 = bytes2Index;
      int sum = bytes2Index + labelIndex;
      Label[] labels = context.labels = new Label[labelIndex + 1];

      while (bytes2Index < sum) {
        int difference = bytes2Index - intValue2;
        int intValue3;
        if ((intValue3 = bytes22[bytes2Index] & 255) == 0
            || intValue3 == 1
            || intValue3 == 2
            || intValue3 == 3
            || intValue3 == 4
            || intValue3 == 5
            || intValue3 == 6
            || intValue3 == 7
            || intValue3 == 8
            || intValue3 == 9
            || intValue3 == 10
            || intValue3 == 11
            || intValue3 == 12
            || intValue3 == 13
            || intValue3 == 14
            || intValue3 == 15
            || intValue3 == 46
            || intValue3 == 47
            || intValue3 == 48
            || intValue3 == 49
            || intValue3 == 50
            || intValue3 == 51
            || intValue3 == 52
            || intValue3 == 53
            || intValue3 == 79
            || intValue3 == 80
            || intValue3 == 81
            || intValue3 == 82
            || intValue3 == 83
            || intValue3 == 84
            || intValue3 == 85
            || intValue3 == 86
            || intValue3 == 87
            || intValue3 == 88
            || intValue3 == 89
            || intValue3 == 90
            || intValue3 == 91
            || intValue3 == 92
            || intValue3 == 93
            || intValue3 == 94
            || intValue3 == 95
            || intValue3 == 96
            || intValue3 == 97
            || intValue3 == 98
            || intValue3 == 99
            || intValue3 == 100
            || intValue3 == 101
            || intValue3 == 102
            || intValue3 == 103
            || intValue3 == 104
            || intValue3 == 105
            || intValue3 == 106
            || intValue3 == 107
            || intValue3 == 108
            || intValue3 == 109
            || intValue3 == 110
            || intValue3 == 111
            || intValue3 == 112
            || intValue3 == 113
            || intValue3 == 114
            || intValue3 == 115
            || intValue3 == 116
            || intValue3 == 117
            || intValue3 == 118
            || intValue3 == 119
            || intValue3 == 120
            || intValue3 == 121
            || intValue3 == 122
            || intValue3 == 123
            || intValue3 == 124
            || intValue3 == 125
            || intValue3 == 126
            || intValue3 == 127
            || intValue3 == 128
            || intValue3 == 129
            || intValue3 == 130
            || intValue3 == 131
            || intValue3 == 133
            || intValue3 == 134
            || intValue3 == 135
            || intValue3 == 136
            || intValue3 == 137
            || intValue3 == 138
            || intValue3 == 139
            || intValue3 == 140
            || intValue3 == 141
            || intValue3 == 142
            || intValue3 == 143
            || intValue3 == 144
            || intValue3 == 145
            || intValue3 == 146
            || intValue3 == 147
            || intValue3 == 148
            || intValue3 == 149
            || intValue3 == 150
            || intValue3 == 151
            || intValue3 == 152
            || intValue3 == 172
            || intValue3 == 173
            || intValue3 == 174
            || intValue3 == 175
            || intValue3 == 176
            || intValue3 == 177
            || intValue3 == 190
            || intValue3 == 191
            || intValue3 == 194
            || intValue3 == 195
            || intValue3 == 26
            || intValue3 == 27
            || intValue3 == 28
            || intValue3 == 29
            || intValue3 == 30
            || intValue3 == 31
            || intValue3 == 32
            || intValue3 == 33
            || intValue3 == 34
            || intValue3 == 35
            || intValue3 == 36
            || intValue3 == 37
            || intValue3 == 38
            || intValue3 == 39
            || intValue3 == 40
            || intValue3 == 41
            || intValue3 == 42
            || intValue3 == 43
            || intValue3 == 44
            || intValue3 == 45
            || intValue3 == 59
            || intValue3 == 60
            || intValue3 == 61
            || intValue3 == 62
            || intValue3 == 63
            || intValue3 == 64
            || intValue3 == 65
            || intValue3 == 66
            || intValue3 == 67
            || intValue3 == 68
            || intValue3 == 69
            || intValue3 == 70
            || intValue3 == 71
            || intValue3 == 72
            || intValue3 == 73
            || intValue3 == 74
            || intValue3 == 75
            || intValue3 == 76
            || intValue3 == 77
            || intValue3 == 78) {
          bytes2Index++;
        } else if (intValue3 == 153
            || intValue3 == 154
            || intValue3 == 155
            || intValue3 == 156
            || intValue3 == 157
            || intValue3 == 158
            || intValue3 == 159
            || intValue3 == 160
            || intValue3 == 161
            || intValue3 == 162
            || intValue3 == 163
            || intValue3 == 164
            || intValue3 == 165
            || intValue3 == 166
            || intValue3 == 167
            || intValue3 == 168
            || intValue3 == 198
            || intValue3 == 199) {
          this.computeLabel(difference + this.getShort(bytes2Index + 1), labels);
          bytes2Index += 3;
        } else if (intValue3 == 202
            || intValue3 == 203
            || intValue3 == 204
            || intValue3 == 205
            || intValue3 == 206
            || intValue3 == 207
            || intValue3 == 208
            || intValue3 == 209
            || intValue3 == 210
            || intValue3 == 211
            || intValue3 == 212
            || intValue3 == 213
            || intValue3 == 214
            || intValue3 == 215
            || intValue3 == 216
            || intValue3 == 217
            || intValue3 == 218
            || intValue3 == 219) {
          this.computeLabel(difference + this.fromInt(bytes2Index + 1), labels);
          bytes2Index += 3;
        } else if (intValue3 == 200 || intValue3 == 201 || intValue3 == 220) {
          this.computeLabel(difference + this.parseInt(bytes2Index + 1), labels);
          bytes2Index += 5;
        } else if (intValue3 == 196) {
          int intValue4;
          if ((intValue4 = bytes22[bytes2Index + 1] & 255) != 21
              && intValue4 != 23
              && intValue4 != 25
              && intValue4 != 22
              && intValue4 != 24
              && intValue4 != 54
              && intValue4 != 56
              && intValue4 != 58
              && intValue4 != 55
              && intValue4 != 57
              && intValue4 != 169) {
            if (intValue4 != 132) {
              throw new ClientIllegalArgumentException();
            }

            bytes2Index += 6;
          } else {
            bytes2Index += 4;
          }
        } else if (intValue3 == 170) {
          bytes2Index += 4 - (difference & 3);
          this.computeLabel(difference + this.parseInt(bytes2Index), labels);
          int count2 = this.parseInt(bytes2Index + 8) - this.parseInt(bytes2Index + 4) + 1;
          bytes2Index += 12;

          while (count2-- > 0) {

            this.computeLabel(difference + this.parseInt(bytes2Index), labels);
            bytes2Index += 4;
          }
        } else if (intValue3 == 171) {
          bytes2Index += 4 - (difference & 3);
          this.computeLabel(difference + this.parseInt(bytes2Index), labels);
          int count3 = this.parseInt(bytes2Index + 4);
          bytes2Index += 8;

          while (count3-- > 0) {

            this.computeLabel(difference + this.parseInt(bytes2Index + 4), labels);
            bytes2Index += 8;
          }
        } else if (intValue3 == 21
            || intValue3 == 22
            || intValue3 == 23
            || intValue3 == 24
            || intValue3 == 25
            || intValue3 == 54
            || intValue3 == 55
            || intValue3 == 56
            || intValue3 == 57
            || intValue3 == 58
            || intValue3 == 169
            || intValue3 == 16
            || intValue3 == 188
            || intValue3 == 18) {
          bytes2Index += 2;
        } else if (intValue3 == 17
            || intValue3 == 19
            || intValue3 == 20
            || intValue3 == 178
            || intValue3 == 179
            || intValue3 == 180
            || intValue3 == 181
            || intValue3 == 182
            || intValue3 == 183
            || intValue3 == 184
            || intValue3 == 187
            || intValue3 == 189
            || intValue3 == 192
            || intValue3 == 193
            || intValue3 == 132) {
          bytes2Index += 3;
        } else if (intValue3 != 185 && intValue3 != 186) {
          if (intValue3 != 197) {
            throw new ClientIllegalArgumentException();
          }

          bytes2Index += 4;
        } else {
          bytes2Index += 5;
        }
      }

      int count4 = this.fromInt(bytes2Index);
      bytes2Index += 2;

      while (count4-- > 0) {

        Label label = this.computeLabel(this.fromInt(bytes2Index), labels);
        Label label2 = this.computeLabel(this.fromInt(bytes2Index + 2), labels);
        Label label3 = this.computeLabel(this.fromInt(bytes2Index + 4), labels);
        int intValue5 = this.ints[this.fromInt(bytes2Index + 6)];
        String text = this.createString(intValue5, chars);
        bytes2Index += 8;
        methodVisitor.applyLabel(label, label2, label3, text);
      }
      int offset = 0;
      int intValue6 = 0;
      byte byteValue = 1;
      int intValue7 = 0;
      count4 = 0;
      int[] intArray = null;
      int[] intArray2 = null;
      Attribute attribute = null;
      int labelIndex2 = this.fromInt(bytes2Index);
      bytes2Index += 2;

      while (labelIndex2-- > 0) {

        String text2 = this.createString(bytes2Index, chars);
        int intValue8 = this.parseInt(bytes2Index + 2);
        bytes2Index += 6;
        if ("LocalVariableTable".equals(text2)) {
          if ((context.index & 2) == 0) {
            intValue7 = bytes2Index;
            int count5 = this.fromInt(bytes2Index);
            int total = bytes2Index + 2;

            while (count5-- > 0) {

              int intValue9 = this.fromInt(total);
              this.applyInt(intValue9, labels);
              int intValue10 = this.fromInt(total + 2);
              this.applyInt(intValue9 + intValue10, labels);
              total += 10;
            }
          }
        } else if ("LocalVariableTypeTable".equals(text2)) {
          count4 = bytes2Index;
        } else if ("LineNumberTable".equals(text2)) {
          if ((context.index & 2) == 0) {
            int count6 = this.fromInt(bytes2Index);
            int total2 = bytes2Index + 2;

            while (count6-- > 0) {

              int labelIndex3 = this.fromInt(total2);
              int intValue11 = this.fromInt(total2 + 2);
              total2 += 4;
              this.applyInt(labelIndex3, labels);
              labels[labelIndex3].setInt(intValue11);
            }
          }
        } else if ("RuntimeVisibleTypeAnnotations".equals(text2)) {
          intArray = this.createIntArray(methodVisitor, context, bytes2Index, true);
        } else if ("RuntimeInvisibleTypeAnnotations".equals(text2)) {
          intArray2 = this.createIntArray(methodVisitor, context, bytes2Index, false);
        } else if ("StackMapTable".equals(text2)) {
          if ((context.index & 4) == 0) {
            offset = bytes2Index + 2;
            intValue6 = bytes2Index + intValue8;
          }
        } else if ("StackMap".equals(text2)) {
          if ((context.index & 4) == 0) {
            offset = bytes2Index + 2;
            intValue6 = bytes2Index + intValue8;
            byteValue = 0;
          }
        } else {
          Attribute attribute2;
          (attribute2 = this.createAttribute(context.attributes, text2, bytes2Index, intValue8))
                  .attribute =
              attribute;
          attribute = attribute2;
        }

        bytes2Index += intValue8;
      }
      int intValue12 = (context.index & 8) != 0 ? 1 : 0;
      if (offset != 0) {
        context.length = -1;
        context.capacity = 0;
        context.offset = 0;
        context.delay = 0;
        context.objects = new Object[length2];
        context.ticks = 0;
        context.objects2 = new Object[length];
        if (intValue12 != 0) {
          this.setContext(context);
        }

        for (int bytes2Index2 = offset; bytes2Index2 < intValue6 - 2; bytes2Index2++) {
          int intValue13;
          if (bytes22[bytes2Index2] == 8
              && (intValue13 = this.fromInt(bytes2Index2 + 1)) >= 0
              && intValue13 < labelIndex
              && (bytes22[intValue2 + intValue13] & 255) == 187) {
            this.computeLabel(intValue13, labels);
          }
        }
      }

      if (intValue12 != 0 && (context.index & 256) != 0) {
        methodVisitor.applyInt(-1, length2, null, 0, null);
      }

      int intIndex = 0;
      int intValue14 = this.createInt(intArray, 0);
      int intIndex2 = 0;
      int intValue15 = this.createInt(intArray2, 0);
      byte byteValue2 = 0;
      intValue = (context.index & 256) == 0 ? 33 : 0;
      bytes2Index = intValue2;

      while (bytes2Index < sum) {
        labelIndex2 = bytes2Index - intValue2;
        Label label4;
        if ((label4 = labels[labelIndex2]) != null) {
          label4.applyMethodVisitor(methodVisitor, ((context.index & 2) == 0));
        }

        while (offset != 0 && (context.length == labelIndex2 || context.length == -1)) {
          if (context.length != -1) {
            if (byteValue != 0 && intValue12 == 0) {
              methodVisitor.applyInt(
                  context.capacity,
                  context.delay,
                  context.objects,
                  context.ticks,
                  context.objects2);
            } else {
              methodVisitor.applyInt(
                  -1, context.offset, context.objects, context.ticks, context.objects2);
            }

            byteValue2 = 0;
          }

          if (offset < intValue6) {
            offset = this.createInt(offset, (byteValue != 0), (intValue12 != 0), context);
          } else {
            offset = 0;
          }
        }

        if (byteValue2 != 0) {
          if ((context.index & 8) != 0) {
            methodVisitor.applyInt(256, 0, null, 0, null);
          }

          byteValue2 = 0;
        }

        int total3;
        if ((total3 = bytes22[bytes2Index] & 255) == 0
            || total3 == 1
            || total3 == 2
            || total3 == 3
            || total3 == 4
            || total3 == 5
            || total3 == 6
            || total3 == 7
            || total3 == 8
            || total3 == 9
            || total3 == 10
            || total3 == 11
            || total3 == 12
            || total3 == 13
            || total3 == 14
            || total3 == 15
            || total3 == 46
            || total3 == 47
            || total3 == 48
            || total3 == 49
            || total3 == 50
            || total3 == 51
            || total3 == 52
            || total3 == 53
            || total3 == 79
            || total3 == 80
            || total3 == 81
            || total3 == 82
            || total3 == 83
            || total3 == 84
            || total3 == 85
            || total3 == 86
            || total3 == 87
            || total3 == 88
            || total3 == 89
            || total3 == 90
            || total3 == 91
            || total3 == 92
            || total3 == 93
            || total3 == 94
            || total3 == 95
            || total3 == 96
            || total3 == 97
            || total3 == 98
            || total3 == 99
            || total3 == 100
            || total3 == 101
            || total3 == 102
            || total3 == 103
            || total3 == 104
            || total3 == 105
            || total3 == 106
            || total3 == 107
            || total3 == 108
            || total3 == 109
            || total3 == 110
            || total3 == 111
            || total3 == 112
            || total3 == 113
            || total3 == 114
            || total3 == 115
            || total3 == 116
            || total3 == 117
            || total3 == 118
            || total3 == 119
            || total3 == 120
            || total3 == 121
            || total3 == 122
            || total3 == 123
            || total3 == 124
            || total3 == 125
            || total3 == 126
            || total3 == 127
            || total3 == 128
            || total3 == 129
            || total3 == 130
            || total3 == 131
            || total3 == 133
            || total3 == 134
            || total3 == 135
            || total3 == 136
            || total3 == 137
            || total3 == 138
            || total3 == 139
            || total3 == 140
            || total3 == 141
            || total3 == 142
            || total3 == 143
            || total3 == 144
            || total3 == 145
            || total3 == 146
            || total3 == 147
            || total3 == 148
            || total3 == 149
            || total3 == 150
            || total3 == 151
            || total3 == 152
            || total3 == 172
            || total3 == 173
            || total3 == 174
            || total3 == 175
            || total3 == 176
            || total3 == 177
            || total3 == 190
            || total3 == 191
            || total3 == 194
            || total3 == 195) {
          methodVisitor.setInt(total3);
          bytes2Index++;
        } else if (total3 == 26
            || total3 == 27
            || total3 == 28
            || total3 == 29
            || total3 == 30
            || total3 == 31
            || total3 == 32
            || total3 == 33
            || total3 == 34
            || total3 == 35
            || total3 == 36
            || total3 == 37
            || total3 == 38
            || total3 == 39
            || total3 == 40
            || total3 == 41
            || total3 == 42
            || total3 == 43
            || total3 == 44
            || total3 == 45) {
          total3 += -26;
          methodVisitor.updateInt(21 + (total3 >> 2), total3 & 3);
          bytes2Index++;
        } else if (total3 == 59
            || total3 == 60
            || total3 == 61
            || total3 == 62
            || total3 == 63
            || total3 == 64
            || total3 == 65
            || total3 == 66
            || total3 == 67
            || total3 == 68
            || total3 == 69
            || total3 == 70
            || total3 == 71
            || total3 == 72
            || total3 == 73
            || total3 == 74
            || total3 == 75
            || total3 == 76
            || total3 == 77
            || total3 == 78) {
          total3 += -59;
          methodVisitor.updateInt(54 + (total3 >> 2), total3 & 3);
          bytes2Index++;
        } else if (total3 == 153
            || total3 == 154
            || total3 == 155
            || total3 == 156
            || total3 == 157
            || total3 == 158
            || total3 == 159
            || total3 == 160
            || total3 == 161
            || total3 == 162
            || total3 == 163
            || total3 == 164
            || total3 == 165
            || total3 == 166
            || total3 == 167
            || total3 == 168
            || total3 == 198
            || total3 == 199) {
          methodVisitor.applyInt(total3, labels[labelIndex2 + this.getShort(bytes2Index + 1)]);
          bytes2Index += 3;
        } else if (total3 == 200 || total3 == 201) {
          methodVisitor.applyInt(
              total3 - intValue, labels[labelIndex2 + this.parseInt(bytes2Index + 1)]);
          bytes2Index += 5;
        } else if (total3 == 202
            || total3 == 203
            || total3 == 204
            || total3 == 205
            || total3 == 206
            || total3 == 207
            || total3 == 208
            || total3 == 209
            || total3 == 210
            || total3 == 211
            || total3 == 212
            || total3 == 213
            || total3 == 214
            || total3 == 215
            || total3 == 216
            || total3 == 217
            || total3 == 218
            || total3 == 219) {
          total3 = total3 < 218 ? total3 - 49 : total3 - 20;
          Label label5 = labels[labelIndex2 + this.fromInt(bytes2Index + 1)];
          if (total3 != 167 && total3 != 168) {
            total3 = total3 < 167 ? (total3 + 1 ^ 1) - 1 : total3 ^ 1;
            Label label6 = this.computeLabel(labelIndex2 + 3, labels);
            methodVisitor.applyInt(total3, label6);
            methodVisitor.applyInt(200, label5);
            byteValue2 = 1;
          } else {
            methodVisitor.applyInt(total3 + 33, label5);
          }

          bytes2Index += 3;
        } else if (total3 == 220) {
          methodVisitor.applyInt(200, labels[labelIndex2 + this.parseInt(bytes2Index + 1)]);
          byteValue2 = 1;
          bytes2Index += 5;
        } else if (total3 == 196) {
          if ((total3 = bytes22[bytes2Index + 1] & 255) == 132) {
            methodVisitor.writeInt(this.fromInt(bytes2Index + 2), this.getShort(bytes2Index + 4));
            bytes2Index += 6;
          } else {
            methodVisitor.updateInt(total3, this.fromInt(bytes2Index + 2));
            bytes2Index += 4;
          }
        } else if (total3 == 170) {
          bytes2Index += 4 - (labelIndex2 & 3);
          Label label7 = labels[labelIndex2 + this.parseInt(bytes2Index)];
          int intValue16 = this.parseInt(bytes2Index + 4);
          int intValue17 = this.parseInt(bytes2Index + 8);
          bytes2Index += 12;
          Label[] labels2 = new Label[intValue17 - intValue16 + 1];

          for (int labelIndex4 = 0; labelIndex4 < labels2.length; labelIndex4++) {
            labels2[labelIndex4] = labels[labelIndex2 + this.parseInt(bytes2Index)];
            bytes2Index += 4;
          }

          methodVisitor.applyInt(intValue16, intValue17, label7, labels2);
        } else if (total3 == 171) {
          bytes2Index += 4 - (labelIndex2 & 3);
          Label label8 = labels[labelIndex2 + this.parseInt(bytes2Index)];
          int length3 = this.parseInt(bytes2Index + 4);
          bytes2Index += 8;
          int[] intValues = new int[length3];
          Label[] labels3 = new Label[length3];

          for (int index2 = 0; index2 < length3; index2++) {
            intValues[index2] = this.parseInt(bytes2Index);
            labels3[index2] = labels[labelIndex2 + this.parseInt(bytes2Index + 4)];
            bytes2Index += 8;
          }

          methodVisitor.applyLabel(label8, intValues, labels3);
        } else if (total3 == 21
            || total3 == 22
            || total3 == 23
            || total3 == 24
            || total3 == 25
            || total3 == 54
            || total3 == 55
            || total3 == 56
            || total3 == 57
            || total3 == 58
            || total3 == 169) {
          methodVisitor.updateInt(total3, bytes22[bytes2Index + 1] & 255);
          bytes2Index += 2;
        } else if (total3 == 16 || total3 == 188) {
          methodVisitor.applyInt(total3, bytes22[bytes2Index + 1]);
          bytes2Index += 2;
        } else if (total3 == 17) {
          methodVisitor.applyInt(total3, this.getShort(bytes2Index + 1));
          bytes2Index += 3;
        } else if (total3 == 18) {
          int intValue18 = bytes22[bytes2Index + 1] & 255;
          methodVisitor.setObject(this.createObject(intValue18, chars));
          bytes2Index += 2;
        } else if (total3 == 19 || total3 == 20) {
          int intValue19 = this.fromInt(bytes2Index + 1);
          methodVisitor.setObject(this.createObject(intValue19, chars));
          bytes2Index += 3;
        } else if (total3 == 178
            || total3 == 179
            || total3 == 180
            || total3 == 181
            || total3 == 182
            || total3 == 183
            || total3 == 184
            || total3 == 185) {
          int intValue20 = this.ints[this.fromInt(bytes2Index + 1)];
          int intValue21 = this.ints[this.fromInt(intValue20 + 2)];
          String text3 = this.findString(intValue20, chars);
          String text4 = this.createString(intValue21, chars);
          int sum2 = intValue21 + 2;
          String text5 = this.createString(sum2, chars);
          if (total3 < 182) {
            methodVisitor.applyInt(total3, text3, text4, text5);
          } else {
            int intValue22 = bytes22[intValue20 - 1] == 11 ? 1 : 0;
            methodVisitor.applyInt(total3, text3, text4, text5, (intValue22 != 0));
          }

          if (total3 == 185) {
            bytes2Index += 5;
          } else {
            bytes2Index += 3;
          }
        } else if (total3 == 186) {
          int intValue23 = this.ints[this.fromInt(bytes2Index + 1)];
          int intValue24 = this.ints[this.fromInt(intValue23 + 2)];
          String text6 = this.createString(intValue24, chars);
          int sum3 = intValue24 + 2;
          String text7 = this.createString(sum3, chars);
          int total4 = this.ints2[this.fromInt(intValue23)];
          int intValue25 = this.fromInt(total4);
          Handle handle = (Handle) this.createObject(intValue25, chars);
          Object[] values;
          int[] intValues2 = new int[(values = new Object[this.fromInt(total4 + 2)]).length];
          total4 += 4;

          for (int index3 = 0; index3 < values.length; index3++) {
            intValue24 = this.fromInt(total4);
            values[index3] = this.createObject(intValue24, chars);
            intValues2[index3] = intValue24;
            total4 += 2;
          }

          methodVisitor.applyString(text6, text7, handle, values, intValues2);
          bytes2Index += 5;
        } else if (total3 == 187 || total3 == 189 || total3 == 192 || total3 == 193) {
          int sum4 = bytes2Index + 1;
          methodVisitor.applyInt(total3, this.findString(sum4, chars));
          bytes2Index += 3;
        } else if (total3 == 132) {
          methodVisitor.writeInt(bytes22[bytes2Index + 1] & 255, bytes22[bytes2Index + 2]);
          bytes2Index += 3;
        } else {
          if (total3 != 197) {
            throw new ClientAssertionError();
          }

          int sum5 = bytes2Index + 1;
          methodVisitor.updateString(this.findString(sum5, chars), bytes22[bytes2Index + 3] & 255);
          bytes2Index += 4;
        }

        for (;
            intArray != null && intIndex < intArray.length && intValue14 <= labelIndex2;
            intValue14 = this.createInt(intArray, ++intIndex)) {
          if (intValue14 == labelIndex2) {
            int total5 = this.createInt(context, intArray[intIndex]);
            String text8 = this.createString(total5, chars);
            total5 += 2;
            AnnotationVisitor annotationVisitor =
                methodVisitor.computeAnnotationVisitor(context.size, context.typePath, text8, true);
            this.createInt(annotationVisitor, total5, true, chars);
          }
        }

        for (;
            intArray2 != null && intIndex2 < intArray2.length && intValue15 <= labelIndex2;
            intValue15 = this.createInt(intArray2, ++intIndex2)) {
          if (intValue15 == labelIndex2) {
            int total6 = this.createInt(context, intArray2[intIndex2]);
            String text9 = this.createString(total6, chars);
            total6 += 2;
            AnnotationVisitor annotationVisitor2 =
                methodVisitor.computeAnnotationVisitor(
                    context.size, context.typePath, text9, false);
            this.createInt(annotationVisitor2, total6, true, chars);
          }
        }
      }

      if (labels[labelIndex] != null) {
        methodVisitor.setLabel(labels[labelIndex]);
      }

      if (intValue7 != 0 && (context.index & 2) == 0) {
        int[] intValues3 = null;
        if (count4 != 0) {
          intValues3 = new int[this.fromInt(count4) * 3];
          bytes2Index = count4 + 2;

          for (int index4 = intValues3.length; index4 > 0; bytes2Index += 10) {
            int index5 = index4 + -1;
            intValues3[index5] = bytes2Index + 6;
            int index6 = index5 + -1;
            intValues3[index6] = this.fromInt(bytes2Index + 8);
            index4 = index6 + -1;
            intValues3[index4] = this.fromInt(bytes2Index);
          }
        }

        int count7 = this.fromInt(intValue7);
        bytes2Index = intValue7 + 2;

        while (count7-- > 0) {

          int labelIndex5 = this.fromInt(bytes2Index);
          int intValue26 = this.fromInt(bytes2Index + 2);
          int sum6 = bytes2Index + 4;
          String text10 = this.createString(sum6, chars);
          int sum7 = bytes2Index + 6;
          String text11 = this.createString(sum7, chars);
          int intValue27 = this.fromInt(bytes2Index + 8);
          bytes2Index += 10;
          String text12 = null;
          if (intValues3 != null) {
            for (int index7 = 0; index7 < intValues3.length; index7 += 3) {
              if (intValues3[index7] == labelIndex5 && intValues3[index7 + 1] == intValue27) {
                int intValue28 = intValues3[index7 + 2];
                text12 = this.createString(intValue28, chars);
                break;
              }
            }
          }

          methodVisitor.applyString(
              text10,
              text11,
              text12,
              labels[labelIndex5],
              labels[labelIndex5 + intValue26],
              intValue27);
        }
      }

      if (intArray != null) {
        for (int offset2 : intArray) {
          int intValue29;
          if ((intValue29 = this.findInt(offset2)) == 64 || intValue29 == 65) {
            bytes2Index = this.createInt(context, offset2);
            String text13 = this.createString(bytes2Index, chars);
            bytes2Index += 2;
            AnnotationVisitor annotationVisitor3 =
                methodVisitor.createAnnotationVisitor(
                    context.size,
                    context.typePath,
                    context.labels2,
                    context.labels3,
                    context.ints,
                    text13,
                    true);
            this.createInt(annotationVisitor3, bytes2Index, true, chars);
          }
        }
      }

      if (intArray2 != null) {
        for (int offset3 : intArray2) {
          int intValue30;
          if ((intValue30 = this.findInt(offset3)) == 64 || intValue30 == 65) {
            bytes2Index = this.createInt(context, offset3);
            String text14 = this.createString(bytes2Index, chars);
            bytes2Index += 2;
            AnnotationVisitor annotationVisitor4 =
                methodVisitor.createAnnotationVisitor(
                    context.size,
                    context.typePath,
                    context.labels2,
                    context.labels3,
                    context.ints,
                    text14,
                    false);
            this.createInt(annotationVisitor4, bytes2Index, true, chars);
          }
        }
      }

      while (attribute != null) {
        Attribute attribute3 = attribute.attribute;
        attribute.attribute = null;
        methodVisitor.setAttribute(attribute);
        attribute = attribute3;
      }

      methodVisitor.processInt(length, length2);
      return;
    }
  }

  private Label createLabel(int labelIndex, Label[] labels) {
    if (labels[labelIndex] == null) {
      labels[labelIndex] = new Label();
    }

    return labels[labelIndex];
  }

  private Label computeLabel(int intValue, Label[] labels) {
    Label label = this.createLabel(intValue, labels);
    label.port = (short) (label.port & -2);
    return label;
  }

  private void applyInt(int labelIndex, Label[] labels) {
    if (labels[labelIndex] == null) {
      Label label = this.createLabel(labelIndex, labels);
      label.port = (short) (label.port | 1);
    }
  }

  private int[] createIntArray(
      MethodVisitor methodVisitor, Context context, int total, boolean flag) {
    char[] chars = context.chars;
    int[] intArray = new int[this.fromInt(total)];
    total += 2;

    for (int index2 = 0; index2 < intArray.length; index2++) {
      intArray[index2] = total;
      int intValue;
      int count2;
      if ((count2 = (intValue = this.parseInt(total)) >>> 24) != 64 && count2 != 65) {
        if (count2 != 71 && count2 != 72 && count2 != 73 && count2 != 74 && count2 != 75) {
          if (count2 != 16
              && count2 != 17
              && count2 != 18
              && count2 != 23
              && count2 != 66
              && count2 != 67
              && count2 != 68
              && count2 != 69
              && count2 != 70) {
            throw new ClientIllegalArgumentException();
          }

          total += 3;
        } else {
          total += 4;
        }
      } else {
        count2 = this.fromInt(total + 1);
        total += 3;

        while (count2-- > 0) {

          int intValue2 = this.fromInt(total);
          int intValue3 = this.fromInt(total + 2);
          total += 6;
          this.computeLabel(intValue2, context.labels);
          this.computeLabel(intValue2 + intValue3, context.labels);
        }
      }

      count2 = this.findInt(total);
      if (intValue >>> 24 == 66) {
        TypePath typePath = count2 == 0 ? null : new TypePath(this.bytes2, total);
        total += 1 + 2 * count2;
        String text = this.createString(total, chars);
        total += 2;
        AnnotationVisitor annotationVisitor =
            methodVisitor.findAnnotationVisitor(intValue & -256, typePath, text, flag);
        total = this.createInt(annotationVisitor, total, true, chars);
      } else {
        total += 3 + 2 * count2;
        Object annotationVisitor2 = null;
        total = this.createInt((AnnotationVisitor) annotationVisitor2, total, true, chars);
      }
    }

    return intArray;
  }

  private int createInt(int[] integers, int integerIndex) {
    return integers != null
            && integerIndex < integers.length
            && this.findInt(integers[integerIndex]) >= 67
        ? this.fromInt(integers[integerIndex] + 1)
        : -1;
  }

  private int createInt(Context context, int offset) {
    int targetInfo = this.parseInt(offset);
    int targetType = targetInfo >>> 24;
    switch (targetType) {
      case 0:
      case 1:
      case 22:
        targetInfo &= 0xFFFF0000;
        offset += 2;
        break;
      case 19:
      case 20:
      case 21:
        targetInfo &= 0xFF000000;
        offset++;
        break;
      case 64:
      case 65:
        targetInfo &= 0xFF000000;
        int rangeCount = this.fromInt(offset + 1);
        offset += 3;
        context.labels2 = new Label[rangeCount];
        context.labels3 = new Label[rangeCount];
        context.ints = new int[rangeCount];
        for (int range = 0; range < rangeCount; range++) {
          int start = this.fromInt(offset);
          int length = this.fromInt(offset + 2);
          int slot = this.fromInt(offset + 4);
          offset += 6;
          context.labels2[range] = this.computeLabel(start, context.labels);
          context.labels3[range] = this.computeLabel(start + length, context.labels);
          context.ints[range] = slot;
        }
        break;
      case 71:
      case 72:
      case 73:
      case 74:
      case 75:
        targetInfo &= 0xFF0000FF;
        offset += 4;
        break;
      case 16:
      case 17:
      case 18:
      case 23:
      case 66:
        targetInfo &= 0xFFFFFF00;
        offset += 3;
        break;
      case 67:
      case 68:
      case 69:
      case 70:
        targetInfo &= 0xFF000000;
        offset += 3;
        break;
      default:
        throw new ClientIllegalArgumentException();
    }
    context.size = targetInfo;
    int pathLength = this.findInt(offset);
    context.typePath = pathLength == 0 ? null : new TypePath(this.bytes2, offset);
    return offset + 1 + 2 * pathLength;
  }

  private void applyMethodVisitor(
      MethodVisitor methodVisitor, Context context, int total, boolean flag) {
    int count2 = this.bytes2[total++] & 255;
    methodVisitor.applyInt(count2, flag);
    char[] chars = context.chars;

    for (int index2 = 0; index2 < count2; index2++) {
      int count3 = this.fromInt(total);
      total += 2;

      while (count3-- > 0) {

        String text = this.createString(total, chars);
        total += 2;
        AnnotationVisitor annotationVisitor =
            methodVisitor.createAnnotationVisitor(index2, text, flag);
        total = this.createInt(annotationVisitor, total, true, chars);
      }
    }
  }

  private int createInt(
      AnnotationVisitor annotationVisitor, int total, boolean flag, char[] characters) {
    int count2 = this.fromInt(total);
    total += 2;
    if (flag) {
      while (count2-- > 0) {

        String text = this.createString(total, characters);
        int sum = total + 2;
        total = this.createInt(annotationVisitor, sum, text, characters);
      }
    } else {
      while (count2-- > 0) {

        Object text2 = null;
        total = this.createInt(annotationVisitor, total, (String) text2, characters);
      }
    }

    if (annotationVisitor != null) {
      annotationVisitor.execute();
    }

    return total;
  }

  private int createInt(
      AnnotationVisitor annotationVisitor, int bytes2Index, String text, char[] characters) {
    if (annotationVisitor == null) {
      int intValue;
      if ((intValue = this.bytes2[bytes2Index] & 255) == 101) {
        return bytes2Index + 5;
      } else if (intValue == 64) {
        int sum = bytes2Index + 3;
        Object annotationVisitor2 = null;
        return this.createInt((AnnotationVisitor) annotationVisitor2, sum, true, characters);
      } else if (intValue == 91) {
        int sum2 = bytes2Index + 1;
        Object annotationVisitor3 = null;
        return this.createInt((AnnotationVisitor) annotationVisitor3, sum2, false, characters);
      } else {
        return bytes2Index + 3;
      }
    } else {
      int length;
      if ((length = this.bytes2[bytes2Index++] & 255) == 66) {
        annotationVisitor.applyString(
            text, (byte) this.parseInt(this.ints[this.fromInt(bytes2Index)]));
        bytes2Index += 2;
      } else if (length == 67) {
        annotationVisitor.applyString(
            text, (char) this.parseInt(this.ints[this.fromInt(bytes2Index)]));
        bytes2Index += 2;
      } else if (length == 68 || length == 70 || length == 73 || length == 74) {
        int intValue2 = this.fromInt(bytes2Index);
        annotationVisitor.applyString(text, this.createObject(intValue2, characters));
        bytes2Index += 2;
      } else if (length == 83) {
        annotationVisitor.applyString(
            text, (short) this.parseInt(this.ints[this.fromInt(bytes2Index)]));
        bytes2Index += 2;
      } else if (length == 90) {
        annotationVisitor.applyString(
            text,
            this.parseInt(this.ints[this.fromInt(bytes2Index)]) == 0
                ? Boolean.FALSE
                : Boolean.TRUE);
        bytes2Index += 2;
      } else if (length == 115) {
        annotationVisitor.applyString(text, this.createString(bytes2Index, characters));
        bytes2Index += 2;
      } else if (length == 101) {
        String enumDescriptor = this.createString(bytes2Index, characters);
        int sum3 = bytes2Index + 2;
        annotationVisitor.applyString(text, enumDescriptor, this.createString(sum3, characters));
        bytes2Index += 4;
      } else if (length == 99) {
        annotationVisitor.applyString(
            text, Type.getType(this.createString(bytes2Index, characters)));
        bytes2Index += 2;
      } else if (length == 64) {
        AnnotationVisitor annotationVisitor4 =
            annotationVisitor.append(text, this.createString(bytes2Index, characters));
        int sum4 = bytes2Index + 2;
        AnnotationVisitor annotationVisitor5 = annotationVisitor4;
        bytes2Index = this.createInt(annotationVisitor5, sum4, true, characters);
      } else {
        if (length != 91) {
          throw new ClientIllegalArgumentException();
        }

        length = this.fromInt(bytes2Index);
        bytes2Index += 2;
        if (length == 0) {
          AnnotationVisitor annotationVisitor6 = annotationVisitor.appendString(text);
          int difference = bytes2Index - 2;
          AnnotationVisitor annotationVisitor7 = annotationVisitor6;
          return this.createInt(annotationVisitor7, difference, false, characters);
        }

        int intValue3;
        if ((intValue3 = this.bytes2[bytes2Index] & 255) == 66) {
          byte[] byteValues = new byte[length];

          for (int byteValueIndex = 0; byteValueIndex < length; byteValueIndex++) {
            byteValues[byteValueIndex] =
                (byte) this.parseInt(this.ints[this.fromInt(bytes2Index + 1)]);
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, byteValues);
        } else if (intValue3 == 90) {
          boolean[] flags = new boolean[length];

          for (int flagIndex = 0; flagIndex < length; flagIndex++) {
            flags[flagIndex] = (this.parseInt(this.ints[this.fromInt(bytes2Index + 1)]) != 0);
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, flags);
        } else if (intValue3 == 83) {
          short[] shortValues = new short[length];

          for (int shortValueIndex = 0; shortValueIndex < length; shortValueIndex++) {
            shortValues[shortValueIndex] =
                (short) this.parseInt(this.ints[this.fromInt(bytes2Index + 1)]);
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, shortValues);
        } else if (intValue3 == 67) {
          characters = new char[length];

          for (int characterIndex = 0; characterIndex < length; characterIndex++) {
            characters[characterIndex] =
                (char) this.parseInt(this.ints[this.fromInt(bytes2Index + 1)]);
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, characters);
        } else if (intValue3 == 73) {
          int[] intValues = new int[length];

          for (int index2 = 0; index2 < length; index2++) {
            intValues[index2] = this.parseInt(this.ints[this.fromInt(bytes2Index + 1)]);
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, intValues);
        } else if (intValue3 == 74) {
          long[] longValues = new long[length];

          for (int longValueIndex = 0; longValueIndex < length; longValueIndex++) {
            longValues[longValueIndex] = this.getLong(this.ints[this.fromInt(bytes2Index + 1)]);
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, longValues);
        } else if (intValue3 == 70) {
          float[] floatValues = new float[length];

          for (int floatValueIndex = 0; floatValueIndex < length; floatValueIndex++) {
            floatValues[floatValueIndex] =
                Float.intBitsToFloat(this.parseInt(this.ints[this.fromInt(bytes2Index + 1)]));
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, floatValues);
        } else if (intValue3 == 68) {
          double[] doubleValues = new double[length];

          for (int doubleValueIndex = 0; doubleValueIndex < length; doubleValueIndex++) {
            doubleValues[doubleValueIndex] =
                Double.longBitsToDouble(this.getLong(this.ints[this.fromInt(bytes2Index + 1)]));
            bytes2Index += 3;
          }

          annotationVisitor.applyString(text, doubleValues);
        } else {
          AnnotationVisitor annotationVisitor8 = annotationVisitor.appendString(text);
          int difference2 = bytes2Index - 2;
          AnnotationVisitor annotationVisitor9 = annotationVisitor8;
          bytes2Index = this.createInt(annotationVisitor9, difference2, false, characters);
        }
      }

      return bytes2Index;
    }
  }

  private void setContext(Context context) {
    String descriptor = context.string2;
    Object[] locals = context.objects;
    int localCount = 0;
    if ((context.count & 8) == 0) {
      localCount = 1;
      locals[0] =
          "<init>".equals(context.string)
              ? Opcodes.INTEGER7
              : this.findString(this.index + 2, context.chars);
    }
    int cursor = 1;
    char type;
    while ((type = descriptor.charAt(cursor++)) != ')') {
      int typeStart = cursor - 1;
      if (type == 'Z' || type == 'C' || type == 'B' || type == 'S' || type == 'I') {
        locals[localCount++] = Opcodes.INTEGER2;
      } else if (type == 'F') {
        locals[localCount++] = Opcodes.INTEGER3;
      } else if (type == 'J') {
        locals[localCount++] = Opcodes.INTEGER5;
      } else if (type == 'D') {
        locals[localCount++] = Opcodes.INTEGER4;
      } else if (type == '[') {
        while (descriptor.charAt(cursor) == '[') {
          cursor++;
        }
        if (descriptor.charAt(cursor) == 'L') {
          while (descriptor.charAt(++cursor) != ';') {}
        }
        locals[localCount++] = descriptor.substring(typeStart, ++cursor);
      } else if (type == 'L') {
        while (descriptor.charAt(cursor) != ';') {
          cursor++;
        }
        locals[localCount++] = descriptor.substring(typeStart + 1, cursor++);
      } else {
        break;
      }
    }
    context.offset = localCount;
  }

  private int createInt(int offset, boolean compressed, boolean expandFrames, Context context) {
    char[] characterBuffer = context.chars;
    Label[] labels = context.labels;
    int frameType;
    if (compressed) {
      frameType = this.bytes2[offset++] & 255;
    } else {
      frameType = 255;
      context.length = -1;
    }
    context.delay = 0;
    int offsetDelta;
    if (frameType < 64) {
      offsetDelta = frameType;
      context.capacity = 3;
      context.ticks = 0;
    } else if (frameType < 128) {
      offsetDelta = frameType - 64;
      offset = this.createInt(offset, context.objects2, 0, characterBuffer, labels);
      context.capacity = 4;
      context.ticks = 1;
    } else {
      if (frameType < 247) {
        throw new ClientIllegalArgumentException();
      }
      offsetDelta = this.fromInt(offset);
      offset += 2;
      if (frameType == 247) {
        offset = this.createInt(offset, context.objects2, 0, characterBuffer, labels);
        context.capacity = 4;
        context.ticks = 1;
      } else if (frameType < 251) {
        context.capacity = 2;
        context.delay = 251 - frameType;
        context.offset -= context.delay;
        context.ticks = 0;
      } else if (frameType == 251) {
        context.capacity = 3;
        context.ticks = 0;
      } else if (frameType < 255) {
        int localIndex = expandFrames ? context.offset : 0;
        for (int remaining = frameType - 251; remaining > 0; remaining--) {
          offset = this.createInt(offset, context.objects, localIndex++, characterBuffer, labels);
        }
        context.capacity = 1;
        context.delay = frameType - 251;
        context.offset += context.delay;
        context.ticks = 0;
      } else {
        int localCount = this.fromInt(offset);
        offset += 2;
        context.capacity = 0;
        context.delay = localCount;
        context.offset = localCount;
        for (int index = 0; index < localCount; index++) {
          offset = this.createInt(offset, context.objects, index, characterBuffer, labels);
        }
        int stackCount = this.fromInt(offset);
        offset += 2;
        context.ticks = stackCount;
        for (int index = 0; index < stackCount; index++) {
          offset = this.createInt(offset, context.objects2, index, characterBuffer, labels);
        }
      }
    }
    context.length += offsetDelta + 1;
    this.computeLabel(context.length, labels);
    return offset;
  }

  private int createInt(
      int total, Object[] arguments, int argumentIndex, char[] characters, Label[] labels) {
    int intValue;
    if ((intValue = this.bytes2[total++] & 255) == 0) {
      arguments[argumentIndex] = Opcodes.INTEGER;
    } else if (intValue == 1) {
      arguments[argumentIndex] = Opcodes.INTEGER2;
    } else if (intValue == 2) {
      arguments[argumentIndex] = Opcodes.INTEGER3;
    } else if (intValue == 3) {
      arguments[argumentIndex] = Opcodes.INTEGER4;
    } else if (intValue == 4) {
      arguments[argumentIndex] = Opcodes.INTEGER5;
    } else if (intValue == 5) {
      arguments[argumentIndex] = Opcodes.INTEGER6;
    } else if (intValue == 6) {
      arguments[argumentIndex] = Opcodes.INTEGER7;
    } else if (intValue == 7) {
      arguments[argumentIndex] = this.findString(total, characters);
      total += 2;
    } else {
      if (intValue != 8) {
        throw new ClientIllegalArgumentException();
      }

      arguments[argumentIndex] = this.computeLabel(this.fromInt(total), labels);
      total += 2;
    }

    return total;
  }

  public final int getInt() {
    int total = this.index + 8 + (this.fromInt(this.index + 6) << 1);
    int count2 = this.fromInt(total);
    total += 2;

    while (count2-- > 0) {

      int count3 = this.fromInt(total + 6);
      total += 8;

      while (count3-- > 0) {

        total += 6 + this.parseInt(total + 2);
      }
    }
    int count4 = this.fromInt(total);
    total += 2;

    while (count4-- > 0) {

      count2 = this.fromInt(total + 6);
      total += 8;

      while (count2-- > 0) {

        total += 6 + this.parseInt(total + 2);
      }
    }
    return total + 2;
  }

  private Attribute createAttribute(
      Attribute[] attributes, String text, int intValue, int intValue2) {
    Attribute[] attributes2 = attributes;
    int count2 = attributes.length;

    for (int attributeIndex = 0; attributeIndex < count2; attributeIndex++) {
      Attribute attribute;
      if ((attribute = attributes2[attributeIndex]).string.equals(text)) {
        return attribute.append(this, intValue, intValue2);
      }
    }

    return new Attribute(text).append(this, intValue, intValue2);
  }

  public final int readInt() {
    return this.ints.length;
  }

  public final int getInt(int intIndex) {
    return this.ints[intIndex];
  }

  public final int getCount() {
    return this.count;
  }

  public final int findInt(int bytes2Index) {
    return this.bytes2[bytes2Index] & 0xFF;
  }

  public final int fromInt(int bytes2Index) {
    byte[] bytes22 = this.bytes2;
    return (this.bytes2[bytes2Index] & 0xFF) << 8 | bytes22[bytes2Index + 1] & 0xFF;
  }

  private short getShort(int bytes2Index) {
    byte[] bytes22 = this.bytes2;
    return (short) ((this.bytes2[bytes2Index] & 255) << 8 | bytes22[bytes2Index + 1] & 255);
  }

  public final int parseInt(int bytes2Index) {
    byte[] bytes22 = this.bytes2;
    return (this.bytes2[bytes2Index] & 0xFF) << 24
        | (bytes22[bytes2Index + 1] & 0xFF) << 16
        | (bytes22[bytes2Index + 2] & 0xFF) << 8
        | bytes22[bytes2Index + 3] & 0xFF;
  }

  public final long getLong(int intValue) {
    long longValue = this.parseInt(intValue);
    long longValue2 = this.parseInt(intValue + 4) & 4294967295L;
    return longValue << 32 | longValue2;
  }

  public final String createString(int intValue, char[] characters) {
    int intValue2 = this.fromInt(intValue);
    return intValue != 0 && intValue2 != 0 ? this.computeString(intValue2, characters) : null;
  }

  public final String computeString(int stringIndex, char[] characters) {
    String text;
    if ((text = this.strings[stringIndex]) != null) {
      return text;
    } else {
      int intValue = this.ints[stringIndex];
      int sum = intValue + 2;
      int intValue2 = this.fromInt(intValue);
      return this.strings[stringIndex] = this.createString(sum, intValue2, characters);
    }
  }

  private String createString(int count2, int intValue, char[] characters) {
    intValue = count2 + intValue;
    int count3 = 0;
    byte[] bytes22 = this.bytes2;

    while (count2 < intValue) {
      byte byteValue;
      if (((byteValue = bytes22[count2++]) & 128) == 0) {
        characters[count3++] = (char) (byteValue & 127);
      } else if ((byteValue & 224) == 192) {
        characters[count3++] = (char) (((byteValue & 31) << 6) + (bytes22[count2++] & 63));
      } else {
        characters[count3++] =
            (char)
                (((byteValue & 15) << 12)
                    + ((bytes22[count2++] & 63) << 6)
                    + (bytes22[count2++] & 63));
      }
    }

    return new String(characters, 0, count3);
  }

  private String findString(int intValue, char[] characters) {
    int intValue2 = this.ints[this.fromInt(intValue)];
    return this.createString(intValue2, characters);
  }

  public final String readString(int intValue, char[] characters) {
    return this.findString(intValue, characters);
  }

  private ConstantDynamic createConstantDynamic(int constantDynamicIndex, char[] characters) {
    ConstantDynamic constantDynamic;
    if ((constantDynamic = this.constantDynamics[constantDynamicIndex]) != null) {
      return constantDynamic;
    } else {
      int intValue = this.ints[constantDynamicIndex];
      int intValue2 = this.ints[this.fromInt(intValue + 2)];
      String text = this.createString(intValue2, characters);
      int sum = intValue2 + 2;
      String text2 = this.createString(sum, characters);
      int intValue3 = this.ints2[this.fromInt(intValue)];
      int intValue4 = this.fromInt(intValue3);
      Handle handle = (Handle) this.createObject(intValue4, characters);
      Object[] values = new Object[this.fromInt(intValue3 + 2)];
      int total = intValue3 + 4;

      for (int index2 = 0; index2 < values.length; index2++) {
        int intValue5 = this.fromInt(total);
        values[index2] = this.createObject(intValue5, characters);
        total += 2;
      }

      return this.constantDynamics[constantDynamicIndex] =
          new ConstantDynamic(text, text2, handle, values);
    }
  }

  public final Object createObject(int intIndex, char[] characters) {
    int intValue = this.ints[intIndex];
    int intValue2;
    if ((intValue2 = this.bytes2[intValue - 1]) == 3) {
      return this.parseInt(intValue);
    } else if (intValue2 == 4) {
      return Float.intBitsToFloat(this.parseInt(intValue));
    } else if (intValue2 == 5) {
      return this.getLong(intValue);
    } else if (intValue2 == 6) {
      return Double.longBitsToDouble(this.getLong(intValue));
    } else if (intValue2 == 7) {
      return Type.findType(this.createString(intValue, characters));
    } else if (intValue2 == 8) {
      return this.createString(intValue, characters);
    } else if (intValue2 == 16) {
      return Type.fromString(this.createString(intValue, characters));
    } else if (intValue2 == 15) {
      intIndex = this.findInt(intValue);
      intValue = this.ints[this.fromInt(intValue + 1)];
      intValue2 = this.ints[this.fromInt(intValue + 2)];
      String text = this.findString(intValue, characters);
      String text2 = this.createString(intValue2, characters);
      int sum = intValue2 + 2;
      String text3 = this.createString(sum, characters);
      intValue = this.bytes2[intValue - 1] == 11 ? 1 : 0;
      return new Handle(intIndex, text, text2, text3, (intValue != 0));
    } else if (intValue2 == 17) {
      return this.createConstantDynamic(intIndex, characters);
    } else {
      throw new ClientIllegalArgumentException();
    }
  }
}

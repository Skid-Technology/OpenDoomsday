package com.doomsdayclient.reflect;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.ClassDumpWriter;
import com.doomsdayclient.jvm.classfile.CodeAttributeWriter;
import com.doomsdayclient.jvm.classfile.ConstantPoolReconstructor;
import com.doomsdayclient.jvm.classfile.MethodAttributeWriter;
import com.doomsdayclient.jvm.classfile.MethodBodyReader;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.HashMap;

public final class VmStructsFieldResolver extends ConstructorInvoker {
  private HotSpotVmStructs hotSpotVmStructs;
  private HashMap hashMap = new HashMap();
  private HashMap hashMap2 = new HashMap();

  public VmStructsFieldResolver(NativeBridge nativeBridge2, HotSpotVmStructs hotSpotVmStructs2) {
    super(nativeBridge2);
    this.hotSpotVmStructs = hotSpotVmStructs2;
  }

  @Override
  public final String findString(Object type) {
    return new AnnotationAttributeWriter((Class) type, this.hotSpotVmStructs)
        .readClassDumpWriter()
        .toString();
  }

  @Override
  public final ProtectedString findProtectedString(Object type) {
    return new AnnotationAttributeWriter((Class) type, this.hotSpotVmStructs)
        .readClassDumpWriter()
        .getProtectedString();
  }

  @Override
  public final String getString(Object type) {
    StringBuilder builder;
    (builder = new StringBuilder()).append('L');
    builder.append(
        new AnnotationAttributeWriter((Class) type, this.hotSpotVmStructs)
            .readClassDumpWriter()
            .toString());
    builder.append(';');
    return builder.toString();
  }

  @Override
  public final ProtectedString getProtectedString(Object type) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendChar('L');
    builder.appendProtectedCharSeque(
        new AnnotationAttributeWriter((Class) type, this.hotSpotVmStructs)
            .readClassDumpWriter()
            .getProtectedString());
    builder.appendChar(';');
    return builder.getProtectedString();
  }

  @Override
  public final Object getObject(ProtectedString text) {
    return super.nativeBridge.createObject(text, null);
  }

  @Override
  public final Object createObject(ProtectedString text, Object value) {
    return super.nativeBridge.createObject(text, value);
  }

  @Override
  public final FieldMappingResolver[] getFieldMappingResolvArray(Object type) {
    if (((Class<?>) type).isArray()) {
      return null;
    } else {
      AnnotationAttributeWriter annotationAttributeWriter;
      int length =
          (annotationAttributeWriter =
                  new AnnotationAttributeWriter((Class<?>) type, this.hotSpotVmStructs))
              .getInt();
      ConstantPoolReconstructor constantPoolRecons =
          annotationAttributeWriter.readConstantPoolRecons();
      FieldMappingResolver[] fieldMappingResolvArray = new FieldMappingResolver[length];

      for (int fieldMappingResolverIndex = 0;
          fieldMappingResolverIndex < length;
          fieldMappingResolverIndex++) {
        short shortValue = annotationAttributeWriter.findShort(fieldMappingResolverIndex);
        short shortValue2 = annotationAttributeWriter.fromInt(fieldMappingResolverIndex);
        ClassDumpWriter classDumpWriter = constantPoolRecons.readClassDumpWriter(shortValue);
        ClassDumpWriter classDumpWriter2 = constantPoolRecons.readClassDumpWriter(shortValue2);
        FieldMappingResolver fieldMappingResolver =
            new FieldMappingResolver(classDumpWriter.toString(), classDumpWriter2.toString());
        fieldMappingResolvArray[fieldMappingResolverIndex] = fieldMappingResolver;
      }

      return fieldMappingResolvArray;
    }
  }

  @Override
  public final MethodMappingResolver[] getMethodMappingResolArray(Object type) {
    if (((Class<?>) type).isArray()) {
      return null;
    } else {
      CodeAttributeWriter codeAttributeWrite;
      if ((codeAttributeWrite =
              new AnnotationAttributeWriter((Class<?>) type, this.hotSpotVmStructs)
                  .readCodeAttributeWrite())
          == null) {
        return null;
      } else {
        int count;
        MethodMappingResolver[] methodMappingResolArray =
            new MethodMappingResolver[count = codeAttributeWrite.readInt()];

        for (int methodMappingResolverIndex = 0;
            methodMappingResolverIndex < count;
            methodMappingResolverIndex++) {
          MethodAttributeWriter methodAttributeWri =
              codeAttributeWrite.readMethodAttributeWri(methodMappingResolverIndex);
          MethodMappingResolver methodMappingResolver =
              new MethodMappingResolver(
                  methodAttributeWri.getString(), methodAttributeWri.readString());
          methodMappingResolArray[methodMappingResolverIndex] = methodMappingResolver;
        }

        return methodMappingResolArray;
      }
    }
  }

  @Override
  public final MemberDescriptorPair[] getMemberDescriptorPaArray(Object classRef) {
    Class type;
    if ((type = (Class) classRef).isArray()) {
      return null;
    } else {
      AnnotationAttributeWriter annotationAttributeWriter;
      int length =
          (annotationAttributeWriter = new AnnotationAttributeWriter(type, this.hotSpotVmStructs))
              .getInt();
      ConstantPoolReconstructor constantPoolRecons =
          annotationAttributeWriter.readConstantPoolRecons();
      MemberDescriptorPair[] memberDescriptorPaArray = new MemberDescriptorPair[length];

      for (int memberDescriptorPairIndex = 0;
          memberDescriptorPairIndex < length;
          memberDescriptorPairIndex++) {
        short shortValue = annotationAttributeWriter.findShort(memberDescriptorPairIndex);
        short shortValue2 = annotationAttributeWriter.fromInt(memberDescriptorPairIndex);
        ClassDumpWriter classDumpWriter = constantPoolRecons.readClassDumpWriter(shortValue);
        ClassDumpWriter classDumpWriter2 = constantPoolRecons.readClassDumpWriter(shortValue2);
        byte[] bytes = classDumpWriter.readByteArray();
        byte[] bytes2 = classDumpWriter2.readByteArray();
        MemberDescriptorPair memberDescriptorPair;
        (memberDescriptorPair =
                    new MemberDescriptorPair(
                        new ProtectedString(bytes, 0, bytes.length - 1),
                        new ProtectedString(bytes2, 0, bytes2.length - 1)))
                .classRef =
            (Class) classRef;
        short shortValue3;
        boolean enabled =
            MethodBodyReader.matchesLong(
                shortValue3 = annotationAttributeWriter.getShort(memberDescriptorPairIndex));
        long address = super.nativeBridge.createLong(type, bytes, bytes2, enabled);
        memberDescriptorPair.address = address;
        memberDescriptorPair.enabled = enabled;
        memberDescriptorPaArray[memberDescriptorPairIndex] = memberDescriptorPair;
        UnsafeMemory.setByteArray(bytes);
        UnsafeMemory.setByteArray(bytes2);
        HashMap entries;
        if ((entries = (HashMap) this.hashMap.get(annotationAttributeWriter.getAddress()))
            == null) {
          entries = new HashMap();
          this.hashMap.put(annotationAttributeWriter.getAddress(), entries);
        }

        entries.put(address, Integer.valueOf(shortValue3));
      }

      return memberDescriptorPaArray;
    }
  }

  @Override
  public final ReflectionBinding[] getReflectionBindingArray(Object classRef) {
    Class type;
    if ((type = (Class) classRef).isArray()) {
      return null;
    } else {
      CodeAttributeWriter codeAttributeWrite;
      if ((codeAttributeWrite =
              new AnnotationAttributeWriter(type, this.hotSpotVmStructs).readCodeAttributeWrite())
          == null) {
        return null;
      } else {
        int count;
        ReflectionBinding[] reflectionBindingArray =
            new ReflectionBinding[count = codeAttributeWrite.readInt()];

        for (int reflectionBindingIndex = 0;
            reflectionBindingIndex < count;
            reflectionBindingIndex++) {
          MethodAttributeWriter methodAttributeWri;
          byte[] bytes =
              (methodAttributeWri =
                      codeAttributeWrite.readMethodAttributeWri(reflectionBindingIndex))
                  .getByteArray();
          byte[] bytes2 = methodAttributeWri.readByteArray();
          ReflectionBinding reflectionBinding;
          (reflectionBinding =
                      new ReflectionBinding(
                          new ProtectedString(bytes, 0, bytes.length - 1),
                          new ProtectedString(bytes2, 0, bytes2.length - 1)))
                  .classRef =
              (Class) classRef;
          int intValue;
          boolean enabled = MethodBodyReader.matchesLong(intValue = methodAttributeWri.buildInt());
          long address = super.nativeBridge.computeLong(type, bytes, bytes2, enabled);
          reflectionBinding.address = address;
          reflectionBinding.enabled = enabled;
          reflectionBindingArray[reflectionBindingIndex] = reflectionBinding;
          UnsafeMemory.setByteArray(bytes);
          UnsafeMemory.setByteArray(bytes2);
          this.hashMap2.put(address, intValue);
        }

        return reflectionBindingArray;
      }
    }
  }

  @Override
  public final MemberDescriptorPair createMemberDescriptorPa(
      Object classRef, ProtectedString[] texts) {
    Class type;
    if ((type = (Class) classRef).isArray()) {
      return null;
    } else {
      AnnotationAttributeWriter annotationAttributeWriter;
      int count =
          (annotationAttributeWriter = new AnnotationAttributeWriter(type, this.hotSpotVmStructs))
              .getInt();
      ConstantPoolReconstructor constantPoolRecons =
          annotationAttributeWriter.readConstantPoolRecons();

      for (int index = 0; index < count; index++) {
        short shortValue = annotationAttributeWriter.findShort(index);
        ProtectedString text =
            constantPoolRecons.readClassDumpWriter(shortValue).getProtectedString();

        for (int textIndex = 0; textIndex < texts.length; textIndex++) {
          if (texts[textIndex].matchesProtectedCharSeque(text)) {
            short shortValue2 = annotationAttributeWriter.fromInt(index);
            ProtectedString text2 =
                constantPoolRecons.readClassDumpWriter(shortValue2).getProtectedString();
            MemberDescriptorPair memberDescriptorPa;
            (memberDescriptorPa = new MemberDescriptorPair(text, text2)).classRef =
                (Class) classRef;
            boolean enabled =
                MethodBodyReader.matchesLong(annotationAttributeWriter.getShort(index));
            long address = super.nativeBridge.createLong(type, text, text2, enabled);
            memberDescriptorPa.address = address;
            memberDescriptorPa.enabled = enabled;
            return memberDescriptorPa;
          }
        }
      }

      return null;
    }
  }

  @Override
  public final MemberDescriptorPair createMemberDescriptorPa(Object classRef, String text) {
    Class type;
    if ((type = (Class) classRef).isArray()) {
      return null;
    } else {
      AnnotationAttributeWriter annotationAttributeWriter;
      int count =
          (annotationAttributeWriter = new AnnotationAttributeWriter(type, this.hotSpotVmStructs))
              .getInt();
      ConstantPoolReconstructor constantPoolRecons =
          annotationAttributeWriter.readConstantPoolRecons();

      for (int index = 0; index < count; index++) {
        short shortValue = annotationAttributeWriter.findShort(index);
        ProtectedString text2;
        if ((text2 = constantPoolRecons.readClassDumpWriter(shortValue).getProtectedString())
            .checkString(text)) {
          short shortValue2 = annotationAttributeWriter.fromInt(index);
          ProtectedString text3 =
              constantPoolRecons.readClassDumpWriter(shortValue2).getProtectedString();
          MemberDescriptorPair memberDescriptorPa;
          (memberDescriptorPa = new MemberDescriptorPair(text2, text3)).classRef = (Class) classRef;
          boolean enabled = MethodBodyReader.matchesLong(annotationAttributeWriter.getShort(index));
          long address = super.nativeBridge.createLong(type, text2, text3, enabled);
          memberDescriptorPa.address = address;
          memberDescriptorPa.enabled = enabled;
          return memberDescriptorPa;
        }
      }

      return null;
    }
  }

  @Override
  public final MemberDescriptorPair createMemberDescriptorPa(
      Object classRef, ProtectedString text) {
    Class type;
    if ((type = (Class) classRef).isArray()) {
      return null;
    } else {
      AnnotationAttributeWriter annotationAttributeWriter;
      int count =
          (annotationAttributeWriter = new AnnotationAttributeWriter(type, this.hotSpotVmStructs))
              .getInt();
      ConstantPoolReconstructor constantPoolRecons =
          annotationAttributeWriter.readConstantPoolRecons();

      for (int index = 0; index < count; index++) {
        short shortValue = annotationAttributeWriter.fromInt(index);
        ProtectedString text2;
        if ((text2 = constantPoolRecons.readClassDumpWriter(shortValue).getProtectedString())
            .matchesProtectedCharSeque(text)) {
          short shortValue2 = annotationAttributeWriter.findShort(index);
          text = constantPoolRecons.readClassDumpWriter(shortValue2).getProtectedString();
          MemberDescriptorPair memberDescriptorPa;
          (memberDescriptorPa = new MemberDescriptorPair(text, text2)).classRef = (Class) classRef;
          boolean enabled = MethodBodyReader.matchesLong(annotationAttributeWriter.getShort(index));
          long address = super.nativeBridge.createLong(type, text, text2, enabled);
          memberDescriptorPa.address = address;
          memberDescriptorPa.enabled = enabled;
          return memberDescriptorPa;
        }
      }

      return null;
    }
  }

  @Override
  public final ReflectionBinding createReflectionBinding(Object classRef, ProtectedString text) {
    Class value;
    if ((value = (Class) classRef).isArray()) {
      return null;
    } else {
      CodeAttributeWriter codeAttributeWrite;
      if ((codeAttributeWrite =
              new AnnotationAttributeWriter(value, this.hotSpotVmStructs).readCodeAttributeWrite())
          == null) {
        return null;
      } else {
        int count = codeAttributeWrite.readInt();

        for (int index = 0; index < count; index++) {
          MethodAttributeWriter methodAttributeWri =
              codeAttributeWrite.readMethodAttributeWri(index);
          if (text.checkString(methodAttributeWri.readString())) {
            ReflectionBinding reflectionBinding;
            (reflectionBinding =
                        new ReflectionBinding(
                            new ProtectedString(methodAttributeWri.getString()), text))
                    .classRef =
                (Class) classRef;
            boolean enabled = MethodBodyReader.matchesLong(methodAttributeWri.buildInt());
            long address =
                super.nativeBridge.createLong(
                    (Object) value, reflectionBinding.protectedString, text, enabled);
            reflectionBinding.address = address;
            reflectionBinding.enabled = enabled;
            return reflectionBinding;
          }
        }

        return null;
      }
    }
  }

  @Override
  public final ReflectionBinding computeReflectionBinding(Object classRef, ProtectedString text) {
    Class value;
    if ((value = (Class) classRef).isArray()) {
      return null;
    } else {
      CodeAttributeWriter codeAttributeWrite;
      if ((codeAttributeWrite =
              new AnnotationAttributeWriter(value, this.hotSpotVmStructs).readCodeAttributeWrite())
          == null) {
        return null;
      } else {
        int count = codeAttributeWrite.readInt();

        for (int index = 0; index < count; index++) {
          MethodAttributeWriter methodAttributeWri =
              codeAttributeWrite.readMethodAttributeWri(index);
          if (text.checkString(methodAttributeWri.getString())) {
            ReflectionBinding reflectionBinding;
            (reflectionBinding =
                        new ReflectionBinding(
                            new ProtectedString(methodAttributeWri.getString()),
                            new ProtectedString(methodAttributeWri.readString())))
                    .classRef =
                (Class) classRef;
            boolean enabled = MethodBodyReader.matchesLong(methodAttributeWri.buildInt());
            long address =
                super.nativeBridge.createLong(
                    (Object) value,
                    reflectionBinding.protectedString,
                    reflectionBinding.protectedString2,
                    enabled);
            reflectionBinding.address = address;
            reflectionBinding.enabled = enabled;
            return reflectionBinding;
          }
        }

        return null;
      }
    }
  }
}

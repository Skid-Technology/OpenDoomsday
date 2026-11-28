package com.doomsdayclient.reflect;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class VmStructsMethodResolver extends ConstructorInvoker {
  public VmStructsMethodResolver(NativeBridge nativeBridge2) {
    super(nativeBridge2);
    nativeBridge2.readLong();
  }

  @Override
  public final String findString(Object value) {
    byte[] bytes = (byte[]) super.nativeBridge.getObject(value);
    String text = new String(bytes, 1, bytes.length - 2, UnsafeMemory.charset);
    UnsafeMemory.setByteArray(bytes);
    return text;
  }

  @Override
  public final ProtectedString findProtectedString(Object value) {
    byte[] bytes = (byte[]) super.nativeBridge.getObject(value);
    ProtectedString text = new ProtectedString(bytes, 1, bytes.length - 2, UnsafeMemory.charset);
    UnsafeMemory.setByteArray(bytes);
    return text;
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
  public final String getString(Object value) {
    byte[] bytes = (byte[]) super.nativeBridge.getObject(value);
    String text = new String(bytes, UnsafeMemory.charset);
    UnsafeMemory.setByteArray(bytes);
    return text;
  }

  @Override
  public final ProtectedString getProtectedString(Object value) {
    byte[] bytes = (byte[]) super.nativeBridge.getObject(value);
    ProtectedString text = new ProtectedString(bytes, UnsafeMemory.charset);
    UnsafeMemory.setByteArray(bytes);
    return text;
  }

  @Override
  public final MemberDescriptorPair createMemberDescriptorPa(
      Object owner, ProtectedString[] texts) {
    MemberDescriptorPair[] members = this.getMemberDescriptorPaArray(owner);
    if (members == null) {
      return null;
    }

    for (int memberIndex = 0; memberIndex < members.length; memberIndex++) {
      for (int textIndex = 0; textIndex < texts.length; textIndex++) {
        if (members[memberIndex].protectedString.matchesProtectedCharSeque(texts[textIndex])) {
          return members[memberIndex];
        }
      }
    }

    return null;
  }

  @Override
  public final MemberDescriptorPair createMemberDescriptorPa(Object owner, String text) {
    MemberDescriptorPair[] members = this.getMemberDescriptorPaArray(owner);
    if (members == null) {
      return null;
    }

    for (int memberIndex = 0; memberIndex < members.length; memberIndex++) {
      if (members[memberIndex].protectedString.checkString(text)) {
        return members[memberIndex];
      }
    }

    return null;
  }

  @Override
  public final FieldMappingResolver[] getFieldMappingResolvArray(Object type) {
    long[] longs;
    if ((longs = (long[]) super.nativeBridge.findObject(type)) == null) {
      this.setObject(type);
      if ((longs = (long[]) super.nativeBridge.findObject(type)) == null && DoomsDay.isActive()) {
        ((Class) type).getDeclaredFields();
        longs = (long[]) super.nativeBridge.findObject(type);
      }
    }

    if (longs == null) {
      return null;
    } else {
      FieldMappingResolver[] fieldMappingResolvArray = new FieldMappingResolver[longs.length];

      for (int longIndex = 0; longIndex < longs.length; longIndex++) {
        long longValue = longs[longIndex];
        byte[] bytes = (byte[]) super.nativeBridge.createObject(type, longValue);
        int intValue = 0;

        for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
          if (bytes[byteIndex] == 0) {
            intValue = byteIndex;
            break;
          }
        }

        String text = new String(bytes, 0, intValue, UnsafeMemory.charset);
        String text2 =
            new String(bytes, intValue + 1, bytes.length - intValue - 1, UnsafeMemory.charset);
        FieldMappingResolver fieldMappingResolver = new FieldMappingResolver(text, text2);
        fieldMappingResolvArray[longIndex] = fieldMappingResolver;
        UnsafeMemory.setByteArray(bytes);
      }

      UnsafeMemory.setLongArray(longs);
      return fieldMappingResolvArray;
    }
  }

  @Override
  public final MethodMappingResolver[] getMethodMappingResolArray(Object type) {
    long[] longs;
    if ((longs = (long[]) super.nativeBridge.parseObject(type)) == null) {
      this.setObject(type);
      if ((longs = (long[]) super.nativeBridge.parseObject(type)) == null && DoomsDay.isActive()) {
        ((Class) type).getDeclaredMethods();
        longs = (long[]) super.nativeBridge.parseObject(type);
      }
    }

    if (longs == null) {
      return null;
    } else {
      MethodMappingResolver[] mappings = new MethodMappingResolver[longs.length];

      for (int longIndex = 0; longIndex < longs.length; longIndex++) {
        long longValue = longs[longIndex];
        byte[] bytes = (byte[]) super.nativeBridge.getObject(longValue);
        int intValue = 0;

        for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
          if (bytes[byteIndex] == 0) {
            intValue = byteIndex;
            break;
          }
        }

        String text = new String(bytes, 0, intValue, UnsafeMemory.charset);
        String text2 =
            new String(bytes, intValue + 1, bytes.length - intValue - 1, UnsafeMemory.charset);
        MethodMappingResolver methodMappingResolver = new MethodMappingResolver(text, text2);
        mappings[longIndex] = methodMappingResolver;
        UnsafeMemory.setByteArray(bytes);
      }

      UnsafeMemory.setLongArray(longs);
      return mappings;
    }
  }

  @Override
  public final MemberDescriptorPair[] getMemberDescriptorPaArray(Object classRef) {
    long[] longs;
    if ((longs = (long[]) super.nativeBridge.findObject(classRef)) == null) {
      this.setObject(classRef);
      if ((longs = (long[]) super.nativeBridge.findObject(classRef)) == null
          && DoomsDay.isActive()) {
        ((Class) classRef).getDeclaredFields();
        longs = (long[]) super.nativeBridge.findObject(classRef);
      }
    }

    if (longs != null) {
      MemberDescriptorPair[] memberDescriptorPaArray = new MemberDescriptorPair[longs.length];

      for (int longIndex = 0; longIndex < longs.length; longIndex++) {
        long address = longs[longIndex];
        byte[] bytes;
        byte[] bytes2 =
            getByteArray(bytes = (byte[]) super.nativeBridge.createObject(classRef, address));
        byte[] bytes3 = findByteArray(bytes);
        MemberDescriptorPair memberDescriptorPair;
        (memberDescriptorPair =
                    new MemberDescriptorPair(
                        new ProtectedString(bytes2), new ProtectedString(bytes3)))
                .classRef =
            (Class) classRef;
        memberDescriptorPair.address = address;
        int intValue = super.nativeBridge.createInt(classRef, address);
        memberDescriptorPair.enabled = ((8 & intValue) == 8);
        memberDescriptorPaArray[longIndex] = memberDescriptorPair;
        UnsafeMemory.setByteArray(bytes2);
        UnsafeMemory.setByteArray(bytes3);
        UnsafeMemory.setByteArray(bytes);
      }

      UnsafeMemory.setLongArray(longs);
      return memberDescriptorPaArray;
    } else {
      return null;
    }
  }

  @Override
  public final ReflectionBinding[] getReflectionBindingArray(Object classRef) {
    long[] longs;
    if ((longs = (long[]) super.nativeBridge.parseObject(classRef)) == null) {
      this.setObject(classRef);
      if ((longs = (long[]) super.nativeBridge.parseObject(classRef)) == null
          && DoomsDay.isActive()) {
        ((Class) classRef).getDeclaredMethods();
        longs = (long[]) super.nativeBridge.parseObject(classRef);
      }
    }

    if (longs != null) {
      ReflectionBinding[] reflectionBindingArray = new ReflectionBinding[longs.length];

      for (int longIndex = 0; longIndex < longs.length; longIndex++) {
        long address = longs[longIndex];
        byte[] bytes;
        byte[] bytes2 = getByteArray(bytes = (byte[]) super.nativeBridge.getObject(address));
        byte[] bytes3 = findByteArray(bytes);
        ReflectionBinding reflectionBinding;
        (reflectionBinding =
                    new ReflectionBinding(new ProtectedString(bytes2), new ProtectedString(bytes3)))
                .classRef =
            (Class) classRef;
        reflectionBinding.address = address;
        int intValue = super.nativeBridge.getInt(address);
        reflectionBinding.enabled = ((8 & intValue) == 8);
        reflectionBindingArray[longIndex] = reflectionBinding;
        UnsafeMemory.setByteArray(bytes2);
        UnsafeMemory.setByteArray(bytes3);
        UnsafeMemory.setByteArray(bytes);
      }

      UnsafeMemory.setLongArray(longs);
      return reflectionBindingArray;
    } else {
      return null;
    }
  }

  @Override
  public final MemberDescriptorPair createMemberDescriptorPa(Object owner, ProtectedString text) {
    MemberDescriptorPair[] members = this.getMemberDescriptorPaArray(owner);
    if (members == null) {
      return null;
    }

    for (int memberIndex = 0; memberIndex < members.length; memberIndex++) {
      if (members[memberIndex].protectedString2.matchesProtectedCharSeque(text)) {
        return members[memberIndex];
      }
    }

    return null;
  }

  @Override
  public final ReflectionBinding createReflectionBinding(Object owner, ProtectedString text) {
    ReflectionBinding[] members = this.getReflectionBindingArray(owner);
    if (members == null) {
      return null;
    }

    for (int memberIndex = 0; memberIndex < members.length; memberIndex++) {
      if (members[memberIndex].protectedString2.matchesProtectedCharSeque(text)) {
        return members[memberIndex];
      }
    }

    return null;
  }

  @Override
  public final ReflectionBinding computeReflectionBinding(Object owner, ProtectedString text) {
    ReflectionBinding[] members = this.getReflectionBindingArray(owner);
    if (members == null) {
      return null;
    }

    for (int memberIndex = 0; memberIndex < members.length; memberIndex++) {
      if (members[memberIndex].protectedString.matchesProtectedCharSeque(text)) {
        return members[memberIndex];
      }
    }

    return null;
  }
}

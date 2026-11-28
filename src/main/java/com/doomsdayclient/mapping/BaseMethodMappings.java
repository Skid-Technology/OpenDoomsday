package com.doomsdayclient.mapping;

import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class BaseMethodMappings {
  public FastArrayList fastArrayList = new FastArrayList();
  public final BaseClassMappings baseClassMappings;
  public boolean enabled;
  public boolean active;

  public BaseMethodMappings(BaseClassMappings baseClassMappings2) {
    this.baseClassMappings = baseClassMappings2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void execute() {}

  public final MappedMethod getMappedMethod(int intValue) {
    return (MappedMethod) this.fastArrayList.getObject(intValue);
  }

  public final void applyInt(int intValue, int intValue2) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedMethod mappedMethod;
      if (!(mappedMethod = (MappedMethod) this.fastArrayList.getObject(index)).isActive()) {
        mappedMethod.methodMappingResolver =
            mappedMethod.createMethodMappingResol(intValue, intValue2);
      }
    }
  }

  public final void setInt(int protectedStringIndex) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedMethod mappedMethod;
      if (!(mappedMethod = (MappedMethod) this.fastArrayList.getObject(index)).isActive()) {
        String text = mappedMethod.protectedStrings2[0].readString();
        mappedMethod.methodMappingResolver =
            new MethodMappingResolver(
                mappedMethod.protectedStrings[protectedStringIndex].readString(),
                this.baseClassMappings.getString(text));
      }
    }
  }

  public final void applyMappingStringPool(
      MappingStringPool mappingStringPool, ByteSlice byteSlice, int[] integers, int[] integers2) {
    int count = byteSlice.createInt();
    this.fastArrayList.setInt(count);
    MappingLookupIndex mappingLookupIndex = new MappingLookupIndex(byteSlice, count);

    for (int integerIndex = 0; integerIndex < count; integerIndex++) {
      int intValue;
      int intValue2 = (intValue = mappingLookupIndex.getInt(integerIndex)) & 15;
      ProtectedString text =
          mappingStringPool.findProtectedString(integers[integerIndex] >>> 16 & 65535);
      ProtectedString text2 = mappingStringPool.findProtectedString(integers[integerIndex] & 65535);
      int intValue3 = (intValue & 64) != 0 ? mappingLookupIndex.getInt() : integers2[integerIndex];
      MappedClass mappedClass = this.baseClassMappings.getMappedClass(intValue3 >>> 16);
      MappedClass mappedClass2 = this.baseClassMappings.getMappedClass(intValue3 & 65535);
      ProtectedString[] protectedStringArray = null;
      ProtectedString[] protectedStringArray2 = null;
      if (intValue2 > 0) {
        ProtectedString text3;
        if ((intValue & 32) != 0) {
          text3 = this.baseClassMappings.getProtectedString(text2);
        } else {
          text3 = mappingStringPool.findProtectedString(mappingLookupIndex.readInt());
        }

        protectedStringArray2 = this.baseClassMappings.getProtectedStringArray(text3);
        protectedStringArray =
            mappingLookupIndex.createProtectedStringArray(mappingStringPool, intValue2, text);
      }

      MappedMethod mappedMethod =
          new MappedMethod(
              mappedClass, mappedClass2, text, text2, protectedStringArray, protectedStringArray2);
      if (mappedClass.fastArrayList2 == null) {
        mappedClass.fastArrayList2 = new FastArrayList(4);
      }

      mappedClass.fastArrayList2.matchesObject(mappedMethod);
      if (mappedClass2.fastArrayList2 == null) {
        mappedClass2.fastArrayList2 = new FastArrayList(4);
      }

      mappedClass2.fastArrayList2.matchesObject(mappedMethod);
      this.fastArrayList.matchesObject(mappedMethod);
    }

    mappingLookupIndex.execute();
  }

  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder();

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      builder.append(this.fastArrayList.getObject(index) + "\r\n");
    }

    return builder.toString();
  }
}

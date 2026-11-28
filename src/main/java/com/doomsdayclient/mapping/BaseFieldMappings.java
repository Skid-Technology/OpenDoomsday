package com.doomsdayclient.mapping;

import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class BaseFieldMappings {
  public FastArrayList fastArrayList = new FastArrayList();
  public final BaseClassMappings baseClassMappings;
  public boolean enabled;
  public boolean active;

  public BaseFieldMappings(BaseClassMappings baseClassMappings2) {
    this.baseClassMappings = baseClassMappings2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void execute() {}

  public final MappedField getMappedField(int intValue) {
    return (MappedField) this.fastArrayList.getObject(intValue);
  }

  public final void setInt(int protectedStringIndex) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedField mappedField;
      if (!(mappedField = (MappedField) this.fastArrayList.getObject(index)).isActive()) {
        String text = mappedField.protectedStrings2[0].readString();
        mappedField.fieldMappingResolver =
            new FieldMappingResolver(
                mappedField.protectedStrings[protectedStringIndex].readString(),
                this.baseClassMappings.getString(text));
      }
    }
  }

  public final void applyInt(int intValue, int intValue2) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedField mappedField;
      if ((mappedField = (MappedField) this.fastArrayList.getObject(index)).protectedStrings
          != null) {
        mappedField.fieldMappingResolver =
            mappedField.createFieldMappingResolv(intValue, intValue2);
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

      MappedField mappedField =
          new MappedField(
              mappedClass, mappedClass2, text, text2, protectedStringArray, protectedStringArray2);
      if (mappedClass.fastArrayList == null) {
        mappedClass.fastArrayList = new FastArrayList(4);
      }

      mappedClass.fastArrayList.matchesObject(mappedField);
      if (mappedClass2.fastArrayList == null) {
        mappedClass2.fastArrayList = new FastArrayList(4);
      }

      mappedClass2.fastArrayList.matchesObject(mappedField);
      this.fastArrayList.matchesObject(mappedField);
    }

    mappingLookupIndex.execute();
  }
}

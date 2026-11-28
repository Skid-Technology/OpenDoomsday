package com.doomsdayclient.mapping;

import com.doomsdayclient.mapping.versions.FieldMappings_1_10_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_11_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_12_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_13_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_14_4;
import com.doomsdayclient.mapping.versions.FieldMappings_1_15_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_16_5;
import com.doomsdayclient.mapping.versions.FieldMappings_1_17_1;
import com.doomsdayclient.mapping.versions.FieldMappings_1_18_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_19_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_19_3;
import com.doomsdayclient.mapping.versions.FieldMappings_1_19_4;
import com.doomsdayclient.mapping.versions.FieldMappings_1_20_1;
import com.doomsdayclient.mapping.versions.FieldMappings_1_20_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_20_4;
import com.doomsdayclient.mapping.versions.FieldMappings_1_20_6;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_1;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_10;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_11;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_3;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_4;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_5;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_8;
import com.doomsdayclient.mapping.versions.FieldMappings_1_8_8;
import com.doomsdayclient.mapping.versions.FieldMappings_1_8_9;
import com.doomsdayclient.mapping.versions.FieldMappings_1_9_4;
import com.doomsdayclient.mapping.versions.FieldMappings_26_1_2;
import com.doomsdayclient.mapping.versions.FieldMappings_26_2;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class FieldMappingTable extends BaseFieldMappings {
  public boolean visible;
  public boolean initialized = false;
  public FieldMappingScope fieldMappingScope;

  public FieldMappingTable(ClassMappingTable classMappingTable, boolean initialized2) {
    super(classMappingTable);
    this.initialized = initialized2;
  }

  @Override
  public abstract void execute();

  public synchronized int createInt(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2, boolean flag) {
    if (this.visible) {
      for (int index = 0; index < super.fastArrayList.getIndex(); index++) {
        MappedField mappedField = (MappedField) super.fastArrayList.getObject(index);
        if (mappedClass.protectedString.matchesProtectedCharSeque(
                mappedField.mappedClass.protectedString)
            && mappedField.protectedString.checkString(text)) {
          return index;
        }
      }

      super.fastArrayList.matchesObject(
          new MappedField(
              mappedClass,
              mappedClass2,
              new ProtectedString(text),
              new ProtectedString(text2),
              null,
              null));
      return super.fastArrayList.getIndex() - 1;
    } else {
      if (this.initialized) {
        ;
      }

      for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
        MappedField mappedField2 = (MappedField) super.fastArrayList.getObject(index2);
        if (IdentifierParser.matchesProtectedCharSeque(
                mappedClass.protectedString, mappedField2.mappedClass.protectedString)
            && mappedField2.protectedString.checkString(text)) {
          if (this.initialized) {
            if (!mappedField2.enabled && flag) {
              mappedField2.enabled = true;
              super.enabled = true;
            }

            if (flag) {
              ;
            }

            mappedField2.active = true;
          }

          return index2;
        }
      }

      return this.fieldMappingScope.createInt(mappedClass, mappedClass2, text, text2, flag);
    }
  }

  public MappedField createMappedField(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2, boolean flag) {
    return (MappedField)
        super.fastArrayList.getObject(this.createInt(mappedClass, mappedClass2, text, text2, flag));
  }

  public MappedField createMappedField(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2) {
    return (MappedField)
        super.fastArrayList.getObject(
            this.createInt(mappedClass, mappedClass2, text, text2, false));
  }

  public synchronized boolean matchesMappedClass(
      MappedClass mappedClass, String text, boolean flag) {
    for (int index = 0; index < super.fastArrayList.getIndex(); index++) {
      boolean flag2 =
          mappedClass.protectedString.matchesProtectedCharSeque(
              ((MappedField) super.fastArrayList.getObject(index)).mappedClass.protectedString);
      boolean flag3 =
          ((MappedField) super.fastArrayList.getObject(index)).protectedString.checkString(text);
      if (flag2 && flag3) {
        return true;
      }
    }

    return this.fieldMappingScope.matchesMappedClass(mappedClass, text, flag);
  }

  public FieldMappings_1_8_9 getFieldMappings_1_8_() {
    return (FieldMappings_1_8_9) this;
  }

  public FieldMappings_1_9_4 getFieldMappings_1_9_() {
    return (FieldMappings_1_9_4) this;
  }

  public FieldMappings_1_10_2 getFieldMappings_1_10() {
    return (FieldMappings_1_10_2) this;
  }

  public FieldMappings_1_11_2 getFieldMappings_1_11() {
    return (FieldMappings_1_11_2) this;
  }

  public FieldMappings_1_12_2 getFieldMappings_1_12() {
    return (FieldMappings_1_12_2) this;
  }

  public FieldMappings_1_13_2 getFieldMappings_1_13() {
    return (FieldMappings_1_13_2) this;
  }

  public FieldMappings_1_14_4 getFieldMappings_1_14() {
    return (FieldMappings_1_14_4) this;
  }

  public FieldMappings_1_15_2 getFieldMappings_1_15() {
    return (FieldMappings_1_15_2) this;
  }

  public FieldMappings_1_16_5 getFieldMappings_1_16() {
    return (FieldMappings_1_16_5) this;
  }

  public FieldMappings_1_17_1 getFieldMappings_1_17() {
    return (FieldMappings_1_17_1) this;
  }

  public FieldMappings_1_18_2 getFieldMappings_1_18() {
    return (FieldMappings_1_18_2) this;
  }

  public FieldMappings_1_19_2 getFieldMappings_1_19() {
    return (FieldMappings_1_19_2) this;
  }

  public FieldMappings_1_19_3 readFieldMappings_1_19() {
    return (FieldMappings_1_19_3) this;
  }

  public FieldMappings_1_19_4 buildFieldMappings_1_19() {
    return (FieldMappings_1_19_4) this;
  }

  public FieldMappings_1_20_4 getFieldMappings_1_20() {
    return (FieldMappings_1_20_4) this;
  }

  public FieldMappings_1_20_6 readFieldMappings_1_20() {
    return (FieldMappings_1_20_6) this;
  }

  public FieldMappings_1_21_1 getFieldMappings_1_21() {
    return (FieldMappings_1_21_1) this;
  }

  public FieldMappings_1_21_3 readFieldMappings_1_21() {
    return (FieldMappings_1_21_3) this;
  }

  public FieldMappings_1_21_4 buildFieldMappings_1_21() {
    return (FieldMappings_1_21_4) this;
  }

  public FieldMappings_1_21_5 createFieldMappings_1_21() {
    return (FieldMappings_1_21_5) this;
  }

  public FieldMappings_1_21_8 computeFieldMappings_1_21() {
    return (FieldMappings_1_21_8) this;
  }

  public FieldMappings_1_21_10 getFieldMappings_1_212() {
    return (FieldMappings_1_21_10) this;
  }

  public FieldMappings_1_21_11 getFieldMappings_1_213() {
    return (FieldMappings_1_21_11) this;
  }

  public FieldMappings_26_1_2 getFieldMappings_26_1() {
    return (FieldMappings_26_1_2) this;
  }

  public FieldMappings_26_2 getFieldMappings_26_2() {
    return (FieldMappings_26_2) this;
  }

  public FieldMappings_1_8_8 readFieldMappings_1_8_() {
    return (FieldMappings_1_8_8) this;
  }

  public static FieldMappingTable createFieldMappingTable(
      ClassMappingTable classMappingTable, boolean flag) {
    ProtectedString protectedString = classMappingTable.protectedString;
    if (StringTable.STR_1_8_8.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_8_9(classMappingTable, flag);
    } else if (StringTable.STR_1_9_4.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_9_4(classMappingTable, flag);
    } else if (StringTable.STR_1_10_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_10_2(classMappingTable, flag);
    } else if (StringTable.STR_1_11_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_11_2(classMappingTable, flag);
    } else if (StringTable.STR_1_12_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_12_2(classMappingTable, flag);
    } else if (StringTable.STR_1_13_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_13_2(classMappingTable, flag);
    } else if (StringTable.STR_1_14_4.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_14_4(classMappingTable, flag);
    } else if (StringTable.STR_1_15_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_15_2(classMappingTable, flag);
    } else if (StringTable.STR_1_16_5.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_16_5(classMappingTable, flag);
    } else if (StringTable.STR_1_17_1.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_17_1(classMappingTable, flag);
    } else if (StringTable.STR_1_18_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_18_2(classMappingTable, flag);
    } else if (StringTable.STR_1_19_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_19_2(classMappingTable, flag);
    } else if (StringTable.STR_1_19_3.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_19_3(classMappingTable, flag);
    } else if (StringTable.STR_1_19_4.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_19_4(classMappingTable, flag);
    } else if (StringTable.STR_1_20_1.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_20_1(classMappingTable, flag);
    } else if (StringTable.STR_1_20_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_20_2(classMappingTable, flag);
    } else if (StringTable.STR_1_20_4.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_20_4(classMappingTable, flag);
    } else if (StringTable.STR_1_20_6.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_20_6(classMappingTable, flag);
    } else if (StringTable.STR_1_21_1.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_21_1(classMappingTable, flag);
    } else if (StringTable.STR_1_21_3.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_21_3(classMappingTable, flag);
    } else if (StringTable.STR_1_21_4.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_21_4(classMappingTable, flag);
    } else if (StringTable.STR_1_21_5.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_21_5(classMappingTable, flag);
    } else if (StringTable.STR_1_21_8.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_21_8(classMappingTable, flag);
    } else if (StringTable.STR_1_21_10.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_21_10(classMappingTable, flag);
    } else if (StringTable.STR_1_21_11.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_1_21_11(classMappingTable, flag);
    } else if (StringTable.STR_26_1_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_26_1_2(classMappingTable, flag);
    } else if (StringTable.STR_26_2.matchesProtectedCharSeque(protectedString)) {
      return new FieldMappings_26_2(classMappingTable, flag);
    } else {
      return StringTable.STR_26_3.matchesProtectedCharSeque(protectedString)
          ? new FieldMappings_1_8_8(classMappingTable, flag)
          : null;
    }
  }
}

package com.doomsdayclient.mapping;

import com.doomsdayclient.mapping.versions.MethodMappings_1_10_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_11_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_12_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_13_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_14_4;
import com.doomsdayclient.mapping.versions.MethodMappings_1_15_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_16_5;
import com.doomsdayclient.mapping.versions.MethodMappings_1_17_1;
import com.doomsdayclient.mapping.versions.MethodMappings_1_18_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_19_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_19_3;
import com.doomsdayclient.mapping.versions.MethodMappings_1_20_1;
import com.doomsdayclient.mapping.versions.MethodMappings_1_20_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_20_4;
import com.doomsdayclient.mapping.versions.MethodMappings_1_20_6;
import com.doomsdayclient.mapping.versions.MethodMappings_1_21_1;
import com.doomsdayclient.mapping.versions.MethodMappings_1_21_10;
import com.doomsdayclient.mapping.versions.MethodMappings_1_21_11;
import com.doomsdayclient.mapping.versions.MethodMappings_1_21_3;
import com.doomsdayclient.mapping.versions.MethodMappings_1_21_4;
import com.doomsdayclient.mapping.versions.MethodMappings_1_21_5;
import com.doomsdayclient.mapping.versions.MethodMappings_1_21_8;
import com.doomsdayclient.mapping.versions.MethodMappings_1_8_8;
import com.doomsdayclient.mapping.versions.MethodMappings_1_8_9;
import com.doomsdayclient.mapping.versions.MethodMappings_1_9_4;
import com.doomsdayclient.mapping.versions.MethodMappings_26_1_2;
import com.doomsdayclient.mapping.versions.MethodMappings_26_2;
import com.doomsdayclient.mapping.versions.MethodMappings_26_3;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public abstract class MethodMappingTable extends BaseMethodMappings {
  public boolean visible;
  public boolean initialized = false;
  public MethodMappingMatchHelper methodMappingMatchHelper;

  public MethodMappingTable(ClassMappingTable classMappingTable, boolean initialized2) {
    super(classMappingTable);
    this.initialized = initialized2;
  }

  @Override
  public abstract void execute();

  public MappedMethod createMappedMethod(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2) {
    return (MappedMethod)
        super.fastArrayList.getObject(
            this.createInt(mappedClass, mappedClass2, text, text2, false));
  }

  public MappedMethod computeMappedMethod(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2) {
    return (MappedMethod)
        super.fastArrayList.getObject(this.createInt(mappedClass, mappedClass2, text, text2, true));
  }

  public synchronized int createInt(
      MappedClass mappedClass,
      MappedClass mappedClass2,
      String text,
      String text2,
      boolean enabled2) {
    if (this.visible) {
      for (int index = 0; index < super.fastArrayList.getIndex(); index++) {
        MappedMethod mappedMethod = (MappedMethod) super.fastArrayList.getObject(index);
        boolean flag =
            IdentifierParser.matchesProtectedCharSeque(
                mappedClass.protectedString, mappedMethod.mappedClass.protectedString);
        boolean flag2 = mappedMethod.protectedString.checkString(text);
        boolean flag3 = mappedMethod.protectedString2.checkString(text2);
        if (flag && flag2 && flag3) {
          return index;
        }
      }

      super.fastArrayList.matchesObject(
          new MappedMethod(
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
        MappedMethod mappedMethod2 = (MappedMethod) super.fastArrayList.getObject(index2);
        boolean flag4 =
            IdentifierParser.matchesProtectedCharSeque(
                mappedClass.protectedString, mappedMethod2.mappedClass.protectedString);
        boolean flag5 = mappedMethod2.protectedString.checkString(text);
        boolean flag6 = mappedMethod2.protectedString2.checkString(text2);
        if (flag4 && flag5 && flag6) {
          if (this.initialized) {
            if (!mappedMethod2.enabled && enabled2) {
              mappedMethod2.enabled = enabled2;
              super.enabled = true;
            }

            if (enabled2) {
              ;
            }

            mappedMethod2.active = true;
          }

          return index2;
        }
      }

      return this.methodMappingMatchHelper.createInt(
          mappedClass, mappedClass2, text, text2, enabled2);
    }
  }

  public synchronized boolean matchesMappedClass(
      MappedClass mappedClass, String text, String text2, boolean flag) {
    for (int index = 0; index < super.fastArrayList.getIndex(); index++) {
      if (mappedClass.protectedString.matchesProtectedCharSeque(
              ((MappedMethod) super.fastArrayList.getObject(index)).mappedClass.protectedString)
          && ((MappedMethod) super.fastArrayList.getObject(index)).protectedString.checkString(text)
          && ((MappedMethod) super.fastArrayList.getObject(index))
              .protectedString2.checkString(text2)) {
        return true;
      }
    }

    return this.methodMappingMatchHelper.matchesMappedClass(mappedClass, text, text2, flag);
  }

  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder();

    for (int index = 0; index < super.fastArrayList.getIndex(); index++) {
      builder.append(super.fastArrayList.getObject(index) + "\r\n");
    }

    return builder.toString();
  }

  public MethodMappings_1_8_9 getMethodMappings_1_8() {
    return (MethodMappings_1_8_9) this;
  }

  public MethodMappings_1_9_4 getMethodMappings_1_9() {
    return (MethodMappings_1_9_4) this;
  }

  public MethodMappings_1_10_2 getMethodMappings_1_1() {
    return (MethodMappings_1_10_2) this;
  }

  public MethodMappings_1_11_2 readMethodMappings_1_1() {
    return (MethodMappings_1_11_2) this;
  }

  public MethodMappings_1_12_2 buildMethodMappings_1_1() {
    return (MethodMappings_1_12_2) this;
  }

  public MethodMappings_1_13_2 createMethodMappings_1_1() {
    return (MethodMappings_1_13_2) this;
  }

  public MethodMappings_1_14_4 computeMethodMappings_1_1() {
    return (MethodMappings_1_14_4) this;
  }

  public MethodMappings_1_15_2 getMethodMappings_1_12() {
    return (MethodMappings_1_15_2) this;
  }

  public MethodMappings_1_16_5 getMethodMappings_1_13() {
    return (MethodMappings_1_16_5) this;
  }

  public MethodMappings_1_17_1 getMethodMappings_1_14() {
    return (MethodMappings_1_17_1) this;
  }

  public MethodMappings_1_18_2 getMethodMappings_1_15() {
    return (MethodMappings_1_18_2) this;
  }

  public MethodMappings_1_19_2 getMethodMappings_1_16() {
    return (MethodMappings_1_19_2) this;
  }

  public MethodMappings_1_19_3 getMethodMappings_1_17() {
    return (MethodMappings_1_19_3) this;
  }

  public MethodMappings_1_20_1 getMethodMappings_1_2() {
    return (MethodMappings_1_20_1) this;
  }

  public MethodMappings_1_20_6 readMethodMappings_1_2() {
    return (MethodMappings_1_20_6) this;
  }

  public MethodMappings_1_21_1 buildMethodMappings_1_2() {
    return (MethodMappings_1_21_1) this;
  }

  public MethodMappings_1_21_3 createMethodMappings_1_2() {
    return (MethodMappings_1_21_3) this;
  }

  public MethodMappings_1_21_4 computeMethodMappings_1_2() {
    return (MethodMappings_1_21_4) this;
  }

  public MethodMappings_1_21_5 getMethodMappings_1_22() {
    return (MethodMappings_1_21_5) this;
  }

  public MethodMappings_1_21_8 getMethodMappings_1_23() {
    return (MethodMappings_1_21_8) this;
  }

  public MethodMappings_1_21_10 getMethodMappings_1_24() {
    return (MethodMappings_1_21_10) this;
  }

  public MethodMappings_1_21_11 getMethodMappings_1_25() {
    return (MethodMappings_1_21_11) this;
  }

  public MethodMappings_26_1_2 getMethodMappings_26_() {
    return (MethodMappings_26_1_2) this;
  }

  public MethodMappings_26_2 readMethodMappings_26_() {
    return (MethodMappings_26_2) this;
  }

  public MethodMappings_26_3 buildMethodMappings_26_() {
    return (MethodMappings_26_3) this;
  }

  public MethodMappings_1_8_8 readMethodMappings_1_8() {
    return (MethodMappings_1_8_8) this;
  }

  public static MethodMappingTable createMethodMappingTable(
      ClassMappingTable classMappingTable, boolean flag) {
    ProtectedString protectedString = classMappingTable.protectedString;
    if (StringTable.STR_1_8_8.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_8_9(classMappingTable, flag);
    } else if (StringTable.STR_1_9_4.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_9_4(classMappingTable, flag);
    } else if (StringTable.STR_1_10_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_10_2(classMappingTable, flag);
    } else if (StringTable.STR_1_11_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_11_2(classMappingTable, flag);
    } else if (StringTable.STR_1_12_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_12_2(classMappingTable, flag);
    } else if (StringTable.STR_1_13_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_13_2(classMappingTable, flag);
    } else if (StringTable.STR_1_14_4.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_14_4(classMappingTable, flag);
    } else if (StringTable.STR_1_15_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_15_2(classMappingTable, flag);
    } else if (StringTable.STR_1_16_5.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_16_5(classMappingTable, flag);
    } else if (StringTable.STR_1_17_1.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_17_1(classMappingTable, flag);
    } else if (StringTable.STR_1_18_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_18_2(classMappingTable, flag);
    } else if (StringTable.STR_1_19_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_19_2(classMappingTable, flag);
    } else if (StringTable.STR_1_19_3.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_19_3(classMappingTable, flag);
    } else if (StringTable.STR_1_19_4.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_20_1(classMappingTable, flag);
    } else if (StringTable.STR_1_20_1.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_20_2(classMappingTable, flag);
    } else if (StringTable.STR_1_20_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_20_4(classMappingTable, flag);
    } else if (StringTable.STR_1_20_4.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_20_6(classMappingTable, flag);
    } else if (StringTable.STR_1_20_6.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_21_1(classMappingTable, flag);
    } else if (StringTable.STR_1_21_1.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_21_3(classMappingTable, flag);
    } else if (StringTable.STR_1_21_3.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_21_4(classMappingTable, flag);
    } else if (StringTable.STR_1_21_4.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_21_5(classMappingTable, flag);
    } else if (StringTable.STR_1_21_5.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_21_8(classMappingTable, flag);
    } else if (StringTable.STR_1_21_8.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_21_10(classMappingTable, flag);
    } else if (StringTable.STR_1_21_10.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_1_21_11(classMappingTable, flag);
    } else if (StringTable.STR_1_21_11.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_26_1_2(classMappingTable, flag);
    } else if (StringTable.STR_26_1_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_26_2(classMappingTable, flag);
    } else if (StringTable.STR_26_2.matchesProtectedCharSeque(protectedString)) {
      return new MethodMappings_26_3(classMappingTable, flag);
    } else {
      return StringTable.STR_26_3.matchesProtectedCharSeque(protectedString)
          ? new MethodMappings_1_8_8(classMappingTable, flag)
          : null;
    }
  }
}

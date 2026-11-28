package com.doomsdayclient.mapping;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.mapping.versions.ClassMappings_1_10_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_11_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_12_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_13_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_14_4;
import com.doomsdayclient.mapping.versions.ClassMappings_1_15_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_16_5;
import com.doomsdayclient.mapping.versions.ClassMappings_1_17_1;
import com.doomsdayclient.mapping.versions.ClassMappings_1_18_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_19_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_19_3;
import com.doomsdayclient.mapping.versions.ClassMappings_1_19_4;
import com.doomsdayclient.mapping.versions.ClassMappings_1_20_1;
import com.doomsdayclient.mapping.versions.ClassMappings_1_20_2;
import com.doomsdayclient.mapping.versions.ClassMappings_1_20_4;
import com.doomsdayclient.mapping.versions.ClassMappings_1_20_6;
import com.doomsdayclient.mapping.versions.ClassMappings_1_21_1;
import com.doomsdayclient.mapping.versions.ClassMappings_1_21_10;
import com.doomsdayclient.mapping.versions.ClassMappings_1_21_11;
import com.doomsdayclient.mapping.versions.ClassMappings_1_21_3;
import com.doomsdayclient.mapping.versions.ClassMappings_1_21_4;
import com.doomsdayclient.mapping.versions.ClassMappings_1_21_5;
import com.doomsdayclient.mapping.versions.ClassMappings_1_21_8;
import com.doomsdayclient.mapping.versions.ClassMappings_1_8_8;
import com.doomsdayclient.mapping.versions.ClassMappings_1_8_9;
import com.doomsdayclient.mapping.versions.ClassMappings_1_9_4;
import com.doomsdayclient.mapping.versions.ClassMappings_26_1_2;
import com.doomsdayclient.mapping.versions.ClassMappings_26_2;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import java.util.ArrayList;
import java.util.List;

public abstract class ClassMappingTable extends BaseClassMappings {
  public MappingExceptionHandler mappingExceptionHandler;
  public boolean visible;
  public List list;
  public List list2;
  public List list3;
  public boolean initialized;
  public boolean running;
  public boolean loaded;
  public boolean ready;
  public MappedClassEntry mappedClassEntry;

  public ClassMappingTable(ProtectedString text, ProtectedString text2, boolean initialized2) {
    super(text, text2);
    ArrayList items;
    (items = new ArrayList()).add(MinecraftVersion.V1_13_2);
    items.add(MinecraftVersion.V1_12_2);
    items.add(MinecraftVersion.V1_12_1);
    items.add(MinecraftVersion.V1_11_2);
    items.add(MinecraftVersion.V1_10_2);
    items.add(MinecraftVersion.V1_9_4);
    items.add(MinecraftVersion.V1_8_9);
    items.add(MinecraftVersion.V1_8_8);
    items.add(MinecraftVersion.V1_8);
    this.running =
        (!(MinecraftVersion.createInt(text2, MinecraftVersion.V1_14) < 0
            && !this.matchesArrayList(items, text2)));
    this.initialized = initialized2;
  }

  public boolean matchesArrayList(ArrayList items, ProtectedString text) {
    for (int index = 0; index < items.size(); index++) {
      if (MinecraftVersion.createInt((MinecraftVersion) items.get(index), text) == 0) {
        return true;
      }
    }

    return false;
  }

  @Override
  public abstract void execute();

  public String getString() {
    return super.protectedString + "->" + super.protectedString2;
  }

  public synchronized int getInt(String text) {
    if (this.visible) {
      for (int index = 0; index < super.fastArrayList.getIndex(); index++) {
        if (((MappedClass) super.fastArrayList.getObject(index))
            .protectedString.checkString(text)) {
          return index;
        }
      }

      MappedClass mappedClass = new MappedClass(new ProtectedString(text), null);
      super.fastArrayList.matchesObject(mappedClass);
      return super.fastArrayList.getIndex() - 1;
    } else {
      for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
        if (((MappedClass) super.fastArrayList.getObject(index2))
            .protectedString.checkString(text)) {
          return index2;
        }
      }

      return this.mappedClassEntry.getInt(text);
    }
  }

  public MappedClass getMappedClass(String text) {
    return (MappedClass) super.fastArrayList.getObject(this.getInt(text));
  }

  public ClassMappings_1_8_9 getClassMappings_1_8_() {
    return (ClassMappings_1_8_9) this;
  }

  public ClassMappings_1_9_4 getClassMappings_1_9_() {
    return (ClassMappings_1_9_4) this;
  }

  public ClassMappings_1_10_2 getClassMappings_1_10() {
    return (ClassMappings_1_10_2) this;
  }

  public ClassMappings_1_11_2 getClassMappings_1_11() {
    return (ClassMappings_1_11_2) this;
  }

  public ClassMappings_1_12_2 getClassMappings_1_12() {
    return (ClassMappings_1_12_2) this;
  }

  public ClassMappings_1_13_2 getClassMappings_1_13() {
    return (ClassMappings_1_13_2) this;
  }

  public ClassMappings_1_14_4 getClassMappings_1_14() {
    return (ClassMappings_1_14_4) this;
  }

  public ClassMappings_1_15_2 getClassMappings_1_15() {
    return (ClassMappings_1_15_2) this;
  }

  public ClassMappings_1_16_5 getClassMappings_1_16() {
    return (ClassMappings_1_16_5) this;
  }

  public ClassMappings_1_17_1 getClassMappings_1_17() {
    return (ClassMappings_1_17_1) this;
  }

  public ClassMappings_1_18_2 getClassMappings_1_18() {
    return (ClassMappings_1_18_2) this;
  }

  public ClassMappings_1_19_2 getClassMappings_1_19() {
    return (ClassMappings_1_19_2) this;
  }

  public ClassMappings_1_19_3 readClassMappings_1_19() {
    return (ClassMappings_1_19_3) this;
  }

  public ClassMappings_1_19_4 buildClassMappings_1_19() {
    return (ClassMappings_1_19_4) this;
  }

  public ClassMappings_1_20_1 getClassMappings_1_20() {
    return (ClassMappings_1_20_1) this;
  }

  public ClassMappings_1_20_4 readClassMappings_1_20() {
    return (ClassMappings_1_20_4) this;
  }

  public ClassMappings_1_20_6 buildClassMappings_1_20() {
    return (ClassMappings_1_20_6) this;
  }

  public ClassMappings_1_21_1 getClassMappings_1_21() {
    return (ClassMappings_1_21_1) this;
  }

  public ClassMappings_1_21_3 readClassMappings_1_21() {
    return (ClassMappings_1_21_3) this;
  }

  public ClassMappings_1_21_4 buildClassMappings_1_21() {
    return (ClassMappings_1_21_4) this;
  }

  public ClassMappings_1_21_5 createClassMappings_1_21() {
    return (ClassMappings_1_21_5) this;
  }

  public ClassMappings_1_21_8 computeClassMappings_1_21() {
    return (ClassMappings_1_21_8) this;
  }

  public ClassMappings_1_21_10 getClassMappings_1_212() {
    return (ClassMappings_1_21_10) this;
  }

  public ClassMappings_1_21_11 getClassMappings_1_213() {
    return (ClassMappings_1_21_11) this;
  }

  public ClassMappings_26_1_2 getClassMappings_26_1() {
    return (ClassMappings_26_1_2) this;
  }

  public ClassMappings_26_2 getClassMappings_26_2() {
    return (ClassMappings_26_2) this;
  }

  public ClassMappings_1_8_8 readClassMappings_1_8_() {
    return (ClassMappings_1_8_8) this;
  }

  public static ClassMappingTable createClassMappingTable(
      ProtectedString text, ProtectedString text2, boolean flag) {
    if (StringTable.STR_1_8_8.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_8_9(text, text2, flag);
    } else if (StringTable.STR_1_9_4.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_9_4(text, text2, flag);
    } else if (StringTable.STR_1_10_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_10_2(text, text2, flag);
    } else if (StringTable.STR_1_11_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_11_2(text, text2, flag);
    } else if (StringTable.STR_1_12_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_12_2(text, text2, flag);
    } else if (StringTable.STR_1_13_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_13_2(text, text2, flag);
    } else if (StringTable.STR_1_14_4.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_14_4(text, text2, flag);
    } else if (StringTable.STR_1_15_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_15_2(text, text2, flag);
    } else if (StringTable.STR_1_16_5.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_16_5(text, text2, flag);
    } else if (StringTable.STR_1_17_1.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_17_1(text, text2, flag);
    } else if (StringTable.STR_1_18_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_18_2(text, text2, flag);
    } else if (StringTable.STR_1_19_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_19_2(text, text2, flag);
    } else if (StringTable.STR_1_19_3.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_19_3(text, text2, flag);
    } else if (StringTable.STR_1_19_4.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_19_4(text, text2, flag);
    } else if (StringTable.STR_1_20_1.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_20_1(text, text2, flag);
    } else if (StringTable.STR_1_20_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_20_2(text, text2, flag);
    } else if (StringTable.STR_1_20_4.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_20_4(text, text2, flag);
    } else if (StringTable.STR_1_20_6.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_20_6(text, text2, flag);
    } else if (StringTable.STR_1_21_1.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_21_1(text, text2, flag);
    } else if (StringTable.STR_1_21_3.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_21_3(text, text2, flag);
    } else if (StringTable.STR_1_21_4.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_21_4(text, text2, flag);
    } else if (StringTable.STR_1_21_5.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_21_5(text, text2, flag);
    } else if (StringTable.STR_1_21_8.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_21_8(text, text2, flag);
    } else if (StringTable.STR_1_21_10.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_21_10(text, text2, flag);
    } else if (StringTable.STR_1_21_11.matchesProtectedCharSeque(text)) {
      return new ClassMappings_1_21_11(text, text2, flag);
    } else if (StringTable.STR_26_1_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_26_1_2(text, text2, flag);
    } else if (StringTable.STR_26_2.matchesProtectedCharSeque(text)) {
      return new ClassMappings_26_2(text, text2, flag);
    } else {
      return StringTable.STR_26_3.matchesProtectedCharSeque(text)
          ? new ClassMappings_1_8_8(text, text2, flag)
          : null;
    }
  }
}

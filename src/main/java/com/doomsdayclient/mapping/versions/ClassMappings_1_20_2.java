package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.ProtectedString;

public class ClassMappings_1_20_2 extends ClassMappingTable {
  public MappedClass mappedClass;
  public MappedClass mappedClass2;
  public MappedClass mappedClass3;
  public MappedClass mappedClass4;

  public ClassMappings_1_20_2(ProtectedString text, ProtectedString text2, boolean flag) {
    super(text, text2, flag);
  }

  @Override
  public void execute() {
    this.mappedClass = this.getMappedClass(58);
    this.mappedClass2 = this.getMappedClass(59);
    this.mappedClass3 = this.getMappedClass(3);
    this.mappedClass4 = this.getMappedClass(63);
  }
}

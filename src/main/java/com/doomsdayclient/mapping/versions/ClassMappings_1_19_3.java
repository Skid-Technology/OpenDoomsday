package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.ProtectedString;

public class ClassMappings_1_19_3 extends ClassMappingTable {
  public MappedClass mappedClass;
  public MappedClass mappedClass2;
  public MappedClass mappedClass3;
  public MappedClass mappedClass4;
  public MappedClass mappedClass5;
  public MappedClass mappedClass6;
  public MappedClass mappedClass7;
  public MappedClass mappedClass8;

  public ClassMappings_1_19_3(ProtectedString text, ProtectedString text2, boolean flag) {
    super(text, text2, flag);
  }

  @Override
  public void execute() {
    this.mappedClass = this.getMappedClass(10);
    this.mappedClass2 = this.getMappedClass(11);
    this.mappedClass3 = this.getMappedClass(26);
    this.mappedClass4 = this.getMappedClass(27);
    this.mappedClass5 = this.getMappedClass(82);
    this.mappedClass6 = this.getMappedClass(4);
    this.mappedClass7 = this.getMappedClass(85);
    this.mappedClass8 = this.getMappedClass(123);
  }
}

package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.ProtectedString;

public class ClassMappings_1_20_6 extends ClassMappingTable {
  public MappedClass mappedClass;
  public MappedClass mappedClass2;
  public MappedClass mappedClass3;
  public MappedClass mappedClass4;
  public MappedClass mappedClass5;
  public MappedClass mappedClass6;
  public MappedClass mappedClass7;
  public MappedClass mappedClass8;

  public ClassMappings_1_20_6(ProtectedString text, ProtectedString text2, boolean flag) {
    super(text, text2, flag);
  }

  @Override
  public void execute() {
    this.mappedClass = this.getMappedClass(0);
    this.mappedClass2 = this.getMappedClass(1);
    this.mappedClass3 = this.getMappedClass(2);
    this.mappedClass4 = this.getMappedClass(3);
    this.mappedClass5 = this.getMappedClass(4);
    this.mappedClass6 = this.getMappedClass(5);
    this.mappedClass7 = this.getMappedClass(6);
    this.mappedClass8 = this.getMappedClass(7);
  }
}

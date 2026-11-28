package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.ProtectedString;

public class ClassMappings_1_20_4 extends ClassMappingTable {
  public MappedClass mappedClass;
  public MappedClass mappedClass2;
  public MappedClass mappedClass3;
  public MappedClass mappedClass4;
  public MappedClass mappedClass5;

  public ClassMappings_1_20_4(ProtectedString text, ProtectedString text2, boolean flag) {
    super(text, text2, flag);
  }

  @Override
  public void execute() {
    this.mappedClass = this.getMappedClass(30);
    this.mappedClass2 = this.getMappedClass(60);
    this.mappedClass3 = this.getMappedClass(61);
    this.mappedClass4 = this.getMappedClass(8);
    this.mappedClass5 = this.getMappedClass(65);
  }
}

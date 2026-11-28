package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.ProtectedString;

public class ClassMappings_1_19_4 extends ClassMappingTable {
  public MappedClass mappedClass;
  public MappedClass mappedClass2;
  public MappedClass mappedClass3;
  public MappedClass mappedClass4;
  public MappedClass mappedClass5;
  public MappedClass mappedClass6;
  public MappedClass mappedClass7;
  public MappedClass mappedClass8;
  public MappedClass mappedClass9;

  public ClassMappings_1_19_4(ProtectedString text, ProtectedString text2, boolean flag) {
    super(text, text2, flag);
  }

  @Override
  public void execute() {
    this.mappedClass = this.getMappedClass(4);
    this.mappedClass2 = this.getMappedClass(5);
    this.mappedClass3 = this.getMappedClass(19);
    this.mappedClass4 = this.getMappedClass(20);
    this.mappedClass5 = this.getMappedClass(80);
    this.mappedClass6 = this.getMappedClass(17);
    this.mappedClass7 = this.getMappedClass(84);
    this.mappedClass8 = this.getMappedClass(105);
    this.mappedClass9 = this.getMappedClass(126);
  }
}

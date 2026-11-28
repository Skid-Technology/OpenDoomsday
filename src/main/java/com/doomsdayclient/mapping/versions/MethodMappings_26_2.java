package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedMethod;
import com.doomsdayclient.mapping.MethodMappingTable;

public class MethodMappings_26_2 extends MethodMappingTable {
  public MappedMethod mappedMethod;
  public MappedMethod mappedMethod2;
  public MappedMethod mappedMethod3;
  public MappedMethod mappedMethod4;
  public MappedMethod mappedMethod5;
  public MappedMethod mappedMethod6;
  public MappedMethod mappedMethod7;
  public MappedMethod mappedMethod8;

  public MethodMappings_26_2(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedMethod2 = this.getMappedMethod(0);
    this.mappedMethod = this.getMappedMethod(258);
    this.mappedMethod3 = this.getMappedMethod(1);
    this.mappedMethod4 = this.getMappedMethod(2);
    this.mappedMethod5 = this.getMappedMethod(3);
    this.mappedMethod6 = this.getMappedMethod(4);
    this.mappedMethod7 = this.getMappedMethod(5);
    this.mappedMethod8 = this.getMappedMethod(6);
  }
}

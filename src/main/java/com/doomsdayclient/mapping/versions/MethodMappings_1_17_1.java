package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedMethod;
import com.doomsdayclient.mapping.MethodMappingTable;

public class MethodMappings_1_17_1 extends MethodMappingTable {
  public MappedMethod mappedMethod;
  public MappedMethod mappedMethod2;
  public MappedMethod mappedMethod3;
  public MappedMethod mappedMethod4;
  public MappedMethod mappedMethod5;
  public MappedMethod mappedMethod6;
  public MappedMethod mappedMethod7;

  public MethodMappings_1_17_1(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedMethod = this.getMappedMethod(3);
    this.mappedMethod2 = this.getMappedMethod(48);
    this.mappedMethod3 = this.getMappedMethod(4);
    this.mappedMethod4 = this.getMappedMethod(5);
    this.mappedMethod5 = this.getMappedMethod(6);
    this.mappedMethod6 = this.getMappedMethod(52);
    this.mappedMethod7 = this.getMappedMethod(112);
  }
}

package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedMethod;
import com.doomsdayclient.mapping.MethodMappingTable;

public class MethodMappings_1_21_10 extends MethodMappingTable {
  public MappedMethod mappedMethod;
  public MappedMethod mappedMethod2;
  public MappedMethod mappedMethod3;
  public MappedMethod mappedMethod4;
  public MappedMethod mappedMethod5;

  public MethodMappings_1_21_10(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedMethod = this.getMappedMethod(0);
    this.mappedMethod2 = this.getMappedMethod(193);
    this.mappedMethod3 = this.getMappedMethod(194);
    this.mappedMethod4 = this.getMappedMethod(195);
    this.mappedMethod5 = this.getMappedMethod(255);
  }
}

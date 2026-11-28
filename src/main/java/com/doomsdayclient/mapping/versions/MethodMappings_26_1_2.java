package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MappedMethod;
import com.doomsdayclient.mapping.MethodMappingTable;

public class MethodMappings_26_1_2 extends MethodMappingTable {
  public MappedMethod mappedMethod;
  public MappedMethod mappedMethod2;
  public MappedMethod mappedMethod3;
  public MappedMethod mappedMethod4;

  public MethodMappings_26_1_2(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedMethod2 = this.getMappedMethod(0);
    this.mappedMethod3 = this.getMappedMethod(1);
    this.mappedMethod4 = this.getMappedMethod(2);
    this.mappedMethod = this.getMappedMethod(3);
  }
}

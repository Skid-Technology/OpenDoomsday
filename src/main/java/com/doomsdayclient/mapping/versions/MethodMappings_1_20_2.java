package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MethodMappingTable;

public class MethodMappings_1_20_2 extends MethodMappingTable {
  public MethodMappings_1_20_2(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    ((ClassMappingTable) super.baseClassMappings).getClassMappings_1_20();
  }
}

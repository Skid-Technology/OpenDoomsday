package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MethodMappingTable;

public class MethodMappings_1_19_3 extends MethodMappingTable {
  public MethodMappings_1_19_3(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    ((ClassMappingTable) super.baseClassMappings).readClassMappings_1_19();
  }
}

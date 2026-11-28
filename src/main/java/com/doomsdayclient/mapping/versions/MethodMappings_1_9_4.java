package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.MethodMappingTable;

public class MethodMappings_1_9_4 extends MethodMappingTable {
  public MethodMappings_1_9_4(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    ((ClassMappingTable) super.baseClassMappings).getClassMappings_1_9_();
  }
}

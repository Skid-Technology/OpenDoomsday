package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.FieldMappingTable;
import com.doomsdayclient.mapping.MappedField;

public class FieldMappings_1_18_2 extends FieldMappingTable {
  public MappedField mappedField;
  public MappedField mappedField2;

  public FieldMappings_1_18_2(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedField = this.getMappedField(22);
    this.mappedField2 = this.getMappedField(162);
  }
}

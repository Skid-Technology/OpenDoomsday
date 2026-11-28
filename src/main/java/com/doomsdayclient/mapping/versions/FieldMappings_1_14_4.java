package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.FieldMappingTable;
import com.doomsdayclient.mapping.MappedField;

public class FieldMappings_1_14_4 extends FieldMappingTable {
  public MappedField mappedField;
  public MappedField mappedField2;
  public MappedField mappedField3;

  public FieldMappings_1_14_4(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedField = this.getMappedField(11);
    this.mappedField2 = this.getMappedField(24);
    this.mappedField3 = this.getMappedField(86);
  }
}

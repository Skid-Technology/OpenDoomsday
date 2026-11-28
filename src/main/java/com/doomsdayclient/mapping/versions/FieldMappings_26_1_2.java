package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.FieldMappingTable;
import com.doomsdayclient.mapping.MappedField;

public class FieldMappings_26_1_2 extends FieldMappingTable {
  public MappedField mappedField;
  public MappedField mappedField2;
  public MappedField mappedField3;

  public FieldMappings_26_1_2(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedField = this.getMappedField(0);
    this.mappedField2 = this.getMappedField(1);
    this.mappedField3 = this.getMappedField(101);
  }
}

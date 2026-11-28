package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.FieldMappingTable;
import com.doomsdayclient.mapping.MappedField;

public class FieldMappings_1_19_2 extends FieldMappingTable {
  public MappedField mappedField;
  public MappedField mappedField2;
  public MappedField mappedField3;
  public MappedField mappedField4;

  public FieldMappings_1_19_2(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedField = this.getMappedField(0);
    this.mappedField2 = this.getMappedField(201);
    this.mappedField3 = this.getMappedField(202);
    this.mappedField4 = this.getMappedField(253);
  }
}

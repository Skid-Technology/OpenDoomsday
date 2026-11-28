package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.FieldMappingTable;
import com.doomsdayclient.mapping.MappedField;

public class FieldMappings_1_8_9 extends FieldMappingTable {
  public MappedField mappedField;
  public MappedField mappedField2;
  public MappedField mappedField3;
  public MappedField mappedField4;
  public MappedField mappedField5;
  public MappedField mappedField6;

  public FieldMappings_1_8_9(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedField = this.getMappedField(38);
    this.mappedField2 = this.getMappedField(93);
    this.mappedField3 = this.getMappedField(94);
    this.mappedField4 = this.getMappedField(294);
    this.mappedField5 = this.getMappedField(314);
    this.mappedField6 = this.getMappedField(315);
  }
}

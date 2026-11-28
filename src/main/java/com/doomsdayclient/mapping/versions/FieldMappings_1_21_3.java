package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.FieldMappingTable;
import com.doomsdayclient.mapping.MappedField;

public class FieldMappings_1_21_3 extends FieldMappingTable {
  public MappedField mappedField;
  public MappedField mappedField2;
  public MappedField mappedField3;
  public MappedField mappedField4;
  public MappedField mappedField5;
  public MappedField mappedField6;
  public MappedField mappedField7;

  public FieldMappings_1_21_3(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedField = this.getMappedField(0);
    this.mappedField2 = this.getMappedField(7);
    this.mappedField3 = this.getMappedField(144);
    this.mappedField4 = this.getMappedField(145);
    this.mappedField5 = this.getMappedField(146);
    this.mappedField6 = this.getMappedField(159);
    this.mappedField7 = this.getMappedField(160);
  }
}

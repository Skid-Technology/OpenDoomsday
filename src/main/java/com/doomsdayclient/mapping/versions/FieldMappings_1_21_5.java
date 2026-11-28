package com.doomsdayclient.mapping.versions;

import com.doomsdayclient.mapping.ClassMappingTable;
import com.doomsdayclient.mapping.FieldMappingTable;
import com.doomsdayclient.mapping.MappedField;

public class FieldMappings_1_21_5 extends FieldMappingTable {
  public MappedField mappedField;
  public MappedField mappedField2;
  public MappedField mappedField3;
  public MappedField mappedField4;
  public MappedField mappedField5;

  public FieldMappings_1_21_5(ClassMappingTable classMappingTable, boolean flag) {
    super(classMappingTable, flag);
  }

  @Override
  public void execute() {
    this.mappedField = this.getMappedField(176);
    this.mappedField2 = this.getMappedField(177);
    this.mappedField3 = this.getMappedField(178);
    this.mappedField4 = this.getMappedField(200);
    this.mappedField5 = this.getMappedField(201);
  }
}

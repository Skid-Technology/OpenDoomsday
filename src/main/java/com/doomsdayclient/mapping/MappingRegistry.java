package com.doomsdayclient.mapping;

public class MappingRegistry {
  public ClassMappingTable classMappingTable;
  public MethodMappingTable methodMappingTable;
  public FieldMappingTable fieldMappingTable;

  public MappingRegistry(
      ClassMappingTable classMappingTable2,
      MethodMappingTable methodMappingTable2,
      FieldMappingTable fieldMappingTable2) {
    this.classMappingTable = classMappingTable2;
    this.methodMappingTable = methodMappingTable2;
    this.fieldMappingTable = fieldMappingTable2;
  }
}

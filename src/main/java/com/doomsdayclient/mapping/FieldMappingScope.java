package com.doomsdayclient.mapping;

public interface FieldMappingScope {
  int createInt(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2, boolean flag);

  void applyMappedField(
      MappedField mappedField,
      MappedClass mappedClass,
      MappedClass mappedClass2,
      String text,
      String text2,
      boolean flag);

  void applyMappedClass(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2, boolean flag);

  void updateMappedField(
      MappedField mappedField,
      MappedClass mappedClass,
      MappedClass mappedClass2,
      String text,
      String text2,
      boolean flag);

  boolean matchesMappedClass(MappedClass mappedClass, String text, boolean flag);
}

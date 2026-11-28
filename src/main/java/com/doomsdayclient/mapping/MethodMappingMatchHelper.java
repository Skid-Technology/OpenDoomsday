package com.doomsdayclient.mapping;

public interface MethodMappingMatchHelper {
  int createInt(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2, boolean flag);

  void applyMappedMethod(
      MappedMethod mappedMethod,
      MappedClass mappedClass,
      MappedClass mappedClass2,
      String text,
      String text2,
      boolean flag);

  void applyMappedClass(
      MappedClass mappedClass, MappedClass mappedClass2, String text, String text2, boolean flag);

  void updateMappedMethod(
      MappedMethod mappedMethod,
      MappedClass mappedClass,
      MappedClass mappedClass2,
      String text,
      String text2,
      boolean flag);

  boolean matchesMappedClass(MappedClass mappedClass, String text, String text2, boolean flag);
}

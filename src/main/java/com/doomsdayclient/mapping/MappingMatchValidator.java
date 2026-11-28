package com.doomsdayclient.mapping;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.collections.FastArrayList;

public class MappingMatchValidator {
  public final FastArrayList fastArrayList = new FastArrayList(5);
  public final FastArrayList fastArrayList2 = new FastArrayList();
  public final FastArrayList fastArrayList3 = new FastArrayList();
  private boolean enabled;

  public boolean isActive() {
    if (this.enabled) {
      return true;
    } else {
      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        if (((MappedClass) this.fastArrayList.getObject(index)).string == null) {
          return false;
        }
      }

      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        if (((MappedField) this.fastArrayList2.getObject(index2)).fieldMappingResolver == null) {
          return false;
        }
      }

      for (int index3 = 0; index3 < this.fastArrayList3.getIndex(); index3++) {
        if (((MappedMethod) this.fastArrayList3.getObject(index3)).methodMappingResolver == null) {
          return false;
        }
      }

      this.enabled = true;
      return true;
    }
  }

  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList4 = new FastArrayList();

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedClass mappedClass;
      if ((mappedClass = (MappedClass) this.fastArrayList.getObject(index)).string == null) {
        fastArrayList4.matchesObject(mappedClass);
      }
    }

    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      MappedField mappedField;
      if ((mappedField = (MappedField) this.fastArrayList2.getObject(index2)).fieldMappingResolver
              == null
          && !fastArrayList4.supportsObject(mappedField.mappedClass2)) {
        fastArrayList4.matchesObject(mappedField.mappedClass2);
      }
    }

    for (int index3 = 0; index3 < this.fastArrayList3.getIndex(); index3++) {
      MappedMethod mappedMethod;
      if ((mappedMethod = (MappedMethod) this.fastArrayList3.getObject(index3))
                  .methodMappingResolver
              == null
          && !fastArrayList4.supportsObject(mappedMethod.mappedClass2)) {
        fastArrayList4.matchesObject(mappedMethod.mappedClass2);
      }
    }

    return fastArrayList4;
  }

  public void execute() {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      MappedClass mappedClass;
      if ((mappedClass = (MappedClass) this.fastArrayList.getObject(index)).string == null) {
        ClientLog.setProtectedCharSeque(mappedClass.getProtectedString());
      }
    }

    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      MappedField mappedField;
      if ((mappedField = (MappedField) this.fastArrayList2.getObject(index2)).fieldMappingResolver
          == null) {
        ClientLog.setProtectedCharSeque(mappedField.getProtectedString());
      }
    }

    for (int index3 = 0; index3 < this.fastArrayList3.getIndex(); index3++) {
      MappedMethod mappedMethod;
      if ((mappedMethod = (MappedMethod) this.fastArrayList3.getObject(index3))
              .methodMappingResolver
          == null) {
        ClientLog.setProtectedCharSeque(mappedMethod.getProtectedString());
      }
    }
  }
}

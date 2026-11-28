package com.doomsdayclient.jvm;

public final class ClassLoaderHandleRef {
  public Class classRef;
  public String string;
  public int index;

  public ClassLoaderHandleRef(Class classRef2, String string2, int index2) {
    this.classRef = classRef2;
    this.string = string2;
    this.index = index2;
  }

  @Override
  public final int hashCode() {
    return ((31 + (this.classRef == null ? 0 : this.classRef.hashCode())) * 31 + this.index) * 31
        + (this.string == null ? 0 : this.string.hashCode());
  }

  @Override
  public final boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      ClassLoaderHandleRef other = (ClassLoaderHandleRef) other2;
      if (this.classRef == null) {
        if (other.classRef != null) {
          return false;
        }
      } else if (!this.classRef.equals(other.classRef)) {
        return false;
      }

      if (this.index != other.index) {
        return false;
      } else {
        if (this.string == null) {
          if (other.string != null) {
            return false;
          }
        } else if (!this.string.equals(other.string)) {
          return false;
        }

        return true;
      }
    }
  }
}

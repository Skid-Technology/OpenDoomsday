package com.doomsdayclient.mapping;

public class MethodMappingResolver {
  public final String string;
  public final String string2;

  public MethodMappingResolver(String string3, String string22) {
    this.string = string3;
    this.string2 = string22;
  }

  public MethodMappingResolver append() {
    return new MethodMappingResolver(this.string, this.string2);
  }

  @Override
  public int hashCode() {
    return (31 + (this.string2 == null ? 0 : this.string2.hashCode())) * 31
        + (this.string == null ? 0 : this.string.hashCode());
  }

  public boolean matchesString(String text, String text2) {
    if (text == null || text2 == null) {
      return false;
    } else {
      return (this.string.equals(text) && this.string2.equals(text2));
    }
  }

  @Override
  public boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      MethodMappingResolver other = (MethodMappingResolver) other2;
      if (this.string2 == null) {
        if (other.string2 != null) {
          return false;
        }
      } else if (!this.string2.equals(other.string2)) {
        return false;
      }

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

  @Override
  public String toString() {
    return this.string + ":" + this.string2;
  }
}

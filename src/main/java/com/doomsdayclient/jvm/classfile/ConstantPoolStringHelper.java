package com.doomsdayclient.jvm.classfile;

public final class ConstantPoolStringHelper {
  private byte kind;
  private String string;
  private String string2;
  private String string3;

  public ConstantPoolStringHelper(byte kind2, String string4, String string22, String string32) {
    this.kind = kind2;
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
  }

  @Override
  public final String toString() {
    StringBuilder builder;
    (builder = new StringBuilder(this.string)).append('.');
    builder.append(this.string2);
    builder.append(':');
    builder.append(this.string3);
    return builder.toString();
  }

  @Override
  public final int hashCode() {
    return (((31 + (this.string == null ? 0 : this.string.hashCode())) * 31
                        + (this.string3 == null ? 0 : this.string3.hashCode()))
                    * 31
                + (this.string2 == null ? 0 : this.string2.hashCode()))
            * 31
        + this.kind;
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
      ConstantPoolStringHelper other = (ConstantPoolStringHelper) other2;
      if (this.string == null) {
        if (other.string != null) {
          return false;
        }
      } else if (!this.string.equals(other.string)) {
        return false;
      }

      if (this.string3 == null) {
        if (other.string3 != null) {
          return false;
        }
      } else if (!this.string3.equals(other.string3)) {
        return false;
      }

      if (this.string2 == null) {
        if (other.string2 != null) {
          return false;
        }
      } else if (!this.string2.equals(other.string2)) {
        return false;
      }

      return (!(this.kind != other.kind));
    }
  }
}

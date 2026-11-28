package com.doomsdayclient.util.io;

public class VarIntCodec {
  public int index;

  public VarIntCodec(int index2) {
    this.index = index2;
  }

  public VarIntCodec() {}

  @Override
  public int hashCode() {
    return 31 + this.index;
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
      VarIntCodec other = (VarIntCodec) other2;
      return (!(this.index != other.index));
    }
  }
}

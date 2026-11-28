package com.doomsdayclient.lib.asm;

public final class Handle {
  private final int index;
  private final String string;
  private final String string2;
  private final String string3;
  private final boolean enabled;

  public Handle(int index2, String string4, String string22, String string32, boolean enabled2) {
    this.index = index2;
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
    this.enabled = enabled2;
  }

  public final int getIndex() {
    return this.index;
  }

  public final String getString() {
    return this.string;
  }

  public final String getString2() {
    return this.string2;
  }

  public final String getString3() {
    return this.string3;
  }

  public final boolean isEnabled() {
    return this.enabled;
  }

  @Override
  public final boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    return object instanceof Handle other
        && this.index == other.index
        && this.enabled == other.enabled
        && this.string.equals(other.string)
        && this.string2.equals(other.string2)
        && this.string3.equals(other.string3);
  }

  @Override
  public final int hashCode() {
    return this.index
        + (this.enabled ? 64 : 0)
        + this.string.hashCode() * this.string2.hashCode() * this.string3.hashCode();
  }

  @Override
  public final String toString() {
    StringBuilder builder;
    (builder = new StringBuilder()).append(this.string);
    builder.append('.');
    builder.append(this.string2);
    builder.append(this.string3);
    builder.append(' ');
    builder.append('(');
    builder.append(this.index);
    if (this.enabled) {
      builder.append(' ');
      builder.append('i');
      builder.append('t');
      builder.append('f');
    }

    builder.append(')');
    return builder.toString();
  }
}

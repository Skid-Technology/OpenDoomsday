package com.doomsdayclient.jvm.classfile;

public final class AttributeSectionEntry extends AttributeSectionHeader {
  private String string;

  public AttributeSectionEntry(String string2) {
    this.string = string2;
  }

  @Override
  public final boolean equals(Object other) {
    if (other == null) {
      return false;
    } else {
      return (!(!(other instanceof AttributeSectionEntry))
          && (((AttributeSectionEntry) other).string.equals(this.string)));
    }
  }

  @Override
  public final int hashCode() {
    return this.string.hashCode();
  }
}

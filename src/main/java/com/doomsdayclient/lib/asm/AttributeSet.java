package com.doomsdayclient.lib.asm;

public final class AttributeSet {
  private int index;
  private Attribute[] attributes = new Attribute[6];

  public final void setAttribute(Attribute attribute) {
    for (; attribute != null; attribute = attribute.attribute) {
      boolean found = false;
      for (int index = 0; index < this.index; index++) {
        if (this.attributes[index].string.equals(attribute.string)) {
          found = true;
          break;
        }
      }
      if (!found) {
        if (this.index == this.attributes.length) {
          this.attributes = java.util.Arrays.copyOf(this.attributes, this.attributes.length + 6);
        }
        this.attributes[this.index++] = attribute;
      }
    }
  }

  public final Attribute[] getAttributeArray() {
    Attribute[] attributeArray = new Attribute[this.index];
    System.arraycopy(this.attributes, 0, attributeArray, 0, this.index);
    return attributeArray;
  }
}

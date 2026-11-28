package com.doomsdayclient.jvm.classfile;

public final class AttributeOffsetTable {
  private ClassDumpWriter classDumpWriter;
  private char glyph;

  public AttributeOffsetTable(ClassDumpWriter classDumpWriter2) {
    this.classDumpWriter = classDumpWriter2;
    this.glyph = (char) classDumpWriter2.readByte(0);
  }
}

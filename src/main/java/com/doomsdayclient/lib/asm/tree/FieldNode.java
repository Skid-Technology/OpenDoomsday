package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.lib.asm.AnnotationVisitor;
import com.doomsdayclient.lib.asm.Attribute;
import com.doomsdayclient.lib.asm.FieldVisitor;
import com.doomsdayclient.lib.asm.TypePath;
import java.util.List;

public class FieldNode extends FieldVisitor {
  public int index;
  public String string;
  public String string2;
  public String string3;
  public Object object;
  public List list;
  public List list2;
  public List list3;
  public List list4;
  public List list5;

  public FieldNode(int intValue, String text, String text2, String text3, Object value) {
    this(intValue, text, text2, text3, value, (byte) 0);
    if (this.getClass() != FieldNode.class) {
      throw new ClientIllegalStateException();
    }
  }

  private FieldNode(
      int index2,
      String string4,
      String string22,
      String string32,
      Object object2,
      byte byteValue) {
    super((byte) 0);
    this.index = index2;
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
    this.object = object2;
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    AnnotationNode annotationVisitor = new AnnotationNode(text);
    if (flag) {
      this.list = UnsupportedTreeHelper.createList(this.list, annotationVisitor);
    } else {
      this.list2 = UnsupportedTreeHelper.createList(this.list2, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    TypeAnnotationNode annotationVisitor = new TypeAnnotationNode(intValue, typePath, text);
    if (flag) {
      this.list3 = UnsupportedTreeHelper.createList(this.list3, annotationVisitor);
    } else {
      this.list4 = UnsupportedTreeHelper.createList(this.list4, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final void setAttribute(Attribute attribute) {
    this.list5 = UnsupportedTreeHelper.createList(this.list5, attribute);
  }
}

package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.lib.asm.AnnotationVisitor;
import java.util.ArrayList;
import java.util.List;

public class AnnotationNode extends AnnotationVisitor {
  public String string;
  private List list;

  public AnnotationNode(String text) {
    this(text, (byte) 0);
    if (this.getClass() != AnnotationNode.class) {
      throw new ClientIllegalStateException();
    }
  }

  public AnnotationNode(String string2, byte byteValue) {
    super((byte) 0);
    this.string = string2;
  }

  public AnnotationNode(List list2) {
    super((byte) 0);
    this.list = list2;
  }

  @Override
  public final void applyString(String name, Object value) {
    if (this.list == null) {
      this.list = new ArrayList(this.string != null ? 2 : 1);
    }
    if (this.string != null) {
      this.list.add(name);
    }
    if (value != null
        && value.getClass().isArray()
        && value.getClass().getComponentType().isPrimitive()) {
      int length = java.lang.reflect.Array.getLength(value);
      List<Object> elements = new ArrayList<>(length);
      for (int index = 0; index < length; index++) {
        elements.add(java.lang.reflect.Array.get(value, index));
      }
      this.list.add(elements);
    } else {
      this.list.add(value);
    }
  }

  @Override
  public final void applyString(String text, String text2, String text3) {
    if (this.list == null) {
      this.list = new ArrayList(this.string != null ? 2 : 1);
    }

    if (this.string != null) {
      this.list.add(text);
    }

    this.list.add(new String[] {text2, text3});
  }

  @Override
  public final AnnotationVisitor append(String text, String text2) {
    if (this.list == null) {
      this.list = new ArrayList(this.string != null ? 2 : 1);
    }

    if (this.string != null) {
      this.list.add(text);
    }

    AnnotationNode annotationNode = new AnnotationNode(text2);
    this.list.add(annotationNode);
    return annotationNode;
  }

  @Override
  public final AnnotationVisitor appendString(String text) {
    if (this.list == null) {
      this.list = new ArrayList(this.string != null ? 2 : 1);
    }

    if (this.string != null) {
      this.list.add(text);
    }

    ArrayList items = new ArrayList();
    this.list.add(items);
    return new AnnotationNode(items);
  }

  @Override
  public final void execute() {}

  public final void setAnnotationVisitor(AnnotationVisitor annotationVisitor) {
    if (annotationVisitor != null) {
      if (this.list != null) {
        int total = 0;

        for (int index = this.list.size(); total < index; total += 2) {
          String text = (String) this.list.get(total);
          Object value = this.list.get(total + 1);
          applyAnnotationVisitor(annotationVisitor, text, value);
        }
      }

      annotationVisitor.execute();
    }
  }

  public static void applyAnnotationVisitor(
      AnnotationVisitor annotationVisitor, String text, Object strings) {
    if (annotationVisitor != null) {
      if (strings instanceof String[]) {
        String[] strings2 = (String[]) strings;
        annotationVisitor.applyString(text, strings2[0], strings2[1]);
        return;
      }

      if (strings instanceof AnnotationNode) {
        AnnotationNode annotationNode;
        (annotationNode = (AnnotationNode) strings)
            .setAnnotationVisitor(annotationVisitor.append(text, annotationNode.string));
        return;
      }

      if (strings instanceof List) {
        AnnotationVisitor annotationVisitor2;
        if ((annotationVisitor2 = annotationVisitor.appendString(text)) != null) {
          List items = (List) strings;
          int count = 0;

          for (int index = items.size(); count < index; count++) {
            applyAnnotationVisitor(annotationVisitor2, null, items.get(count));
          }

          annotationVisitor2.execute();
          return;
        }
      } else {
        annotationVisitor.applyString(text, strings);
      }
    }
  }
}

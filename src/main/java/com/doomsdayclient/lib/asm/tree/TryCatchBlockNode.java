package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;
import java.util.List;

public final class TryCatchBlockNode {
  private LabelNode labelNode;
  private LabelNode labelNode2;
  private LabelNode labelNode3;
  private String string;
  public List list;
  public List list2;

  public TryCatchBlockNode(
      LabelNode labelNode4, LabelNode labelNode22, LabelNode labelNode32, String string2) {
    this.labelNode = labelNode4;
    this.labelNode2 = labelNode22;
    this.labelNode3 = labelNode32;
    this.string = string2;
  }

  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyLabel(
        this.labelNode.getLabel(),
        this.labelNode2.getLabel(),
        this.labelNode3 == null ? null : this.labelNode3.getLabel(),
        this.string);
    if (this.list != null) {
      int count = 0;

      for (int index = this.list.size(); count < index; count++) {
        TypeAnnotationNode typeAnnotationNode;
        (typeAnnotationNode = (TypeAnnotationNode) this.list.get(count))
            .setAnnotationVisitor(
                methodWriter.findAnnotationVisitor(
                    typeAnnotationNode.index,
                    typeAnnotationNode.typePath,
                    typeAnnotationNode.string,
                    true));
      }
    }

    if (this.list2 != null) {
      int count2 = 0;

      for (int index2 = this.list2.size(); count2 < index2; count2++) {
        TypeAnnotationNode typeAnnotationNode2;
        (typeAnnotationNode2 = (TypeAnnotationNode) this.list2.get(count2))
            .setAnnotationVisitor(
                methodWriter.findAnnotationVisitor(
                    typeAnnotationNode2.index,
                    typeAnnotationNode2.typePath,
                    typeAnnotationNode2.string,
                    false));
      }
    }
  }
}

package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;
import java.util.List;

public abstract class AbstractInsnNode {
  public int index;
  public List list;
  public List list2;
  public AbstractInsnNode abstractInsnNode;
  public AbstractInsnNode abstractInsnNode2;
  public int count;

  public AbstractInsnNode(int index2) {
    this.index = index2;
    this.count = -1;
  }

  public final int getIndex() {
    return this.index;
  }

  public final AbstractInsnNode getAbstractInsnNode() {
    return this.abstractInsnNode;
  }

  public final AbstractInsnNode getAbstractInsnNode2() {
    return this.abstractInsnNode2;
  }

  public abstract void setMethodWriter(MethodWriter methodWriter);

  public final void applyMethodWriter(MethodWriter methodWriter) {
    if (this.list != null) {
      int count2 = 0;

      for (int index2 = this.list.size(); count2 < index2; count2++) {
        TypeAnnotationNode typeAnnotationNode;
        (typeAnnotationNode = (TypeAnnotationNode) this.list.get(count2))
            .setAnnotationVisitor(
                methodWriter.computeAnnotationVisitor(
                    typeAnnotationNode.index,
                    typeAnnotationNode.typePath,
                    typeAnnotationNode.string,
                    true));
      }
    }

    if (this.list2 != null) {
      int count3 = 0;

      for (int index3 = this.list2.size(); count3 < index3; count3++) {
        TypeAnnotationNode typeAnnotationNode2;
        (typeAnnotationNode2 = (TypeAnnotationNode) this.list2.get(count3))
            .setAnnotationVisitor(
                methodWriter.computeAnnotationVisitor(
                    typeAnnotationNode2.index,
                    typeAnnotationNode2.typePath,
                    typeAnnotationNode2.string,
                    false));
      }
    }
  }
}

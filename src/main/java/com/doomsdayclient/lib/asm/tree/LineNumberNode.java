package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class LineNumberNode extends AbstractInsnNode {
  private int size;
  private LabelNode labelNode;

  public LineNumberNode(int size2, LabelNode labelNode2) {
    super(-1);
    this.size = size2;
    this.labelNode = labelNode2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.updateInt(this.size, this.labelNode.getLabel());
  }
}

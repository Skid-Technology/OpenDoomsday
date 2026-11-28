package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class JumpInsnNode extends AbstractInsnNode {
  public LabelNode labelNode;

  public JumpInsnNode(int intValue, LabelNode labelNode2) {
    super(intValue);
    this.labelNode = labelNode2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyInt(super.index, this.labelNode.getLabel());
    this.applyMethodWriter(methodWriter);
  }
}

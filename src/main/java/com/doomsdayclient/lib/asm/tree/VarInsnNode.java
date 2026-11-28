package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class VarInsnNode extends AbstractInsnNode {
  private int size;

  public VarInsnNode(int intValue, int size2) {
    super(intValue);
    this.size = size2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.updateInt(super.index, this.size);
    this.applyMethodWriter(methodWriter);
  }
}

package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class IntInsnNode extends AbstractInsnNode {
  public int size;

  public IntInsnNode(int intValue, int size2) {
    super(intValue);
    this.size = size2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyInt(super.index, this.size);
    this.applyMethodWriter(methodWriter);
  }
}

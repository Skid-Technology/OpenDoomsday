package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class InsnNode extends AbstractInsnNode {
  public InsnNode(int intValue) {
    super(intValue);
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.setInt(super.index);
    this.applyMethodWriter(methodWriter);
  }
}

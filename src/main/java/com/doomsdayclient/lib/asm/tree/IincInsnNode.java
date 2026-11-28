package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class IincInsnNode extends AbstractInsnNode {
  private int size;
  private int length;

  public IincInsnNode(int size2, int length2) {
    super(132);
    this.size = size2;
    this.length = length2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.writeInt(this.size, this.length);
    this.applyMethodWriter(methodWriter);
  }
}

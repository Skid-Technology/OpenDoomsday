package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class TypeInsnNode extends AbstractInsnNode {
  private String string;

  public TypeInsnNode(int intValue, String string2) {
    super(intValue);
    this.string = string2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyInt(super.index, this.string);
    this.applyMethodWriter(methodWriter);
  }
}

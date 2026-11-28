package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class FieldInsnNode extends AbstractInsnNode {
  private String string;
  public String string2;
  public String string3;

  public FieldInsnNode(int intValue, String string4, String string22, String string32) {
    super(intValue);
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyInt(super.index, this.string, this.string2, this.string3);
    this.applyMethodWriter(methodWriter);
  }
}

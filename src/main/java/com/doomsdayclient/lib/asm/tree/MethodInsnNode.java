package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class MethodInsnNode extends AbstractInsnNode {
  public String string;
  public String string2;
  public String string3;
  private boolean enabled;

  public MethodInsnNode(int intValue, String text, String text2, String text3) {
    this(intValue, text, text2, text3, (intValue == 185));
  }

  public MethodInsnNode(
      int intValue, String string4, String string22, String string32, boolean enabled2) {
    super(intValue);
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
    this.enabled = enabled2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyInt(super.index, this.string, this.string2, this.string3, this.enabled);
    this.applyMethodWriter(methodWriter);
  }
}

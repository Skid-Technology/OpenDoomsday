package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class ModuleRequireNode extends AbstractInsnNode {
  private String string;
  private int size;

  public ModuleRequireNode(String string2, int size2) {
    super(197);
    this.string = string2;
    this.size = size2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.updateString(this.string, this.size);
    this.applyMethodWriter(methodWriter);
  }
}

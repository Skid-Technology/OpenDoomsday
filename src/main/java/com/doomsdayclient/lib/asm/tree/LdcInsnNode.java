package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class LdcInsnNode extends AbstractInsnNode {
  public Object object;

  public LdcInsnNode(Object object2) {
    super(18);
    this.object = object2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.setObject(this.object);
    this.applyMethodWriter(methodWriter);
  }
}

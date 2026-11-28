package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.Handle;
import com.doomsdayclient.lib.asm.MethodWriter;

public final class InvokeDynamicInsnNode extends AbstractInsnNode {
  private String string;
  private String string2;
  private Handle handle;
  private Object[] objects;
  private int[] ints;

  public InvokeDynamicInsnNode(
      String string3, String string22, Handle handle2, Object[] objects2, int[] ints2) {
    super(186);
    this.string = string3;
    this.string2 = string22;
    this.handle = handle2;
    this.objects = objects2;
    this.ints = ints2;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyString(this.string, this.string2, this.handle, this.objects, this.ints);
    this.applyMethodWriter(methodWriter);
  }
}

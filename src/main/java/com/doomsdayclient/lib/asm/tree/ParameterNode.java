package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class ParameterNode {
  private String string;
  private int index;

  public ParameterNode(String string2, int index2) {
    this.string = string2;
    this.index = index2;
  }

  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyString(this.string, this.index);
  }
}

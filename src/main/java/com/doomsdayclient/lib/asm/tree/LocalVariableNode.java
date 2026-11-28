package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.MethodWriter;

public final class LocalVariableNode {
  private String string;
  private String string2;
  private String string3;
  private LabelNode labelNode;
  private LabelNode labelNode2;
  private int index;

  public LocalVariableNode(
      String string4,
      String string22,
      String string32,
      LabelNode labelNode3,
      LabelNode labelNode22,
      int index2) {
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
    this.labelNode = labelNode3;
    this.labelNode2 = labelNode22;
    this.index = index2;
  }

  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.applyString(
        this.string,
        this.string2,
        this.string3,
        this.labelNode.getLabel(),
        this.labelNode2.getLabel(),
        this.index);
  }
}

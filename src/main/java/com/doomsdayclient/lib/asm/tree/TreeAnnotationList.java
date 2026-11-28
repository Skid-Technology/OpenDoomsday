package com.doomsdayclient.lib.asm.tree;

import java.util.ArrayList;

public final class TreeAnnotationList extends ArrayList {
  private final MethodNode methodNode;

  public TreeAnnotationList(MethodNode methodNode2) {
    super(0);
    this.methodNode = methodNode2;
  }

  @Override
  public final boolean add(Object object) {
    this.methodNode.object = object;
    return super.add(object);
  }
}

package com.doomsdayclient.lib.asm;

public final class ControlFlowEdge {
  public final int index;
  public final Label label;
  public ControlFlowEdge controlFlowEdge;

  public ControlFlowEdge(int index2, Label label2, ControlFlowEdge controlFlowEdge2) {
    this.index = index2;
    this.label = label2;
    this.controlFlowEdge = controlFlowEdge2;
  }
}

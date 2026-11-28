package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.Label;
import com.doomsdayclient.lib.asm.MethodWriter;
import java.util.List;

public final class TableSwitchInsnNode extends AbstractInsnNode {
  private int size;
  private int length;
  private LabelNode labelNode;
  private List list3;

  public TableSwitchInsnNode(int size2, int length2, LabelNode labelNode2, LabelNode... arguments) {
    super(170);
    this.size = size2;
    this.length = length2;
    this.labelNode = labelNode2;
    this.list3 = UnsupportedTreeHelper.getList((Object[]) arguments);
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    Label[] labels = new Label[this.list3.size()];
    int labelIndex = 0;

    for (int index2 = labels.length; labelIndex < index2; labelIndex++) {
      labels[labelIndex] = ((LabelNode) this.list3.get(labelIndex)).getLabel();
    }

    methodWriter.applyInt(this.size, this.length, this.labelNode.getLabel(), labels);
    this.applyMethodWriter(methodWriter);
  }
}

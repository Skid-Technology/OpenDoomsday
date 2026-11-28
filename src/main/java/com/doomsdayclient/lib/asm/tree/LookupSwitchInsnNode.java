package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.Label;
import com.doomsdayclient.lib.asm.MethodWriter;
import java.util.List;

public final class LookupSwitchInsnNode extends AbstractInsnNode {
  private LabelNode labelNode;
  private List list3;
  private List list4;

  public LookupSwitchInsnNode(LabelNode labelNode2, int[] integers, LabelNode[] arguments) {
    super(171);
    this.labelNode = labelNode2;
    this.list3 = UnsupportedTreeHelper.getList(integers);
    this.list4 = UnsupportedTreeHelper.getList((Object[]) arguments);
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    int[] intValues = new int[this.list3.size()];
    int index2 = 0;

    for (int index3 = intValues.length; index2 < index3; index2++) {
      intValues[index2] = (Integer) this.list3.get(index2);
    }

    Label[] labels = new Label[this.list4.size()];
    int labelIndex = 0;

    for (int index4 = labels.length; labelIndex < index4; labelIndex++) {
      labels[labelIndex] = ((LabelNode) this.list4.get(labelIndex)).getLabel();
    }

    methodWriter.applyLabel(this.labelNode.getLabel(), intValues, labels);
    this.applyMethodWriter(methodWriter);
  }
}

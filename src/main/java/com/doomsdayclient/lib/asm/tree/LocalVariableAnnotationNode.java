package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.Label;
import com.doomsdayclient.lib.asm.MethodWriter;
import com.doomsdayclient.lib.asm.TypePath;
import java.util.List;

public final class LocalVariableAnnotationNode extends TypeAnnotationNode {
  private List list;
  private List list2;
  private List list3;

  public LocalVariableAnnotationNode(
      int intValue,
      TypePath typePath2,
      LabelNode[] labelNodes,
      LabelNode[] labelNodes2,
      int[] integers,
      String text) {
    this(intValue, typePath2, labelNodes, labelNodes2, integers, text, (byte) 0);
  }

  private LocalVariableAnnotationNode(
      int intValue,
      TypePath typePath2,
      LabelNode[] arguments,
      LabelNode[] arguments2,
      int[] integers,
      String text,
      byte byteValue) {
    super(intValue, typePath2, text, (byte) 0);
    this.list = UnsupportedTreeHelper.getList((Object[]) arguments);
    this.list2 = UnsupportedTreeHelper.getList((Object[]) arguments2);
    this.list3 = UnsupportedTreeHelper.getList(integers);
  }

  public final void applyMethodWriter(MethodWriter methodWriter, boolean flag) {
    Label[] labels = new Label[this.list.size()];
    Label[] labels2 = new Label[this.list2.size()];
    int[] intValues = new int[this.list3.size()];
    int labelIndex = 0;

    for (int index2 = labels.length; labelIndex < index2; labelIndex++) {
      labels[labelIndex] = ((LabelNode) this.list.get(labelIndex)).getLabel();
      labels2[labelIndex] = ((LabelNode) this.list2.get(labelIndex)).getLabel();
      intValues[labelIndex] = (Integer) this.list3.get(labelIndex);
    }

    this.setAnnotationVisitor(
        methodWriter.createAnnotationVisitor(
            super.index, super.typePath, labels, labels2, intValues, super.string, flag));
  }
}

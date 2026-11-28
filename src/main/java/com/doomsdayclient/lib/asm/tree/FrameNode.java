package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.lib.asm.MethodWriter;
import java.util.ArrayList;
import java.util.List;

public final class FrameNode extends AbstractInsnNode {
  private int size;
  private List list3;
  private List list4;

  private FrameNode() {
    super(-1);
  }

  public FrameNode(
      int size2, int intValue, Object[] arguments, int intValue2, Object[] arguments2) {
    super(-1);
    this.size = size2;
    switch (size2) {
      case -1:
      case 0:
        this.list3 = UnsupportedTreeHelper.createList(intValue, arguments);
        this.list4 = UnsupportedTreeHelper.createList(intValue2, arguments2);
        return;
      case 1:
        this.list3 = UnsupportedTreeHelper.createList(intValue, arguments);
        return;
      case 2:
        size2 = intValue;
        ArrayList list32 = new ArrayList(intValue);

        for (int index2 = 0; index2 < size2; index2++) {
          list32.add(null);
        }

        this.list3 = list32;
        return;
      case 3:
        return;
      case 4:
        this.list4 = UnsupportedTreeHelper.createList(1, arguments2);
        return;
      default:
        throw new ClientIllegalArgumentException();
    }
  }

  @Override
  public final void setMethodWriter(MethodWriter writer) {
    switch (this.size) {
      case -1, 0 ->
          writer.applyInt(
              this.size,
              this.list3.size(),
              getObjectArray(this.list3),
              this.list4.size(),
              getObjectArray(this.list4));
      case 1 -> writer.applyInt(this.size, this.list3.size(), getObjectArray(this.list3), 0, null);
      case 2 -> writer.applyInt(this.size, this.list3.size(), null, 0, null);
      case 3 -> writer.applyInt(this.size, 0, null, 0, null);
      case 4 -> writer.applyInt(this.size, 0, null, 1, getObjectArray(this.list4));
      default -> throw new ClientIllegalArgumentException();
    }
  }

  private static Object[] getObjectArray(List items) {
    Object[] objectArray = new Object[items.size()];
    int index2 = 0;

    for (int index3 = objectArray.length; index2 < index3; index2++) {
      Object label;
      if ((label = items.get(index2)) instanceof LabelNode) {
        label = ((LabelNode) label).getLabel();
      }

      objectArray[index2] = label;
    }

    return objectArray;
  }
}

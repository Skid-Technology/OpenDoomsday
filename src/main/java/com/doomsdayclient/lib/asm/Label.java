package com.doomsdayclient.lib.asm;

import com.doomsdayclient.lib.asm.tree.LabelNode;

public final class Label {
  public static final Label LABEL = new Label();
  public LabelNode labelNode;
  public short port;
  private short code;
  private int[] ints;
  public int index;
  private int[] ints2;
  public short flags;
  public short offset;
  public short length;
  public short count;
  public Frame frame;
  public Label label;
  public ControlFlowEdge controlFlowEdge;
  public Label label2;

  public final Label append() {
    return this.frame == null ? this : this.frame.label;
  }

  public final void setInt(int code2) {
    if ((this.port & 128) == 0) {
      this.port = (short) (this.port | 128);
      this.code = (short) code2;
    } else {
      if (this.ints == null) {
        this.ints = new int[4];
      }

      int intIndex;
      if ((intIndex = ++this.ints[0]) >= this.ints.length) {
        int[] ints3 = new int[this.ints.length + 4];
        System.arraycopy(this.ints, 0, ints3, 0, this.ints.length);
        this.ints = ints3;
      }

      this.ints[intIndex] = code2;
    }
  }

  public final void applyMethodVisitor(MethodVisitor methodVisitor, boolean flag) {
    methodVisitor.setLabel(this);
    if (flag && (this.port & 128) != 0) {
      methodVisitor.updateInt(this.code & '\uffff', this);
      if (this.ints != null) {
        for (int intIndex = 1; intIndex <= this.ints[0]; intIndex++) {
          methodVisitor.updateInt(this.ints[intIndex], this);
        }
      }
    }
  }

  public final void applyByteVector(ByteVector byteVector, int intValue, boolean flag) {
    if ((this.port & 4) == 0) {
      if (flag) {
        this.applyInt(intValue, 536870912, byteVector.index);
        byteVector.appendInt2(-1);
      } else {
        this.applyInt(intValue, 268435456, byteVector.index);
        byteVector.withInt(-1);
      }
    } else if (flag) {
      byteVector.appendInt2(this.index - intValue);
    } else {
      byteVector.withInt(this.index - intValue);
    }
  }

  private void applyInt(int intValue, int intValue2, int intValue3) {
    if (this.ints2 == null) {
      this.ints2 = new int[6];
    }

    int count2;
    if ((count2 = this.ints2[0]) + 2 >= this.ints2.length) {
      int[] ints22 = new int[this.ints2.length + 6];
      System.arraycopy(this.ints2, 0, ints22, 0, this.ints2.length);
      this.ints2 = ints22;
    }

    this.ints2[++count2] = intValue;
    this.ints2[++count2] = intValue2 | intValue3;
    this.ints2[0] = count2;
  }

  public final boolean matchesByteArray(byte[] code, int bytecodeOffset) {
    this.port = (short) (this.port | 4);
    this.index = bytecodeOffset;
    if (this.ints2 == null) {
      return false;
    }
    boolean hasAsmInstructions = false;
    for (int referenceIndex = this.ints2[0]; referenceIndex > 0; referenceIndex -= 2) {
      int sourceOffset = this.ints2[referenceIndex - 1];
      int reference = this.ints2[referenceIndex];
      int relativeOffset = bytecodeOffset - sourceOffset;
      int patchOffset = reference & 268435455;
      if ((reference & -268435456) == 268435456) {
        if (relativeOffset < Short.MIN_VALUE || relativeOffset > Short.MAX_VALUE) {
          int opcode = code[sourceOffset] & 255;
          code[sourceOffset] = (byte) (opcode + (opcode < 198 ? 49 : 20));
          hasAsmInstructions = true;
        }
        code[patchOffset++] = (byte) (relativeOffset >>> 8);
        code[patchOffset] = (byte) relativeOffset;
      } else {
        code[patchOffset++] = (byte) (relativeOffset >>> 24);
        code[patchOffset++] = (byte) (relativeOffset >>> 16);
        code[patchOffset++] = (byte) (relativeOffset >>> 8);
        code[patchOffset] = (byte) relativeOffset;
      }
    }
    return hasAsmInstructions;
  }

  public final void setShort(short count2) {
    Label label22 = this;
    this.label2 = LABEL;

    while (label22 != LABEL) {
      Label label3 = label22;
      label22 = label22.label2;
      label3.label2 = null;
      if (label3.count == 0) {
        label3.count = count2;
        label22 = label3.appendLabel(label22);
      }
    }
  }

  public final void setLabel(Label label3) {
    Label label22 = LABEL;
    Label label4 = this;
    this.label2 = LABEL;

    while (label4 != LABEL) {
      Label label23 = label4.label2;
      label4.label2 = label22;
      label22 = label4;
      if ((label4.port & 64) != 0 && label4.count != label3.count) {
        label4.controlFlowEdge =
            new ControlFlowEdge(
                label4.offset, label3.controlFlowEdge.label, label4.controlFlowEdge);
      }

      label4 = label4.appendLabel(label23);
    }

    while (label22 != LABEL) {
      Label label24 = label22.label2;
      label22.label2 = null;
      label22 = label24;
    }
  }

  private Label appendLabel(Label label22) {
    for (ControlFlowEdge index2 = this.controlFlowEdge;
        index2 != null;
        index2 = index2.controlFlowEdge) {
      if (!((this.port & 16) != 0 && index2 == this.controlFlowEdge.controlFlowEdge)
          && index2.label.label2 == null) {
        index2.label.label2 = label22;
        label22 = index2.label;
      }
    }

    return label22;
  }

  @Override
  public final String toString() {
    return "L" + System.identityHashCode(this);
  }
}

package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.Label;
import com.doomsdayclient.lib.asm.MethodWriter;

public final class LabelNode extends AbstractInsnNode {
  private Label label;

  public LabelNode() {
    super(-1);
  }

  public final Label getLabel() {
    if (this.label == null) {
      this.label = new Label();
    }

    return this.label;
  }

  @Override
  public final void setMethodWriter(MethodWriter methodWriter) {
    methodWriter.setLabel(this.getLabel());
  }

  public final void update() {
    this.label = null;
  }
}

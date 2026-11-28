package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.lib.asm.TypePath;

public class TypeAnnotationNode extends AnnotationNode {
  public int index;
  public TypePath typePath;

  public TypeAnnotationNode(int intValue, TypePath typePath2, String text) {
    this(intValue, typePath2, text, (byte) 0);
    if (this.getClass() != TypeAnnotationNode.class) {
      throw new ClientIllegalStateException();
    }
  }

  public TypeAnnotationNode(int index2, TypePath typePath2, String text, byte byteValue) {
    super(text, (byte) 0);
    this.index = index2;
    this.typePath = typePath2;
  }
}

package com.doomsdayclient.agent;

import com.doomsdayclient.util.collections.FastHashMap;

public class BytecodePatchBuffer {
  private FastHashMap fastHashMap = new FastHashMap();

  public final BytecodeSliceCursor getBytecodeSliceCurso(String text) {
    return (BytecodeSliceCursor) this.fastHashMap.getObject(text);
  }

  private BytecodeSliceCursor findBytecodeSliceCurso(String text) {
    BytecodeSliceCursor bytecodeSliceCurso;
    if ((bytecodeSliceCurso = (BytecodeSliceCursor) this.fastHashMap.getObject(text)) == null) {
      bytecodeSliceCurso = new BytecodeSliceCursor(text);
      this.fastHashMap.createObject(text, bytecodeSliceCurso);
    }

    return bytecodeSliceCurso;
  }

  public final void applyString(String text, String text2, String[] strings) {
    BytecodeSliceCursor bytecodeSliceCurso = this.findBytecodeSliceCurso(text);
    if (text2 != null) {
      bytecodeSliceCurso.bytecodeSliceCursor = this.findBytecodeSliceCurso(text2);
    }

    if (strings != null && strings.length > 0 && bytecodeSliceCurso.bytecodeSliceCursors == null) {
      bytecodeSliceCurso.bytecodeSliceCursors = new BytecodeSliceCursor[strings.length];

      for (int stringIndex = 0; stringIndex < strings.length; stringIndex++) {
        bytecodeSliceCurso.bytecodeSliceCursors[stringIndex] =
            this.findBytecodeSliceCurso(strings[stringIndex]);
      }
    }
  }

  private boolean matchesString(String text, BytecodeSliceCursor bytecodeSliceCursor) {
    if (bytecodeSliceCursor.bytecodeSliceCursors == null) {
      return false;
    } else {
      for (int bytecodeSliceCursorIndex = 0;
          bytecodeSliceCursorIndex < bytecodeSliceCursor.bytecodeSliceCursors.length;
          bytecodeSliceCursorIndex++) {
        if (text.equals(
            bytecodeSliceCursor.bytecodeSliceCursors[bytecodeSliceCursorIndex].string)) {
          return true;
        }

        if (this.matchesString(
            text, bytecodeSliceCursor.bytecodeSliceCursors[bytecodeSliceCursorIndex])) {
          return true;
        }
      }

      return false;
    }
  }

  public final boolean matchesString(String text, String text2) {
    BytecodeSliceCursor bytecodeSliceCurso = this.getBytecodeSliceCurso(text2);
    for (BytecodeSliceCursor index = bytecodeSliceCurso;
        index != null;
        index = index.bytecodeSliceCursor) {
      if (text.equals(index.string)) {
        return true;
      }
    }

    for (BytecodeSliceCursor index2 = bytecodeSliceCurso;
        index2 != null;
        index2 = index2.bytecodeSliceCursor) {
      if (this.matchesString(text, index2)) {
        return true;
      }
    }

    return false;
  }
}

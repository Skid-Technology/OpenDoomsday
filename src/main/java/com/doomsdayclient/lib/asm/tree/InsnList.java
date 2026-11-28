package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.lib.asm.MethodWriter;
import java.util.Iterator;

public final class InsnList implements Iterable {
  private int index;
  private AbstractInsnNode abstractInsnNode;
  private AbstractInsnNode abstractInsnNode2;
  public boolean enabled;
  public AbstractInsnNode[] abstractInsnNodes;

  public final int getIndex() {
    return this.index;
  }

  public final AbstractInsnNode getAbstractInsnNode() {
    return this.abstractInsnNode;
  }

  public final AbstractInsnNode getAbstractInsnNode2() {
    return this.abstractInsnNode2;
  }

  public final AbstractInsnNode getAbstractInsnNode(int abstractInsnNodeIndex) {
    if (abstractInsnNodeIndex >= 0 && abstractInsnNodeIndex < this.index) {
      if (this.abstractInsnNodes == null) {
        this.abstractInsnNodes = this.getAbstractInsnNodeArray();
      }

      return this.abstractInsnNodes[abstractInsnNodeIndex];
    } else {
      throw new IndexOutOfBoundsException();
    }
  }

  public final void setMethodWriter(MethodWriter methodWriter) {
    for (AbstractInsnNode index2 = this.abstractInsnNode;
        index2 != null;
        index2 = index2.abstractInsnNode2) {
      index2.setMethodWriter(methodWriter);
    }
  }

  public final AbstractInsnNode[] getAbstractInsnNodeArray() {
    int abstractInsnNodeIndex = 0;
    AbstractInsnNode abstractInsnNode22 = this.abstractInsnNode;

    AbstractInsnNode[] abstractInsnNodeArray;
    for (abstractInsnNodeArray = new AbstractInsnNode[this.index];
        abstractInsnNode22 != null;
        abstractInsnNode22 = abstractInsnNode22.abstractInsnNode2) {
      abstractInsnNodeArray[abstractInsnNodeIndex] = abstractInsnNode22;
      abstractInsnNode22.count = abstractInsnNodeIndex++;
    }

    return abstractInsnNodeArray;
  }

  public final void applyAbstractInsnNode(
      AbstractInsnNode abstractInsnNode3, AbstractInsnNode abstractInsnNode4) {
    AbstractInsnNode abstractInsnNode5 = abstractInsnNode3.abstractInsnNode2;
    abstractInsnNode4.abstractInsnNode2 = abstractInsnNode5;
    if (abstractInsnNode5 != null) {
      abstractInsnNode5.abstractInsnNode = abstractInsnNode4;
    } else {
      this.abstractInsnNode2 = abstractInsnNode4;
    }

    abstractInsnNode5 = abstractInsnNode3.abstractInsnNode;
    abstractInsnNode4.abstractInsnNode = abstractInsnNode5;
    if (abstractInsnNode5 != null) {
      abstractInsnNode5.abstractInsnNode2 = abstractInsnNode4;
    } else {
      this.abstractInsnNode = abstractInsnNode4;
    }

    if (this.abstractInsnNodes != null) {
      int count = abstractInsnNode3.count;
      this.abstractInsnNodes[count] = abstractInsnNode4;
      abstractInsnNode4.count = count;
    } else {
      abstractInsnNode4.count = 0;
    }

    abstractInsnNode3.count = -1;
    abstractInsnNode3.abstractInsnNode = null;
    abstractInsnNode3.abstractInsnNode2 = null;
    this.enabled = true;
  }

  public final void setHookCallEmitter(HookCallEmitter hookCallEmitter) {
    MethodInsnNode methodInsnNode =
        new MethodInsnNode(
            184, hookCallEmitter.string, hookCallEmitter.string2, hookCallEmitter.string3, false);
    hookCallEmitter.update();
    this.setAbstractInsnNode(methodInsnNode);
  }

  public final void applyHookCallEmitter(HookCallEmitter hookCallEmitter) {
    if (hookCallEmitter.active) {
      this.setAbstractInsnNode(new InsnNode(1));
    }
  }

  public final void setAbstractInsnNode(AbstractInsnNode abstractInsnNode3) {
    this.index++;
    if (this.abstractInsnNode2 == null) {
      this.abstractInsnNode = abstractInsnNode3;
      this.abstractInsnNode2 = abstractInsnNode3;
    } else {
      this.abstractInsnNode2.abstractInsnNode2 = abstractInsnNode3;
      abstractInsnNode3.abstractInsnNode = this.abstractInsnNode2;
    }

    this.abstractInsnNode2 = abstractInsnNode3;
    this.abstractInsnNodes = null;
    abstractInsnNode3.count = 0;
    this.enabled = true;
  }

  public final void setMethodInsnNode(MethodInsnNode abstractInsnNode3) {
    this.index++;
    if (this.abstractInsnNode == null) {
      this.abstractInsnNode = abstractInsnNode3;
      this.abstractInsnNode2 = abstractInsnNode3;
    } else {
      this.abstractInsnNode.abstractInsnNode = abstractInsnNode3;
      abstractInsnNode3.abstractInsnNode2 = this.abstractInsnNode;
    }

    this.abstractInsnNode = abstractInsnNode3;
    this.abstractInsnNodes = null;
    abstractInsnNode3.count = 0;
    this.enabled = true;
  }

  public final void setInsnList(InsnList insnList) {
    if (insnList.index != 0) {
      this.index = this.index + insnList.index;
      if (this.abstractInsnNode == null) {
        this.abstractInsnNode = insnList.abstractInsnNode;
        this.abstractInsnNode2 = insnList.abstractInsnNode2;
      } else {
        AbstractInsnNode abstractInsnNode3 = insnList.abstractInsnNode2;
        this.abstractInsnNode.abstractInsnNode = abstractInsnNode3;
        abstractInsnNode3.abstractInsnNode2 = this.abstractInsnNode;
        this.abstractInsnNode = insnList.abstractInsnNode;
      }

      this.abstractInsnNodes = null;
      insnList.update();
      this.enabled = true;
    }
  }

  public final void updateAbstractInsnNode(
      AbstractInsnNode abstractInsnNode3, AbstractInsnNode abstractInsnNode4) {
    this.index++;
    AbstractInsnNode abstractInsnNode22 = abstractInsnNode3.abstractInsnNode2;
    if (abstractInsnNode3.abstractInsnNode2 == null) {
      this.abstractInsnNode2 = abstractInsnNode4;
    } else {
      abstractInsnNode22.abstractInsnNode = abstractInsnNode4;
    }

    abstractInsnNode3.abstractInsnNode2 = abstractInsnNode4;
    abstractInsnNode4.abstractInsnNode2 = abstractInsnNode22;
    abstractInsnNode4.abstractInsnNode = abstractInsnNode3;
    this.abstractInsnNodes = null;
    abstractInsnNode4.count = 0;
    this.enabled = true;
  }

  public final void applyAbstractInsnNode(AbstractInsnNode abstractInsnNode3, InsnList insnList) {
    if (insnList.index != 0) {
      this.index = this.index + insnList.index;
      AbstractInsnNode abstractInsnNode22 = insnList.abstractInsnNode;
      AbstractInsnNode abstractInsnNode4 = insnList.abstractInsnNode2;
      AbstractInsnNode abstractInsnNode23 = abstractInsnNode3.abstractInsnNode2;
      if (abstractInsnNode3.abstractInsnNode2 == null) {
        this.abstractInsnNode2 = abstractInsnNode4;
      } else {
        abstractInsnNode23.abstractInsnNode = abstractInsnNode4;
      }

      abstractInsnNode3.abstractInsnNode2 = abstractInsnNode22;
      abstractInsnNode4.abstractInsnNode2 = abstractInsnNode23;
      abstractInsnNode22.abstractInsnNode = abstractInsnNode3;
      this.abstractInsnNodes = null;
      insnList.update();
      this.enabled = true;
    }
  }

  public final void writeAbstractInsnNode(
      AbstractInsnNode abstractInsnNode22, AbstractInsnNode abstractInsnNode3) {
    this.index++;
    AbstractInsnNode abstractInsnNode4 = abstractInsnNode22.abstractInsnNode;
    if (abstractInsnNode22.abstractInsnNode == null) {
      this.abstractInsnNode = abstractInsnNode3;
    } else {
      abstractInsnNode4.abstractInsnNode2 = abstractInsnNode3;
    }

    abstractInsnNode22.abstractInsnNode = abstractInsnNode3;
    abstractInsnNode3.abstractInsnNode2 = abstractInsnNode22;
    abstractInsnNode3.abstractInsnNode = abstractInsnNode4;
    this.abstractInsnNodes = null;
    abstractInsnNode3.count = 0;
    this.enabled = true;
  }

  public final void updateAbstractInsnNode(AbstractInsnNode abstractInsnNode22, InsnList insnList) {
    if (insnList.index != 0) {
      this.index = this.index + insnList.index;
      AbstractInsnNode abstractInsnNode3 = insnList.abstractInsnNode;
      AbstractInsnNode abstractInsnNode4 = insnList.abstractInsnNode2;
      AbstractInsnNode abstractInsnNode5 = abstractInsnNode22.abstractInsnNode;
      if (abstractInsnNode22.abstractInsnNode == null) {
        this.abstractInsnNode = abstractInsnNode3;
      } else {
        abstractInsnNode5.abstractInsnNode2 = abstractInsnNode3;
      }

      abstractInsnNode22.abstractInsnNode = abstractInsnNode4;
      abstractInsnNode4.abstractInsnNode2 = abstractInsnNode22;
      abstractInsnNode3.abstractInsnNode = abstractInsnNode5;
      this.abstractInsnNodes = null;
      insnList.update();
      this.enabled = true;
    }
  }

  public final void applyAbstractInsnNode(AbstractInsnNode abstractInsnNode3) {
    this.index--;
    AbstractInsnNode abstractInsnNode4 = abstractInsnNode3.abstractInsnNode2;
    AbstractInsnNode abstractInsnNode5 = abstractInsnNode3.abstractInsnNode;
    if (abstractInsnNode4 == null) {
      if (abstractInsnNode5 == null) {
        this.abstractInsnNode = null;
        this.abstractInsnNode2 = null;
      } else {
        abstractInsnNode5.abstractInsnNode2 = null;
        this.abstractInsnNode2 = abstractInsnNode5;
      }
    } else if (abstractInsnNode5 == null) {
      this.abstractInsnNode = abstractInsnNode4;
      abstractInsnNode4.abstractInsnNode = null;
    } else {
      abstractInsnNode5.abstractInsnNode2 = abstractInsnNode4;
      abstractInsnNode4.abstractInsnNode = abstractInsnNode5;
    }

    this.abstractInsnNodes = null;
    abstractInsnNode3.count = -1;
    abstractInsnNode3.abstractInsnNode = null;
    abstractInsnNode3.abstractInsnNode2 = null;
    this.enabled = true;
  }

  private void update() {
    this.index = 0;
    this.abstractInsnNode = null;
    this.abstractInsnNode2 = null;
    this.abstractInsnNodes = null;
    this.enabled = true;
  }

  public final void execute() {
    for (AbstractInsnNode index2 = this.abstractInsnNode;
        index2 != null;
        index2 = index2.abstractInsnNode2) {
      if (index2 instanceof LabelNode) {
        ((LabelNode) index2).update();
      }
    }
  }

  @Override
  public final Iterator iterator() {
    return new InsnListIterator(this);
  }
}

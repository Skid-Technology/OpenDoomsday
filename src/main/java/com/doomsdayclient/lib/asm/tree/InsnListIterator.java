package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.exception.ClientNoSuchElementException;
import java.util.ListIterator;

public final class InsnListIterator implements ListIterator {
  private final InsnList insnList;

  private AbstractInsnNode abstractInsnNode;
  private AbstractInsnNode abstractInsnNode2;
  private AbstractInsnNode abstractInsnNode3;

  public InsnListIterator(InsnList insnList2) {
    super();
    this.insnList = insnList2;
    if (0 > insnList2.getIndex()) {
      throw new IndexOutOfBoundsException();
    } else if (0 == insnList2.getIndex()) {
      this.abstractInsnNode = null;
      this.abstractInsnNode2 = insnList2.getAbstractInsnNode2();
    } else {
      AbstractInsnNode abstractInsnNode4 = insnList2.getAbstractInsnNode();
      this.abstractInsnNode = abstractInsnNode4;
      this.abstractInsnNode2 = abstractInsnNode4.abstractInsnNode;
    }
  }

  @Override
  public final boolean hasNext() {
    return (this.abstractInsnNode != null);
  }

  @Override
  public final Object next() {
    if (this.abstractInsnNode == null) {
      throw new ClientNoSuchElementException();
    } else {
      AbstractInsnNode abstractInsnNode22 = this.abstractInsnNode;
      this.abstractInsnNode2 = abstractInsnNode22;
      this.abstractInsnNode = abstractInsnNode22.abstractInsnNode2;
      this.abstractInsnNode3 = abstractInsnNode22;
      return abstractInsnNode22;
    }
  }

  @Override
  public final void remove() {
    if (this.abstractInsnNode3 != null) {
      if (this.abstractInsnNode3 == this.abstractInsnNode) {
        this.abstractInsnNode = this.abstractInsnNode.abstractInsnNode2;
      } else {
        this.abstractInsnNode2 = this.abstractInsnNode2.abstractInsnNode;
      }

      this.insnList.applyAbstractInsnNode(this.abstractInsnNode3);
      this.abstractInsnNode3 = null;
    } else {
      throw new ClientIllegalStateException();
    }
  }

  @Override
  public final boolean hasPrevious() {
    return (this.abstractInsnNode2 != null);
  }

  @Override
  public final Object previous() {
    if (this.abstractInsnNode2 == null) {
      throw new ClientNoSuchElementException();
    } else {
      AbstractInsnNode abstractInsnNode4 = this.abstractInsnNode2;
      this.abstractInsnNode = abstractInsnNode4;
      this.abstractInsnNode2 = abstractInsnNode4.abstractInsnNode;
      this.abstractInsnNode3 = abstractInsnNode4;
      return abstractInsnNode4;
    }
  }

  @Override
  public final int nextIndex() {
    if (this.abstractInsnNode == null) {
      return this.insnList.getIndex();
    } else {
      if (this.insnList.abstractInsnNodes == null) {
        this.insnList.abstractInsnNodes = this.insnList.getAbstractInsnNodeArray();
      }

      return this.abstractInsnNode.count;
    }
  }

  @Override
  public final int previousIndex() {
    if (this.abstractInsnNode2 == null) {
      return -1;
    } else {
      if (this.insnList.abstractInsnNodes == null) {
        this.insnList.abstractInsnNodes = this.insnList.getAbstractInsnNodeArray();
      }

      return this.abstractInsnNode2.count;
    }
  }

  @Override
  public final void add(Object abstractInsnNode22) {
    if (this.abstractInsnNode != null) {
      this.insnList.writeAbstractInsnNode(
          this.abstractInsnNode, (AbstractInsnNode) abstractInsnNode22);
    } else if (this.abstractInsnNode2 != null) {
      this.insnList.updateAbstractInsnNode(
          this.abstractInsnNode2, (AbstractInsnNode) abstractInsnNode22);
    } else {
      this.insnList.setAbstractInsnNode((AbstractInsnNode) abstractInsnNode22);
    }

    this.abstractInsnNode2 = (AbstractInsnNode) abstractInsnNode22;
    this.abstractInsnNode3 = null;
  }

  @Override
  public final void set(Object abstractInsnNode4) {
    if (this.abstractInsnNode3 != null) {
      this.insnList.applyAbstractInsnNode(
          this.abstractInsnNode3, (AbstractInsnNode) abstractInsnNode4);
      if (this.abstractInsnNode3 == this.abstractInsnNode2) {
        this.abstractInsnNode2 = (AbstractInsnNode) abstractInsnNode4;
      } else {
        this.abstractInsnNode = (AbstractInsnNode) abstractInsnNode4;
      }
    } else {
      throw new ClientIllegalStateException();
    }
  }
}

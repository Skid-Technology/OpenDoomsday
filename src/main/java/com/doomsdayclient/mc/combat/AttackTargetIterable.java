package com.doomsdayclient.mc.combat;

import java.util.Iterator;

public class AttackTargetIterable implements Iterable {
  public Iterator iterator;

  public AttackTargetIterable(Iterator iterator2) {
    this.iterator = iterator2;
  }

  @Override
  public Iterator iterator() {
    return this.iterator;
  }
}

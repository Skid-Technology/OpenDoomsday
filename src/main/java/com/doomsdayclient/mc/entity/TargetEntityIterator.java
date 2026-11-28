package com.doomsdayclient.mc.entity;

import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSSG;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSvB;

public class TargetEntityIterator implements Iterator {
  private final Iterator iterator;
  private Iterator iterator2;

  public TargetEntityIterator(ClientSessionStateAdapter clientSessionStateAdapter) {
    this.iterator = AtomicEntityChunkIterator.getAtomicEntityChunkI(clientSessionStateAdapter);
    this.update();
  }

  private void update() {
    while (this.iterator.hasNext()) {
      MC_CLASSCF item = (MC_CLASSCF) this.iterator.next();
      Map blockEntities = null;
      if (item instanceof MC_CLASSvB) {
        blockEntities = ((MC_CLASSvB) item).MC_METHOD2K();
      } else if (item instanceof MC_CLASSSG) {
        blockEntities = ((MC_CLASSSG) item).MC_METHOD3K();
      }

      if (blockEntities.size() > 0) {
        this.iterator2 = blockEntities.values().iterator();
        break;
      }
    }
  }

  @Override
  public boolean hasNext() {
    if (this.iterator2 == null) {
      return false;
    } else if (this.iterator2.hasNext()) {
      return true;
    } else {
      this.update();
      return this.iterator2.hasNext();
    }
  }

  public MC_CLASSnA getMcnA() {
    return (MC_CLASSnA) this.iterator2.next();
  }

  @Override
  public Object next() {
    return this.getMcnA();
  }
}

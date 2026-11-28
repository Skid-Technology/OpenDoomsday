package com.doomsdayclient.mc.entity;

import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSzB;

public class AtomicEntityChunkIterator1_17 extends AtomicEntityChunkIterator {
  private MC_CLASSAB mcAB;
  private MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();

  @Override
  public int getInt() {
    return MathHelper.computeInt(MinecraftGameBridge.getInt5(), MinecraftGameBridge.getInt6());
  }

  @Override
  public Object getObject() {
    MC_CLASSAB mcAB2 = this.mcAB;
    this.mcAB = null;

    while (super.index < super.atomicReferenceArray.length()) {
      this.mcAB = (MC_CLASSAB) super.atomicReferenceArray.get(super.index++);
      if (this.mcAB != null && (!super.enabled || this.matchesObject(this.mcAB))) {
        break;
      }
    }

    if (this.mcAB instanceof MC_CLASSyB) {
      this.mcAB = null;
    }

    if (this.mcAB != null) {
      int flagIndex = this.mcAB.MC_METHOD2B().MC_FIELDGC - super.count;
      int index2 = this.mcAB.MC_METHOD2B().MC_FIELDHC - super.size;
      if (super.flags.length > flagIndex
          && super.flags.length > index2
          && flagIndex >= 0
          && index2 >= 0) {
        super.flags[flagIndex][index2] = true;
      }
    } else {
      this.mcAB = (MC_CLASSAB) this.readObject();
    }

    return mcAB2;
  }

  @Override
  public boolean hasNext() {
    return (this.mcAB != null);
  }

  public Object readObject() {
    int product = super.length * super.length;

    while (super.capacity < product) {
      int flagIndex = super.capacity / super.length;
      int index2 = super.capacity % super.length;
      super.capacity++;
      if (!super.flags[flagIndex][index2]) {
        super.flags[flagIndex][index2] = true;
        flagIndex = super.count + flagIndex;
        index2 = super.size + index2;
        this.mcAB = this.mcBA.MC_FIELDAA.MC_METHOD1B(flagIndex, index2);
        if (this.mcAB != null
            && !(this.mcAB instanceof MC_CLASSyB)
            && (!super.enabled || this.matchesObject(this.mcAB))) {
          return this.mcAB;
        }
      }
    }

    return null;
  }

  @Override
  public boolean matchesObject(Object chunkAccess) {
    int x = ((MC_CLASSAB) chunkAccess).MC_METHOD2B().MC_FIELDGC;
    int z = ((MC_CLASSAB) chunkAccess).MC_METHOD2B().MC_FIELDHC;
    MC_CLASSzB chunkSource;
    return ((chunkSource = this.mcBA.MC_FIELDAA.MC_METHODCD()).MC_METHODDD(x + 1, z)
        && chunkSource.MC_METHODDD(x - 1, z)
        && chunkSource.MC_METHODDD(x, z + 1)
        && chunkSource.MC_METHODDD(x, z - 1));
  }
}

package com.doomsdayclient.mc.entity;

import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSiG;

public class AtomicEntityChunkIteratorAdapter1_17 extends AtomicEntityChunkIterator {
  private MC_CLASSCF mcCF;
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public int getInt() {
    return MathHelper.computeInt(MinecraftGameBridge.getInt5(), MinecraftGameBridge.getInt6());
  }

  @Override
  public Object getObject() {
    MC_CLASSCF mcCF2 = this.mcCF;
    this.mcCF = null;

    while (super.index < super.atomicReferenceArray.length()) {
      this.mcCF = (MC_CLASSCF) super.atomicReferenceArray.get(super.index++);
      if (this.mcCF != null && (!super.enabled || this.matchesMcCF(this.mcCF))) {
        break;
      }
    }

    if (this.mcCF instanceof MC_CLASSiG) {
      this.mcCF = null;
    }

    if (this.mcCF != null) {
      int flagIndex = BlockPosAccess.parseInt(this.mcCF.MC_METHODLI()) - super.count;
      int index2 = BlockPosAccess.createInt(this.mcCF.MC_METHODLI()) - super.size;
      if (super.flags.length > flagIndex
          && super.flags.length > index2
          && flagIndex >= 0
          && index2 >= 0) {
        super.flags[flagIndex][index2] = true;
      }
    } else {
      this.mcCF = (MC_CLASSCF) this.readObject();
    }

    return mcCF2;
  }

  @Override
  public boolean hasNext() {
    return (this.mcCF != null);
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
        this.mcCF = this.mcAA.MC_FIELDiB.MC_METHODKI(flagIndex, index2);
        if (this.mcCF != null
            && !(this.mcCF instanceof MC_CLASSiG)
            && (!super.enabled || this.matchesMcCF(this.mcCF))) {
          return this.mcCF;
        }
      }
    }

    return null;
  }

  private boolean matchesMcCF(MC_CLASSCF chunkAccess) {
    int intValue = BlockPosAccess.parseInt(chunkAccess.MC_METHODLI());
    int intValue2 = BlockPosAccess.createInt(chunkAccess.MC_METHODLI());
    MC_CLASSMB chunkSource;
    return ((chunkSource = this.mcAA.MC_FIELDiB.MC_METHODyL()).MC_METHODzL(intValue + 1, intValue2)
        && chunkSource.MC_METHODzL(intValue - 1, intValue2)
        && chunkSource.MC_METHODzL(intValue, intValue2 + 1)
        && chunkSource.MC_METHODzL(intValue, intValue2 - 1));
  }

  @Override
  public boolean matchesObject(Object chunkAccess) {
    int intValue = BlockPosAccess.parseInt(((MC_CLASSCF) chunkAccess).MC_METHODLI());
    int intValue2 = BlockPosAccess.createInt(((MC_CLASSCF) chunkAccess).MC_METHODLI());
    MC_CLASSMB chunkSource;
    return ((chunkSource = this.mcAA.MC_FIELDiB.MC_METHODyL()).MC_METHODzL(intValue + 1, intValue2)
        && chunkSource.MC_METHODzL(intValue - 1, intValue2)
        && chunkSource.MC_METHODzL(intValue, intValue2 + 1)
        && chunkSource.MC_METHODzL(intValue, intValue2 - 1));
  }
}

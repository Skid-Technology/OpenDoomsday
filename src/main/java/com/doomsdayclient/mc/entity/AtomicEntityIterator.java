package com.doomsdayclient.mc.entity;

import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMG;
import net.minecraft.obf.MC_CLASSiF;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlF;

public class AtomicEntityIterator implements Iterator {
  private final Object object;
  private final boolean enabled;
  private int index = 0;
  private MC_CLASSlF mclF;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public WorldStateAdapter worldStateAdapter;
  public AtomicReferenceArray atomicReferenceArray;
  private int count;
  private int size;
  private boolean[][] flags;
  public int length;
  public int capacity;

  public static int getInt(double doubleValue) {
    return MC_CLASSkB.MC_METHODVC(doubleValue) >> 4;
  }

  public AtomicEntityIterator(WorldStateAdapter worldStateAdapter2, boolean enabled2) {
    this.enabled = (enabled2);
    this.worldStateAdapter = worldStateAdapter2;
    this.object =
        worldStateAdapter2.memberAccessorBase64.readObject(this.mcAA.MC_FIELDjA.MC_METHODQN());
    this.atomicReferenceArray =
        (AtomicReferenceArray) worldStateAdapter2.memberAccessorBase65.readObject(this.object);
    int intValue;
    if ((intValue = this.getInt()) < 2) {
      intValue = 2;
    } else if (intValue > 28) {
      intValue = 28;
    }

    MC_CLASSMA positionVec;
    int intValue2 =
        MC_CLASSkB.MC_METHODVC((positionVec = this.mcAA.MC_FIELDFA.MC_METHODHC()).MC_FIELDSA);
    int playerBlockCoordinate = MC_CLASSkB.MC_METHODVC(positionVec.MC_FIELDUA);
    this.count = getInt(intValue2) - intValue - 1;
    this.size = getInt(playerBlockCoordinate) - intValue - 1;
    this.length = (intValue << 1) + 2 + 1;
    this.flags = new boolean[this.length][this.length];
    this.readMclF();
  }

  public int getInt() {
    return MathHelper.computeInt(MinecraftGameBridge.getInt5(), MinecraftGameBridge.getInt6());
  }

  private MC_CLASSlF getMclF() {
    int product = this.length * this.length;

    while (this.capacity < product) {
      int flagIndex = this.capacity / this.length;
      int index2 = this.capacity % this.length;
      this.capacity++;
      if (!this.flags[flagIndex][index2]) {
        this.flags[flagIndex][index2] = true;
        flagIndex = this.count + flagIndex;
        index2 = this.size + index2;
        this.mclF = this.mcAA.MC_FIELDjA.MC_METHODjN(flagIndex, index2);
        if (this.mclF != null
            && !(this.mclF instanceof MC_CLASSMG)
            && (!this.enabled || this.matchesMclF(this.mclF))) {
          return this.mclF;
        }
      }
    }

    return null;
  }

  private MC_CLASSlF readMclF() {
    MC_CLASSlF mclF2 = this.mclF;
    this.mclF = null;

    while (this.index < this.atomicReferenceArray.length()) {
      this.mclF = (MC_CLASSlF) this.atomicReferenceArray.get(this.index++);
      if (this.mclF != null && (!this.enabled || this.matchesMclF(this.mclF))) {
        break;
      }
    }

    if (this.mclF instanceof MC_CLASSMG) {
      this.mclF = null;
    }

    if (this.mclF != null) {
      int flagIndex = this.mclF.MC_METHODRN().MC_FIELDLJ - this.count;
      int index2 = this.mclF.MC_METHODRN().MC_FIELDMJ - this.size;
      if (this.flags.length > flagIndex
          && this.flags.length > index2
          && flagIndex >= 0
          && index2 >= 0) {
        this.flags[flagIndex][index2] = true;
      }
    } else {
      this.mclF = this.getMclF();
    }

    return mclF2;
  }

  private boolean matchesMclF(MC_CLASSlF iChunk) {
    int x = iChunk.MC_METHODRN().MC_FIELDLJ;
    int z = iChunk.MC_METHODRN().MC_FIELDMJ;
    MC_CLASSiF chunkProvider;
    return ((chunkProvider = this.mcAA.MC_FIELDjA.MC_METHODQN()).MC_METHODSN(x + 1, z)
        && chunkProvider.MC_METHODSN(x - 1, z)
        && chunkProvider.MC_METHODSN(x, z + 1)
        && chunkProvider.MC_METHODSN(x, z - 1));
  }

  @Override
  public boolean hasNext() {
    return (this.mclF != null);
  }

  public MC_CLASSlF buildMclF() {
    return this.readMclF();
  }

  @Override
  public Object next() {
    return this.buildMclF();
  }
}

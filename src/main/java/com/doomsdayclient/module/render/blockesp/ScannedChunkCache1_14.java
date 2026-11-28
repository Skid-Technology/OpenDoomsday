package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionGroup;
import com.doomsdayclient.mc.target.MobEntityFilter;
import com.doomsdayclient.util.collections.AbstractObjectMap;
import com.doomsdayclient.util.collections.MapValueIterator;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSOA;

public class ScannedChunkCache1_14 extends ScannedChunkCache {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private volatile AbstractObjectMap abstractObjectMap;

  public ScannedChunkCache1_14(int intValue, int intValue2) {
    super(intValue, intValue2);
  }

  public ChunkBlockScanner createChunkBlockScanner(int intValue, int intValue2, int intValue3) {
    if (this.abstractObjectMap == null) {
      return null;
    } else {
      long longValue = ChunkBlockScanner.createLong(intValue, intValue2, intValue3);
      synchronized (this.abstractObjectMap) {
        return (ChunkBlockScanner) this.abstractObjectMap.getObject(longValue);
      }
    }
  }

  @Override
  public boolean matchesInt(
      int intValue, int intValue2, int intValue3, Object value, boolean flag) {
    long longValue = ChunkBlockScanner.createLong(intValue, intValue2, intValue3);
    if (this.abstractObjectMap == null) {
      this.abstractObjectMap = new AbstractObjectMap(32);
    }

    synchronized (this.abstractObjectMap) {
      ChunkBlockScanner1_14 chunkBlockScanner1_14 =
          (ChunkBlockScanner1_14) this.abstractObjectMap.getObject(longValue);
      if (flag) {
        if (chunkBlockScanner1_14 != null) {
          if (chunkBlockScanner1_14.getMcKA() == value) {
            return false;
          }

          ChunkBlockScanner.blockESP.findChunkBlockScanner(longValue);
        }

        ChunkBlockScanner1_14 chunkBlockScanner1_142 =
            new ChunkBlockScanner1_14(intValue, intValue2, intValue3, value);
        this.abstractObjectMap.createObject(longValue, chunkBlockScanner1_142);
        ChunkBlockScanner.blockESP.applyLong(longValue, chunkBlockScanner1_142);
      } else {
        this.abstractObjectMap.findObject(longValue);
        ChunkBlockScanner.blockESP.findChunkBlockScanner(longValue);
      }

      return true;
    }
  }

  public void tick() {
    if (this.abstractObjectMap != null) {
      synchronized (this.abstractObjectMap) {
        MapValueIterator mapValueIterator = this.abstractObjectMap.getMapValueIterator();

        while (mapValueIterator.hasNext()) {
          ((ChunkBlockScanner) mapValueIterator.next()).update();
        }
      }
    }
  }

  @Override
  public boolean isActive() {
    if (mcAA.MC_FIELDFA == null) {
      return false;
    } else {
      int sum = mcAA.MC_FIELDAA.MC_FIELDpD + 2;
      MC_CLASSFA position;
      int intValue = (position = mcAA.MC_FIELDFA.MC_METHODOE()).MC_METHODDA() >> 4;
      int intValue2 = position.MC_METHODFA() >> 4;
      return (!(super.index <= intValue + sum
              && super.index >= intValue - sum
              && super.count <= intValue2 + sum
              && super.count >= intValue2 - sum)
          || (mcAA.MC_FIELDEA.MC_METHODPE().MC_METHODQE(intValue, intValue2).MC_METHODRE()));
    }
  }

  public static ScannedChunkCache1_14 createScannedChunkCache1(
      MC_CLASS3B chunk,
      BlockSelectionGroup blockSelectionGroup,
      int intValue,
      com.doomsdayclient.module.render.BlockESP blockESP) {
    MC_CLASS4B chunkCoordIntPair = chunk.MC_METHODSE();
    ScannedChunkCache1_14 scannedChunkCache1;
    if ((scannedChunkCache1 =
            new ScannedChunkCache1_14(chunkCoordIntPair.MC_FIELDqD, chunkCoordIntPair.MC_FIELDrD))
        .isActive()) {
      return scannedChunkCache1;
    } else {
      MobEntityFilter mobEntityFilter = new MobEntityFilter();
      AbstractObjectMap abstractObjectMap2 = new AbstractObjectMap();
      int intValue2 = blockESP != null && blockESP.depthMode.getInt() == 1 ? 1 : 0;

      for (int index2 = chunkCoordIntPair.MC_METHODTE();
          index2 <= chunkCoordIntPair.MC_METHODXE();
          index2++) {
        for (int index3 = chunkCoordIntPair.MC_METHODUE();
            index3 <= chunkCoordIntPair.MC_METHODWE();
            index3++) {
          for (int index4 = 0; index4 < 256; index4++) {
            MC_CLASSJA blockState;
            MC_CLASSOA block;
            if ((block =
                        (blockState =
                                chunk.MC_METHODVE(mobEntityFilter.append(index2, index4, index3)))
                            .MC_METHODIA())
                    .MC_METHODNE()
                != MC_CLASS1B.MC_FIELDoD) {
              int metaFromState = block.MC_METHODLE(blockState);
              if (blockSelectionGroup.matchesObject(blockState.MC_METHODIA(), metaFromState)) {
                if (intValue == 0) {
                  scannedChunkCache1.createChunkBlockScanner(mobEntityFilter, blockState);
                } else {
                  abstractObjectMap2.update();
                  if (BlockESPAdapter1_8_9.matchesClientOptionsSnaps(
                      null,
                      mobEntityFilter,
                      null,
                      intValue,
                      null,
                      0,
                      null,
                      abstractObjectMap2,
                      null,
                      ((intValue2 != 0)),
                      null)) {
                    scannedChunkCache1.createChunkBlockScanner(
                        mobEntityFilter.append(index2, index4, index3), blockState);
                  }
                }
              }
            }
          }
        }
      }

      return scannedChunkCache1;
    }
  }

  public void update() {
    if (this.abstractObjectMap != null) {
      synchronized (this.abstractObjectMap) {
        ChunkBlockScanner.blockESP.setObject8(this.abstractObjectMap);
      }
    }
  }

  private ChunkBlockScanner createChunkBlockScanner(MC_CLASSFA blockPos, MC_CLASSJA iBlockState) {
    if (this.abstractObjectMap == null) {
      this.abstractObjectMap = new AbstractObjectMap(32);
    }

    long longValue =
        ChunkBlockScanner.createLong(
            blockPos.MC_METHODDA(), blockPos.MC_METHODEA(), blockPos.MC_METHODFA());
    int x = blockPos.MC_METHODDA();
    int z = blockPos.MC_METHODFA();
    int y = blockPos.MC_METHODEA();
    ChunkBlockScanner1_14 chunkBlockScanner = new ChunkBlockScanner1_14(x, y, z, iBlockState);
    this.abstractObjectMap.createObject(longValue, chunkBlockScanner);
    return chunkBlockScanner;
  }

  @Override
  public void execute() {
    synchronized (this.abstractObjectMap) {
      ChunkBlockScanner.blockESP.setObject9(this.abstractObjectMap);
      this.abstractObjectMap.update();
    }
  }

  @Override
  public int getInt() {
    if (this.abstractObjectMap == null) {
      return 0;
    } else {
      synchronized (this.abstractObjectMap) {
        return this.abstractObjectMap.getIndex();
      }
    }
  }
}

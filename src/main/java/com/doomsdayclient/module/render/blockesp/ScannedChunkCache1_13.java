package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionGroup;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlE;
import net.minecraft.obf.MC_CLASSmE;

public class ScannedChunkCache1_13 extends ScannedChunkCache {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private volatile Long2ObjectMap long2ObjectMap;

  public ScannedChunkCache1_13(int intValue, int intValue2) {
    super(intValue, intValue2);
  }

  public ChunkBlockScanner createChunkBlockScanner(int intValue, int intValue2, int intValue3) {
    if (this.long2ObjectMap == null) {
      return null;
    } else {
      long longValue = ChunkBlockScanner.createLong(intValue, intValue2, intValue3);
      synchronized (this.long2ObjectMap) {
        return (ChunkBlockScanner) this.long2ObjectMap.get(longValue);
      }
    }
  }

  @Override
  public boolean matchesInt(
      int intValue, int intValue2, int intValue3, Object value, boolean flag) {
    long longValue = ChunkBlockScanner.createLong(intValue, intValue2, intValue3);
    if (this.long2ObjectMap == null) {
      this.long2ObjectMap = new Long2ObjectOpenHashMap(32);
    }

    synchronized (this.long2ObjectMap) {
      ChunkBlockScanner1_13 chunkBlockScanner1_13 =
          (ChunkBlockScanner1_13) this.long2ObjectMap.get(longValue);
      if (flag) {
        if (chunkBlockScanner1_13 != null) {
          if (chunkBlockScanner1_13.getMcKA() == value) {
            return false;
          }

          ChunkBlockScanner.blockESP.findChunkBlockScanner(longValue);
        }

        ChunkBlockScanner1_13 chunkBlockScanner1_132 =
            new ChunkBlockScanner1_13(intValue, intValue2, intValue3, value);
        this.long2ObjectMap.put(longValue, chunkBlockScanner1_132);
        ChunkBlockScanner.blockESP.applyLong(longValue, chunkBlockScanner1_132);
      } else {
        this.long2ObjectMap.remove(longValue);
        ChunkBlockScanner.blockESP.findChunkBlockScanner(longValue);
      }

      return true;
    }
  }

  public void tick() {
    if (this.long2ObjectMap != null) {
      synchronized (this.long2ObjectMap) {
        Iterator iterator = this.long2ObjectMap.values().iterator();

        while (iterator.hasNext()) {
          ((ChunkBlockScanner) iterator.next()).update();
        }
      }
    }
  }

  @Override
  public boolean isActive() {
    if (mcAA.MC_FIELDAA == null) {
      return false;
    } else {
      int sum = mcAA.MC_FIELDEA.MC_FIELD7B + 1;
      MC_CLASSgA position;
      int intValue = (position = mcAA.MC_FIELDAA.MC_METHODuK()).MC_METHOD1A() >> 4;
      int intValue2 = position.MC_METHOD3A() >> 4;
      if (super.index > intValue + sum
          || super.index < intValue - sum
          || super.count > intValue2 + sum
          || super.count < intValue2 - sum) {
        return true;
      } else {
        return (!(mcAA.MC_FIELDjA.MC_METHODvK(intValue, intValue2, false)));
      }
    }
  }

  public static ScannedChunkCache1_13 createScannedChunkCache1(
      MC_CLASSlE iChunk,
      BlockSelectionGroup blockSelectionGroup,
      int intValue,
      com.doomsdayclient.module.render.BlockESP blockESP) {
    MC_CLASSmE pos = iChunk.MC_METHODwK();
    ScannedChunkCache1_13 scannedChunkCache1;
    if ((scannedChunkCache1 = new ScannedChunkCache1_13(pos.MC_FIELDMI, pos.MC_FIELDNI))
        .isActive()) {
      return scannedChunkCache1;
    } else {
      MC_CLASShB mutableBlockPos = new MC_CLASShB();
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      int intValue2 = blockESP != null && blockESP.depthMode.getInt() == 1 ? 1 : 0;

      for (int index2 = pos.MC_METHODxK(); index2 <= pos.MC_METHOD2K(); index2++) {
        for (int index3 = pos.MC_METHODyK(); index3 <= pos.MC_METHOD1K(); index3++) {
          for (int index4 = 0; index4 < 256; index4++) {
            MC_CLASSkA blockState;
            if (!(blockState =
                        iChunk.MC_METHODzK(mutableBlockPos.MC_METHODSC(index2, index4, index3)))
                    .MC_METHODTK()
                && blockSelectionGroup.matchesObject(blockState.MC_METHODuB())) {
              if (intValue == 0) {
                scannedChunkCache1.createChunkBlockScanner(mutableBlockPos, blockState);
              } else {
                longOpenHashSet.clear();
                if (BlockESPAdapter1_13_1.matchesClientOptionsSnaps(
                    null,
                    mutableBlockPos,
                    null,
                    intValue,
                    null,
                    0,
                    null,
                    longOpenHashSet,
                    null,
                    ((intValue2 != 0)),
                    null)) {
                  scannedChunkCache1.createChunkBlockScanner(
                      mutableBlockPos.MC_METHODSC(index2, index4, index3), blockState);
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
    if (this.long2ObjectMap != null) {
      synchronized (this.long2ObjectMap) {
        ChunkBlockScanner.blockESP.setObject8(this.long2ObjectMap);
      }
    }
  }

  private ChunkBlockScanner createChunkBlockScanner(MC_CLASSgA blockPos, MC_CLASSkA iBlockState) {
    if (this.long2ObjectMap == null) {
      this.long2ObjectMap = new Long2ObjectOpenHashMap(32);
    }

    long longValue =
        ChunkBlockScanner.createLong(
            blockPos.MC_METHOD1A(), blockPos.MC_METHOD2A(), blockPos.MC_METHOD3A());
    int x = blockPos.MC_METHOD1A();
    int z = blockPos.MC_METHOD3A();
    int y = blockPos.MC_METHOD2A();
    ChunkBlockScanner1_13 chunkBlockScanner = new ChunkBlockScanner1_13(x, y, z, iBlockState);
    this.long2ObjectMap.put(longValue, chunkBlockScanner);
    return chunkBlockScanner;
  }

  @Override
  public void execute() {
    synchronized (this.long2ObjectMap) {
      ChunkBlockScanner.blockESP.setObject9(this.long2ObjectMap);
      this.long2ObjectMap.clear();
    }
  }

  @Override
  public int getInt() {
    if (this.long2ObjectMap == null) {
      return 0;
    } else {
      synchronized (this.long2ObjectMap) {
        return this.long2ObjectMap.size();
      }
    }
  }
}

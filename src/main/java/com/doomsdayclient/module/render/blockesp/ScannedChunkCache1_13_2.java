package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionGroup;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.util.math.MathHelper;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSlF;
import net.minecraft.obf.MC_CLASSmF;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnF;

public class ScannedChunkCache1_13_2 extends ScannedChunkCache {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public WorldStateAdapter worldStateAdapter;
  private volatile Long2ObjectMap long2ObjectMap;

  public ScannedChunkCache1_13_2(
      int intValue, int intValue2, WorldStateAdapter worldStateAdapter2) {
    super(intValue, intValue2);
    this.worldStateAdapter = worldStateAdapter2;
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
      ChunkBlockScanner1_13_2 chunkBlockScanner1_13_2 =
          (ChunkBlockScanner1_13_2) this.long2ObjectMap.get(longValue);
      if (flag) {
        if (chunkBlockScanner1_13_2 != null) {
          if (chunkBlockScanner1_13_2.getMcKA() == value) {
            return false;
          }

          ChunkBlockScanner.blockESP.findChunkBlockScanner(longValue);
        }

        ChunkBlockScanner1_13_2 chunkBlockScanner1_13_22 =
            new ChunkBlockScanner1_13_2(intValue, intValue2, intValue3, value);
        this.long2ObjectMap.put(longValue, chunkBlockScanner1_13_22);
        ChunkBlockScanner.blockESP.applyLong(longValue, chunkBlockScanner1_13_22);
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

  public int readInt() {
    return MathHelper.computeInt(
        mcAA.MC_FIELDAA.MC_FIELDBC,
        this.worldStateAdapter.memberAccessorBase66.readInt(mcAA.MC_FIELDFA.MC_FIELDqA));
  }

  @Override
  public boolean isActive() {
    if (mcAA.MC_FIELDFA == null) {
      return false;
    } else {
      int sum = this.readInt() + 1;
      int chunk = MC_CLASSnF.MC_METHODTN(mcAA.MC_FIELDFA.MC_METHODJB().MC_METHOD1A());
      int chunk2 = MC_CLASSnF.MC_METHODTN(mcAA.MC_FIELDFA.MC_METHODJB().MC_METHOD3A());
      return (!(super.index <= chunk + sum
          && super.index >= chunk - sum
          && super.count <= chunk2 + sum
          && super.count >= chunk2 - sum));
    }
  }

  public static ScannedChunkCache1_13_2 createScannedChunkCache1(
      MC_CLASSlF iChunk,
      BlockSelectionGroup blockSelectionGroup,
      WorldStateAdapter worldStateAdapter2,
      int intValue,
      BlockESPAdapter1_14 blockESPAdapter1_14) {
    MC_CLASSmF pos = iChunk.MC_METHODRN();
    ScannedChunkCache1_13_2 scannedChunkCache1 =
        new ScannedChunkCache1_13_2(pos.MC_FIELDLJ, pos.MC_FIELDMJ, worldStateAdapter2);
    MC_CLASSlB mutable = new MC_CLASSlB();
    int intValue2 =
        blockESPAdapter1_14 != null && blockESPAdapter1_14.depthMode.getInt() == 1 ? 1 : 0;
    LongOpenHashSet longOpenHashSet = new LongOpenHashSet();

    for (int index2 = pos.MC_METHODUN(); index2 <= pos.MC_METHODaN(); index2++) {
      for (int index3 = pos.MC_METHODVN(); index3 <= pos.MC_METHODZN(); index3++) {
        int count2 =
            blockESPAdapter1_14.createInt(
                iChunk, index2 - pos.MC_METHODUN(), index3 - pos.MC_METHODVN());

        for (int index4 = 0; index4 < count2; index4++) {
          MC_CLASSnA blockState;
          if (!(blockState = iChunk.MC_METHODYN(mutable.MC_METHODaC(index2, index4, index3)))
                  .MC_METHODzM()
              && blockSelectionGroup.matchesObject(blockState.MC_METHODuB())) {
            if (intValue == 0) {
              scannedChunkCache1.createChunkBlockScanner(mutable, blockState);
            } else {
              longOpenHashSet.clear();
              if (BlockESPAdapter1_14.matchesMclB(
                  mutable,
                  intValue,
                  0,
                  longOpenHashSet,
                  blockESPAdapter1_14.moduleManager.minecraftBridge,
                  ((intValue2 != 0)))) {
                scannedChunkCache1.createChunkBlockScanner(
                    mutable.MC_METHODaC(index2, index4, index3), blockState);
              }
            }
          }
        }
      }
    }

    return scannedChunkCache1;
  }

  public void update() {
    if (this.long2ObjectMap != null) {
      synchronized (this.long2ObjectMap) {
        ChunkBlockScanner.blockESP.setObject8(this.long2ObjectMap);
      }
    }
  }

  private ChunkBlockScanner createChunkBlockScanner(MC_CLASSkA blockPos, MC_CLASSnA blockState) {
    if (this.long2ObjectMap == null) {
      this.long2ObjectMap = new Long2ObjectOpenHashMap(32);
    }

    long longValue =
        ChunkBlockScanner.createLong(
            blockPos.MC_METHOD1A(), blockPos.MC_METHOD2A(), blockPos.MC_METHOD3A());
    int x = blockPos.MC_METHOD1A();
    int z = blockPos.MC_METHOD3A();
    int y = blockPos.MC_METHOD2A();
    ChunkBlockScanner1_13_2 chunkBlockScanner = new ChunkBlockScanner1_13_2(x, y, z, blockState);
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

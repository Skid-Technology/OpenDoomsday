package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionGroup;
import com.doomsdayclient.mc.target.PlayerEntityFilter;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSNE;
import net.minecraft.obf.MC_CLASSOE;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;

public class ScannedChunkCache1_8 extends ScannedChunkCache {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private volatile Long2ObjectMap long2ObjectMap;

  public ScannedChunkCache1_8(int intValue, int intValue2) {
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
      ChunkBlockScanner1_8 chunkBlockScanner1_8 =
          (ChunkBlockScanner1_8) this.long2ObjectMap.get(longValue);
      if (flag) {
        if (chunkBlockScanner1_8 != null) {
          if (chunkBlockScanner1_8.getMcKA() == value) {
            return false;
          }

          ChunkBlockScanner.blockESP.findChunkBlockScanner(longValue);
        }

        ChunkBlockScanner1_8 chunkBlockScanner1_82 =
            new ChunkBlockScanner1_8(intValue, intValue2, intValue3, value);
        this.long2ObjectMap.put(longValue, chunkBlockScanner1_82);
        ChunkBlockScanner.blockESP.applyLong(longValue, chunkBlockScanner1_82);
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
    if (mcAA.MC_FIELDDA == null) {
      return false;
    } else {
      int sum = mcAA.MC_FIELDAA.MC_FIELDVB + 2;
      MC_CLASSoA position;
      int intValue = (position = mcAA.MC_FIELDDA.MC_METHOD0J()).MC_METHOD6A() >> 4;
      int intValue2 = position.MC_METHOD8A() >> 4;
      return (!(super.index <= intValue + sum
              && super.index >= intValue - sum
              && super.count <= intValue2 + sum
              && super.count >= intValue2 - sum)
          || (mcAA.MC_FIELDlA.MC_METHOD$J().MC_METHOD_J(intValue, intValue2).MC_METHODAK()));
    }
  }

  public static ScannedChunkCache1_8 createScannedChunkCache1(
      MC_CLASSNE chunk,
      BlockSelectionGroup blockSelectionGroup,
      int intValue,
      com.doomsdayclient.module.render.BlockESP blockESP) {
    MC_CLASSOE pos = chunk.MC_METHODBK();
    ScannedChunkCache1_8 scannedChunkCache1;
    if ((scannedChunkCache1 = new ScannedChunkCache1_8(pos.MC_FIELDzH, pos.MC_FIELD1H))
        .isActive()) {
      return scannedChunkCache1;
    } else {
      PlayerEntityFilter playerEntityFilter = new PlayerEntityFilter();
      MC_CLASSqA defaultState = MC_CLASSDB.MC_FIELD2B.MC_METHOD1C();
      int intValue2 = blockESP != null && blockESP.depthMode.getInt() == 1 ? 1 : 0;
      Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();

      for (int index2 = pos.MC_METHODCK(); index2 <= pos.MC_METHODGK(); index2++) {
        for (int index3 = pos.MC_METHODDK(); index3 <= pos.MC_METHODFK(); index3++) {
          for (int index4 = 0; index4 < 256; index4++) {
            MC_CLASSqA blockState;
            if ((blockState = chunk.MC_METHODEK(playerEntityFilter.append(index2, index4, index3)))
                != defaultState) {
              int metaFromState = blockState.MC_METHODkB().MC_METHODEG(blockState);
              if (blockSelectionGroup.matchesObject(blockState.MC_METHODkB(), metaFromState)) {
                if (intValue == 0) {
                  scannedChunkCache1.createChunkBlockScanner(playerEntityFilter, blockState);
                } else {
                  long2ObjectOpenHashMap.clear();
                  if (BlockESPAdapter1_9.matchesClientOptionsSnaps(
                      null,
                      playerEntityFilter,
                      null,
                      intValue,
                      null,
                      0,
                      null,
                      long2ObjectOpenHashMap,
                      null,
                      ((intValue2 != 0)),
                      null)) {
                    scannedChunkCache1.createChunkBlockScanner(
                        playerEntityFilter.append(index2, index4, index3), blockState);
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
    if (this.long2ObjectMap != null) {
      synchronized (this.long2ObjectMap) {
        ChunkBlockScanner.blockESP.setObject8(this.long2ObjectMap);
      }
    }
  }

  private ChunkBlockScanner createChunkBlockScanner(MC_CLASSoA blockPos, MC_CLASSqA iBlockState) {
    if (this.long2ObjectMap == null) {
      this.long2ObjectMap = new Long2ObjectOpenHashMap(32);
    }

    long longValue =
        ChunkBlockScanner.createLong(
            blockPos.MC_METHOD6A(), blockPos.MC_METHOD7A(), blockPos.MC_METHOD8A());
    int x = blockPos.MC_METHOD6A();
    int z = blockPos.MC_METHOD8A();
    int y = blockPos.MC_METHOD7A();
    ChunkBlockScanner1_8 chunkBlockScanner = new ChunkBlockScanner1_8(x, y, z, iBlockState);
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

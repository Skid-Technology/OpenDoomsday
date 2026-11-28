package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.block.BlockSelectionGroup;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.util.math.MathHelper;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSFF;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSvB;

public class ScannedChunkCache1_17 extends ScannedChunkCache {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MinecraftGameBridge minecraftGameBridge;
  private volatile Long2ObjectMap long2ObjectMap;

  public ScannedChunkCache1_17(
      int intValue, int intValue2, MinecraftGameBridge minecraftGameBridge2) {
    super(intValue, intValue2);
    this.minecraftGameBridge = minecraftGameBridge2;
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
      ChunkBlockScanner1_17 chunkBlockScanner1_17 =
          (ChunkBlockScanner1_17) this.long2ObjectMap.get(longValue);
      if (flag) {
        if (chunkBlockScanner1_17 != null) {
          if (chunkBlockScanner1_17.getMcKA() == value) {
            return false;
          }

          ChunkBlockScanner.blockESP.findChunkBlockScanner(longValue);
        }

        ChunkBlockScanner1_17 chunkBlockScanner1_172 =
            new ChunkBlockScanner1_17(intValue, intValue2, intValue3, value);
        this.long2ObjectMap.put(longValue, chunkBlockScanner1_172);
        ChunkBlockScanner.blockESP.applyLong(longValue, chunkBlockScanner1_172);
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
        this.minecraftGameBridge.buildInt(), this.minecraftGameBridge.createInt());
  }

  @Override
  public boolean isActive() {
    if (mcAA.MC_FIELDWA == null) {
      return false;
    } else {
      int sum = this.readInt() + 1;
      int intValue = MC_CLASSJC.MC_METHODaI(mcAA.MC_FIELDWA.MC_METHODoE().MC_METHODlC());
      int intValue2 = MC_CLASSJC.MC_METHODaI(mcAA.MC_FIELDWA.MC_METHODoE().MC_METHODnC());
      return (!(super.index <= intValue + sum
          && super.index >= intValue - sum
          && super.count <= intValue2 + sum
          && super.count >= intValue2 - sum));
    }
  }

  public void applyObject(
      Object value, BlockESPAdapterHandler1_17 blockESPAdapterHandler1_17, int intValue) {
    BlockSelectionGroup blockSelectionGroup =
        blockESPAdapterHandler1_17.blocks.getBlockSelectionGroup();
    MC_CLASSvB chunk = mcAA.MC_FIELDiB.MC_METHODKI(super.index, super.count);
    MC_CLASSDF chunkPos = (MC_CLASSDF) blockESPAdapterHandler1_17.getObject(chunk);
    int count2 = 0;
    int maxBlockX = 0;
    int minBlockZ = 0;
    int count3 = 0;
    if (value == MC_CLASSaA.MC_FIELDBC) {
      maxBlockX = count2 = chunkPos.MC_METHODbI();
      minBlockZ = chunkPos.MC_METHODcI();
      count3 = chunkPos.MC_METHODdI();
    } else if (value == MC_CLASSaA.MC_FIELDAC) {
      maxBlockX = count2 = chunkPos.MC_METHODeI();
      minBlockZ = chunkPos.MC_METHODcI();
      count3 = chunkPos.MC_METHODdI();
    } else if (value == MC_CLASSaA.MC_FIELDDC) {
      count2 = chunkPos.MC_METHODbI();
      maxBlockX = chunkPos.MC_METHODeI();
      count3 = minBlockZ = chunkPos.MC_METHODcI();
    } else if (value == MC_CLASSaA.MC_FIELDCC) {
      count2 = chunkPos.MC_METHODbI();
      maxBlockX = chunkPos.MC_METHODeI();
      count3 = minBlockZ = chunkPos.MC_METHODdI();
    }

    MC_CLASSYD blockPosition = new MC_CLASSYD();

    for (LongOpenHashSet index2 = new LongOpenHashSet(); count2 <= maxBlockX; count2++) {
      for (int index3 = minBlockZ; index3 <= count3; index3++) {
        int count4 =
            ((MC_CLASSFF) blockESPAdapterHandler1_17.getObject2(chunk))
                .MC_METHODfI(count2 - chunkPos.MC_METHODbI(), index3 - chunkPos.MC_METHODcI());

        for (int index4 = mcAA.MC_FIELDiB == null ? -64 : mcAA.MC_FIELDiB.MC_METHOD1H();
            index4 < count4;
            index4++) {
          MC_CLASSKA blockState;
          if (!(blockState =
                      (MC_CLASSKA)
                          blockESPAdapterHandler1_17.createObject(
                              chunk, blockPosition.MC_METHOD6C(count2, index4, index3)))
                  .MC_METHODOI()
              && blockSelectionGroup.matchesObject(blockState.MC_METHODiC())) {
            if (intValue == 0) {
              this.createChunkBlockScanner(blockPosition, blockState);
            } else {
              index2.clear();
              int intValue2 = blockESPAdapterHandler1_17.depthMode.getInt() == 1 ? 1 : 0;
              if (BlockESPAdapterHandler1_17.matchesClientOptionsSnaps(
                  null,
                  blockPosition,
                  null,
                  intValue,
                  null,
                  0,
                  null,
                  index2,
                  null,
                  ((intValue2 != 0)),
                  null)) {
                this.createChunkBlockScanner(
                    blockPosition.MC_METHOD6C(count2, index4, index3), blockState);
              }
            }
          }
        }
      }
    }
  }

  public static ScannedChunkCache1_17 createScannedChunkCache1(
      Object value,
      BlockSelectionGroup blockSelectionGroup,
      MinecraftGameBridge minecraftGameBridge2,
      int intValue,
      BlockESPAdapterHandler1_17 blockESPAdapterHandler1_17) {
    MC_CLASSDF chunkPos = (MC_CLASSDF) blockESPAdapterHandler1_17.getObject(value);
    ScannedChunkCache1_17 scannedChunkCache1 =
        new ScannedChunkCache1_17(
            BlockPosAccess.parseInt(chunkPos),
            BlockPosAccess.createInt(chunkPos),
            minecraftGameBridge2);
    MC_CLASSYD mutableBlockPos = new MC_CLASSYD();
    LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
    LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
    MC_CLASSFF heightmap = (MC_CLASSFF) blockESPAdapterHandler1_17.getObject2(value);
    int intValue2;
    if ((intValue2 = mcAA.MC_FIELDiB == null ? -64 : mcAA.MC_FIELDiB.MC_METHOD1H()) < -2048) {
      intValue2 = -2048;
    }

    int minBlockX = chunkPos.MC_METHODbI();
    int minBlockZ = chunkPos.MC_METHODcI();
    int count2 = chunkPos.MC_METHODeI();
    int count3 = chunkPos.MC_METHODdI();

    for (int index2 = minBlockX; index2 <= count2; index2++) {
      for (int index3 = minBlockZ; index3 <= count3; index3++) {
        int count4;
        if ((count4 = heightmap.MC_METHODfI(index2 - minBlockX, index3 - minBlockZ)) < 0) {
          count4 = 320;
        } else if (count4 > 2048) {
          count4 = 2048;
        }

        for (int index4 = intValue2; index4 < count4; index4++) {
          MC_CLASSKA blockState;
          if (!(blockState =
                      (MC_CLASSKA)
                          blockESPAdapterHandler1_17.createObject(
                              value, mutableBlockPos.MC_METHOD6C(index2, index4, index3)))
                  .MC_METHODOI()
              && blockSelectionGroup.matchesObject(blockState.MC_METHODiC())) {
            if (intValue == 0) {
              scannedChunkCache1.computeChunkBlockScanner(mutableBlockPos, blockState);
            } else {
              longOpenHashSet.clear();
              longOpenHashSet2.clear();
              int intValue3 = blockESPAdapterHandler1_17.depthMode.getInt() == 1 ? 1 : 0;
              if (BlockESPAdapterHandler1_17.matchesClientOptionsSnaps(
                  null,
                  mutableBlockPos,
                  null,
                  intValue,
                  null,
                  0,
                  null,
                  longOpenHashSet,
                  null,
                  ((intValue3 != 0)),
                  null)) {
                scannedChunkCache1.computeChunkBlockScanner(
                    mutableBlockPos.MC_METHOD6C(index2, index4, index3), blockState);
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

  private ChunkBlockScanner createChunkBlockScanner(MC_CLASSMA blockPos, MC_CLASSKA blockState) {
    if (this.long2ObjectMap == null) {
      this.long2ObjectMap = new Long2ObjectOpenHashMap(32);
    }

    int x = blockPos.MC_METHODlC();
    int y = blockPos.MC_METHODmC();
    int z = blockPos.MC_METHODnC();
    long longValue = ChunkBlockScanner.createLong(x, y, z);
    ChunkBlockScanner1_17 chunkBlockScanner = null;
    synchronized (this.long2ObjectMap) {
      if (this.long2ObjectMap.get(longValue) == null) {
        chunkBlockScanner = new ChunkBlockScanner1_17(x, y, z, blockState);
        this.long2ObjectMap.put(longValue, chunkBlockScanner);
      }
    }

    if (chunkBlockScanner != null) {
      ChunkBlockScanner.blockESP.applyLong(longValue, chunkBlockScanner);
    }

    return chunkBlockScanner;
  }

  private ChunkBlockScanner computeChunkBlockScanner(MC_CLASSMA blockPos, MC_CLASSKA blockState) {
    if (this.long2ObjectMap == null) {
      this.long2ObjectMap = new Long2ObjectOpenHashMap(32);
    }

    long longValue =
        ChunkBlockScanner.createLong(
            blockPos.MC_METHODlC(), blockPos.MC_METHODmC(), blockPos.MC_METHODnC());
    int x = blockPos.MC_METHODlC();
    int z = blockPos.MC_METHODnC();
    int y = blockPos.MC_METHODmC();
    ChunkBlockScanner1_17 chunkBlockScanner = new ChunkBlockScanner1_17(x, y, z, blockState);
    this.long2ObjectMap.put(longValue, chunkBlockScanner);
    return chunkBlockScanner;
  }

  @Override
  public void execute() {
    if (this.long2ObjectMap != null) {
      synchronized (this.long2ObjectMap) {
        ChunkBlockScanner.blockESP.setObject9(this.long2ObjectMap);
        this.long2ObjectMap.clear();
      }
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

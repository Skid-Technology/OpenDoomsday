package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class BlockEspScanCoordinator {
  public final Object object;
  public final int index;
  public ChunkBlockScanner[] chunkBlockScanners;
  private final ArrayList<ChunkBlockScanner> arrayList;
  public double x = Double.POSITIVE_INFINITY;
  public double y = Double.POSITIVE_INFINITY;
  public double z = Double.POSITIVE_INFINITY;
  public double minX = Double.NEGATIVE_INFINITY;
  public double minY = Double.NEGATIVE_INFINITY;
  public double minZ = Double.NEGATIVE_INFINITY;
  public int count;

  public BlockEspScanCoordinator(Object object2, int intValue) {
    this.object = object2;
    this.arrayList = new ArrayList<>(intValue);
    this.index = 0;
  }

  public BlockEspScanCoordinator(Object object2, int intValue, int index2) {
    this.object = object2;
    this.arrayList = new ArrayList<>(intValue);
    this.index = index2;
  }

  public final double getDouble() {
    return this.x + (this.minX - this.x) / 2.0;
  }

  public final double readDouble() {
    return this.y + (this.minY - this.y) / 2.0;
  }

  public final double buildDouble() {
    return this.z + (this.minZ - this.z) / 2.0;
  }

  private void update() {
    ChunkBlockScanner[] chunkBlockScanners2;
    synchronized (this.arrayList) {
      chunkBlockScanners2 = this.arrayList.toArray(new ChunkBlockScanner[this.arrayList.size()]);
    }

    this.chunkBlockScanners = chunkBlockScanners2;
  }

  public final int getInt() {
    synchronized (this.arrayList) {
      return this.arrayList.size();
    }
  }

  public final void setChunkBlockScanner(ChunkBlockScanner chunkBlockScanner) {
    ChunkBlockScanner chunkBlockScanner2 = chunkBlockScanner;
    BlockEspScanCoordinator blockEspScanCoordinator = this;
    synchronized (this.arrayList) {
      blockEspScanCoordinator.arrayList.add(chunkBlockScanner2);
    }

    this.onChunkBlockScanner(chunkBlockScanner);
    chunkBlockScanner.blockEspScanCoordinator = this;
    this.update();
  }

  public final void applyChunkBlockScanner(ChunkBlockScanner chunkBlockScanner) {
    ChunkBlockScanner chunkBlockScanner2 = chunkBlockScanner;
    BlockEspScanCoordinator blockEspScanCoordinator = this;
    int intValue;
    synchronized (this.arrayList) {
      blockEspScanCoordinator.arrayList.remove(chunkBlockScanner2);
      intValue = blockEspScanCoordinator.arrayList.size() == 0 ? 1 : 0;
    }

    if (intValue != 0) {
      ChunkBlockScanner.blockESP.setBlockEspScanCoordi(chunkBlockScanner.blockEspScanCoordinator);
    } else {
      ChunkBlockScanner chunkBlockScanner3 = chunkBlockScanner;
      BlockEspScanCoordinator blockEspScanCoordinator2 = this;

      while (true) {
        HashSet<ChunkBlockScanner> entries;
        HashSet<ChunkBlockScanner> entries2;
        synchronized (blockEspScanCoordinator2.arrayList) {
          if (blockEspScanCoordinator2.arrayList.size() == 0) {
            break;
          }

          entries2 = new HashSet<>(6);

          for (int intValue2 : ChunkBlockScanner.INTS) {
            ChunkBlockScanner chunkBlockScanner4;
            if ((chunkBlockScanner3.length & intValue2) == intValue2
                && (chunkBlockScanner4 = chunkBlockScanner3.appendInt(intValue2)) != null) {
              entries2.add(chunkBlockScanner4);
            }
          }

          if (entries2.size() <= 1) {
            break;
          }

          ArrayDeque<ChunkBlockScanner> arrayDeque = new ArrayDeque<>();
          entries = new HashSet<>(blockEspScanCoordinator2.arrayList);
          arrayDeque.offer((ChunkBlockScanner) blockEspScanCoordinator2.arrayList.get(0));
          entries.remove(blockEspScanCoordinator2.arrayList.get(0));
          entries2.remove(blockEspScanCoordinator2.arrayList.get(0));

          while (!arrayDeque.isEmpty() && !entries2.isEmpty()) {
            ChunkBlockScanner chunkBlockScanner5 = (ChunkBlockScanner) arrayDeque.poll();

            for (int intValue3 : ChunkBlockScanner.INTS) {
              ChunkBlockScanner chunkBlockScanner6;
              if ((chunkBlockScanner5.length & intValue3) == intValue3
                  && (chunkBlockScanner6 = chunkBlockScanner5.appendInt(intValue3)) != null
                  && entries.contains(chunkBlockScanner6)) {
                arrayDeque.offer(chunkBlockScanner6);
                entries.remove(chunkBlockScanner6);
                entries2.remove(chunkBlockScanner6);
                if (entries2.isEmpty()) {
                  break;
                }
              }
            }
          }

          if (entries2.size() > 0) {
            blockEspScanCoordinator2.arrayList.removeIf(entries::contains);
            blockEspScanCoordinator2.refresh();
            blockEspScanCoordinator2.update();
          }
        }

        if (entries2.size() <= 0) {
          break;
        }

        BlockEspScanCoordinator blockEspScanCoordinator3 =
            ChunkBlockScanner.blockESP.createBlockEspScanCoordi(
                blockEspScanCoordinator2.object, entries.size(), blockEspScanCoordinator2.index);

        for (ChunkBlockScanner chunkBlockScanner7 : entries) {
          blockEspScanCoordinator3.arrayList.add(chunkBlockScanner7);
          blockEspScanCoordinator3.onChunkBlockScanner(chunkBlockScanner7);
          chunkBlockScanner7.blockEspScanCoordinator = blockEspScanCoordinator3;
        }

        blockEspScanCoordinator3.update();
        if (entries2.size() <= 1) {
          break;
        }

        chunkBlockScanner3.length = 0;
        Iterator<ChunkBlockScanner> iterator = entries2.iterator();

        while (iterator.hasNext()) {
          ChunkBlockScanner item;
          int intValue4;
          if ((intValue4 =
                  (item = (ChunkBlockScanner) iterator.next()).index - chunkBlockScanner3.index)
              == 1) {
            chunkBlockScanner3.length |= 8;
          } else if (intValue4 == -1) {
            chunkBlockScanner3.length |= 128;
          }

          int intValue5;
          if ((intValue5 = item.count - chunkBlockScanner3.count) == 1) {
            chunkBlockScanner3.length |= 512;
          } else if (intValue5 == -1) {
            chunkBlockScanner3.length |= 16384;
          }

          int intValue6;
          if ((intValue6 = item.size - chunkBlockScanner3.size) == 1) {
            chunkBlockScanner3.length |= 2;
          } else if (intValue6 == -1) {
            chunkBlockScanner3.length |= 32;
          }
        }

        blockEspScanCoordinator2 = blockEspScanCoordinator3;
      }
    }

    this.refresh();
    this.update();
  }

  private void refresh() {
    this.x = Double.POSITIVE_INFINITY;
    this.y = Double.POSITIVE_INFINITY;
    this.z = Double.POSITIVE_INFINITY;
    this.minX = Double.NEGATIVE_INFINITY;
    this.minY = Double.NEGATIVE_INFINITY;
    this.minZ = Double.NEGATIVE_INFINITY;
    synchronized (this.arrayList) {
      for (int arrayListIndex = 0; arrayListIndex < this.arrayList.size(); arrayListIndex++) {
        this.onChunkBlockScanner((ChunkBlockScanner) this.arrayList.get(arrayListIndex));
      }
    }
  }

  private void onChunkBlockScanner(ChunkBlockScanner chunkBlockScanner) {
    if (chunkBlockScanner != null) {
      chunkBlockScanner.setBlockEspScanCoordi(this);
      int intValue = (int) MathHelper.getDouble4(this.x);
      int intValue2 = (int) MathHelper.getDouble4(this.y);
      int intValue3 = (int) MathHelper.getDouble4(this.z);
      int intValue4 = (int) MathHelper.getDouble5(this.minX);
      int intValue5 = (int) MathHelper.getDouble5(this.minY);
      int intValue6 = (int) MathHelper.getDouble5(this.minZ);
      this.count = (intValue4 - intValue) * (intValue5 - intValue2) * (intValue6 - intValue3);
    }
  }

  public final void setBlockEspScanCoordi(BlockEspScanCoordinator blockEspScanCoordi) {
    synchronized (blockEspScanCoordi.arrayList) {
      synchronized (this.arrayList) {
        this.arrayList.ensureCapacity(this.arrayList.size() + blockEspScanCoordi.arrayList.size());

        for (ChunkBlockScanner chunkBlockScanner : blockEspScanCoordi.arrayList) {
          this.arrayList.add(chunkBlockScanner);
          this.onChunkBlockScanner(chunkBlockScanner);
          chunkBlockScanner.blockEspScanCoordinator = this;
        }
      }
    }

    this.update();
    ChunkBlockScanner.blockESP.setBlockEspScanCoordi(blockEspScanCoordi);
  }

  public final double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    float floatValue = (float) (this.x + (this.minX - this.x) / 2.0 - doubleValue);
    float floatValue2 = (float) (this.y + (this.minY - this.y) / 2.0 - doubleValue2);
    float floatValue3 = (float) (this.z + (this.minZ - this.z) / 2.0 - doubleValue3);
    return floatValue * floatValue + floatValue2 * floatValue2 + floatValue3 * floatValue3;
  }
}

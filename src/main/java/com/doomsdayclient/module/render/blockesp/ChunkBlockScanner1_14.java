package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.mc.target.MobEntityFilter;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.setting.ColorSetting;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSjA;

public class ChunkBlockScanner1_14 extends ChunkBlockScanner {
  private static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private final MC_CLASSJA mcJA;
  private static final int STATE = 0;
  private static final int FLAGS = 1;
  private static final int LIMIT = 2;
  private static final int STEP = 3;
  private static final int DEPTH = 4;
  private static final int LEVEL = 5;
  public MC_CLASSjA mcjA = new MC_CLASSjA(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

  public ChunkBlockScanner1_14(int intValue, int intValue2, int intValue3, Object mcJA2) {
    super(intValue, intValue2, intValue3);
    this.mcJA = (MC_CLASSJA) mcJA2;
  }

  @Override
  public Object getMcKA() {
    return this.mcJA;
  }

  private void execute() {
    BlockEspScanCoordinator blockEspScanCoordinator2 = null;

    for (int intValue : INTS) {
      ChunkBlockScanner chunkBlockScanner;
      if ((super.length & intValue) == intValue
          && (chunkBlockScanner = this.appendInt(intValue)) != null
          && chunkBlockScanner.blockEspScanCoordinator != null) {
        if (blockEspScanCoordinator2 == null) {
          blockEspScanCoordinator2 = chunkBlockScanner.blockEspScanCoordinator;
        } else if (blockEspScanCoordinator2 != chunkBlockScanner.blockEspScanCoordinator) {
          blockEspScanCoordinator2.setBlockEspScanCoordi(chunkBlockScanner.blockEspScanCoordinator);
        }
      }
    }

    if (blockEspScanCoordinator2 == null) {
      int metaFromState = this.mcJA.MC_METHODIA().MC_METHODLE(this.mcJA);
      blockEspScanCoordinator2 =
          blockESP.createBlockEspScanCoordi(this.mcJA.MC_METHODIA(), 6, metaFromState);
    }

    blockEspScanCoordinator2.setChunkBlockScanner(this);
  }

  @Override
  public void setObject(Object object) {
    super.enabled = false;
    MobEntityFilter mobEntityFilter;
    (mobEntityFilter = (MobEntityFilter) object).append(super.index, super.count, super.size);
    this.setMobEntityFilter(mobEntityFilter);
    if (super.blockEspScanCoordinator == null) {
      this.execute();
    }
  }

  private void setMobEntityFilter(MobEntityFilter mobEntityFilter) {
    int length2 = 0;
    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDJC, mobEntityFilter)) {
      length2 = 2;
    }

    if (this.matchesDouble(1.0, 0.0, 1.0, mobEntityFilter)) {
      length2 |= 4;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDGC, mobEntityFilter)) {
      length2 |= 8;
    }

    if (this.matchesDouble(1.0, 0.0, -1.0, mobEntityFilter)) {
      length2 |= 16;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDIC, mobEntityFilter)) {
      length2 |= 32;
    }

    if (this.matchesDouble(-1.0, 0.0, -1.0, mobEntityFilter)) {
      length2 |= 64;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDFC, mobEntityFilter)) {
      length2 |= 128;
    }

    if (this.matchesDouble(-1.0, 0.0, 1.0, mobEntityFilter)) {
      length2 |= 256;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDHC, mobEntityFilter)) {
      length2 |= 512;
    }

    if (this.matchesDouble(0.0, 1.0, 1.0, mobEntityFilter)) {
      length2 |= 1024;
    }

    if (this.matchesDouble(0.0, 1.0, -1.0, mobEntityFilter)) {
      length2 |= 2048;
    }

    if (this.matchesDouble(1.0, 1.0, 0.0, mobEntityFilter)) {
      length2 |= 4096;
    }

    if (this.matchesDouble(-1.0, 1.0, 0.0, mobEntityFilter)) {
      length2 |= 8192;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDbA, mobEntityFilter)) {
      length2 |= 16384;
    }

    if (this.matchesDouble(0.0, -1.0, 1.0, mobEntityFilter)) {
      length2 |= 32768;
    }

    if (this.matchesDouble(0.0, -1.0, -1.0, mobEntityFilter)) {
      length2 |= 65536;
    }

    if (this.matchesDouble(1.0, -1.0, 0.0, mobEntityFilter)) {
      length2 |= 131072;
    }

    if (this.matchesDouble(-1.0, -1.0, 0.0, mobEntityFilter)) {
      length2 |= 262144;
    }

    super.length = length2;
  }

  private boolean matchesMcaA(MC_CLASSaA enumFacing, MobEntityFilter mobEntityFilter) {
    ChunkBlockScanner chunkBlockScanner;
    if ((chunkBlockScanner =
            blockESP.getChunkBlockScanner(
                createLong(
                    super.index + enumFacing.MC_METHODHE(),
                    super.count + enumFacing.MC_METHODIE(),
                    super.size + enumFacing.MC_METHODJE())))
        == null) {
      return false;
    } else {
      MC_CLASSJA mcKA;
      if ((mcKA = (MC_CLASSJA) chunkBlockScanner.getMcKA()).MC_METHODIA()
          != this.mcJA.MC_METHODIA()) {
        return false;
      } else {
        mobEntityFilter.append(super.index, super.count, super.size);
        MC_CLASSOA block;
        (block = this.mcJA.MC_METHODIA()).MC_METHODZA(mcAA.MC_FIELDEA, mobEntityFilter);
        float blockBoundsMinX = (float) block.MC_METHODfA();
        float blockBoundsMinY = (float) block.MC_METHODhA();
        float blockBoundsMinZ = (float) block.MC_METHODjA();
        float blockBoundsMaxX = (float) block.MC_METHODeA();
        float blockBoundsMaxY = (float) block.MC_METHODgA();
        float blockBoundsMaxZ = (float) block.MC_METHODiA();
        if (blockBoundsMinX == blockBoundsMaxX) {
          blockBoundsMinX = 0.0F;
          blockBoundsMaxX = 1.0F;
        }

        if (blockBoundsMinY == blockBoundsMaxY) {
          blockBoundsMinY = 0.0F;
          blockBoundsMaxY = 1.0F;
        }

        if (blockBoundsMinZ == blockBoundsMaxZ) {
          blockBoundsMinZ = 0.0F;
          blockBoundsMaxZ = 1.0F;
        }

        mobEntityFilter.append(
            super.index + enumFacing.MC_METHODHE(),
            super.count + enumFacing.MC_METHODIE(),
            super.size + enumFacing.MC_METHODJE());
        MC_CLASSOA block2;
        (block2 = mcKA.MC_METHODIA()).MC_METHODZA(mcAA.MC_FIELDEA, mobEntityFilter);
        float blockBoundsMinX2 = (float) block2.MC_METHODfA();
        float blockBoundsMinY2 = (float) block2.MC_METHODhA();
        float blockBoundsMinZ2 = (float) block2.MC_METHODjA();
        float blockBoundsMaxX2 = (float) block2.MC_METHODeA();
        float blockBoundsMaxY2 = (float) block2.MC_METHODgA();
        float blockBoundsMaxZ2 = (float) block2.MC_METHODiA();
        if (blockBoundsMinX2 == blockBoundsMaxX2) {
          blockBoundsMinX2 = 0.0F;
          blockBoundsMaxX2 = 1.0F;
        }

        if (blockBoundsMinY2 == blockBoundsMaxY2) {
          blockBoundsMinY2 = 0.0F;
          blockBoundsMaxY2 = 1.0F;
        }

        if (blockBoundsMinZ2 == blockBoundsMaxZ2) {
          blockBoundsMinZ2 = 0.0F;
          blockBoundsMaxZ2 = 1.0F;
        }

        switch (enumFacing.ordinal()) {
          case 0:
            if (blockBoundsMinY == 0.0F && blockBoundsMaxY2 == 1.0F) {
              return true;
            }
            break;
          case 1:
            if (blockBoundsMaxY == 1.0F && blockBoundsMinY2 == 0.0F) {
              return true;
            }
            break;
          case 2:
            if (blockBoundsMinZ == 0.0F && blockBoundsMaxZ2 == 1.0F) {
              return true;
            }
            break;
          case 3:
            if (blockBoundsMaxZ == 1.0F && blockBoundsMinZ2 == 0.0F) {
              return true;
            }
            break;
          case 4:
            if (blockBoundsMinX == 0.0F && blockBoundsMaxX2 == 1.0F) {
              return true;
            }
            break;
          case 5:
            if (blockBoundsMaxX == 1.0F && blockBoundsMinX2 == 0.0F) {
              return true;
            }
        }

        return false;
      }
    }
  }

  private boolean matchesDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      MobEntityFilter mobEntityFilter) {
    mobEntityFilter.append(
        MC_CLASSUB.MC_METHODcC(super.index + doubleValue),
        MC_CLASSUB.MC_METHODcC(super.count + doubleValue2),
        MC_CLASSUB.MC_METHODcC(super.size + doubleValue3));
    return (this.mcJA.MC_METHODIA() == mcAA.MC_FIELDEA.MC_METHODGA(mobEntityFilter).MC_METHODIA());
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper, Object blockPosition2, double doubleValue, double doubleValue2) {
    MC_CLASSFA blockPosition = (MC_CLASSFA) blockPosition2;
    MC_CLASSOA block;
    (block = this.mcJA.MC_METHODIA()).MC_METHODZA(mcAA.MC_FIELDEA, blockPosition);
    float blockBoundsMinX = (float) block.MC_METHODfA();
    float blockBoundsMinY = (float) block.MC_METHODhA();
    float blockBoundsMinZ = (float) block.MC_METHODjA();
    float blockBoundsMaxX = (float) block.MC_METHODeA();
    float blockBoundsMaxY = (float) block.MC_METHODgA();
    float blockBoundsMaxZ = (float) block.MC_METHODiA();
    if (blockBoundsMinX == blockBoundsMaxX) {
      blockBoundsMinX = 0.0F;
      blockBoundsMaxX = 1.0F;
    }

    if (blockBoundsMinY == blockBoundsMaxY) {
      blockBoundsMinY = 0.0F;
      blockBoundsMaxY = 1.0F;
    }

    if (blockBoundsMinZ == blockBoundsMaxZ) {
      blockBoundsMinZ = 0.0F;
      blockBoundsMaxZ = 1.0F;
    }

    float floatValue = (float) (super.index + blockBoundsMinX - doubleValue);
    blockBoundsMinY = super.count + blockBoundsMinY;
    blockBoundsMinZ = (float) (super.size + blockBoundsMinZ - doubleValue2);
    float floatValue2 = (float) (super.index + blockBoundsMaxX - doubleValue);
    float sum = super.count + blockBoundsMaxY;
    float floatValue3 = (float) (super.size + blockBoundsMaxZ - doubleValue2);
    BlockSelectionEntry blockSelectionEntr;
    if ((blockSelectionEntr =
            blockESP
                .blocks
                .getBlockSelectionGroup()
                .createBlockSelectionEntr(
                    this.mcJA.MC_METHODIA(), super.blockEspScanCoordinator.index))
        != null) {
      ColorSetting bindActionMapping = blockSelectionEntr.getBindActionMapping();
      ColorSetting bindActionMapping2 = blockSelectionEntr.getBindActionMapping2();
      if (super.length == 0) {
        if (bindActionMapping.x > 0.019607844F) {
          renderHelper.updateFloat(
              floatValue,
              blockBoundsMinY,
              blockBoundsMinZ,
              floatValue2,
              sum,
              floatValue3,
              bindActionMapping);
        }

        if (bindActionMapping2.x > 0.019607844F) {
          renderHelper.writeFloat(
              floatValue,
              blockBoundsMinY,
              blockBoundsMinZ,
              floatValue2,
              sum,
              floatValue3,
              bindActionMapping2);
          return;
        }
      } else {
        if (bindActionMapping.x > 0.019607844F) {
          if ((super.length & 128) != 128 && (super.length & 32) != 32
              || (super.length & 128) == 128
                  && (super.length & 32) == 32
                  && (super.length & 64) != 64) {
            renderHelper.applyFloat(
                floatValue,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue,
                sum,
                blockBoundsMinZ,
                bindActionMapping);
          }

          if ((super.length & 128) != 128 && (super.length & 2) != 2
              || (super.length & 128) == 128
                  && (super.length & 2) == 2
                  && (super.length & 256) != 256) {
            renderHelper.applyFloat(
                floatValue,
                blockBoundsMinY,
                floatValue3,
                floatValue,
                sum,
                floatValue3,
                bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 32) != 32
              || (super.length & 8) == 8
                  && (super.length & 32) == 32
                  && (super.length & 16) != 16) {
            renderHelper.applyFloat(
                floatValue2,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue2,
                sum,
                blockBoundsMinZ,
                bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 2) != 2
              || (super.length & 8) == 8 && (super.length & 2) == 2 && (super.length & 4) != 4) {
            renderHelper.applyFloat(
                floatValue2,
                blockBoundsMinY,
                floatValue3,
                floatValue2,
                sum,
                floatValue3,
                bindActionMapping);
          }

          if ((super.length & 32) != 32 && (super.length & 16384) != 16384
              || (super.length & 32) != 32 && (super.length & 65536) == 65536) {
            renderHelper.applyFloat(
                floatValue,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue2,
                blockBoundsMinY,
                blockBoundsMinZ,
                bindActionMapping);
          }

          if ((super.length & 2) != 2 && (super.length & 16384) != 16384
              || (super.length & 2) != 2 && (super.length & 32768) == 32768) {
            renderHelper.applyFloat(
                floatValue,
                blockBoundsMinY,
                floatValue3,
                floatValue2,
                blockBoundsMinY,
                floatValue3,
                bindActionMapping);
          }

          if ((super.length & 32) != 32 && (super.length & 512) != 512
              || (super.length & 32) != 32 && (super.length & 2048) == 2048) {
            renderHelper.applyFloat(
                floatValue,
                sum,
                blockBoundsMinZ,
                floatValue2,
                sum,
                blockBoundsMinZ,
                bindActionMapping);
          }

          if ((super.length & 2) != 2 && (super.length & 512) != 512
              || (super.length & 2) != 2 && (super.length & 1024) == 1024) {
            renderHelper.applyFloat(
                floatValue, sum, floatValue3, floatValue2, sum, floatValue3, bindActionMapping);
          }

          if ((super.length & 128) != 128 && (super.length & 16384) != 16384
              || (super.length & 128) != 128 && (super.length & 262144) == 262144) {
            renderHelper.applyFloat(
                floatValue,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue,
                blockBoundsMinY,
                floatValue3,
                bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 16384) != 16384
              || (super.length & 8) != 8 && (super.length & 131072) == 131072) {
            renderHelper.applyFloat(
                floatValue2,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue2,
                blockBoundsMinY,
                floatValue3,
                bindActionMapping);
          }

          if ((super.length & 128) != 128 && (super.length & 512) != 512
              || (super.length & 128) != 128 && (super.length & 8192) == 8192) {
            renderHelper.applyFloat(
                floatValue, sum, blockBoundsMinZ, floatValue, sum, floatValue3, bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 512) != 512
              || (super.length & 8) != 8 && (super.length & 4096) == 4096) {
            renderHelper.applyFloat(
                floatValue2,
                sum,
                blockBoundsMinZ,
                floatValue2,
                sum,
                floatValue3,
                bindActionMapping);
          }
        }

        if (bindActionMapping2.x > 0.019607844F) {
          if ((super.length & 512) != 512) {
            renderHelper.applyFloat(
                floatValue, sum, blockBoundsMinZ, floatValue2, floatValue3, bindActionMapping2);
          }

          if ((super.length & 16384) != 16384) {
            renderHelper.updateFloat(
                floatValue,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue2,
                floatValue3,
                bindActionMapping2);
          }

          if ((super.length & 2) != 2) {
            renderHelper.dispatch(
                floatValue,
                blockBoundsMinY,
                floatValue3,
                floatValue2,
                sum,
                floatValue3,
                bindActionMapping2);
          }

          if ((super.length & 32) != 32) {
            renderHelper.processFloat(
                floatValue,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue2,
                sum,
                blockBoundsMinZ,
                bindActionMapping2);
          }

          if ((super.length & 8) != 8) {
            renderHelper.processFloat(
                floatValue2,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue2,
                sum,
                floatValue3,
                bindActionMapping2);
          }

          if ((super.length & 128) != 128) {
            renderHelper.dispatch(
                floatValue,
                blockBoundsMinY,
                blockBoundsMinZ,
                floatValue,
                sum,
                floatValue3,
                bindActionMapping2);
          }
        }
      }
    }
  }

  @Override
  public void setBlockEspScanCoordi(BlockEspScanCoordinator blockEspScanCoordi) {
    MC_CLASSFA blockPos = new MC_CLASSFA(super.index, super.count, super.size);
    MC_CLASSOA block;
    (block = this.mcJA.MC_METHODIA()).MC_METHODZA(mcAA.MC_FIELDEA, blockPos);
    float blockBoundsMinX = (float) block.MC_METHODfA();
    float y = (float) block.MC_METHODhA();
    float z = (float) block.MC_METHODjA();
    float minX = (float) block.MC_METHODeA();
    float minY = (float) block.MC_METHODgA();
    float blockBoundsMaxZ = (float) block.MC_METHODiA();
    if (blockBoundsMinX == minX) {
      blockBoundsMinX = 0.0F;
      minX = 1.0F;
    }

    if (y == minY) {
      y = 0.0F;
      minY = 1.0F;
    }

    if (z == blockBoundsMaxZ) {
      z = 0.0F;
      blockBoundsMaxZ = 1.0F;
    }

    float x = blockBoundsMinX + super.index;
    minX += super.index;
    y += super.count;
    minY += super.count;
    z += super.size;
    float minZ = blockBoundsMaxZ + super.size;
    if (x < blockEspScanCoordi.x) {
      blockEspScanCoordi.x = x;
    }

    if (y < blockEspScanCoordi.y) {
      blockEspScanCoordi.y = y;
    }

    if (z < blockEspScanCoordi.z) {
      blockEspScanCoordi.z = z;
    }

    if (minX > blockEspScanCoordi.minX) {
      blockEspScanCoordi.minX = minX;
    }

    if (minY > blockEspScanCoordi.minY) {
      blockEspScanCoordi.minY = minY;
    }

    if (minZ > blockEspScanCoordi.minZ) {
      blockEspScanCoordi.minZ = minZ;
    }
  }
}

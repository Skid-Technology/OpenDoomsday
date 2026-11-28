package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.mc.target.PlayerEntityFilter;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.setting.ColorSetting;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;

public class ChunkBlockScanner1_8 extends ChunkBlockScanner {
  private static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private final MC_CLASSqA mcqA;
  private static final int STATE = 0;
  private static final int FLAGS = 1;
  private static final int LIMIT = 2;
  private static final int STEP = 3;
  private static final int DEPTH = 4;
  private static final int LEVEL = 5;
  public MC_CLASSWA mcWA = new MC_CLASSWA(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

  public ChunkBlockScanner1_8(int intValue, int intValue2, int intValue3, Object mcqA2) {
    super(intValue, intValue2, intValue3);
    this.mcqA = (MC_CLASSqA) mcqA2;
  }

  @Override
  public Object getMcKA() {
    return this.mcqA;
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
      int metaFromState = this.mcqA.MC_METHODkB().MC_METHODEG(this.mcqA);
      blockEspScanCoordinator2 =
          blockESP.createBlockEspScanCoordi(this.mcqA.MC_METHODkB(), 6, metaFromState);
    }

    blockEspScanCoordinator2.setChunkBlockScanner(this);
  }

  @Override
  public void setObject(Object object) {
    super.enabled = false;
    PlayerEntityFilter playerEntityFilter;
    (playerEntityFilter = (PlayerEntityFilter) object).append(super.index, super.count, super.size);
    this.setPlayerEntityFilter(playerEntityFilter);
    if (super.blockEspScanCoordinator == null) {
      this.execute();
    }
  }

  private void setPlayerEntityFilter(PlayerEntityFilter playerEntityFilter) {
    int length2 = 0;
    if (this.matchesMc_A(MC_CLASS_A.MC_FIELDaC, playerEntityFilter)) {
      length2 = 2;
    }

    if (this.matchesDouble(1.0, 0.0, 1.0, playerEntityFilter)) {
      length2 |= 4;
    }

    if (this.matchesMc_A(MC_CLASS_A.MC_FIELDcC, playerEntityFilter)) {
      length2 |= 8;
    }

    if (this.matchesDouble(1.0, 0.0, -1.0, playerEntityFilter)) {
      length2 |= 16;
    }

    if (this.matchesMc_A(MC_CLASS_A.MC_FIELDZC, playerEntityFilter)) {
      length2 |= 32;
    }

    if (this.matchesDouble(-1.0, 0.0, -1.0, playerEntityFilter)) {
      length2 |= 64;
    }

    if (this.matchesMc_A(MC_CLASS_A.MC_FIELDbC, playerEntityFilter)) {
      length2 |= 128;
    }

    if (this.matchesDouble(-1.0, 0.0, 1.0, playerEntityFilter)) {
      length2 |= 256;
    }

    if (this.matchesMc_A(MC_CLASS_A.MC_FIELDYC, playerEntityFilter)) {
      length2 |= 512;
    }

    if (this.matchesDouble(0.0, 1.0, 1.0, playerEntityFilter)) {
      length2 |= 1024;
    }

    if (this.matchesDouble(0.0, 1.0, -1.0, playerEntityFilter)) {
      length2 |= 2048;
    }

    if (this.matchesDouble(1.0, 1.0, 0.0, playerEntityFilter)) {
      length2 |= 4096;
    }

    if (this.matchesDouble(-1.0, 1.0, 0.0, playerEntityFilter)) {
      length2 |= 8192;
    }

    if (this.matchesMc_A(MC_CLASS_A.MC_FIELDdC, playerEntityFilter)) {
      length2 |= 16384;
    }

    if (this.matchesDouble(0.0, -1.0, 1.0, playerEntityFilter)) {
      length2 |= 32768;
    }

    if (this.matchesDouble(0.0, -1.0, -1.0, playerEntityFilter)) {
      length2 |= 65536;
    }

    if (this.matchesDouble(1.0, -1.0, 0.0, playerEntityFilter)) {
      length2 |= 131072;
    }

    if (this.matchesDouble(-1.0, -1.0, 0.0, playerEntityFilter)) {
      length2 |= 262144;
    }

    super.length = length2;
  }

  private boolean matchesMc_A(MC_CLASS_A enumFacing, PlayerEntityFilter playerEntityFilter) {
    ChunkBlockScanner chunkBlockScanner;
    if ((chunkBlockScanner =
            blockESP.getChunkBlockScanner(
                createLong(
                    super.index + enumFacing.MC_METHOD6J(),
                    super.count + enumFacing.MC_METHOD7J(),
                    super.size + enumFacing.MC_METHOD8J())))
        == null) {
      return false;
    } else {
      MC_CLASSqA mcKA;
      if ((mcKA = (MC_CLASSqA) chunkBlockScanner.getMcKA()).MC_METHODkB()
          != this.mcqA.MC_METHODkB()) {
        return false;
      } else {
        playerEntityFilter.append(super.index, super.count, super.size);
        MC_CLASSWA mcWA2 = this.mcqA.MC_METHOD9C(mcAA.MC_FIELDlA, playerEntityFilter);
        playerEntityFilter.append(
            super.index + enumFacing.MC_METHOD6J(),
            super.count + enumFacing.MC_METHOD7J(),
            super.size + enumFacing.MC_METHOD8J());
        MC_CLASSWA mcWA3 = mcKA.MC_METHOD9C(mcAA.MC_FIELDlA, playerEntityFilter);
        if (mcWA2 == null) {
          mcWA2 = this.mcWA;
        }

        if (mcWA3 == null) {
          mcWA3 = this.mcWA;
        }

        switch (enumFacing.ordinal()) {
          case 0:
            if (mcWA2.MC_FIELDlB == 0.0 && mcWA3.MC_FIELDkB == 1.0) {
              return true;
            }
            break;
          case 1:
            if (mcWA2.MC_FIELDkB == 1.0 && mcWA3.MC_FIELDlB == 0.0) {
              return true;
            }
            break;
          case 2:
            if (mcWA2.MC_FIELDjB == 0.0 && mcWA3.MC_FIELDiB == 1.0) {
              return true;
            }
            break;
          case 3:
            if (mcWA2.MC_FIELDiB == 1.0 && mcWA3.MC_FIELDjB == 0.0) {
              return true;
            }
            break;
          case 4:
            if (mcWA2.MC_FIELDhB == 0.0 && mcWA3.MC_FIELDgB == 1.0) {
              return true;
            }
            break;
          case 5:
            if (mcWA2.MC_FIELDgB == 1.0 && mcWA3.MC_FIELDhB == 0.0) {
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
      PlayerEntityFilter playerEntityFilter) {
    playerEntityFilter.append(
        MC_CLASSRA.MC_METHODGC(super.index + doubleValue),
        MC_CLASSRA.MC_METHODGC(super.count + doubleValue2),
        MC_CLASSRA.MC_METHODGC(super.size + doubleValue3));
    return (this.mcqA.MC_METHODkB()
        == mcAA.MC_FIELDlA.MC_METHOD9A(playerEntityFilter).MC_METHODkB());
  }

  private static boolean matchesMcWA(MC_CLASSWA axisAlignedBB) {
    return (axisAlignedBB.MC_FIELDhB == 0.0
        && axisAlignedBB.MC_FIELDlB == 0.0
        && axisAlignedBB.MC_FIELDjB == 0.0
        && axisAlignedBB.MC_FIELDgB == 1.0
        && axisAlignedBB.MC_FIELDkB == 1.0
        && axisAlignedBB.MC_FIELDiB == 1.0);
  }

  private static boolean supportsMcWA(MC_CLASSWA axisAlignedBB) {
    if (axisAlignedBB == null) {
      return true;
    } else {
      return (axisAlignedBB.MC_FIELDgB - axisAlignedBB.MC_FIELDhB <= 0.375
          && axisAlignedBB.MC_FIELDkB - axisAlignedBB.MC_FIELDlB <= 0.375
          && axisAlignedBB.MC_FIELDiB - axisAlignedBB.MC_FIELDjB <= 0.375);
    }
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper,
      Object playerEntityFilter,
      double doubleValue,
      double doubleValue2) {
    float floatValue = (float) (super.index - doubleValue);
    float count2 = super.count;
    float floatValue2 = (float) (super.size - doubleValue2);
    float floatValue3 = (float) (super.index + 1 - doubleValue);
    float sum = super.count + 1;
    float floatValue4 = (float) (super.size + 1 - doubleValue2);
    PlayerEntityFilter playerEntityFilter2;
    (playerEntityFilter2 = (PlayerEntityFilter) playerEntityFilter)
        .append(super.index, super.count, super.size);
    MC_CLASSWA boundingBox = this.mcqA.MC_METHOD9C(mcAA.MC_FIELDlA, playerEntityFilter2);
    if (supportsMcWA(boundingBox)) {
      boundingBox = this.mcWA;
    }

    if (!matchesMcWA(boundingBox)) {
      floatValue = (float) (super.index + boundingBox.MC_FIELDhB - doubleValue);
      count2 = (float) (super.count + boundingBox.MC_FIELDlB);
      floatValue2 = (float) (super.size + boundingBox.MC_FIELDjB - doubleValue2);
      floatValue3 = (float) (super.index + boundingBox.MC_FIELDgB - doubleValue);
      sum = (float) (super.count + boundingBox.MC_FIELDkB);
      floatValue4 = (float) (super.size + boundingBox.MC_FIELDiB - doubleValue2);
    }

    BlockSelectionEntry blockSelectionEntr;
    if ((blockSelectionEntr =
            blockESP
                .blocks
                .getBlockSelectionGroup()
                .createBlockSelectionEntr(
                    this.mcqA.MC_METHODkB(), super.blockEspScanCoordinator.index))
        != null) {
      ColorSetting bindActionMapping = blockSelectionEntr.getBindActionMapping();
      ColorSetting bindActionMapping2 = blockSelectionEntr.getBindActionMapping2();
      if (super.length == 0) {
        if (bindActionMapping.x > 0.019607844F) {
          renderHelper.updateFloat(
              floatValue, count2, floatValue2, floatValue3, sum, floatValue4, bindActionMapping);
        }

        if (bindActionMapping2.x > 0.019607844F) {
          renderHelper.writeFloat(
              floatValue, count2, floatValue2, floatValue3, sum, floatValue4, bindActionMapping2);
          return;
        }
      } else {
        if (bindActionMapping.x > 0.019607844F) {
          if ((super.length & 128) != 128 && (super.length & 32) != 32
              || (super.length & 128) == 128
                  && (super.length & 32) == 32
                  && (super.length & 64) != 64) {
            renderHelper.applyFloat(
                floatValue, count2, floatValue2, floatValue, sum, floatValue2, bindActionMapping);
          }

          if ((super.length & 128) != 128 && (super.length & 2) != 2
              || (super.length & 128) == 128
                  && (super.length & 2) == 2
                  && (super.length & 256) != 256) {
            renderHelper.applyFloat(
                floatValue, count2, floatValue4, floatValue, sum, floatValue4, bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 32) != 32
              || (super.length & 8) == 8
                  && (super.length & 32) == 32
                  && (super.length & 16) != 16) {
            renderHelper.applyFloat(
                floatValue3, count2, floatValue2, floatValue3, sum, floatValue2, bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 2) != 2
              || (super.length & 8) == 8 && (super.length & 2) == 2 && (super.length & 4) != 4) {
            renderHelper.applyFloat(
                floatValue3, count2, floatValue4, floatValue3, sum, floatValue4, bindActionMapping);
          }

          if ((super.length & 32) != 32 && (super.length & 16384) != 16384
              || (super.length & 32) != 32 && (super.length & 65536) == 65536) {
            renderHelper.applyFloat(
                floatValue,
                count2,
                floatValue2,
                floatValue3,
                count2,
                floatValue2,
                bindActionMapping);
          }

          if ((super.length & 2) != 2 && (super.length & 16384) != 16384
              || (super.length & 2) != 2 && (super.length & 32768) == 32768) {
            renderHelper.applyFloat(
                floatValue,
                count2,
                floatValue4,
                floatValue3,
                count2,
                floatValue4,
                bindActionMapping);
          }

          if ((super.length & 32) != 32 && (super.length & 512) != 512
              || (super.length & 32) != 32 && (super.length & 2048) == 2048) {
            renderHelper.applyFloat(
                floatValue, sum, floatValue2, floatValue3, sum, floatValue2, bindActionMapping);
          }

          if ((super.length & 2) != 2 && (super.length & 512) != 512
              || (super.length & 2) != 2 && (super.length & 1024) == 1024) {
            renderHelper.applyFloat(
                floatValue, sum, floatValue4, floatValue3, sum, floatValue4, bindActionMapping);
          }

          if ((super.length & 128) != 128 && (super.length & 16384) != 16384
              || (super.length & 128) != 128 && (super.length & 262144) == 262144) {
            renderHelper.applyFloat(
                floatValue,
                count2,
                floatValue2,
                floatValue,
                count2,
                floatValue4,
                bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 16384) != 16384
              || (super.length & 8) != 8 && (super.length & 131072) == 131072) {
            renderHelper.applyFloat(
                floatValue3,
                count2,
                floatValue2,
                floatValue3,
                count2,
                floatValue4,
                bindActionMapping);
          }

          if ((super.length & 128) != 128 && (super.length & 512) != 512
              || (super.length & 128) != 128 && (super.length & 8192) == 8192) {
            renderHelper.applyFloat(
                floatValue, sum, floatValue2, floatValue, sum, floatValue4, bindActionMapping);
          }

          if ((super.length & 8) != 8 && (super.length & 512) != 512
              || (super.length & 8) != 8 && (super.length & 4096) == 4096) {
            renderHelper.applyFloat(
                floatValue3, sum, floatValue2, floatValue3, sum, floatValue4, bindActionMapping);
          }
        }

        if (bindActionMapping2.x > 0.019607844F) {
          if ((super.length & 512) != 512) {
            renderHelper.applyFloat(
                floatValue, sum, floatValue2, floatValue3, floatValue4, bindActionMapping2);
          }

          if ((super.length & 16384) != 16384) {
            renderHelper.updateFloat(
                floatValue, count2, floatValue2, floatValue3, floatValue4, bindActionMapping2);
          }

          if ((super.length & 2) != 2) {
            renderHelper.dispatch(
                floatValue, count2, floatValue4, floatValue3, sum, floatValue4, bindActionMapping2);
          }

          if ((super.length & 32) != 32) {
            renderHelper.processFloat(
                floatValue, count2, floatValue2, floatValue3, sum, floatValue2, bindActionMapping2);
          }

          if ((super.length & 8) != 8) {
            renderHelper.processFloat(
                floatValue3,
                count2,
                floatValue2,
                floatValue3,
                sum,
                floatValue4,
                bindActionMapping2);
          }

          if ((super.length & 128) != 128) {
            renderHelper.dispatch(
                floatValue, count2, floatValue2, floatValue, sum, floatValue4, bindActionMapping2);
          }
        }
      }
    }
  }

  @Override
  public void setBlockEspScanCoordi(BlockEspScanCoordinator blockEspScanCoordi) {
    MC_CLASSWA boundingBox;
    if (supportsMcWA(
        boundingBox =
            this.mcqA.MC_METHOD9C(
                mcAA.MC_FIELDlA, new MC_CLASSoA(super.index, super.count, super.size)))) {
      boundingBox = this.mcWA;
    }

    double x = super.index + boundingBox.MC_FIELDhB;
    double minX = super.index + boundingBox.MC_FIELDgB;
    double y = super.count + boundingBox.MC_FIELDlB;
    double minY = super.count + boundingBox.MC_FIELDkB;
    double z = super.size + boundingBox.MC_FIELDjB;
    double minZ = super.size + boundingBox.MC_FIELDiB;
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

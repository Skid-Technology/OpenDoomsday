package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.setting.ColorSetting;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSkE;

public class ChunkBlockScanner1_13 extends ChunkBlockScanner {
  private static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private final MC_CLASSkE mckE;
  private static final int STATE = 0;
  private static final int FLAGS = 1;
  private static final int LIMIT = 2;
  private static final int STEP = 3;
  private static final int DEPTH = 4;
  private static final int LEVEL = 5;

  public ChunkBlockScanner1_13(int intValue, int intValue2, int intValue3, Object mckE2) {
    super(intValue, intValue2, intValue3);
    this.mckE = (MC_CLASSkE) mckE2;
  }

  @Override
  public Object getMcKA() {
    return this.mckE;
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
      blockEspScanCoordinator2 = blockESP.createBlockEspScanCoordi(this.mckE.MC_METHODlK(), 6);
    }

    blockEspScanCoordinator2.setChunkBlockScanner(this);
  }

  @Override
  public void setObject(Object object) {
    super.enabled = false;
    MC_CLASShB mutableBlockPos;
    (mutableBlockPos = (MC_CLASShB) object).MC_METHODSC(super.index, super.count, super.size);
    this.setMchB(mutableBlockPos);
    if (super.blockEspScanCoordinator == null) {
      this.execute();
    }
  }

  private void setMchB(MC_CLASShB mchB) {
    int length2 = 0;
    if (this.matchesMcBB(MC_CLASSBB.MC_FIELDbC, mchB)) {
      length2 = 2;
    }

    if (this.matchesDouble(1.0, 0.0, 1.0, mchB)) {
      length2 |= 4;
    }

    if (this.matchesMcBB(MC_CLASSBB.MC_FIELDdC, mchB)) {
      length2 |= 8;
    }

    if (this.matchesDouble(1.0, 0.0, -1.0, mchB)) {
      length2 |= 16;
    }

    if (this.matchesMcBB(MC_CLASSBB.MC_FIELDaC, mchB)) {
      length2 |= 32;
    }

    if (this.matchesDouble(-1.0, 0.0, -1.0, mchB)) {
      length2 |= 64;
    }

    if (this.matchesMcBB(MC_CLASSBB.MC_FIELDcC, mchB)) {
      length2 |= 128;
    }

    if (this.matchesDouble(-1.0, 0.0, 1.0, mchB)) {
      length2 |= 256;
    }

    if (this.matchesMcBB(MC_CLASSBB.MC_FIELDZC, mchB)) {
      length2 |= 512;
    }

    if (this.matchesDouble(0.0, 1.0, 1.0, mchB)) {
      length2 |= 1024;
    }

    if (this.matchesDouble(0.0, 1.0, -1.0, mchB)) {
      length2 |= 2048;
    }

    if (this.matchesDouble(1.0, 1.0, 0.0, mchB)) {
      length2 |= 4096;
    }

    if (this.matchesDouble(-1.0, 1.0, 0.0, mchB)) {
      length2 |= 8192;
    }

    if (this.matchesMcBB(MC_CLASSBB.MC_FIELDeC, mchB)) {
      length2 |= 16384;
    }

    if (this.matchesDouble(0.0, -1.0, 1.0, mchB)) {
      length2 |= 32768;
    }

    if (this.matchesDouble(0.0, -1.0, -1.0, mchB)) {
      length2 |= 65536;
    }

    if (this.matchesDouble(1.0, -1.0, 0.0, mchB)) {
      length2 |= 131072;
    }

    if (this.matchesDouble(-1.0, -1.0, 0.0, mchB)) {
      length2 |= 262144;
    }

    super.length = length2;
  }

  private boolean matchesMcBB(MC_CLASSBB enumFacing, MC_CLASShB mutableBlockPos) {
    ChunkBlockScanner chunkBlockScanner;
    if ((chunkBlockScanner =
            blockESP.getChunkBlockScanner(
                createLong(
                    super.index + enumFacing.MC_METHODmK(),
                    super.count + enumFacing.MC_METHODnK(),
                    super.size + enumFacing.MC_METHODoK())))
        == null) {
      return false;
    } else {
      MC_CLASSkE mcKA;
      if ((mcKA = (MC_CLASSkE) chunkBlockScanner.getMcKA()).MC_METHODlK()
          != this.mckE.MC_METHODlK()) {
        return false;
      } else {
        MC_CLASSYA voxelShape = MC_CLASSEB.MC_METHODpK();
        mutableBlockPos.MC_METHODSC(super.index, super.count, super.size);
        MC_CLASSYA shape = this.mckE.MC_METHODqK(mcAA.MC_FIELDjA, mutableBlockPos);
        mutableBlockPos.MC_METHODSC(
            super.index + enumFacing.MC_METHODmK(),
            super.count + enumFacing.MC_METHODnK(),
            super.size + enumFacing.MC_METHODoK());
        MC_CLASSYA shape2 = mcKA.MC_METHODqK(mcAA.MC_FIELDjA, mutableBlockPos);
        if (shape.MC_METHODhC()) {
          shape = voxelShape;
        }

        if (shape2.MC_METHODhC()) {
          shape2 = voxelShape;
        }

        switch (enumFacing.ordinal()) {
          case 0:
            if (shape.MC_METHODHC(MC_CLASSaB.MC_FIELDrB) == 0.0
                && shape2.MC_METHODGC(MC_CLASSaB.MC_FIELDrB) == 1.0) {
              return true;
            }
            break;
          case 1:
            if (shape.MC_METHODGC(MC_CLASSaB.MC_FIELDrB) == 1.0
                && shape2.MC_METHODHC(MC_CLASSaB.MC_FIELDrB) == 0.0) {
              return true;
            }
            break;
          case 2:
            if (shape.MC_METHODHC(MC_CLASSaB.MC_FIELDtB) == 0.0
                && shape2.MC_METHODGC(MC_CLASSaB.MC_FIELDtB) == 1.0) {
              return true;
            }
            break;
          case 3:
            if (shape.MC_METHODGC(MC_CLASSaB.MC_FIELDtB) == 1.0
                && shape2.MC_METHODHC(MC_CLASSaB.MC_FIELDtB) == 0.0) {
              return true;
            }
            break;
          case 4:
            if (shape.MC_METHODHC(MC_CLASSaB.MC_FIELDsB) == 0.0
                && shape2.MC_METHODGC(MC_CLASSaB.MC_FIELDsB) == 1.0) {
              return true;
            }
            break;
          case 5:
            if (shape.MC_METHODGC(MC_CLASSaB.MC_FIELDsB) == 1.0
                && shape2.MC_METHODHC(MC_CLASSaB.MC_FIELDsB) == 0.0) {
              return true;
            }
        }

        return false;
      }
    }
  }

  private boolean matchesDouble(
      double doubleValue, double doubleValue2, double doubleValue3, MC_CLASShB mutableBlockPos) {
    mutableBlockPos.MC_METHODVK(
        super.index + doubleValue, super.count + doubleValue2, super.size + doubleValue3);
    return (this.mckE.MC_METHODlK() == mcAA.MC_FIELDjA.MC_METHOD4A(mutableBlockPos).MC_METHODuB());
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper, Object blockPosition2, double doubleValue, double doubleValue2) {
    MC_CLASShB blockPosition = (MC_CLASShB) blockPosition2;
    float floatValue = (float) (super.index - doubleValue);
    float count2 = super.count;
    float floatValue2 = (float) (super.size - doubleValue2);
    float floatValue3 = (float) (super.index + 1 - doubleValue);
    float sum = super.count + 1;
    float floatValue4 = (float) (super.size + 1 - doubleValue2);
    MC_CLASSYA shape;
    if ((shape =
                this.mckE.MC_METHODqK(
                    mcAA.MC_FIELDjA,
                    blockPosition.MC_METHODSC(super.index, super.count, super.size)))
            != MC_CLASSEB.MC_METHODpK()
        && !shape.MC_METHODhC()) {
      floatValue = (float) (super.index + shape.MC_METHODHC(MC_CLASSaB.MC_FIELDsB) - doubleValue);
      count2 = (float) (super.count + shape.MC_METHODHC(MC_CLASSaB.MC_FIELDrB));
      floatValue2 = (float) (super.size + shape.MC_METHODHC(MC_CLASSaB.MC_FIELDtB) - doubleValue2);
      floatValue3 = (float) (super.index + shape.MC_METHODGC(MC_CLASSaB.MC_FIELDsB) - doubleValue);
      sum = (float) (super.count + shape.MC_METHODGC(MC_CLASSaB.MC_FIELDrB));
      floatValue4 = (float) (super.size + shape.MC_METHODGC(MC_CLASSaB.MC_FIELDtB) - doubleValue2);
    }

    if (floatValue3 - floatValue <= 0.375
        && sum - count2 <= 0.375
        && floatValue4 - floatValue2 <= 0.375) {
      floatValue = (float) (super.index - doubleValue);
      count2 = super.count;
      floatValue2 = (float) (super.size - doubleValue2);
      floatValue3 = (float) (super.index + 1 - doubleValue);
      sum = super.count + 1;
      floatValue4 = (float) (super.size + 1 - doubleValue2);
    }

    BlockSelectionEntry blockSelectionEntr;
    if ((blockSelectionEntr =
            blockESP
                .blocks
                .getBlockSelectionGroup()
                .findBlockSelectionEntr(this.mckE.MC_METHODlK()))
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
    MC_CLASSYA shape =
        this.mckE.MC_METHODqK(
            mcAA.MC_FIELDjA, new MC_CLASSgA(super.index, super.count, super.size));
    double x = super.index + shape.MC_METHODHC(MC_CLASSaB.MC_FIELDsB);
    double minX = super.index + shape.MC_METHODGC(MC_CLASSaB.MC_FIELDsB);
    double y = super.count + shape.MC_METHODHC(MC_CLASSaB.MC_FIELDrB);
    double minY = super.count + shape.MC_METHODGC(MC_CLASSaB.MC_FIELDrB);
    double z = super.size + shape.MC_METHODHC(MC_CLASSaB.MC_FIELDtB);
    double minZ = super.size + shape.MC_METHODGC(MC_CLASSaB.MC_FIELDtB);
    if (minX - x <= 0.375 && minY - y <= 0.375 && minZ - z <= 0.375) {
      x = super.index;
      minX = super.index + 1;
      y = super.count;
      minY = super.count + 1;
      z = super.size;
      minZ = super.size + 1;
    }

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

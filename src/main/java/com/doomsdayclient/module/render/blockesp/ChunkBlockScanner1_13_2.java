package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.setting.ColorSetting;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSnA;

public class ChunkBlockScanner1_13_2 extends ChunkBlockScanner {
  private static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private final MC_CLASSnA mcnA;
  private static final int STATE = 0;
  private static final int FLAGS = 1;
  private static final int LIMIT = 2;
  private static final int STEP = 3;
  private static final int DEPTH = 4;
  private static final int LEVEL = 5;

  public ChunkBlockScanner1_13_2(int intValue, int intValue2, int intValue3, Object mcnA2) {
    super(intValue, intValue2, intValue3);
    this.mcnA = (MC_CLASSnA) mcnA2;
  }

  @Override
  public Object getMcKA() {
    return this.mcnA;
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
      blockEspScanCoordinator2 = blockESP.createBlockEspScanCoordi(this.mcnA.MC_METHODuB(), 6);
    }

    blockEspScanCoordinator2.setChunkBlockScanner(this);
  }

  @Override
  public void setObject(Object object) {
    super.enabled = false;
    MC_CLASSlB mutable;
    (mutable = (MC_CLASSlB) object).MC_METHODaC(super.index, super.count, super.size);
    this.setMclB(mutable);
    if (super.blockEspScanCoordinator == null) {
      this.execute();
    }
  }

  private void setMclB(MC_CLASSlB mclB) {
    int length2 = 0;
    if (this.matchesMcDB(MC_CLASSDB.MC_FIELDjC, mclB)) {
      length2 = 2;
    }

    if (this.matchesDouble(1.0, 0.0, 1.0, mclB)) {
      length2 |= 4;
    }

    if (this.matchesMcDB(MC_CLASSDB.MC_FIELDlC, mclB)) {
      length2 |= 8;
    }

    if (this.matchesDouble(1.0, 0.0, -1.0, mclB)) {
      length2 |= 16;
    }

    if (this.matchesMcDB(MC_CLASSDB.MC_FIELDiC, mclB)) {
      length2 |= 32;
    }

    if (this.matchesDouble(-1.0, 0.0, -1.0, mclB)) {
      length2 |= 64;
    }

    if (this.matchesMcDB(MC_CLASSDB.MC_FIELDkC, mclB)) {
      length2 |= 128;
    }

    if (this.matchesDouble(-1.0, 0.0, 1.0, mclB)) {
      length2 |= 256;
    }

    if (this.matchesMcDB(MC_CLASSDB.MC_FIELDhC, mclB)) {
      length2 |= 512;
    }

    if (this.matchesDouble(0.0, 1.0, 1.0, mclB)) {
      length2 |= 1024;
    }

    if (this.matchesDouble(0.0, 1.0, -1.0, mclB)) {
      length2 |= 2048;
    }

    if (this.matchesDouble(1.0, 1.0, 0.0, mclB)) {
      length2 |= 4096;
    }

    if (this.matchesDouble(-1.0, 1.0, 0.0, mclB)) {
      length2 |= 8192;
    }

    if (this.matchesMcDB(MC_CLASSDB.MC_FIELDmC, mclB)) {
      length2 |= 16384;
    }

    if (this.matchesDouble(0.0, -1.0, 1.0, mclB)) {
      length2 |= 32768;
    }

    if (this.matchesDouble(0.0, -1.0, -1.0, mclB)) {
      length2 |= 65536;
    }

    if (this.matchesDouble(1.0, -1.0, 0.0, mclB)) {
      length2 |= 131072;
    }

    if (this.matchesDouble(-1.0, -1.0, 0.0, mclB)) {
      length2 |= 262144;
    }

    super.length = length2;
  }

  private boolean matchesMcDB(MC_CLASSDB direction, MC_CLASSlB mutable) {
    ChunkBlockScanner chunkBlockScanner;
    if ((chunkBlockScanner =
            blockESP.getChunkBlockScanner(
                createLong(
                    super.index + direction.MC_METHODvL(),
                    super.count + direction.MC_METHODdN(),
                    super.size + direction.MC_METHODxL())))
        == null) {
      return false;
    } else {
      MC_CLASSnA mcKA;
      if ((mcKA = (MC_CLASSnA) chunkBlockScanner.getMcKA()).MC_METHODuB()
          != this.mcnA.MC_METHODuB()) {
        return false;
      } else {
        MC_CLASSYA voxelShape = MC_CLASSGB.MC_METHODlJ();
        mutable.MC_METHODaC(super.index, super.count, super.size);
        MC_CLASSYA shape = this.mcnA.MC_METHODTD(mcAA.MC_FIELDjA, mutable);
        mutable.MC_METHODaC(
            super.index + direction.MC_METHODvL(),
            super.count + direction.MC_METHODdN(),
            super.size + direction.MC_METHODxL());
        MC_CLASSYA shape2 = mcKA.MC_METHODTD(mcAA.MC_FIELDjA, mutable);
        if (shape.MC_METHODoC()) {
          shape = voxelShape;
        }

        if (shape2.MC_METHODoC()) {
          shape2 = voxelShape;
        }

        switch (direction.ordinal()) {
          case 0:
            if (shape.MC_METHODFC(MC_CLASSdB.MC_FIELDmB) == 0.0
                && shape2.MC_METHODEC(MC_CLASSdB.MC_FIELDmB) == 1.0) {
              return true;
            }
            break;
          case 1:
            if (shape.MC_METHODEC(MC_CLASSdB.MC_FIELDmB) == 1.0
                && shape2.MC_METHODFC(MC_CLASSdB.MC_FIELDmB) == 0.0) {
              return true;
            }
            break;
          case 2:
            if (shape.MC_METHODFC(MC_CLASSdB.MC_FIELDoB) == 0.0
                && shape2.MC_METHODEC(MC_CLASSdB.MC_FIELDoB) == 1.0) {
              return true;
            }
            break;
          case 3:
            if (shape.MC_METHODEC(MC_CLASSdB.MC_FIELDoB) == 1.0
                && shape2.MC_METHODFC(MC_CLASSdB.MC_FIELDoB) == 0.0) {
              return true;
            }
            break;
          case 4:
            if (shape.MC_METHODFC(MC_CLASSdB.MC_FIELDnB) == 0.0
                && shape2.MC_METHODEC(MC_CLASSdB.MC_FIELDnB) == 1.0) {
              return true;
            }
            break;
          case 5:
            if (shape.MC_METHODEC(MC_CLASSdB.MC_FIELDnB) == 1.0
                && shape2.MC_METHODFC(MC_CLASSdB.MC_FIELDnB) == 0.0) {
              return true;
            }
        }

        return false;
      }
    }
  }

  private boolean matchesDouble(
      double doubleValue, double doubleValue2, double doubleValue3, MC_CLASSlB mutable) {
    mutable.MC_METHODeN(
        super.index + doubleValue, super.count + doubleValue2, super.size + doubleValue3);
    return (this.mcnA.MC_METHODuB() == mcAA.MC_FIELDjA.MC_METHOD4A(mutable).MC_METHODuB());
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper, Object blockPosition2, double doubleValue, double doubleValue2) {
    MC_CLASSlB blockPosition = (MC_CLASSlB) blockPosition2;
    float floatValue = (float) (super.index - doubleValue);
    float count2 = super.count;
    float floatValue2 = (float) (super.size - doubleValue2);
    float floatValue3 = (float) (super.index + 1 - doubleValue);
    float sum = super.count + 1;
    float floatValue4 = (float) (super.size + 1 - doubleValue2);
    MC_CLASSYA shape;
    if ((shape =
                this.mcnA.MC_METHODTD(
                    mcAA.MC_FIELDjA,
                    blockPosition.MC_METHODaC(super.index, super.count, super.size)))
            != MC_CLASSGB.MC_METHODlJ()
        && !shape.MC_METHODoC()) {
      floatValue = (float) (super.index + shape.MC_METHODFC(MC_CLASSdB.MC_FIELDnB) - doubleValue);
      count2 = (float) (super.count + shape.MC_METHODFC(MC_CLASSdB.MC_FIELDmB));
      floatValue2 = (float) (super.size + shape.MC_METHODFC(MC_CLASSdB.MC_FIELDoB) - doubleValue2);
      floatValue3 = (float) (super.index + shape.MC_METHODEC(MC_CLASSdB.MC_FIELDnB) - doubleValue);
      sum = (float) (super.count + shape.MC_METHODEC(MC_CLASSdB.MC_FIELDmB));
      floatValue4 = (float) (super.size + shape.MC_METHODEC(MC_CLASSdB.MC_FIELDoB) - doubleValue2);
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
                .findBlockSelectionEntr(this.mcnA.MC_METHODuB()))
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
        this.mcnA.MC_METHODTD(
            mcAA.MC_FIELDjA, new MC_CLASSkA(super.index, super.count, super.size));
    double x = super.index + shape.MC_METHODFC(MC_CLASSdB.MC_FIELDnB);
    double minX = super.index + shape.MC_METHODEC(MC_CLASSdB.MC_FIELDnB);
    double y = super.count + shape.MC_METHODFC(MC_CLASSdB.MC_FIELDmB);
    double minY = super.count + shape.MC_METHODEC(MC_CLASSdB.MC_FIELDmB);
    double z = super.size + shape.MC_METHODFC(MC_CLASSdB.MC_FIELDoB);
    double minZ = super.size + shape.MC_METHODEC(MC_CLASSdB.MC_FIELDoB);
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

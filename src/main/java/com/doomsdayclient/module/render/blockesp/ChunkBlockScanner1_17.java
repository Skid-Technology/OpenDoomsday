package com.doomsdayclient.module.render.blockesp;

import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.setting.ColorSetting;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSlE;

public class ChunkBlockScanner1_17 extends ChunkBlockScanner {
  private static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private final MC_CLASSKA mcKA;
  private static final int STATE = 0;
  private static final int FLAGS = 1;
  private static final int LIMIT = 2;
  private static final int STEP = 3;
  private static final int DEPTH = 4;
  private static final int LEVEL = 5;

  public ChunkBlockScanner1_17(int intValue, int intValue2, int intValue3, Object mcKA2) {
    super(intValue, intValue2, intValue3);
    this.mcKA = (MC_CLASSKA) mcKA2;
  }

  @Override
  public Object getMcKA() {
    return this.mcKA;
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
      blockEspScanCoordinator2 = blockESP.createBlockEspScanCoordi(this.mcKA.MC_METHODiC(), 6);
    }

    blockEspScanCoordinator2.setChunkBlockScanner(this);
  }

  @Override
  public void setObject(Object object) {
    super.enabled = false;
    MC_CLASSYD mutableBlockPos;
    (mutableBlockPos = (MC_CLASSYD) object).MC_METHOD6C(super.index, super.count, super.size);
    this.setMcYD(mutableBlockPos);
    if (super.blockEspScanCoordinator == null) {
      this.execute();
    }
  }

  private void setMcYD(MC_CLASSYD mcYD) {
    int length2 = 0;
    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDCC, mcYD)) {
      length2 = 2;
    }

    if (this.matchesDouble(1.0, 0.0, 1.0, mcYD)) {
      length2 |= 4;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDAC, mcYD)) {
      length2 |= 8;
    }

    if (this.matchesDouble(1.0, 0.0, -1.0, mcYD)) {
      length2 |= 16;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDDC, mcYD)) {
      length2 |= 32;
    }

    if (this.matchesDouble(-1.0, 0.0, -1.0, mcYD)) {
      length2 |= 64;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDBC, mcYD)) {
      length2 |= 128;
    }

    if (this.matchesDouble(-1.0, 0.0, 1.0, mcYD)) {
      length2 |= 256;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDEC, mcYD)) {
      length2 |= 512;
    }

    if (this.matchesDouble(0.0, 1.0, 1.0, mcYD)) {
      length2 |= 1024;
    }

    if (this.matchesDouble(0.0, 1.0, -1.0, mcYD)) {
      length2 |= 2048;
    }

    if (this.matchesDouble(1.0, 1.0, 0.0, mcYD)) {
      length2 |= 4096;
    }

    if (this.matchesDouble(-1.0, 1.0, 0.0, mcYD)) {
      length2 |= 8192;
    }

    if (this.matchesMcaA(MC_CLASSaA.MC_FIELDFC, mcYD)) {
      length2 |= 16384;
    }

    if (this.matchesDouble(0.0, -1.0, 1.0, mcYD)) {
      length2 |= 32768;
    }

    if (this.matchesDouble(0.0, -1.0, -1.0, mcYD)) {
      length2 |= 65536;
    }

    if (this.matchesDouble(1.0, -1.0, 0.0, mcYD)) {
      length2 |= 131072;
    }

    if (this.matchesDouble(-1.0, -1.0, 0.0, mcYD)) {
      length2 |= 262144;
    }

    super.length = length2;
  }

  private boolean matchesMcaA(MC_CLASSaA direction, MC_CLASSYD mutableBlockPos) {
    ChunkBlockScanner chunkBlockScanner;
    if ((chunkBlockScanner =
            blockESP.getChunkBlockScanner(
                createLong(
                    super.index + direction.MC_METHODUI(),
                    super.count + direction.MC_METHODVI(),
                    super.size + direction.MC_METHODWI())))
        == null) {
      return false;
    } else {
      MC_CLASSKA mcKA2;
      if ((mcKA2 = (MC_CLASSKA) chunkBlockScanner.getMcKA()).MC_METHODiC()
          != this.mcKA.MC_METHODiC()) {
        return false;
      } else {
        MC_CLASSOA voxelShape = MC_CLASSZE.MC_METHODXI();
        mutableBlockPos.MC_METHOD6C(super.index, super.count, super.size);
        MC_CLASSOA shape = this.mcKA.MC_METHODYI(mcAA.MC_FIELDiB, mutableBlockPos);
        mutableBlockPos.MC_METHOD6C(
            super.index + direction.MC_METHODUI(),
            super.count + direction.MC_METHODVI(),
            super.size + direction.MC_METHODWI());
        MC_CLASSOA shape2 = mcKA2.MC_METHODYI(mcAA.MC_FIELDiB, mutableBlockPos);
        if (shape.MC_METHOD6G()) {
          shape = voxelShape;
        }

        if (shape2.MC_METHOD6G()) {
          shape2 = voxelShape;
        }

        switch (direction.ordinal()) {
          case 0:
            if (shape.MC_METHODBH(MC_CLASSlE.MC_FIELDWD) == 0.0
                && shape2.MC_METHODAH(MC_CLASSlE.MC_FIELDWD) == 1.0) {
              return true;
            }
            break;
          case 1:
            if (shape.MC_METHODAH(MC_CLASSlE.MC_FIELDWD) == 1.0
                && shape2.MC_METHODBH(MC_CLASSlE.MC_FIELDWD) == 0.0) {
              return true;
            }
            break;
          case 2:
            if (shape.MC_METHODBH(MC_CLASSlE.MC_FIELDYD) == 0.0
                && shape2.MC_METHODAH(MC_CLASSlE.MC_FIELDYD) == 1.0) {
              return true;
            }
            break;
          case 3:
            if (shape.MC_METHODAH(MC_CLASSlE.MC_FIELDYD) == 1.0
                && shape2.MC_METHODBH(MC_CLASSlE.MC_FIELDYD) == 0.0) {
              return true;
            }
            break;
          case 4:
            if (shape.MC_METHODBH(MC_CLASSlE.MC_FIELDXD) == 0.0
                && shape2.MC_METHODAH(MC_CLASSlE.MC_FIELDXD) == 1.0) {
              return true;
            }
            break;
          case 5:
            if (shape.MC_METHODAH(MC_CLASSlE.MC_FIELDXD) == 1.0
                && shape2.MC_METHODBH(MC_CLASSlE.MC_FIELDXD) == 0.0) {
              return true;
            }
        }

        return false;
      }
    }
  }

  private boolean matchesDouble(
      double doubleValue, double doubleValue2, double doubleValue3, MC_CLASSYD mutableBlockPos) {
    mutableBlockPos.MC_METHODZI(
        super.index + doubleValue, super.count + doubleValue2, super.size + doubleValue3);
    return (this.mcKA.MC_METHODiC() == mcAA.MC_FIELDiB.MC_METHODqC(mutableBlockPos).MC_METHODiC());
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper, Object blockPosition2, double doubleValue, double doubleValue2) {
    MC_CLASSYD blockPosition = (MC_CLASSYD) blockPosition2;
    float floatValue = (float) (super.index - doubleValue);
    float count2 = super.count;
    float floatValue2 = (float) (super.size - doubleValue2);
    float floatValue3 = (float) (super.index + 1 - doubleValue);
    float sum = super.count + 1;
    float floatValue4 = (float) (super.size + 1 - doubleValue2);
    MC_CLASSOA shape;
    if ((shape =
                this.mcKA.MC_METHODYI(
                    mcAA.MC_FIELDiB,
                    blockPosition.MC_METHOD6C(super.index, super.count, super.size)))
            != MC_CLASSZE.MC_METHODXI()
        && !shape.MC_METHOD6G()) {
      floatValue = (float) (super.index + shape.MC_METHODBH(MC_CLASSlE.MC_FIELDXD) - doubleValue);
      count2 = (float) (super.count + shape.MC_METHODBH(MC_CLASSlE.MC_FIELDWD));
      floatValue2 = (float) (super.size + shape.MC_METHODBH(MC_CLASSlE.MC_FIELDYD) - doubleValue2);
      floatValue3 = (float) (super.index + shape.MC_METHODAH(MC_CLASSlE.MC_FIELDXD) - doubleValue);
      sum = (float) (super.count + shape.MC_METHODAH(MC_CLASSlE.MC_FIELDWD));
      floatValue4 = (float) (super.size + shape.MC_METHODAH(MC_CLASSlE.MC_FIELDYD) - doubleValue2);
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
                .findBlockSelectionEntr(this.mcKA.MC_METHODiC()))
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
    MC_CLASSOA shape =
        this.mcKA.MC_METHODYI(
            mcAA.MC_FIELDiB, new MC_CLASSMA(super.index, super.count, super.size));
    double x = super.index + shape.MC_METHODBH(MC_CLASSlE.MC_FIELDXD);
    double minX = super.index + shape.MC_METHODAH(MC_CLASSlE.MC_FIELDXD);
    double y = super.count + shape.MC_METHODBH(MC_CLASSlE.MC_FIELDWD);
    double minY = super.count + shape.MC_METHODAH(MC_CLASSlE.MC_FIELDWD);
    double z = super.size + shape.MC_METHODBH(MC_CLASSlE.MC_FIELDYD);
    double minZ = super.size + shape.MC_METHODAH(MC_CLASSlE.MC_FIELDYD);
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

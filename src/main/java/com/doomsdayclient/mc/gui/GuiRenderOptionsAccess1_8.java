package com.doomsdayclient.mc.gui;

import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.render.GlMatrixHelper1_8;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import java.util.Map;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSvC;
import net.minecraft.obf.MC_CLASSwC;

public class GuiRenderOptionsAccess1_8 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public MC_CLASSOA mcOA;
  public int index;
  public MC_CLASSOA mcOA2;
  public MC_CLASSOA mcOA3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.combatStateAdapter.memberAccessorBase38.readObject(
                  this.mcAA.MC_METHOD8D());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    int index2 = GlMatrixHelper1_8.index;
    int count = GlMatrixHelper1_8.count;
    index2 = (int) MouseDevice.getDouble(0L) * index2 / this.mcAA.MC_FIELDVA;
    count = count - (int) MouseDevice.findDouble(0L) * count / this.mcAA.MC_FIELDWA - 1;
    float floatValue = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
    if (this.mcOA != this.mcAA.MC_FIELDiA) {
      this.mcOA = null;
    }

    if (this.mcOA != null) {
      if (this.index == 1) {
        if (this.matchesInt(index2, count, floatValue)) {
          return;
        }

        this.mcOA = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(index2, count, floatValue)) {
          return;
        }

        this.mcOA = null;
      }

      if (this.index == 3) {
        if (this.containsInt(index2, count, floatValue)) {
          return;
        }

        this.mcOA = null;
      }
    }

    if (this.matchesInt(index2, count, floatValue)) {
      this.index = 1;
    } else if (this.supportsInt(index2, count, floatValue)) {
      this.index = 2;
    } else if (this.containsInt(index2, count, floatValue)) {
      this.index = 3;
    }

    this.mcOA = this.mcAA.MC_FIELDiA;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MC_CLASSOA.MC_FIELDPI);
    this.object = this.mcAA.MC_FIELDlA;
    this.map.put(MC_CLASSOA.MC_FIELDPI, this.matrixStackAccessor);
    this.mcAA.MC_FIELDlA = null;
    byte byteValue = 1;

    try {
      this.mcAA.MC_FIELDiA.MC_METHODVA(intValue, intValue2, floatValue);
      MC_CLASSGC.MC_METHODbD();
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDlA = (MC_CLASSgA) this.object;
    this.map.put(MC_CLASSOA.MC_FIELDPI, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    byte byteValue = 1;
    MC_CLASSOA currentScreen = this.mcAA.MC_FIELDiA;

    try {
      if (this.mcOA3 == null) {
        this.mcOA2 = this.mcAA.MC_FIELDiA;
        if (this.mcAA.MC_FIELDiA instanceof MC_CLASSvC) {
          this.mcOA3 = new GuiRenderOptionsAccessHandler1_8(this.mcAA.MC_FIELDDA);
        } else if (this.mcAA.MC_FIELDiA instanceof MC_CLASSwC) {
          this.mcOA3 = new GuiRenderOptionsAccessAdapter1_8(this.mcAA.MC_FIELDDA);
        }
      }

      if (this.mcOA3 != null) {
        int index2 = GlMatrixHelper1_8.index;
        int count = GlMatrixHelper1_8.count;
        this.mcAA.MC_FIELDiA = this.mcOA3;
        if (this.mcAA.MC_FIELDiA.MC_FIELDUA != index2 || this.mcAA.MC_FIELDiA.MC_FIELDTA != count) {
          this.mcAA.MC_FIELDiA.MC_METHODPH(this.mcAA, index2, count);
        }
      }

      this.mcAA.MC_FIELDiA.MC_METHODVA(intValue, intValue2, floatValue);
      MC_CLASSGC.MC_METHODbD();
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDiA = currentScreen;
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    byte byteValue = 1;

    try {
      this.mcAA.MC_FIELDiA.MC_METHODVA(intValue, intValue2, floatValue);
      MC_CLASSGC.MC_METHODbD();
    } catch (Throwable exception) {
      byteValue = 0;
    }

    return ((byteValue != 0));
  }
}

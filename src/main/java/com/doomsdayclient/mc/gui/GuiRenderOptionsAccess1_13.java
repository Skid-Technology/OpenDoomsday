package com.doomsdayclient.mc.gui;

import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import java.util.Map;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSiA;

public class GuiRenderOptionsAccess1_13 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public MC_CLASSaA mcaA;
  public int index;
  public MC_CLASSaA mcaA2;
  public MC_CLASSaA mcaA3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.movementStateAdapter.memberAccessorBase32.readObject(
                  this.mcAA.MC_METHODME());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASSOA mainWindow = this.mcAA.MC_FIELDUA;
    int intValue =
        (int)
            (this.mcAA.MC_FIELDoG.MC_METHOD3L()
                * mainWindow.MC_METHOD4L()
                / mainWindow.MC_METHODgA());
    int intValue2 =
        (int)
            (this.mcAA.MC_FIELDoG.MC_METHOD5L()
                * mainWindow.MC_METHOD6L()
                / mainWindow.MC_METHODqA());
    float renderPartialTicks = this.mcAA.MC_METHODeE();
    if (this.mcaA != this.mcAA.MC_FIELDRA) {
      this.mcaA = null;
    }

    if (this.mcaA != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, renderPartialTicks)) {
          return;
        }

        this.mcaA = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, renderPartialTicks)) {
          return;
        }

        this.mcaA = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, renderPartialTicks)) {
          return;
        }

        this.mcaA = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, renderPartialTicks)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, renderPartialTicks)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, renderPartialTicks)) {
      this.index = 3;
    }

    this.mcaA = this.mcAA.MC_FIELDRA;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MC_CLASSaA.MC_FIELDjI);
    this.object = this.mcAA.MC_FIELDjA;
    this.map.put(MC_CLASSaA.MC_FIELDjI, this.matrixStackAccessor);
    this.mcAA.MC_FIELDjA = null;
    byte byteValue = 1;

    try {
      this.mcAA.MC_FIELDRA.MC_METHODpA(intValue, intValue2, floatValue);
      MC_CLASSRC.MC_METHODrD();
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDjA = (MC_CLASSiA) this.object;
    this.map.put(MC_CLASSaA.MC_FIELDjI, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    byte byteValue = 1;
    MC_CLASSaA currentScreen = this.mcAA.MC_FIELDRA;

    try {
      if (this.mcaA3 == null) {
        this.mcaA2 = this.mcAA.MC_FIELDRA;
        if (this.mcAA.MC_FIELDRA instanceof MC_CLASSAD) {
          this.mcaA3 = new GuiRenderOptionsAccessHandler1_13(this.mcAA.MC_FIELDAA);
        } else if (this.mcAA.MC_FIELDRA instanceof MC_CLASSBD) {
          this.mcaA3 = new GuiRenderOptionsAccessAdapter1_13(this.mcAA.MC_FIELDAA);
        }
      }

      if (this.mcaA3 != null) {
        MC_CLASSOA object3;
        int scaledWidth =
            (object3 =
                    (MC_CLASSOA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject())
                .MC_METHOD4L();
        int scaledHeight = object3.MC_METHOD6L();
        this.mcAA.MC_FIELDRA = this.mcaA3;
        if (this.mcAA.MC_FIELDRA.MC_FIELDeA != scaledWidth
            || this.mcAA.MC_FIELDRA.MC_FIELDfA != scaledHeight) {
          this.mcAA.MC_FIELDRA.MC_METHODsH(this.mcAA, scaledWidth, scaledHeight);
        }
      }

      this.mcAA.MC_FIELDRA.MC_METHODpA(intValue, intValue2, floatValue);
      MC_CLASSRC.MC_METHODrD();
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDRA = currentScreen;
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    byte byteValue = 1;

    try {
      this.mcAA.MC_FIELDRA.MC_METHODpA(intValue, intValue2, floatValue);
      MC_CLASSRC.MC_METHODrD();
    } catch (Throwable exception) {
      byteValue = 0;
    }

    return ((byteValue != 0));
  }
}

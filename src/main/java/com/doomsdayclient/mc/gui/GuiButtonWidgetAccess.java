package com.doomsdayclient.mc.gui;

import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import java.util.Map;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSNE;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSeD;
import net.minecraft.obf.MC_CLASSfD;

public abstract class GuiButtonWidgetAccess extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public MC_CLASSZA mcZA;
  public int index;
  public MC_CLASSZA mcZA2;
  public MC_CLASSZA mcZA3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.worldStateAdapter.memberAccessorBase74.readObject(
                  this.mcAA.MC_METHODnE());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASSEA object3 =
        (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject();
    int intValue =
        (int) (this.mcAA.MC_FIELDqH.MC_METHODmO() * object3.MC_METHODnO() / object3.MC_METHODcA());
    int intValue2 =
        (int) (this.mcAA.MC_FIELDqH.MC_METHODoO() * object3.MC_METHODeJ() / object3.MC_METHODpA());
    float renderPartialTicks = this.mcAA.MC_METHODKF();
    if (this.mcZA != this.mcAA.MC_FIELDRA) {
      this.mcZA = null;
    }

    if (this.mcZA != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, renderPartialTicks)) {
          return;
        }

        this.mcZA = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, renderPartialTicks)) {
          return;
        }

        this.mcZA = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, renderPartialTicks)) {
          return;
        }

        this.mcZA = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, renderPartialTicks)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, renderPartialTicks)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, renderPartialTicks)) {
      this.index = 3;
    }

    this.mcZA = this.mcAA.MC_FIELDRA;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MC_CLASSNE.MC_FIELDfJ);
    this.object = this.mcAA.MC_FIELDjA;
    this.map.put(MC_CLASSNE.MC_FIELDfJ, this.matrixStackAccessor);
    this.mcAA.MC_FIELDjA = null;
    byte byteValue = 1;

    try {
      MC_CLASSZA currentScreen = this.mcAA.MC_FIELDRA;
      this.applyObject(currentScreen, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDjA = (MC_CLASSKA) this.object;
    this.map.put(MC_CLASSNE.MC_FIELDfJ, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    byte byteValue = 1;
    MC_CLASSZA currentScreen = this.mcAA.MC_FIELDRA;

    try {
      if (this.mcZA3 == null) {
        this.mcZA2 = this.mcAA.MC_FIELDRA;
        if (this.mcAA.MC_FIELDRA instanceof MC_CLASSeD) {
          this.mcZA3 = (MC_CLASSZA) this.getObject();
        } else if (this.mcAA.MC_FIELDRA instanceof MC_CLASSfD) {
          this.mcZA3 = (MC_CLASSZA) this.readObject();
        }
      }

      if (this.mcZA3 != null) {
        MC_CLASSEA object3;
        int scaledWidth =
            (object3 =
                    (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject())
                .MC_METHODnO();
        int scaledHeight = object3.MC_METHODeJ();
        this.mcAA.MC_FIELDRA = this.mcZA3;
        if (this.mcAA.MC_FIELDRA.MC_FIELDfA != scaledWidth
            || this.mcAA.MC_FIELDRA.MC_FIELDgA != scaledHeight) {
          this.applyObject(this.mcAA.MC_FIELDRA, scaledWidth, scaledHeight);
        }
      }

      MC_CLASSZA currentScreen2 = this.mcAA.MC_FIELDRA;
      this.applyObject(currentScreen2, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDRA = currentScreen;
    return ((byteValue != 0));
  }

  public abstract Object getObject();

  public abstract Object readObject();

  public abstract void applyObject(Object value, int intValue, int intValue2);

  public abstract void applyObject(Object value, int intValue, int intValue2, float floatValue);

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    byte byteValue = 1;

    try {
      MC_CLASSZA currentScreen = this.mcAA.MC_FIELDRA;
      this.applyObject(currentScreen, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    return ((byteValue != 0));
  }
}

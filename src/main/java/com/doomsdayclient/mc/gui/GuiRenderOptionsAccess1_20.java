package com.doomsdayclient.mc.gui;

import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import com.doomsdayclient.text.StringTable;
import java.util.Map;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSWA;

public class GuiRenderOptionsAccess1_20 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public static final MC_CLASSOA MC_OA =
      new MC_CLASSOA(StringTable.STR_TEXTURES_GUI_OPTIONS_BACKGROUND_PN.readString());
  public MC_CLASSQA mcQA;
  public int index;
  public MC_CLASSQA mcQA2;
  public MC_CLASSQA mcQA3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase48.readObject(
                  this.mcAA.MC_METHODbA());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASSWA window = this.mcAA.MC_METHODcA();
    int intValue =
        (int) (this.mcAA.MC_FIELDEA.MC_METHODdA() * window.MC_METHODeA() / window.MC_METHODfA());
    int intValue2 =
        (int) (this.mcAA.MC_FIELDEA.MC_METHODgA() * window.MC_METHODhA() / window.MC_METHODiA());
    float deltaFrameTime = this.mcAA.MC_METHODjA();
    if (this.mcQA != this.mcAA.MC_FIELDFA) {
      this.mcQA = null;
    }

    if (this.mcQA != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcQA = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcQA = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcQA = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 3;
    }

    this.mcQA = this.mcAA.MC_FIELDFA;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MC_OA);
    this.object = this.mcAA.MC_FIELDCA;
    this.map.put(MC_OA, this.matrixStackAccessor);
    this.mcAA.MC_FIELDCA = null;
    byte byteValue = 1;
    MC_CLASSTA guiGraphics = new MC_CLASSTA(this.mcAA, this.mcAA.MC_METHODkA().MC_METHODlA());

    try {
      this.mcAA.MC_FIELDFA.MC_METHODmA(guiGraphics, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    guiGraphics.MC_METHODnA();
    this.mcAA.MC_FIELDCA = (MC_CLASSDA) this.object;
    this.map.put(MC_OA, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSTA guiGraphics = new MC_CLASSTA(this.mcAA, this.mcAA.MC_METHODkA().MC_METHODlA());
    byte byteValue = 1;
    if (this.mcQA2 != this.mcAA.MC_FIELDFA) {
      this.mcQA2 = null;
      this.mcQA3 = null;
    }

    MC_CLASSQA screen = this.mcAA.MC_FIELDFA;

    try {
      if (this.mcQA3 == null) {
        this.mcQA2 = this.mcAA.MC_FIELDFA;
        if (this.mcAA.MC_FIELDFA instanceof MC_CLASSUA) {
          this.mcQA3 = new GuiRenderOptionsAccessHandler1_20(this.mcAA.MC_FIELDGA);
        } else if (this.mcAA.MC_FIELDFA instanceof MC_CLASSRA) {
          this.mcQA3 =
              new GuiRenderOptionsAccessAdapter1_20(
                  this.mcAA.MC_FIELDGA,
                  this.mcAA.MC_FIELDGA.MC_FIELDHA.MC_METHODpA(),
                  (Boolean) this.mcAA.MC_FIELDAA.MC_METHODqA().MC_METHODrA());
        }
      }

      if (this.mcQA3 != null) {
        int guiScaledWidth = this.mcAA.MC_METHODcA().MC_METHODeA();
        int guiScaledHeight = this.mcAA.MC_METHODcA().MC_METHODhA();
        this.mcAA.MC_FIELDFA = this.mcQA3;
        if (this.mcAA.MC_FIELDFA.MC_FIELDIA != guiScaledWidth
            || this.mcAA.MC_FIELDFA.MC_FIELDJA != guiScaledHeight) {
          this.mcAA.MC_FIELDFA.MC_METHODoA(this.mcAA, guiScaledWidth, guiScaledHeight);
        }
      }

      this.mcAA.MC_FIELDFA.MC_METHODmA(guiGraphics, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    guiGraphics.MC_METHODnA();
    this.mcAA.MC_FIELDFA = screen;
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSTA guiGraphics = new MC_CLASSTA(this.mcAA, this.mcAA.MC_METHODkA().MC_METHODlA());
    byte byteValue = 1;

    try {
      this.mcAA.MC_FIELDFA.MC_METHODmA(guiGraphics, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    guiGraphics.MC_METHODnA();
    return ((byteValue != 0));
  }
}

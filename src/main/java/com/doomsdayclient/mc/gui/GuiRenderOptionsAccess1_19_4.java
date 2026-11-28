package com.doomsdayclient.mc.gui;

import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import com.doomsdayclient.text.StringTable;
import java.util.Map;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSuA;

public class GuiRenderOptionsAccess1_19_4 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public static final MC_CLASSbA MCB_A =
      new MC_CLASSbA(StringTable.STR_TEXTURES_GUI_OPTIONS_BACKGROUND_PN.readString());
  public MC_CLASSGA mcGA;
  public int index;
  public MC_CLASSGA mcGA2;
  public MC_CLASSGA mcGA3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase48.readObject(
                  this.mcAA.MC_METHODOB());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASSIA window = this.mcAA.MC_METHODFA();
    int intValue =
        (int) (this.mcAA.MC_FIELDNA.MC_METHODPB() * window.MC_METHODQB() / window.MC_METHODeA());
    int intValue2 =
        (int) (this.mcAA.MC_FIELDNA.MC_METHODRB() * window.MC_METHODSB() / window.MC_METHODKA());
    float deltaFrameTime = this.mcAA.MC_METHODTB();
    if (this.mcGA != this.mcAA.MC_FIELDMA) {
      this.mcGA = null;
    }

    if (this.mcGA != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcGA = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcGA = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcGA = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 3;
    }

    this.mcGA = this.mcAA.MC_FIELDMA;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MCB_A);
    this.object = this.mcAA.MC_FIELDGA;
    this.map.put(MCB_A, this.matrixStackAccessor);
    this.mcAA.MC_FIELDGA = null;
    byte byteValue = 1;

    try {
      MC_CLASSCA poseStack = new MC_CLASSCA();
      this.mcAA.MC_FIELDMA.MC_METHODHA(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDGA = (MC_CLASSQA) this.object;
    this.map.put(MCB_A, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSCA poseStack = new MC_CLASSCA();
    byte byteValue = 1;
    MC_CLASSGA screen = this.mcAA.MC_FIELDMA;

    try {
      if (this.mcGA3 == null) {
        this.mcGA2 = this.mcAA.MC_FIELDMA;
        if (this.mcAA.MC_FIELDMA instanceof MC_CLASSuA) {
          this.mcGA3 = new GuiRenderOptionsAccessHandler1_19_4(this.mcAA.MC_FIELDOA);
        } else if (this.mcAA.MC_FIELDMA instanceof MC_CLASSsA) {
          this.mcGA3 =
              new GuiRenderOptionsAccessAdapter1_19_4(
                  this.mcAA.MC_FIELDOA,
                  this.mcAA.MC_FIELDOA.MC_FIELDPA.MC_METHODUB(),
                  (Boolean) this.mcAA.MC_FIELDEA.MC_METHODVB().MC_METHOD7A());
        }
      }

      if (this.mcGA3 != null) {
        int guiScaledWidth = this.mcAA.MC_METHODFA().MC_METHODQB();
        int guiScaledHeight = this.mcAA.MC_METHODFA().MC_METHODSB();
        this.mcAA.MC_FIELDMA = this.mcGA3;
        if (this.mcAA.MC_FIELDMA.MC_FIELDAA != guiScaledWidth
            || this.mcAA.MC_FIELDMA.MC_FIELDBA != guiScaledHeight) {
          this.mcAA.MC_FIELDMA.MC_METHODEA(this.mcAA, guiScaledWidth, guiScaledHeight);
        }
      }

      this.mcAA.MC_FIELDMA.MC_METHODHA(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcAA.MC_FIELDMA = screen;
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSCA poseStack = new MC_CLASSCA();
    byte byteValue = 1;

    try {
      this.mcAA.MC_FIELDMA.MC_METHODHA(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    return ((byteValue != 0));
  }
}

package com.doomsdayclient.mc.gui;

import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import com.doomsdayclient.text.StringTable;
import java.util.Map;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSbA;

public class GuiRenderOptionsAccess1_17 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public static final MC_CLASSIB MC_IB =
      new MC_CLASSIB(StringTable.STR_TEXTURES_GUI_OPTIONS_BACKGROUND_PN.readString());
  public MC_CLASSTB mcTB;
  public int index;
  public MC_CLASSTB mcTB2;
  public MC_CLASSTB mcTB3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase48.readObject(
                  this.mcQA.MC_METHOD8E());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASSbA window = this.mcQA.MC_METHODeA();
    int intValue =
        (int) (this.mcQA.MC_FIELDVC.MC_METHOD9E() * window.MC_METHOD0E() / window.MC_METHODfA());
    int intValue2 =
        (int) (this.mcQA.MC_FIELDVC.MC_METHOD$E() * window.MC_METHOD_E() / window.MC_METHODgA());
    float deltaFrameTime = this.mcQA.MC_METHODAF();
    if (this.mcTB != this.mcQA.MC_FIELDPC) {
      this.mcTB = null;
    }

    if (this.mcTB != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcTB = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcTB = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcTB = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 3;
    }

    this.mcTB = this.mcQA.MC_FIELDPC;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MC_IB);
    this.object = this.mcQA.MC_FIELDSB;
    this.map.put(MC_IB, this.matrixStackAccessor);
    this.mcQA.MC_FIELDSB = null;
    byte byteValue = 1;

    try {
      MC_CLASSUA poseStack = new MC_CLASSUA();
      this.mcQA.MC_FIELDPC.MC_METHODRC(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcQA.MC_FIELDSB = (MC_CLASSNA) this.object;
    this.map.put(MC_IB, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSUA poseStack = new MC_CLASSUA();
    byte byteValue = 1;
    MC_CLASSTB screen = this.mcQA.MC_FIELDPC;

    try {
      if (this.mcTB3 == null) {
        this.mcTB2 = this.mcQA.MC_FIELDPC;
        if (this.mcQA.MC_FIELDPC instanceof MC_CLASS2B) {
          this.mcTB3 = new GuiRenderOptionsAccessHandler1_17(this.mcQA.MC_FIELDVB);
        } else if (this.mcQA.MC_FIELDPC instanceof MC_CLASS1B) {
          this.mcTB3 = new GuiRenderOptionsAccessAdapter1_17(this.mcQA.MC_FIELDVB);
        }
      }

      if (this.mcTB3 != null) {
        int guiScaledWidth = this.mcQA.MC_METHODeA().MC_METHOD0E();
        int guiScaledHeight = this.mcQA.MC_METHODeA().MC_METHOD_E();
        this.mcQA.MC_FIELDPC = this.mcTB3;
        if (this.mcQA.MC_FIELDPC.MC_FIELDNB != guiScaledWidth
            || this.mcQA.MC_FIELDPC.MC_FIELDOB != guiScaledHeight) {
          this.mcQA.MC_FIELDPC.MC_METHODPC(this.mcQA, guiScaledWidth, guiScaledHeight);
        }
      }

      this.mcQA.MC_FIELDPC.MC_METHODRC(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcQA.MC_FIELDPC = screen;
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSUA poseStack = new MC_CLASSUA();
    byte byteValue = 1;

    try {
      this.mcQA.MC_FIELDPC.MC_METHODRC(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    return ((byteValue != 0));
  }
}

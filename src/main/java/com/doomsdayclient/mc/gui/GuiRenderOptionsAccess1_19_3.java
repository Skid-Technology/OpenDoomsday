package com.doomsdayclient.mc.gui;

import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import com.doomsdayclient.text.StringTable;
import java.util.Map;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSxA;

public class GuiRenderOptionsAccess1_19_3 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODEA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public static final MC_CLASSiA MCI_A =
      new MC_CLASSiA(StringTable.STR_TEXTURES_GUI_OPTIONS_BACKGROUND_PN.readString());
  public MC_CLASSMA mcMA;
  public int index;
  public MC_CLASSMA mcMA2;
  public MC_CLASSMA mcMA3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase48.readObject(
                  this.mcHA.MC_METHODNB());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASSOA window = this.mcHA.MC_METHODJA();
    int intValue =
        (int) (this.mcHA.MC_FIELDTA.MC_METHODOB() * window.MC_METHODPB() / window.MC_METHODiA());
    int intValue2 =
        (int) (this.mcHA.MC_FIELDTA.MC_METHODQB() * window.MC_METHODRB() / window.MC_METHODOA());
    float deltaFrameTime = this.mcHA.MC_METHODSB();
    if (this.mcMA != this.mcHA.MC_FIELDSA) {
      this.mcMA = null;
    }

    if (this.mcMA != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcMA = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcMA = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
          return;
        }

        this.mcMA = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, deltaFrameTime)) {
      this.index = 3;
    }

    this.mcMA = this.mcHA.MC_FIELDSA;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MCI_A);
    this.object = this.mcHA.MC_FIELDMA;
    this.map.put(MCI_A, this.matrixStackAccessor);
    this.mcHA.MC_FIELDMA = null;
    byte byteValue = 1;

    try {
      MC_CLASSPA poseStack = new MC_CLASSPA();
      this.mcHA.MC_FIELDSA.MC_METHODLA(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcHA.MC_FIELDMA = (MC_CLASSXA) this.object;
    this.map.put(MCI_A, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSPA poseStack = new MC_CLASSPA();
    byte byteValue = 1;
    MC_CLASSMA screen = this.mcHA.MC_FIELDSA;

    try {
      if (this.mcMA3 == null) {
        this.mcMA2 = this.mcHA.MC_FIELDSA;
        if (this.mcHA.MC_FIELDSA instanceof MC_CLASSxA) {
          this.mcMA3 = new GuiRenderOptionsAccessHandler1_19_3(this.mcHA.MC_FIELDUA);
        } else if (this.mcHA.MC_FIELDSA instanceof MC_CLASSvA) {
          this.mcMA3 =
              new GuiRenderOptionsAccessAdapter1_19_3(
                  this.mcHA.MC_FIELDUA,
                  this.mcHA.MC_FIELDUA.MC_FIELDVA.MC_METHODTB(),
                  (Boolean) this.mcHA.MC_FIELDKA.MC_METHODUB().MC_METHOD8A());
        }
      }

      if (this.mcMA3 != null) {
        int guiScaledWidth = this.mcHA.MC_METHODJA().MC_METHODPB();
        int guiScaledHeight = this.mcHA.MC_METHODJA().MC_METHODRB();
        this.mcHA.MC_FIELDSA = this.mcMA3;
        if (this.mcHA.MC_FIELDSA.MC_FIELDGA != guiScaledWidth
            || this.mcHA.MC_FIELDSA.MC_FIELDHA != guiScaledHeight) {
          this.mcHA.MC_FIELDSA.MC_METHODIA(this.mcHA, guiScaledWidth, guiScaledHeight);
        }
      }

      this.mcHA.MC_FIELDSA.MC_METHODLA(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    this.mcHA.MC_FIELDSA = screen;
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSPA poseStack = new MC_CLASSPA();
    byte byteValue = 1;

    try {
      this.mcHA.MC_FIELDSA.MC_METHODLA(poseStack, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    return ((byteValue != 0));
  }
}

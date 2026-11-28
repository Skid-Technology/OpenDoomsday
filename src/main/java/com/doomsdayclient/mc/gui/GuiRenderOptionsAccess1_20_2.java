package com.doomsdayclient.mc.gui;

import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import com.doomsdayclient.text.StringTable;
import java.util.Map;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSkC;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSvC;
import net.minecraft.obf.MC_CLASSxC;

public class GuiRenderOptionsAccess1_20_2 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public static final MC_CLASSOA MC_OA =
      (MC_CLASSOA)
          WorldChunkBlockAccess.findObject(
              StringTable.STR_TEXTURES_GUI_OPTIONS_BACKGROUND_PN.readString());
  public MC_CLASSrC mcrC;
  public int index;
  public MC_CLASSrC mcrC2;
  public MC_CLASSrC mcrC3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase48.readObject(
                  this.mcLA.MC_METHODaG());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASSsB window = this.mcLA.MC_METHODgC();
    int intValue =
        (int) (this.mcLA.MC_FIELDiC.MC_METHODbG() * window.MC_METHODcG() / window.MC_METHODhC());
    int intValue2 =
        (int) (this.mcLA.MC_FIELDiC.MC_METHODdG() * window.MC_METHODeG() / window.MC_METHODiC());
    float floatValue = 1.0F;
    if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
      floatValue = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
    }

    if (this.mcrC != this.mcLA.MC_FIELDcC) {
      this.mcrC = null;
    }

    if (this.mcrC != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, floatValue)) {
          return;
        }

        this.mcrC = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, floatValue)) {
          return;
        }

        this.mcrC = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, floatValue)) {
          return;
        }

        this.mcrC = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, floatValue)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, floatValue)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, floatValue)) {
      this.index = 3;
    }

    this.mcrC = this.mcLA.MC_FIELDcC;
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MC_OA);
    this.object = this.mcLA.MC_FIELDIA;
    this.map.put(MC_OA, this.matrixStackAccessor);
    this.mcLA.MC_FIELDIA = null;
    byte byteValue = 1;
    MC_CLASSkC guiGraphics =
        (MC_CLASSkC) super.moduleManager.minecraftBridge.minecraftGameBridge.getObject();

    try {
      this.mcLA.MC_FIELDcC.MC_METHODfG(guiGraphics, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    super.moduleManager.minecraftBridge.minecraftGameBridge.setObject(guiGraphics);
    this.mcLA.MC_FIELDIA = (MC_CLASSPA) this.object;
    this.map.put(MC_OA, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSkC guiGraphics =
        (MC_CLASSkC) super.moduleManager.minecraftBridge.minecraftGameBridge.getObject();
    byte byteValue = 1;
    if (this.mcrC2 != this.mcLA.MC_FIELDcC) {
      this.mcrC2 = null;
      this.mcrC3 = null;
    }

    MC_CLASSrC screen = this.mcLA.MC_FIELDcC;

    try {
      if (this.mcrC3 == null) {
        this.mcrC2 = this.mcLA.MC_FIELDcC;
        if (this.mcLA.MC_FIELDcC instanceof MC_CLASSxC) {
          this.mcrC3 = new GuiRenderOptionsAccessHandler1_20_2(this.mcLA.MC_FIELDLA);
        } else if (this.mcLA.MC_FIELDcC instanceof MC_CLASSvC) {
          this.mcrC3 =
              new GuiRenderOptionsAccessAdapter1_20_2(
                  this.mcLA.MC_FIELDLA,
                  this.mcLA.MC_FIELDLA.MC_FIELDfA.MC_METHODgG(),
                  (Boolean) this.mcLA.MC_FIELD4A.MC_METHODhG().MC_METHODiG());
        }
      }

      if (this.mcrC3 != null) {
        int guiScaledWidth = this.mcLA.MC_METHODgC().MC_METHODcG();
        int guiScaledHeight = this.mcLA.MC_METHODgC().MC_METHODeG();
        this.mcLA.MC_FIELDcC = this.mcrC3;
        if (this.mcLA.MC_FIELDcC.MC_FIELDdC != guiScaledWidth
            || this.mcLA.MC_FIELDcC.MC_FIELDeC != guiScaledHeight) {
          super.moduleManager.minecraftBridge.gameScreenStateAccess.execute();
        }
      }

      this.mcLA.MC_FIELDcC.MC_METHODfG(guiGraphics, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    super.moduleManager.minecraftBridge.minecraftGameBridge.setObject(guiGraphics);
    this.mcLA.MC_FIELDcC = screen;
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSkC guiGraphics =
        (MC_CLASSkC) super.moduleManager.minecraftBridge.minecraftGameBridge.getObject();
    byte byteValue = 1;

    try {
      this.mcLA.MC_FIELDcC.MC_METHODfG(guiGraphics, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    super.moduleManager.minecraftBridge.minecraftGameBridge.setObject(guiGraphics);
    return ((byteValue != 0));
  }
}

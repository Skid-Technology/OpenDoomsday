package com.doomsdayclient.mc.gui;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.MatrixStackAccessor;
import com.doomsdayclient.render.matrix.MatrixStackFactory;
import com.doomsdayclient.text.StringTable;
import java.util.Map;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSSD;
import net.minecraft.obf.MC_CLASSTD;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSkB;

public class GuiRenderOptionsAccess1_21_2 extends GuiRenderOptionsAccess {
  public Object object;
  public Object object2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public Map map;
  public MatrixStackAccessor matrixStackAccessor = MatrixStackFactory.getMatrixStackAccesso();
  public static final MC_CLASSkB MCK_B =
      (MC_CLASSkB)
          WorldChunkBlockAccess.findObject(
              StringTable.STR_TEXTURES_GUI_OPTIONS_BACKGROUND_PN.readString());
  public MC_CLASScA mccA;
  public int index;
  public MC_CLASScA mccA2;
  public MC_CLASScA mccA3;

  @Override
  public void update() {
    if (this.map == null) {
      this.map =
          (Map)
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase48.readObject(
                  this.mcAA.MC_METHOD7O());
      this.matrixStackAccessor.setInt(TesselatorHelper.buildInt());
    }

    MC_CLASS6B window = this.mcAA.MC_METHODhB();
    int intValue =
        (int) (this.mcAA.MC_FIELDxD.MC_METHOD8O() * window.MC_METHODtJ() / window.MC_METHODqG());
    int intValue2 =
        (int) (this.mcAA.MC_FIELDxD.MC_METHOD9O() * window.MC_METHOD0O() / window.MC_METHODrG());
    float floatValue = 1.0F;
    if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
      floatValue = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
    }

    if (this.mccA != Vec3dAccess.getObject9()) {
      this.mccA = null;
    }

    if (this.mccA != null) {
      if (this.index == 1) {
        if (this.matchesInt(intValue, intValue2, floatValue)) {
          return;
        }

        this.mccA = null;
      }

      if (this.index == 2) {
        if (this.supportsInt(intValue, intValue2, floatValue)) {
          return;
        }

        this.mccA = null;
      }

      if (this.index == 3) {
        if (this.containsInt(intValue, intValue2, floatValue)) {
          return;
        }

        this.mccA = null;
      }
    }

    if (this.matchesInt(intValue, intValue2, floatValue)) {
      this.index = 1;
    } else if (this.supportsInt(intValue, intValue2, floatValue)) {
      this.index = 2;
    } else if (this.containsInt(intValue, intValue2, floatValue)) {
      this.index = 3;
    }

    this.mccA = (MC_CLASScA) Vec3dAccess.getObject9();
  }

  private boolean matchesInt(int intValue, int intValue2, float floatValue) {
    this.object2 = this.map.get(MCK_B);
    this.object = this.mcAA.MC_FIELDiB;
    this.map.put(MCK_B, this.matrixStackAccessor);
    this.mcAA.MC_FIELDiB = null;
    byte byteValue = 1;
    MC_CLASSbB guiGraphicsExtractor =
        (MC_CLASSbB) super.moduleManager.minecraftBridge.minecraftGameBridge.getObject();

    try {
      ((MC_CLASScA) Vec3dAccess.getObject9())
          .MC_METHOD$O(guiGraphicsExtractor, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    super.moduleManager.minecraftBridge.minecraftGameBridge.setObject(guiGraphicsExtractor);
    this.mcAA.MC_FIELDiB = (MC_CLASSCA) this.object;
    this.map.put(MCK_B, this.object2);
    return ((byteValue != 0));
  }

  private boolean supportsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSbB guiGraphicsExtractor =
        (MC_CLASSbB) super.moduleManager.minecraftBridge.minecraftGameBridge.getObject();
    byte byteValue = 1;
    if (this.mccA2 != Vec3dAccess.getObject9()) {
      this.mccA2 = null;
      this.mccA3 = null;
    }

    MC_CLASScA screen = (MC_CLASScA) Vec3dAccess.getObject9();

    try {
      if (this.mccA3 == null) {
        this.mccA2 = (MC_CLASScA) Vec3dAccess.getObject9();
        if (Vec3dAccess.getObject9() instanceof MC_CLASSSD) {
          this.mccA3 = new GuiRenderOptionsAccessHandler1_21_2(this.mcAA.MC_FIELDWA);
        } else if (Vec3dAccess.getObject9() instanceof MC_CLASSTD) {
          this.mccA3 =
              new GuiRenderOptionsAccessAdapter1_21_2(
                  this.mcAA.MC_FIELDWA,
                  this.mcAA.MC_FIELDWA.MC_FIELD4A.MC_METHOD_O(),
                  (Boolean) this.mcAA.MC_FIELDxB.MC_METHODAP().MC_METHODpG());
        }
      }

      if (this.mccA3 != null) {
        int guiScaledWidth = this.mcAA.MC_METHODhB().MC_METHODtJ();
        int guiScaledHeight = this.mcAA.MC_METHODhB().MC_METHOD0O();
        Vec3dAccess.updateObject(this.mccA3);
        if (((MC_CLASScA) Vec3dAccess.getObject9()).MC_FIELD9G != guiScaledWidth
            || ((MC_CLASScA) Vec3dAccess.getObject9()).MC_FIELD0G != guiScaledHeight) {
          super.moduleManager.minecraftBridge.gameScreenStateAccess.execute();
        }
      }

      ((MC_CLASScA) Vec3dAccess.getObject9())
          .MC_METHOD$O(guiGraphicsExtractor, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    super.moduleManager.minecraftBridge.minecraftGameBridge.setObject(guiGraphicsExtractor);
    Vec3dAccess.updateObject(screen);
    return ((byteValue != 0));
  }

  private boolean containsInt(int intValue, int intValue2, float floatValue) {
    MC_CLASSbB guiGraphicsExtractor =
        (MC_CLASSbB) super.moduleManager.minecraftBridge.minecraftGameBridge.getObject();
    byte byteValue = 1;

    try {
      ((MC_CLASScA) Vec3dAccess.getObject9())
          .MC_METHOD$O(guiGraphicsExtractor, intValue, intValue2, floatValue);
    } catch (Throwable exception) {
      byteValue = 0;
    }

    super.moduleManager.minecraftBridge.minecraftGameBridge.setObject(guiGraphicsExtractor);
    return ((byteValue != 0));
  }
}

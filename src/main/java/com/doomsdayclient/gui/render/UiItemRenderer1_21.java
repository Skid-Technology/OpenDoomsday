package com.doomsdayclient.gui.render;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASShC;
import net.minecraft.obf.MC_CLASSiB;

public class UiItemRenderer1_21 extends UiItemRendererAdapter1_21 {
  private static final int SIZE = 15728880;
  private final MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  private final MC_CLASSBB mcBB = new MC_CLASSBB();
  private final float[] floats = new float[4];

  public UiItemRenderer1_21(Object value) {
    super(value);
  }

  @Override
  public void update() {
    this.mcBB.MC_METHOD0F();
  }

  @Override
  public void onUpdate() {
    this.mcBB.MC_METHOD9F();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    this.mcBB.MC_METHOD$F(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyDouble(double x, double y2, double z) {
    this.mcBB.MC_METHOD_F(x, y2, z);
  }

  @Override
  public void setObject(Object sourceItem) {
    MC_CLASSaA itemStack = (MC_CLASSaA) sourceItem;
    if (!itemStack.MC_METHODxG()) {
      MC_CLASSVB bufferSource;
      (bufferSource = this.mcLA.MC_METHODAC().MC_METHODBC()).MC_METHODpC();
      MC_CLASSXB.MC_METHODlC();
      MC_CLASSXB.MC_METHODyG();
      ItemMeshBufferHelper itemMeshBufferHelper = new ItemMeshBufferHelper(bufferSource);
      System.arraycopy(DrawContextHelper.getFloatArray(), 0, this.floats, 0, 4);
      DrawContextHelper.updateFloat(1.0F, 1.0F, 1.0F, 1.0F);
      MC_CLASSiB model =
          this.mcLA
              .MC_METHODNC()
              .MC_METHODPC(itemStack, this.mcLA.MC_FIELDIA, this.mcLA.MC_FIELDLA, 0);
      this.mcBB.MC_METHOD0F();

      try {
        this.mcBB.MC_METHODzG(8.0F, 8.0F, 150.0F);
        this.mcBB.MC_METHOD$F(16.0F, -16.0F, 16.0F);
        int intValue;
        if ((intValue = model.MC_METHOD1G() ? 0 : 1) != 0) {
          MC_CLASShC.MC_METHODzF();
        }

        this.mcLA
            .MC_METHODNC()
            .MC_METHOD2G(
                itemStack,
                C.MC_FIELDlC,
                false,
                this.mcBB,
                itemMeshBufferHelper,
                15728880,
                MC_CLASS_C.MC_FIELDmC,
                model);
        MC_CLASS2A.MC_METHODYC();
        bufferSource.MC_METHODpC();
        MC_CLASS2A.MC_METHODqF();
        if (intValue != 0) {
          MC_CLASShC.MC_METHOD3G();
        }
      } finally {
        this.mcBB.MC_METHOD9F();
        DrawContextHelper.updateFloat(
            this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      }
    }
  }
}

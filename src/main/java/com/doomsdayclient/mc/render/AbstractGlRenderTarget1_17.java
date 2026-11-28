package com.doomsdayclient.mc.render;

import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import java.util.function.Supplier;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSkA;

public class AbstractGlRenderTarget1_17 extends AbstractGlRenderTarget {
  public MC_CLASSBA mcBA = new MC_CLASSBA();

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    float size2 = super.size;
    float length2 = super.length;
    float x = size2;
    float y = length2;

    try {
      MC_CLASSAA matrix4f = MC_CLASSfA.MC_METHODnE().MC_METHODzE();
      MC_CLASSAA matrix4f2 = MC_CLASSfA.MC_METHOD6A().MC_METHODzE();
      MC_CLASSAA matrix4f3;
      (matrix4f3 = new MC_CLASSAA()).MC_METHODrE();
      this.mcBA.MC_METHODxE(0.0F, 0.0F, -2000.0F);
      matrix4f3.MC_METHODvE(this.mcBA);
      MC_CLASSfA.MC_METHODnE().MC_METHODsE(matrix4f3);
      matrix4f3 = MC_CLASSAA.MC_METHOD4E(size2, -length2, 1000.0F, 3000.0F);
      MC_CLASSfA.MC_METHOD6A().MC_METHODsE(matrix4f3);
      MC_CLASSfA.MC_METHOD1E(this.getCapacity());
      MC_CLASSfA.MC_METHOD2E(0, this.getCapacity());
      MC_CLASSfA.MC_METHODqA((Supplier) PositionTexColorVertexFormat.buildObject());
      MC_CLASShA builder;
      MC_CLASSgA instance;
      (builder = (instance = MC_CLASSgA.MC_METHODiA()).MC_METHODjA())
          .MC_METHODkA(MC_CLASSiA.MC_FIELDTA, MC_CLASSkA.MC_FIELDUC);
      builder.MC_METHODlA(0.0, y, 0.0)
          .MC_METHOD5A(0.0F, 0.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      builder.MC_METHODlA(x, y, 0.0)
          .MC_METHOD5A(1.0F, 0.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      builder.MC_METHODlA(x, 0.0, 0.0)
          .MC_METHOD5A(1.0F, 1.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      builder.MC_METHODlA(0.0, 0.0, 0.0)
          .MC_METHOD5A(0.0F, 1.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      instance.MC_METHOD3E();
      MC_CLASSfA.MC_METHODnE().MC_METHODsE(matrix4f);
      MC_CLASSfA.MC_METHOD6A().MC_METHODsE(matrix4f2);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    float size2 = super.size;
    float length2 = super.length;
    float x = size2;
    float y = length2;

    try {
      MC_CLASSAA matrix4f = MC_CLASSfA.MC_METHODnE().MC_METHODzE();
      MC_CLASSAA matrix4f2 = MC_CLASSfA.MC_METHOD6A().MC_METHODzE();
      MC_CLASSAA matrix4f3;
      (matrix4f3 = new MC_CLASSAA()).MC_METHODrE();
      this.mcBA.MC_METHODxE(0.0F, 0.0F, -2000.0F);
      matrix4f3.MC_METHODvE(this.mcBA);
      MC_CLASSfA.MC_METHODnE().MC_METHODsE(matrix4f3);
      matrix4f3 = MC_CLASSAA.MC_METHOD4E(size2, -length2, 1000.0F, 3000.0F);
      MC_CLASSfA.MC_METHOD6A().MC_METHODsE(matrix4f3);
      MC_CLASSfA.MC_METHOD1E(this.getCapacity());
      MC_CLASSfA.MC_METHOD2E(0, this.getCapacity());
      MC_CLASSfA.MC_METHODqA((Supplier) PositionTexColorVertexFormat.buildObject());
      MC_CLASShA builder;
      MC_CLASSgA instance;
      (builder = (instance = MC_CLASSgA.MC_METHODiA()).MC_METHODjA())
          .MC_METHODkA(MC_CLASSiA.MC_FIELDTA, MC_CLASSkA.MC_FIELDUC);
      builder.MC_METHODlA(0.0, 0.0, 0.0)
          .MC_METHOD5A(0.0F, 0.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      builder.MC_METHODlA(0.0, y, 0.0)
          .MC_METHOD5A(0.0F, 1.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      builder.MC_METHODlA(x, y, 0.0)
          .MC_METHOD5A(1.0F, 1.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      builder.MC_METHODlA(x, 0.0, 0.0)
          .MC_METHOD5A(1.0F, 0.0F)
          .MC_METHOD4A(intValue, intValue2, intValue3, intValue4)
          .MC_METHODmA();
      instance.MC_METHOD3E();
      MC_CLASSfA.MC_METHODnE().MC_METHODsE(matrix4f);
      MC_CLASSfA.MC_METHOD6A().MC_METHODsE(matrix4f2);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  @Override
  public boolean isActive() {
    return false;
  }
}

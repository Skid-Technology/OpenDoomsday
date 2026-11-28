package com.doomsdayclient.gui.render;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSJA;
import org.joml.Matrix4f;

public class UiItemRenderer1_19_4 extends UiItemRendererAdapter1_19_4 {
  public MC_CLASSCA mcCA = new MC_CLASSCA();
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();
  public Matrix4f[] matrix4fs = new Matrix4f[8];
  public int color;

  public UiItemRenderer1_19_4(Object value) {
    super(value);

    for (int matrix4fIndex = 0; matrix4fIndex < this.matrix4fs.length; matrix4fIndex++) {
      this.matrix4fs[matrix4fIndex] = new Matrix4f();
    }
  }

  @Override
  public void update() {
    this.mcCA.MC_METHODIB();
  }

  @Override
  public void onUpdate() {
    this.mcCA.MC_METHODJB();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    this.mcCA.MC_METHODIA(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyDouble(double x, double y2, double z) {
    this.mcCA.MC_METHODQD(x, y2, z);
  }

  @Override
  public void setObject(Object object) {
    this.mcAA2.MC_METHODBA().MC_METHODCA(this.mcCA, (MC_CLASSDA) object, 0, 0);
  }

  @Override
  public void refresh() {
    this.matrix4fs[this.color++].set(MC_CLASSJA.MC_METHODGB());
    MC_CLASSJA.MC_METHODHB().MC_METHODIB();
  }

  @Override
  public void clearState() {
    MC_CLASSJA.MC_METHODGB().set(this.matrix4fs[--this.color]);
    MC_CLASSJA.MC_METHODHB().MC_METHODJB();
  }

  @Override
  public void execute2() {
    MC_CLASSJA.MC_METHODGB().identity();
    MC_CLASSJA.MC_METHODGB().translate(0.0F, 0.0F, -2000.0F);
    MC_CLASSJA.MC_METHODHB().MC_METHODKB().MC_METHODLB().set(MC_CLASSJA.MC_METHODGB());
    float width = this.mcAA2.MC_METHODFA().MC_METHODeA();
    float height = this.mcAA2.MC_METHODFA().MC_METHODKA();
    float floatValue = 3000.0F;
    float floatValue2 = 1000.0F;
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    DrawContextHelper.writeFloat(floatValue4, width, height, floatValue3, floatValue2, floatValue);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    MC_CLASSJA.MC_METHODGB().translate(floatValue, floatValue2, 0.0F);
    MC_CLASSJA.MC_METHODHB().MC_METHODKB().MC_METHODLB().translate(floatValue, floatValue2, 0.0F);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSJA.MC_METHODGB().scale(floatValue, floatValue2, floatValue3);
    MC_CLASSJA
        .MC_METHODHB()
        .MC_METHODKB()
        .MC_METHODLB()
        .scale(floatValue, floatValue2, floatValue3);
  }
}

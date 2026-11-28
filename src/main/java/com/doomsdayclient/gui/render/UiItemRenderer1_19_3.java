package com.doomsdayclient.gui.render;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSQA;
import org.joml.Matrix4f;

public class UiItemRenderer1_19_3 extends UiItemRendererAdapter1_19_4 {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODEA();
  public Matrix4f[] matrix4fs = new Matrix4f[8];
  public int color;

  public UiItemRenderer1_19_3(Object value) {
    super(value);

    for (int matrix4fIndex = 0; matrix4fIndex < this.matrix4fs.length; matrix4fIndex++) {
      this.matrix4fs[matrix4fIndex] = new Matrix4f();
    }
  }

  @Override
  public void update() {
    MC_CLASSQA.MC_METHODEB().MC_METHODHB();
  }

  @Override
  public void onUpdate() {
    MC_CLASSQA.MC_METHODEB().MC_METHODIB();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSQA.MC_METHODEB().MC_METHODMA(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyDouble(double x, double y2, double z) {
    MC_CLASSQA.MC_METHODEB().MC_METHODPD(x, y2, z);
  }

  @Override
  public void setObject(Object object) {
    this.mcHA.MC_METHODFA().MC_METHODGA((MC_CLASSJA) object, 0, 0);
  }

  @Override
  public void refresh() {
    this.matrix4fs[this.color++].set(MC_CLASSQA.MC_METHODGB());
    MC_CLASSQA.MC_METHODEB().MC_METHODHB();
  }

  @Override
  public void clearState() {
    MC_CLASSQA.MC_METHODGB().set(this.matrix4fs[--this.color]);
    MC_CLASSQA.MC_METHODEB().MC_METHODIB();
  }

  @Override
  public void execute2() {
    MC_CLASSQA.MC_METHODGB().identity();
    MC_CLASSQA.MC_METHODGB().translate(0.0F, 0.0F, -2000.0F);
    MC_CLASSQA.MC_METHODEB().MC_METHODJB().MC_METHODKB().set(MC_CLASSQA.MC_METHODGB());
    float width = this.mcHA.MC_METHODJA().MC_METHODiA();
    float height = this.mcHA.MC_METHODJA().MC_METHODOA();
    float floatValue = 3000.0F;
    float floatValue2 = 1000.0F;
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    DrawContextHelper.writeFloat(floatValue4, width, height, floatValue3, floatValue2, floatValue);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    MC_CLASSQA.MC_METHODGB().translate(floatValue, floatValue2, 0.0F);
    MC_CLASSQA.MC_METHODEB().MC_METHODJB().MC_METHODKB().translate(floatValue, floatValue2, 0.0F);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSQA.MC_METHODGB().scale(floatValue, floatValue2, floatValue3);
    MC_CLASSQA
        .MC_METHODEB()
        .MC_METHODJB()
        .MC_METHODKB()
        .scale(floatValue, floatValue2, floatValue3);
  }
}

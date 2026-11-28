package com.doomsdayclient.render;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASShG;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class TesselatorBackend1_21_2 extends TesselatorHelper {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public Matrix4f[] matrix4fs = new Matrix4f[256];
  public int count;
  public Matrix4f matrix4f;
  public Matrix4f matrix4f2;

  public TesselatorBackend1_21_2() {
    for (int matrix4fIndex = 0; matrix4fIndex < this.matrix4fs.length; matrix4fIndex++) {
      this.matrix4fs[matrix4fIndex] = new Matrix4f();
    }

    this.matrix4f = new Matrix4f();
    this.matrix4f2 = new Matrix4f();
  }

  @Override
  public void execute13() {}

  public static void initialize3() {
    MinecraftGameBridge.initialize4();
    MinecraftGameBridge.initialize5();
  }

  @Override
  public void refresh() {
    ((Matrix4f) Vec3dAccess.getObject18()).set(this.matrix4fs[--this.count]);
    initialize3();
  }

  @Override
  public void clearState() {
    this.matrix4fs[this.count++].set((Matrix4fc) Vec3dAccess.getObject18());
  }

  @Override
  public void reset2() {
    if (!super.dirty) {
      super.reset2();
    }
  }

  @Override
  public void reset3() {
    if (!super.dirty) {
      super.reset3();
    }
  }

  @Override
  public void reset4() {
    if (!super.dirty) {
      super.reset4();
    }
  }

  @Override
  public void reset5() {
    if (!super.dirty) {
      super.reset5();
    }
  }

  @Override
  public void tick() {
    Vec3dAccess.cleanup();
  }

  @Override
  public void update() {
    Vec3dAccess.initialize2();
  }

  @Override
  public void onUpdate() {
    MC_CLASSbG.MC_METHODoS();
  }

  @Override
  public void dispatch() {
    MC_CLASSbG.MC_METHODjT();
  }

  @Override
  public void execute10() {}

  @Override
  public void execute11() {}

  @Override
  public void execute8() {
    DrawContextHelper.initialize7();
  }

  @Override
  public void execute9() {
    DrawContextHelper.initialize8();
  }

  @Override
  public void execute6() {}

  @Override
  public void execute7() {}

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Matrix4f) Vec3dAccess.getObject18()).scale(floatValue, floatValue2, floatValue3);
    initialize3();
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Matrix4f) Vec3dAccess.getObject18()).translate(floatValue, floatValue2, floatValue3);
    initialize3();
  }

  @Override
  public void execute2() {
    MC_CLASSbG.MC_METHOD1M();
  }

  @Override
  public void execute3() {
    MC_CLASSbG.MC_METHODvM();
  }

  @Override
  public boolean isActive() {
    return super.dirty;
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    if (super.dirty) {
      MC_CLASSbG.MC_METHOD2M(intValue, intValue2, intValue3, intValue4);
    } else {
      GlStateGuard.draw(intValue, intValue2, intValue3, intValue4);
    }
  }

  @Override
  public void execute12() {}

  @Override
  public void execute14() {}

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    DrawContextHelper.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void execute5() {
    MC_CLASSHA camera = (MC_CLASSHA) Vec3dAccess.getObject11();
    Matrix4f matrix4f3;
    (matrix4f3 = (Matrix4f) Vec3dAccess.getObject18()).identity();
    matrix4f3.rotate(MC_CLASShG.MC_FIELDzF.MC_METHODxL(camera.MC_METHODUK()));
    matrix4f3.rotate(MC_CLASShG.MC_FIELD1F.MC_METHODxL(camera.MC_METHODVK() + 180.0F));
    initialize3();
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5;
    float floatValue6 =
        (float)
            MathHelper.getDouble13((floatValue5 = floatValue * (float) (Math.PI / 180.0)) / 2.0F);
    floatValue2 *= floatValue6;
    floatValue3 *= floatValue6;
    floatValue4 *= floatValue6;
    floatValue = (float) MathHelper.getDouble14(floatValue5 / 2.0F);
    ((Matrix4f) Vec3dAccess.getObject18())
        .rotate(floatValue, floatValue2, floatValue3, floatValue4);
    initialize3();
  }

  @Override
  public void execute4() {
    ((Matrix4f) Vec3dAccess.getObject18()).identity();
    initialize3();
  }

  @Override
  public void execute() {}

  @Override
  public void setFloat(float floatValue) {
    ((Matrix4f) Vec3dAccess.getObject18()).rotate(MC_CLASShG.MC_FIELDzF.MC_METHODxL(floatValue));
    initialize3();
  }

  @Override
  public void applyFloat(float floatValue) {
    ((Matrix4f) Vec3dAccess.getObject18()).rotate(MC_CLASShG.MC_FIELDPK.MC_METHODxL(floatValue));
    initialize3();
  }

  @Override
  public void onFloat(float floatValue) {
    ((Matrix4f) Vec3dAccess.getObject18()).rotate(MC_CLASShG.MC_FIELD1F.MC_METHODxL(floatValue));
    initialize3();
  }

  @Override
  public void writeFloat(float floatValue) {
    ((Matrix4f) Vec3dAccess.getObject18()).rotate(MC_CLASShG.MC_FIELDQK.MC_METHODxL(floatValue));
    initialize3();
  }

  @Override
  public void updateFloat(float floatValue) {
    ((Matrix4f) Vec3dAccess.getObject18()).rotate(MC_CLASShG.MC_FIELDRK.MC_METHODxL(floatValue));
    initialize3();
  }

  @Override
  public void setFloat2(float float2) {
    ((Matrix4f) Vec3dAccess.getObject18()).rotate(MC_CLASShG.MC_FIELDSK.MC_METHODxL(float2));
    initialize3();
  }

  @Override
  public void render() {
    if (!super.dirty) {
      super.render();
    } else {
      ((Matrix4f) Vec3dAccess.getObject18()).identity();
      ((Matrix4f) Vec3dAccess.getObject18()).translate(0.0F, 0.0F, -2000.0F);
      initialize3();
    }
  }

  @Override
  public void render(int intValue, int intValue2) {
    if (!super.dirty) {
      super.render(intValue, intValue2);
    } else {
      this.matrix4f.set((Matrix4fc) Vec3dAccess.getObject18());
      DrawContextHelper.setObject2(this.matrix4f2);
      float floatValue = intValue;
      float floatValue2 = intValue2;
      float floatValue3 = 3000.0F;
      float floatValue4 = 1000.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      DrawContextHelper.writeFloat(
          floatValue6, floatValue, floatValue2, floatValue5, floatValue4, floatValue3);
      ((Matrix4f) Vec3dAccess.getObject18()).identity();
      ((Matrix4f) Vec3dAccess.getObject18()).translate(0.0F, 0.0F, -2000.0F);
      DrawContextHelper.writeInt(0, 0, intValue, intValue2);
      initialize3();
    }
  }

  @Override
  public void draw() {
    if (!super.dirty) {
      super.draw();
    } else {
      DrawContextHelper.setObject3(this.matrix4f2);
      ((Matrix4f) Vec3dAccess.getObject18()).set(this.matrix4f);
      initialize3();
    }
  }
}

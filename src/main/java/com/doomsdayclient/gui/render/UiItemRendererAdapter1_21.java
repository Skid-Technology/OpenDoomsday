package com.doomsdayclient.gui.render;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbB;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class UiItemRendererAdapter1_21 extends UiItemRendererAdapter1_19_4 {
  public MC_CLASSbB mcbB;
  public Matrix4f[] matrix4fs = new Matrix4f[8];
  public Matrix4f[] matrix4fs2 = new Matrix4f[8];
  public int color;
  public Matrix4f matrix4f;

  public UiItemRendererAdapter1_21(Object value) {
    super(value);

    for (int matrix4fIndex = 0; matrix4fIndex < this.matrix4fs.length; matrix4fIndex++) {
      this.matrix4fs[matrix4fIndex] = new Matrix4f();
      this.matrix4fs2[matrix4fIndex] = new Matrix4f();
    }

    this.matrix4f = new Matrix4f();
  }

  @Override
  public void update() {
    if (this.mcbB == null) {
      this.mcbB = (MC_CLASSbB) MinecraftGameBridge.getObject7();
    }

    MinecraftGameBridge.setObject5(this.mcbB);
    MinecraftGameBridge.setObject6(this.mcbB);
  }

  @Override
  public void onUpdate() {
    MinecraftGameBridge.setObject7(this.mcbB);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSbB mcbB2 = this.mcbB;
    MinecraftGameBridge.updateObject(mcbB2, floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    MC_CLASSbB mcbB2 = this.mcbB;
    MinecraftGameBridge.updateObject(mcbB2, doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public void render(MC_CLASS_A itemStack, Integer intValue) {
    if (this.mcbB == null) {
      this.mcbB = (MC_CLASSbB) MinecraftGameBridge.getObject7();
    }

    MinecraftGameBridge.setObject5(this.mcbB);
    super.render(itemStack, intValue);
  }

  @Override
  public void setObject(Object object) {
    if (this.mcbB == null) {
      this.mcbB = (MC_CLASSbB) MinecraftGameBridge.getObject7();
    }

    MinecraftGameBridge.setObject5(this.mcbB);
    this.mcbB.MC_METHODsS((MC_CLASS_A) object, 0, 0);
    MinecraftGameBridge.setObject5(this.mcbB);
  }

  @Override
  public boolean isActive() {
    return true;
  }

  @Override
  public void refresh() {
    DrawContextHelper.setObject2(this.matrix4fs2[this.color]);
    this.matrix4fs[this.color].set((Matrix4fc) Vec3dAccess.getObject18());
    this.color++;
    MinecraftGameBridge.initialize2();
  }

  @Override
  public void clearState() {
    this.color--;
    DrawContextHelper.setObject3(this.matrix4fs2[this.color]);
    ((Matrix4f) Vec3dAccess.getObject18()).set(this.matrix4fs[this.color]);
    MinecraftGameBridge.initialize3();
  }

  @Override
  public void execute2() {
    ((Matrix4f) Vec3dAccess.getObject18()).identity();
    ((Matrix4f) Vec3dAccess.getObject18()).translate(0.0F, 0.0F, -2000.0F);
    MinecraftGameBridge.initialize4();
    int width = super.mcAA.MC_METHODhB().MC_METHODqG();
    int height = super.mcAA.MC_METHODhB().MC_METHODrG();
    float floatValue = width;
    float floatValue2 = height;
    float floatValue3 = 3000.0F;
    float floatValue4 = 1000.0F;
    float floatValue5 = 0.0F;
    float floatValue6 = 0.0F;
    DrawContextHelper.writeFloat(
        floatValue6, floatValue, floatValue2, floatValue5, floatValue4, floatValue3);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    ((Matrix4f) Vec3dAccess.getObject18()).translate(floatValue, floatValue2, 0.0F);
    MinecraftGameBridge.initialize4();
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Matrix4f) Vec3dAccess.getObject18()).scale(floatValue, floatValue2, floatValue3);
    MinecraftGameBridge.initialize4();
  }
}

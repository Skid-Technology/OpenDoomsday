package com.doomsdayclient.render;

import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASShG;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class GlMatrixHelper1_19_3 extends GlMatrixHelperAdapter1_19_3 {
  public Matrix4f matrix4f = new Matrix4f();

  @Override
  public void update() {
    synchronized (floatBuffer2) {
      Matrix4f matrix4f2 = (Matrix4f) Vec3dAccess.getObject18();
      Matrix4f matrix4f3 = new Matrix4f(matrix4f2);
      MC_CLASSAA.MC_METHODuA();
      MC_CLASSHA camera = (MC_CLASSHA) Vec3dAccess.getObject11();
      matrix4f2.identity();
      matrix4f2.rotate(MC_CLASShG.MC_FIELDzF.MC_METHODxL(camera.MC_METHODUK()));
      matrix4f2.rotate(MC_CLASShG.MC_FIELD1F.MC_METHODxL(camera.MC_METHODVK() + 180.0F));
      DrawContextHelper.setObject2(floatBuffer2);
      matrix4f2.get(floatBuffer);
      matrix4f2.set(matrix4f3);
    }

    super.update();
  }

  @Override
  public void onUpdate() {
    this.matrix4f.set((Matrix4fc) Vec3dAccess.getObject18());
  }

  @Override
  public void dispatch() {
    ((Matrix4f) Vec3dAccess.getObject18()).set(this.matrix4f);
    initialize();
  }

  public static void initialize() {
    MinecraftGameBridge.initialize4();
    MinecraftGameBridge.initialize5();
  }

  @Override
  public void setFloat(float floatValue) {
    ((Matrix4f) Vec3dAccess.getObject18()).identity();
    ((Matrix4f) Vec3dAccess.getObject18()).scale(floatValue, floatValue, 1.0F);
    ((Matrix4f) Vec3dAccess.getObject18()).translate(0.0F, 0.0F, -2000.0F);
    initialize();
  }
}

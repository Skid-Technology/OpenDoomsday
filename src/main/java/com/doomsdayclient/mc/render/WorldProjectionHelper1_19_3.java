package com.doomsdayclient.mc.render;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import java.nio.Buffer;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASShG;
import net.minecraft.obf.MC_CLASSmB;
import org.joml.Matrix4f;

public class WorldProjectionHelper1_19_3 extends WorldProjectionHelper {
  public Matrix4f matrix4f = new Matrix4f();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public void tick() {
    ((Buffer) super.floatBuffer).clear();
    ((Buffer) super.floatBuffer2).clear();
    MC_CLASSHA camera = (MC_CLASSHA) Vec3dAccess.getObject11();
    this.matrix4f.identity();
    this.matrix4f.rotate(MC_CLASShG.MC_FIELDzF.MC_METHODxL(camera.MC_METHODUK()));
    this.matrix4f.rotate(MC_CLASShG.MC_FIELD1F.MC_METHODxL(camera.MC_METHODVK() + 180.0F));
    this.matrix4f.get(super.floatBuffer);
    DrawContextHelper.setObject2(super.floatBuffer2);
    super.cameraViewportData.appendFloatBuffer(super.floatBuffer);
    super.cameraViewportData2.appendFloatBuffer(super.floatBuffer2);
  }

  public boolean matchesMcmB(MC_CLASSmB aabb) {
    return this.matchesDouble(
        aabb.MC_FIELDhB,
        aabb.MC_FIELDfB,
        aabb.MC_FIELDrB,
        aabb.MC_FIELDgB,
        aabb.MC_FIELDeB,
        aabb.MC_FIELDqB);
  }

  @Override
  public boolean matchesObject(Object aabb) {
    return this.matchesMcmB((MC_CLASSmB) aabb);
  }

  @Override
  public void execute() {
    MC_CLASSDA position = this.mcAA.MC_METHODDI().MC_FIELD8D.MC_METHODEI();
    this.applyDouble(position.MC_FIELDlA, position.MC_FIELDmA, position.MC_FIELDnA);
  }

  public boolean matchesMcMA(MC_CLASSMA blockPos) {
    return this.matchesDouble(
        blockPos.MC_METHODlC(),
        blockPos.MC_METHODmC(),
        blockPos.MC_METHODnC(),
        blockPos.MC_METHODlC() + 1,
        blockPos.MC_METHODmC() + 1,
        blockPos.MC_METHODnC() + 1);
  }

  @Override
  public boolean supportsObject(Object blockPos) {
    return this.matchesMcMA((MC_CLASSMA) blockPos);
  }
}

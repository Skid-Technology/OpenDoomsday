package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.PositionColorQuadFormat;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSlC;
import net.vulkanmod.gl.VkGlTexture;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

public final class VulkanOverlayPass1_21_4 extends VulkanOverlayPass {
  private static final int OFFSET = 1;
  private static final int DELAY = 771;
  private final Matrix4f matrix4f =
      new Matrix4f().setOrtho(0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, true);
  private VkGlTexture vkGlTexture;
  private int index;

  @Override
  public final void update() {
    int intValue;
    VkGlTexture.bindIdToImage(
        intValue = VkGlTexture.genTextureId(), super.framebuffer.getColorAttachment());
    this.vkGlTexture = VkGlTexture.getTexture(intValue);
    this.index = VkGlTexture.genTextureId();
    VkGlTexture.bindIdToImage(this.index, super.framebuffer2.getColorAttachment());
  }

  @Override
  public final void refresh() {
    this.vkGlTexture = null;
    this.index = 0;
  }

  @Override
  public final void execute() {
    DrawContextHelper.setObject4(PositionColorQuadFormat.buildObject());
    MC_CLASS4A.MC_METHODFC(0, this.index);
    MC_CLASS4A.MC_METHOD8B(1.0F, 1.0F, 1.0F, 1.0F);
    MC_CLASS4A.MC_METHOD2D();
    MC_CLASS4A.MC_METHODwG(1, 771, 1, 771);
    MC_CLASS4A.MC_METHOD4D();
    MC_CLASS4A.MC_METHODxG(false);
    MC_CLASS4A.MC_METHODlG();
    MC_CLASS4A.MC_METHODmG(this.matrix4f, MC_CLASSlC.MC_FIELDpC);
    Matrix4fStack modelViewStack;
    (modelViewStack = MC_CLASS4A.MC_METHODyG()).pushMatrix();
    modelViewStack.identity();

    try {
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDbB))
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 1.0F)
          .execute();
      poseStackOps.createPoseStackOps(1.0F, 0.0F, 0.0F).createPoseStackOps(1.0F, 1.0F).execute();
      poseStackOps.createPoseStackOps(1.0F, 1.0F, 0.0F).createPoseStackOps(1.0F, 0.0F).execute();
      poseStackOps.createPoseStackOps(0.0F, 1.0F, 0.0F).createPoseStackOps(0.0F, 0.0F).execute();
      PoseStackProvider.resetState();
    } finally {
      modelViewStack.popMatrix();
      MC_CLASS4A.MC_METHODnG();
      MC_CLASS4A.MC_METHODxG(true);
      MC_CLASS4A.MC_METHODFE();
      MC_CLASS4A.MC_METHOD3D();
      MC_CLASS4A.MC_METHODjG();
    }
  }

  public final VkGlTexture getColorAttachment() {
    return this.vkGlTexture;
  }
}

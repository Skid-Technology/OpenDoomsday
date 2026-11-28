package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.PositionColorQuadFormat;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASSOD;
import net.vulkanmod.gl.VkGlTexture;
import net.vulkanmod.vulkan.texture.VulkanImage;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

public final class VulkanOverlayPass1_21 extends VulkanOverlayPass {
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
    MC_CLASS2A.MC_METHODTH(0, this.index);
    MC_CLASS2A.MC_METHODJD(1.0F, 1.0F, 1.0F, 1.0F);
    MC_CLASS2A.MC_METHODWC();
    MC_CLASS2A.MC_METHODUH(1, 771, 1, 771);
    MC_CLASS2A.MC_METHODYC();
    MC_CLASS2A.MC_METHODVH(false);
    MC_CLASS2A.MC_METHODWH();
    MC_CLASS2A.MC_METHODXH(this.matrix4f, MC_CLASSOD.MC_FIELDpC);
    Matrix4fStack modelViewStack;
    (modelViewStack = MC_CLASS2A.MC_METHODJH()).pushMatrix();
    modelViewStack.identity();
    MC_CLASS2A.MC_METHODoA();

    try {
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDDC))
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 1.0F)
          .execute();
      poseStackOps.createPoseStackOps(1.0F, 0.0F, 0.0F).createPoseStackOps(1.0F, 1.0F).execute();
      poseStackOps.createPoseStackOps(1.0F, 1.0F, 0.0F).createPoseStackOps(1.0F, 0.0F).execute();
      poseStackOps.createPoseStackOps(0.0F, 1.0F, 0.0F).createPoseStackOps(0.0F, 0.0F).execute();
      PoseStackProvider.resetState();
    } finally {
      modelViewStack.popMatrix();
      MC_CLASS2A.MC_METHODoA();
      MC_CLASS2A.MC_METHODYH();
      MC_CLASS2A.MC_METHODVH(true);
      MC_CLASS2A.MC_METHODqF();
      MC_CLASS2A.MC_METHODXC();
      MC_CLASS2A.MC_METHODvG();
    }
  }

  public final VkGlTexture getColorAttachment() {
    return this.vkGlTexture;
  }

  public final VulkanImage getDepthAttachment() {
    return super.framebuffer != null ? super.framebuffer.getDepthAttachment() : null;
  }
}

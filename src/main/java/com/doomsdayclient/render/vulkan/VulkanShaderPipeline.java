package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.FramebufferIdAccess;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS3I;
import net.minecraft.obf.MC_CLASSJB;
import net.vulkanmod.gl.GlTexture;
import net.vulkanmod.gl.VkGlTexture;
import net.vulkanmod.render.engine.VkGpuTexture;
import net.vulkanmod.vulkan.Renderer;
import net.vulkanmod.vulkan.device.DeviceManager;
import net.vulkanmod.vulkan.queue.GraphicsQueue;
import net.vulkanmod.vulkan.queue.Queue;
import net.vulkanmod.vulkan.texture.ImageUtil;
import net.vulkanmod.vulkan.texture.VulkanImage;
import net.vulkanmod.vulkan.texture.VulkanImage.Builder;

public class VulkanShaderPipeline extends ShaderUniformBridge {
  private boolean enabled;
  private MemberAccessorBase memberAccessorBase;
  private MemberAccessorBase memberAccessorBase2;
  private boolean active;
  private Boolean booleanRef;

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3) {
    VulkanImage vulkanImage = new Builder(intValue2, intValue3).setFormat(37).createVulkanImage();

    try {
      GlTexture.setVulkanImage(intValue, vulkanImage);
    } catch (Throwable exception) {
      VkGlTexture.setVulkanImage(intValue, vulkanImage);
    }
  }

  @Override
  public Object createObject(Object framebufferTarget, Object nativeImage) {
    MC_CLASSJB renderTarget =
        (MC_CLASSJB)
            (framebufferTarget instanceof FramebufferTarget
                ? ((FramebufferTarget) framebufferTarget).getObject()
                : framebufferTarget);
    int intValue = FramebufferIdAccess.findInt(renderTarget);
    int width = renderTarget.MC_FIELD0D;
    int height = renderTarget.MC_FIELD$D;
    MC_CLASS3I nativeImage2;
    if (nativeImage == null) {
      nativeImage2 = new MC_CLASS3I(width, height, false);
    } else {
      nativeImage2 = (MC_CLASS3I) nativeImage;
    }

    VkGlTexture.bindTexture(intValue);
    this.update();
    MinecraftGameBridge.setObject8(nativeImage2);
    return nativeImage2;
  }

  @Override
  public boolean matchesObject(Object texture2, Object buffer2, int intValue, int intValue2) {
    net.vulkanmod.render.engine.VkGpuBuffer buffer =
        (net.vulkanmod.render.engine.VkGpuBuffer) buffer2;
    net.vulkanmod.render.engine.VkGpuTexture texture =
        (net.vulkanmod.render.engine.VkGpuTexture) texture2;
    try {
      this.update();
      ImageUtil.copyImageToBuffer(
          texture.getVulkanImage(),
          buffer.getBuffer(),
          0,
          intValue,
          intValue2,
          0,
          0,
          0L,
          intValue,
          intValue2);
      return true;
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return false;
    }
  }

  @Override
  public void setObject(Object object) {
    Renderer instance;
    if ((instance = Renderer.getInstance()) != null) {
      instance.endRenderPass();
    }

    VulkanImage image = ((VkGpuTexture) object).getVulkanImage();
    if (image != null) {
      image.readOnlyLayout();
    }
  }

  @Override
  public boolean isActive() {
    if (this.enabled) {
      return true;
    } else {
      try {
        if (!Renderer.isRecording()) {
          return false;
        }

        Renderer.getInstance().getMainPass().rebindMainTarget();
      } catch (LinkageError linkageError) {
        this.enabled = true;
      }

      return true;
    }
  }

  @Override
  public int getInt(Object vkGpuTexture) {
    return ((VkGpuTexture) vkGpuTexture).glId();
  }

  @Override
  public void execute() {
    this.update();
  }

  private void update() {
    Renderer instance;
    (instance = Renderer.getInstance()).flushCmds();
    if (!this.active) {
      this.active = true;
      MemberDescriptorPair memberDescriptorPa =
          Reflector.createMemberDescriptorPa(
              Renderer.class,
              StringTable.STR_BOUNDPIPELINE,
              StringTable.STR_LNET_VULKANMOD_VULKAN_SHADER_PIPEL,
              false);
      MemberDescriptorPair memberDescriptorPa2 =
          Reflector.createMemberDescriptorPa(
              Renderer.class, StringTable.STR_BOUNDPIPELINEHANDLE, StringTable.STR_J2, false);
      if (memberDescriptorPa != null) {
        this.memberAccessorBase = Reflector.getJvmMemberAccessor(memberDescriptorPa);
      }

      if (memberDescriptorPa2 != null) {
        this.memberAccessorBase2 = Reflector.getJvmMemberAccessor(memberDescriptorPa2);
      }
    }

    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(instance, null);
    }

    if (this.memberAccessorBase2 != null) {
      this.memberAccessorBase2.writeObject(instance, 0L);
    }
  }

  @Override
  public Object getObject(int intValue) {
    return VkGlTexture.getTexture(intValue);
  }

  @Override
  public boolean isValid() {
    if (this.booleanRef == null) {
      this.booleanRef =
          Reflector.createReflectionBinding(
                  Renderer.class,
                  StringTable.STR_BEGINRENDERPASS,
                  StringTable.STR_LNET_VULKANMOD_VULKAN_FRAMEBUFFER,
                  false)
              != null;
    }

    return this.booleanRef;
  }

  @Override
  public Object getObject() {
    GraphicsQueue graphicsQueue = DeviceManager.getGraphicsQueue();
    return this.isValid() ? graphicsQueue.vkQueue() : graphicsQueue.queue();
  }

  @Override
  public int getInt() {
    return Queue.getQueueFamilies().graphicsFamily;
  }

  @Override
  public Object readObject() {
    return DeviceManager.getGraphicsQueue();
  }
}

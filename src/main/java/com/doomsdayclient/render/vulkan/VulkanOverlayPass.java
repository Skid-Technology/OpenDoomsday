package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.vulkanmod.vulkan.Renderer;
import net.vulkanmod.vulkan.framebuffer.Framebuffer;
import net.vulkanmod.vulkan.framebuffer.RenderPass;
import net.vulkanmod.vulkan.framebuffer.RenderPass.Builder;
import net.vulkanmod.vulkan.framebuffer.SwapChain;
import net.vulkanmod.vulkan.pass.MainPass;
import net.vulkanmod.vulkan.texture.VTextureSelector;
import net.vulkanmod.vulkan.texture.VulkanImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkClearColorValue;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkImageBlit;
import org.lwjgl.vulkan.VkImageCopy;
import org.lwjgl.vulkan.VkImageCopy.Buffer;
import org.lwjgl.vulkan.VkImageSubresourceRange;

public abstract class VulkanOverlayPass extends VulkanOverlayPassBase implements MainPass {
  public static final int INDEX = 2;
  public static final int COUNT = 5;
  public static final int SIZE = 6;
  public static final int LENGTH = 7;
  public static final int CAPACITY = 1000001002;
  private static final int OFFSET = 0;
  private static final int DELAY = 2;
  private static final int TICKS = 0;
  public static final int COLOR = 37;
  public MainPass mainPass;
  public boolean active;
  private boolean visible;
  private boolean initialized;
  private boolean running;
  private int index;
  public Framebuffer framebuffer;
  public Framebuffer framebuffer2;
  private Framebuffer framebuffer3;
  public Framebuffer framebuffer4;
  private Framebuffer framebuffer5;
  private RenderPass renderPass;
  private RenderPass renderPass2;
  private RenderPass renderPass3;
  private RenderPass renderPass4;
  private Framebuffer framebuffer6;

  public static boolean isValid() {
    return ShaderUniformBridge.getShaderUniformBridg().isValid();
  }

  private static void applyRenderPass(RenderPass renderPass5, Framebuffer framebuffer7) {
    if (isValid()) {
      Renderer.getInstance().beginRenderPass(renderPass5, framebuffer7);
    } else {
      Renderer.getInstance().beginRendering(renderPass5, framebuffer7);
    }
  }

  private static boolean matchesSwapChain(SwapChain swapChain) {
    return !(swapChain == null || isValid() && !swapChain.hasImages());
  }

  public abstract void update();

  public abstract void refresh();

  public abstract void execute();

  @Override
  public void clearState() {
    Renderer instance;
    MainPass mainPass2 = (instance = Renderer.getInstance()).getMainPass();
    this.visible = false;
    if (mainPass2 != this) {
      this.mainPass = mainPass2;
      if (this.framebuffer == null) {
        this.reset6();
      }

      this.initialized = false;
      this.active = Renderer.isRecording();
      instance.setMainPass(this);
    }
  }

  @Override
  public void reset2() {
    if (Renderer.getInstance().getMainPass() == this) {
      if (Renderer.isRecording()) {
        this.visible = true;
      } else {
        this.reset5();
      }
    }
  }

  private void reset5() {
    this.visible = false;
    this.active = false;
    this.initialized = false;
    this.index = 0;
    enabled = false;
    Renderer.getInstance().setMainPass(this.mainPass);
    this.reset7();
  }

  @Override
  public void render() {
    if (this.index++ <= 0) {
      if (!this.active && this.initialized && this.framebuffer != null) {
        VkCommandBuffer commandBuffer = Renderer.getCommandBuffer();
        Renderer.getInstance().endRenderPass(commandBuffer);
        if (!this.running) {
          Throwable exception = null;

          {
            MemoryStack memoryStack = MemoryStack.stackPush();

            try {
              VulkanImage colorAttachment;
              (colorAttachment = this.framebuffer2.getColorAttachment())
                  .transitionImageLayout(memoryStack, commandBuffer, 7);
              VkImageSubresourceRange vkImageSubresourceRange =
                  VkImageSubresourceRange.calloc(memoryStack)
                      .aspectMask(1)
                      .levelCount(1)
                      .layerCount(1);
              VK10.vkCmdClearColorImage(
                  commandBuffer,
                  colorAttachment.getId(),
                  7,
                  VkClearColorValue.calloc(memoryStack),
                  vkImageSubresourceRange);
            } finally {
              if (memoryStack != null) {
                memoryStack.close();
              }
            }
          }

          this.running = true;
        }

        this.framebuffer6 = this.framebuffer3;
        enabled = true;
        this.rebindMainTarget();
      }
    }
  }

  @Override
  public void reset3() {
    if (this.index > 0 && --this.index <= 0) {
      if (this.framebuffer6 == this.framebuffer3) {
        this.framebuffer6 = this.framebuffer;
        enabled = false;
        this.rebindMainTarget();
      }
    }
  }

  @Override
  public boolean createBoolean() {
    if (!this.active && this.initialized && this.framebuffer != null) {
      if (this.index > 0) {
        this.index = 1;
        this.reset3();
      }

      Renderer instance = Renderer.getInstance();
      VkCommandBuffer commandBuffer = Renderer.getCommandBuffer();
      instance.endRenderPass(commandBuffer);
      Throwable exception = null;

      {
        MemoryStack memoryStack = MemoryStack.stackPush();

        try {
          VulkanImage colorAttachment = this.framebuffer.getColorAttachment();
          VulkanImage colorAttachment2 = this.framebuffer4.getColorAttachment();
          colorAttachment.transitionImageLayout(memoryStack, commandBuffer, 6);
          colorAttachment2.transitionImageLayout(memoryStack, commandBuffer, 7);
          Buffer buffer;
          (buffer = VkImageCopy.calloc(1, memoryStack)).srcSubresource().set(1, 0, 0, 1);
          buffer.dstSubresource().set(1, 0, 0, 1);
          buffer.extent().set(this.framebuffer.getWidth(), this.framebuffer.getHeight(), 1);
          VK10.vkCmdCopyImage(
              commandBuffer, colorAttachment.getId(), 6, colorAttachment2.getId(), 7, buffer);
          if (this.running) {
            this.framebuffer2
                .getColorAttachment()
                .transitionImageLayout(memoryStack, commandBuffer, 5);
          }
        } finally {
          if (memoryStack != null) {
            memoryStack.close();
          }
        }
      }

      if (this.running) {
        this.framebuffer6 = this.framebuffer5;

        try {
          this.rebindMainTarget();
          this.execute();
        } finally {
          this.framebuffer6 = this.framebuffer;
        }

        instance.endRenderPass(commandBuffer);
      }

      exception = null;

      {
        MemoryStack memoryStack2 = MemoryStack.stackPush();

        try {
          this.framebuffer4
              .getColorAttachment()
              .transitionImageLayout(memoryStack2, commandBuffer, 6);
        } finally {
          if (memoryStack2 != null) {
            memoryStack2.close();
          }
        }

        return true;
      }
    } else {
      return false;
    }
  }

  @Override
  public long getLong() {
    return this.framebuffer4 != null ? this.framebuffer4.getColorAttachment().getId() : 0L;
  }

  @Override
  public int getInt() {
    return this.framebuffer4 != null ? this.framebuffer4.getWidth() : 0;
  }

  @Override
  public int readInt() {
    return this.framebuffer4 != null ? this.framebuffer4.getHeight() : 0;
  }

  @Override
  public int buildInt() {
    return 37;
  }

  @Override
  public void reset4() {
    Renderer instance;
    if ((instance = Renderer.getInstance()) == null || instance.getMainPass() != this) {
      this.reset7();
    } else if (Renderer.isRecording()) {
      this.visible = true;
    } else {
      this.reset5();
    }
  }

  public void begin(VkCommandBuffer vkCommandBuffer, MemoryStack memoryStack) {
    this.active = false;
    if (this.framebuffer == null) {
      this.reset6();
    }

    this.framebuffer6 = this.framebuffer;
    this.running = false;
    this.index = 0;
    enabled = false;
    this.initialized = true;
    this.framebuffer.getColorAttachment().transitionImageLayout(memoryStack, vkCommandBuffer, 2);
    applyRenderPass(this.renderPass, this.framebuffer);
    Renderer.setViewport(
        0, 0, this.framebuffer.getWidth(), this.framebuffer.getHeight(), memoryStack);
    VK10.vkCmdSetScissor(vkCommandBuffer, 0, this.framebuffer.scissor(memoryStack));
  }

  @Override
  public void end(VkCommandBuffer vkCommandBuffer) {
    if (this.active) {
      this.mainPass.end(vkCommandBuffer);
      if (this.visible) {
        this.reset5();
      }
    } else {
      Renderer instance;
      (instance = Renderer.getInstance()).endRenderPass(vkCommandBuffer);
      if (this.initialized) {
        Throwable exception = null;

        {
          MemoryStack memoryStack = MemoryStack.stackPush();

          try {
            this.render(vkCommandBuffer, memoryStack, instance.getSwapChain());
          } finally {
            if (memoryStack != null) {
              memoryStack.close();
            }
          }
        }
      }

      this.initialized = false;
      enabled = false;
      int intValue;
      if ((intValue = VK10.vkEndCommandBuffer(vkCommandBuffer)) != 0) {
        throw new ClientIllegalStateException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_END_COMMAND_BUFFER)
                .appendInt(intValue));
      } else {
        if (this.visible) {
          this.reset5();
        }
      }
    }
  }

  private void render(
      VkCommandBuffer vkCommandBuffer, MemoryStack memoryStack, SwapChain swapChain) {
    if (matchesSwapChain(swapChain) && (!isValid() || swapChain.isAcquired())) {
      VulkanImage colorAttachment = this.framebuffer.getColorAttachment();
      VulkanImage colorAttachment2 = swapChain.getColorAttachment();
      colorAttachment.transitionImageLayout(memoryStack, vkCommandBuffer, 6);
      colorAttachment2.transitionImageLayout(memoryStack, vkCommandBuffer, 7);
      long id = colorAttachment.getId();
      int width = this.framebuffer.getWidth();
      int height = this.framebuffer.getHeight();
      long id2 = colorAttachment2.getId();
      int height2 = swapChain.getHeight();
      int width2 = swapChain.getWidth();
      org.lwjgl.vulkan.VkImageBlit.Buffer buffer;
      (buffer = VkImageBlit.calloc(1, memoryStack)).srcSubresource().set(1, 0, 0, 1);
      buffer.srcOffsets(0).set(0, 0, 0);
      buffer.srcOffsets(1).set(width, height, 1);
      buffer.dstSubresource().set(1, 0, 0, 1);
      buffer.dstOffsets(0).set(0, 0, 0);
      buffer.dstOffsets(1).set(width2, height2, 1);
      VK10.vkCmdBlitImage(vkCommandBuffer, id, 6, id2, 7, buffer, 1);
      colorAttachment2.transitionImageLayout(memoryStack, vkCommandBuffer, 1000001002);
    }
  }

  @Override
  public void cleanUp() {
    if (this.mainPass != null) {
      this.mainPass.cleanUp();
    }

    this.reset7();
  }

  @Override
  public void onResize() {
    if (this.mainPass != null) {
      this.mainPass.onResize();
    }

    this.reset7();
    this.reset6();
  }

  @Override
  public void rebindMainTarget() {
    if (this.active) {
      this.mainPass.rebindMainTarget();
    } else {
      Renderer instance = Renderer.getInstance();
      Framebuffer framebuffer7;
      RenderPass renderPass5 =
          (framebuffer7 = this.framebuffer6 != null ? this.framebuffer6 : this.framebuffer)
                  == this.framebuffer3
              ? this.renderPass3
              : (framebuffer7 == this.framebuffer5 ? this.renderPass4 : this.renderPass2);
      RenderPass boundRenderPass = instance.getBoundRenderPass();
      if (instance.getBoundFramebuffer() != framebuffer7
          || boundRenderPass != renderPass5
              && (framebuffer7 != this.framebuffer || boundRenderPass != this.renderPass)) {
        instance.endRenderPass(Renderer.getCommandBuffer());
        applyRenderPass(renderPass5, framebuffer7);
      }
    }
  }

  @Override
  public void bindAsTexture() {
    if (this.active) {
      this.mainPass.bindAsTexture();
    } else {
      Renderer instance = Renderer.getInstance();
      VkCommandBuffer commandBuffer = Renderer.getCommandBuffer();
      RenderPass boundRenderPass;
      if ((boundRenderPass = instance.getBoundRenderPass()) == this.renderPass
          || boundRenderPass == this.renderPass2
          || boundRenderPass == this.renderPass3
          || boundRenderPass == this.renderPass4) {
        instance.endRenderPass(commandBuffer);
      }

      Throwable exception = null;

      {
        MemoryStack memoryStack = MemoryStack.stackPush();

        try {
          this.framebuffer
              .getColorAttachment()
              .transitionImageLayout(memoryStack, commandBuffer, 5);
        } finally {
          if (memoryStack != null) {
            memoryStack.close();
          }
        }
      }

      VTextureSelector.bindTexture(this.framebuffer.getColorAttachment());
    }
  }

  public Framebuffer getMainFramebuffer() {
    return this.framebuffer;
  }

  private void reset6() {
    SwapChain swapChain;
    boolean flag;
    int intValue =
        (flag = matchesSwapChain(swapChain = Renderer.getInstance().getSwapChain()))
            ? swapChain.getWidth()
            : 10;
    int intValue2 = flag ? swapChain.getHeight() : 10;
    this.framebuffer = Framebuffer.builder(intValue, intValue2, 1, true).setFormat(37).build();
    this.framebuffer2 = Framebuffer.builder(intValue, intValue2, 1, false).setFormat(37).build();
    this.framebuffer3 =
        Framebuffer.builder(
                this.framebuffer2.getColorAttachment(), this.framebuffer.getDepthAttachment())
            .build();
    this.framebuffer4 = Framebuffer.builder(intValue, intValue2, 1, false).setFormat(37).build();
    this.framebuffer5 =
        Framebuffer.builder(
                this.framebuffer4.getColorAttachment(), this.framebuffer.getDepthAttachment())
            .build();
    this.renderPass = createRenderPass(this.framebuffer, 2);
    this.renderPass2 = createRenderPass(this.framebuffer, 0);
    this.renderPass3 = createRenderPass(this.framebuffer3, 0);
    this.renderPass4 = createRenderPass(this.framebuffer5, 0);
    this.framebuffer6 = this.framebuffer;
    this.update();
  }

  private static RenderPass createRenderPass(Framebuffer framebuffer7, int intValue) {
    Builder builder;
    (builder = RenderPass.builder(framebuffer7)).getColorAttachmentInfo().setOps(intValue, 0);
    builder.getColorAttachmentInfo().setFinalLayout(2);
    builder.getDepthAttachmentInfo().setOps(intValue, 0);
    return builder.build();
  }

  private void reset7() {
    if (this.framebuffer != null) {
      this.refresh();
      this.renderPass.cleanUp();
      this.renderPass2.cleanUp();
      this.renderPass3.cleanUp();
      this.renderPass4.cleanUp();
      this.framebuffer3.cleanUp(false);
      this.framebuffer5.cleanUp(false);
      this.framebuffer2.cleanUp(true);
      this.framebuffer4.cleanUp(true);
      this.framebuffer.cleanUp(true);
      this.framebuffer = null;
      this.framebuffer2 = null;
      this.framebuffer3 = null;
      this.framebuffer4 = null;
      this.framebuffer5 = null;
      this.framebuffer6 = null;
    }
  }
}

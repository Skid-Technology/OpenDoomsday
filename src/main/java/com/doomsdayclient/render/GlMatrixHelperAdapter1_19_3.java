package com.doomsdayclient.render;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.lib.png.DecodedPngImage;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.render.CameraViewportData;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.mc.render.RenderAngleState;
import com.doomsdayclient.mc.render.Vec3f;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.mesh.ImmediateMeshRenderer;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.mesh.VertexRenderOverlay;
import com.doomsdayclient.render.mesh.WorldRenderSubscriber;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.pipeline.PipelineStageBase;
import com.doomsdayclient.render.shader.PositionColorPipeline;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASS1E;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAJ;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSgF;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLCapabilities;

public class GlMatrixHelperAdapter1_19_3 extends GlMatrixHelper {
  public boolean enabled;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public GLCapabilities gLCapabilities;
  public static FloatBuffer floatBuffer = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer2 = NativeByteBufferHelper.getFloatBuffer();
  public RenderHelper renderHelper;
  public RenderHelper renderHelper2;
  public static FramebufferTarget framebufferTarget;
  public long address;
  public long handle;
  public long timestamp;
  public boolean active;
  public CameraViewportData cameraViewportData = new CameraViewportData();
  public RenderAngleState renderAngleState = new RenderAngleState(0.0F);
  public long startTime;
  public boolean visible;

  private RenderHelper getRenderHelper() {
    RenderHelper renderHelper3 = super.moduleManager.getRenderHelper2();
    RenderHelper renderHelper4 = super.moduleManager.getRenderHelper();
    if (renderHelper3 == null) {
      if (!(renderHelper4 instanceof VertexRenderOverlay)
          && !(renderHelper4 instanceof PipelineStageBase)) {
        renderHelper3 = RenderHelper.findRenderHelper(super.moduleManager);
        super.moduleManager.setRenderHelper2(renderHelper3);
        return renderHelper3;
      } else {
        return renderHelper4;
      }
    } else if (!(renderHelper4 instanceof VertexRenderOverlay)
        && !(renderHelper4 instanceof PipelineStageBase)) {
      return renderHelper3;
    } else {
      renderHelper3.tick();
      super.moduleManager.setRenderHelper2(null);
      return renderHelper4;
    }
  }

  private void setRenderHelper(RenderHelper renderHelper3) {
    try {
      renderHelper3.dispatch();
    } catch (Throwable exception) {
    }
  }

  private void render(RenderHelper renderHelper3, int count, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count, intValue, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GlStateGuard.render(0, 0, count, intValue);

    try {
      renderHelper3.execute19();
      renderHelper3.draw();
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.writeRenderHelper(renderHelper3);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper3);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }

      renderHelper3.execute20();
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper3);
  }

  private void draw(RenderHelper renderHelper3, int count, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count, intValue, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GlStateGuard.render(0, 0, count, intValue);

    try {
      renderHelper3.execute19();
      renderHelper3.draw();
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.applyRenderHelper(renderHelper3);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper3);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }

      renderHelper3.execute20();
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper3);
  }

  private void bind(RenderHelper renderHelper3, int count, int intValue) {
    try {
      synchronized (floatBuffer2) {
        GL11.glMatrixMode(5889);
        GL11.glLoadMatrixf(floatBuffer2);
        GL11.glMatrixMode(5888);
        GL11.glLoadMatrixf(floatBuffer);
      }

      renderHelper3.setVertexAttributeModArray(VertexAttributeMode.VALUES);
      renderHelper3.render();
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.onRenderHelper(renderHelper3);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper3);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper3);
  }

  private void applyRenderState(RenderHelper renderHelper3, int count, int intValue) {
    MC_CLASS6B window;
    double quotient =
        (double) (window = this.mcAA.MC_METHODhB()).MC_METHODuJ() / window.MC_METHODtJ();
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count / quotient, intValue / quotient, 0.0, -1.0, 1.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();

    try {
      renderHelper3.draw();
      count = 0;

      for (int index = super.fastArrayList3.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList3.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.setRenderHelper(renderHelper3);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper3);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper3);
  }

  @Override
  public void tick() {}

  private void render() {
    GLCapabilities gLCapabilities2 = GlStateGuard.createGLCapabilities();
    if (this.gLCapabilities == null) {
      this.gLCapabilities = GL.createCapabilities();
    } else {
      GL.setCapabilities(this.gLCapabilities);
    }

    MC_CLASS6B window;
    int width = (window = this.mcAA.MC_METHODhB()).MC_METHODqG();
    int height = window.MC_METHODrG();
    double quotient = (double) window.MC_METHODqG() / window.MC_METHODtJ();
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GlStateGuard.render(0, 0, width, height);
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, width / quotient, height / quotient, 0.0, -1.0, 1.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    RenderHelper renderHelper3;
    if ((renderHelper3 = super.moduleManager.getRenderHelper()) == null) {
      renderHelper3 = RenderHelper.getRenderHelper(super.moduleManager);
      super.moduleManager.setRenderHelper(renderHelper3);
    } else if (renderHelper3 instanceof VertexRenderOverlay
        || renderHelper3 instanceof PipelineStageBase) {
      renderHelper3.tick();
      renderHelper3 = RenderHelper.getRenderHelper(super.moduleManager);
      super.moduleManager.setRenderHelper(renderHelper3);
    }

    if (renderHelper3 != null) {
      renderHelper3.updateInt(width, height);
    }

    renderHelper3.reset2();
    this.render(renderHelper3, width, height);
    this.bind(renderHelper3, width, height);
    this.draw(renderHelper3, width, height);
    this.applyRenderState(renderHelper3, width, height);
    GL11.glMatrixMode(5889);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPopMatrix();
    int intValue;
    if ((intValue = TesselatorHelper.getInt()) != 0) {
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_OPENGL_ERROR).appendInt(intValue));
    }

    GL.setCapabilities(gLCapabilities2);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.enabled = false;
  }

  @Override
  public void clearState() {
    this.enabled = false;
  }

  private void reset3() {
    if (renderSystemSettings != null) {
      renderSystemSettings = null;
    }
  }

  private RenderSystemSettings getRenderSystemSettin() {
    super.moduleManager.renderSettings.isActive3();
    return RenderSystemSettings.getRenderSystemSettin();
  }

  private void execute6() {}

  private boolean isActive() {
    if (renderSystemSettings != null) {
      super.moduleManager.renderSettings.isActive3();
    }

    return false;
  }

  private void applyBoolean(boolean flag) {}

  private void applyRenderHelper(RenderHelper renderHelper3, int intValue, int intValue2) {
    if (framebufferTarget != null
        && super.moduleManager.renderSettings.isActive4()
        && Vec3dAccess.getObject9() instanceof MC_CLASSQC) {
      try {
        renderHelper3.applyInt(intValue, intValue2);
        renderHelper3.execute19();
        renderHelper3.draw();
        framebufferTarget.setRenderHelper(renderHelper3);
        this.setRenderHelper(renderHelper3);
        renderHelper3.execute20();
        renderHelper3.onUpdate();
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  @Override
  public void update() {
    if (super.moduleManager.doomsDay.inputHookManager != null
        && super.moduleManager.doomsDay.inputHookManager.isActive()) {
      int intValue = DrawContextHelper.getInt7();

      try {
        DrawContextHelper.writeInt(33984);
        TesselatorHelper.enabled = false;
        this.enabled = true;
        MC_CLASS6B window;
        int width = (window = this.mcAA.MC_METHODhB()).MC_METHODqG();
        int height = window.MC_METHODrG();
        this.reset3();
        RenderHelper renderHelper3 = super.moduleManager.getRenderHelper();
        MC_CLASSDA position = this.mcAA.MC_METHODDI().MC_FIELD8D.MC_METHODEI();
        if (renderHelper3 != null) {
          if (renderHelper3 != null) {
            renderHelper3.updateInt(width, height);
          }

          RenderHelper.x = position.MC_FIELDlA;
          RenderHelper.y = position.MC_FIELDmA;
          RenderHelper.z = position.MC_FIELDnA;
          RenderHelper.minX = position.MC_FIELDlA;
          RenderHelper.minY = position.MC_FIELDmA;
          RenderHelper.minZ = position.MC_FIELDnA;
          this.reset5();
        }

        RenderHelper renderHelper4;
        if ((renderHelper4 = this.getRenderHelper()) != null) {
          renderHelper4.clearState();
          renderHelper4.setVertexAttributeModArray(VertexAttributeMode.VALUES);
          renderHelper4.execute19();
          renderHelper4.render();
          renderHelper4.execute6();
          renderHelper4.tesselatorHelper.execute5();

          try {
            int count = 0;

            for (int index = super.fastArrayList.getIndex(); count < index; count++) {
              WorldRenderSubscriber worldRenderSubscriber;
              if ((worldRenderSubscriber =
                      (WorldRenderSubscriber) super.fastArrayList.getObject(count))
                  .isSupported()) {
                try {
                  worldRenderSubscriber.updateRenderHelper(renderHelper4);
                } catch (Throwable exception) {
                  this.setRenderHelper(renderHelper4);
                  super.eventDispatchGuard.applyModuleFactory(
                      worldRenderSubscriber.configure(), exception);
                }
              }
            }
          } catch (Throwable exception2) {
            super.eventDispatchGuard.applyModuleFactory(null, exception2);
          }

          this.setRenderHelper(renderHelper4);
          renderHelper4.execute8();
          renderHelper4.execute20();
        }

        if (renderHelper3 == null) {
          renderHelper3 = RenderHelper.findRenderHelper(super.moduleManager);
          super.moduleManager.setRenderHelper(renderHelper3);
        } else if (renderHelper3 instanceof ImmediateMeshRenderer) {
          renderHelper3.tick();
          renderHelper3 = RenderHelper.findRenderHelper(super.moduleManager);
          super.moduleManager.setRenderHelper(renderHelper3);
        }

        if (renderHelper3 != null) {
          renderHelper3.updateInt(width, height);
          RenderHelper.x = position.MC_FIELDlA;
          RenderHelper.y = position.MC_FIELDmA;
          RenderHelper.z = position.MC_FIELDnA;
          renderHelper3.clearState();
          this.isActive();

          try {
            this.writeRenderHelper(renderHelper3, width, height);
            this.updateRenderHelper(renderHelper3, width, height);
            this.processRenderHelper(renderHelper3, width, height);
          } finally {
            ;
          }
        }
      } finally {
        DrawContextHelper.writeInt(intValue);
        DrawContextHelper.setInt2(0);
      }
    }
  }

  private void updateRenderHelper(RenderHelper renderHelper3, int count, int intValue) {
    renderHelper3.setVertexAttributeModArray(VertexAttributeMode.VALUES);
    renderHelper3.execute19();
    renderHelper3.render();
    renderHelper3.execute6();
    renderHelper3.tesselatorHelper.execute5();

    try {
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.onRenderHelper(renderHelper3);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper3);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper3);
    renderHelper3.execute8();
    renderHelper3.execute20();
  }

  private void writeRenderHelper(RenderHelper renderHelper3, int count, int intValue) {
    try {
      renderHelper3.applyInt(count, intValue);
      renderHelper3.execute19();
      renderHelper3.draw();

      try {
        count = 0;

        for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
          WorldRenderSubscriber worldRenderSubscriber;
          if ((worldRenderSubscriber =
                  (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
              .isSupported()) {
            try {
              worldRenderSubscriber.writeRenderHelper(renderHelper3);
            } catch (Throwable exception) {
              this.setRenderHelper(renderHelper3);
              super.eventDispatchGuard.applyModuleFactory(
                  worldRenderSubscriber.configure(), exception);
            }
          }
        }
      } catch (Throwable exception2) {
        super.eventDispatchGuard.applyModuleFactory(null, exception2);
      }

      this.setRenderHelper(renderHelper3);
      renderHelper3.execute20();
      renderHelper3.onUpdate();
    } catch (Exception exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  private void processRenderHelper(RenderHelper renderHelper3, int count, int intValue) {
    try {
      renderHelper3.applyInt(count, intValue);
      renderHelper3.execute19();
      renderHelper3.draw();

      try {
        count = 0;

        for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
          WorldRenderSubscriber worldRenderSubscriber;
          if ((worldRenderSubscriber =
                  (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
              .isSupported()) {
            try {
              worldRenderSubscriber.applyRenderHelper(renderHelper3);
            } catch (Throwable exception) {
              this.setRenderHelper(renderHelper3);
              super.eventDispatchGuard.applyModuleFactory(
                  worldRenderSubscriber.configure(), exception);
            }
          }
        }
      } catch (Throwable exception2) {
        super.eventDispatchGuard.applyModuleFactory(null, exception2);
      }

      this.setRenderHelper(renderHelper3);
      renderHelper3.execute20();
      renderHelper3.onUpdate();
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  public void onUpdate() {}

  public void dispatch() {}

  public void setFloat(float floatValue) {}

  private void reset4() {
    try {
      if (DecodedPngImage.bytes == null) {
        return;
      }

      long address2 = super.moduleManager.doomsDay.readLong();
      if (this.handle == 0L) {
        this.handle = super.moduleManager.doomsDay.readLong();
      }

      if (address2 - this.handle > 35000L || super.moduleManager.clickGui.initialized) {
        ClientConfig.enabled2 = false;
        if (DecodedPngImage.decodedPngImage != null) {
          DecodedPngImage.decodedPngImage.refresh();
          DecodedPngImage.decodedPngImage = null;
        }

        UnsafeMemory.setByteArray(DecodedPngImage.bytes);
        DecodedPngImage.bytes = null;
        DrawContextHelper.updateFloat(1.0F, 1.0F, 1.0F, 1.0F);
        return;
      }

      if (ClientConfig.enabled2
          && super.moduleManager.doomsDay.clientConfig.getKeyNameRegistry() == null) {
        if (this.address == 0L) {
          this.address = address2;
        }

        if (address2 - this.address > 10000L) {
          ClientConfig.enabled2 = false;
          if (DecodedPngImage.decodedPngImage != null) {
            DecodedPngImage.decodedPngImage.refresh();
            DecodedPngImage.decodedPngImage = null;
          }

          UnsafeMemory.setByteArray(DecodedPngImage.bytes);
          DecodedPngImage.bytes = null;
          DrawContextHelper.updateFloat(1.0F, 1.0F, 1.0F, 1.0F);
          return;
        }

        MC_CLASS6B window = this.mcAA.MC_METHODhB();
        DrawContextHelper.initialize3();
        DrawContextHelper.initialize6();
        if (DecodedPngImage.decodedPngImage == null) {
          (DecodedPngImage.decodedPngImage =
                  DecodedPngImage.getDecodedPngImage(DecodedPngImage.bytes))
              .update();
        }

        this.onUpdate();
        float quotient = (float) window.MC_METHODqG() / window.MC_METHODtJ();
        this.setFloat(1.0F);
        float quotient2 = 865.0F / quotient;
        quotient = 480.0F / quotient;
        float quotient3 = (window.MC_METHODtJ() - quotient2) / 2.0F;
        float quotient4 = (window.MC_METHOD0O() - quotient) / 2.0F;
        Object value = DrawContextHelper.createObject();
        PoseStackOps poseStackOps =
            PoseStackProvider.computePoseStackOps(MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDHH);
        DrawContextHelper.setObject4(PositionColorPipeline.buildObject());
        poseStackOps
            .createPoseStackOps(0.0F, 0.0F, 0.0F)
            .createPoseStackOps(16, 16, 16, 192)
            .execute();
        poseStackOps
            .createPoseStackOps(0.0F, (float) window.MC_METHODrG(), 0.0F)
            .createPoseStackOps(16, 16, 16, 192)
            .execute();
        poseStackOps
            .createPoseStackOps((float) window.MC_METHODqG(), (float) window.MC_METHODrG(), 0.0F)
            .createPoseStackOps(16, 16, 16, 192)
            .execute();
        poseStackOps
            .createPoseStackOps((float) window.MC_METHODqG(), 0.0F, 0.0F)
            .createPoseStackOps(16, 16, 16, 192)
            .execute();
        PoseStackProvider.resetState();
        if (address2 - this.address > 9000L) {
          float quotient5 = (float) (10000L - (address2 - this.address)) / 1000.0F;
          DrawContextHelper.updateFloat(1.0F, 1.0F, 1.0F, quotient5);
        } else {
          DrawContextHelper.updateFloat(1.0F, 1.0F, 1.0F, 1.0F);
        }

        DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
        DrawContextHelper.setInt2(DecodedPngImage.decodedPngImage.getIndex());
        DrawContextHelper.updateInt(0, DecodedPngImage.decodedPngImage.getIndex());
        (poseStackOps =
                PoseStackProvider.computePoseStackOps(MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDRE))
            .createPoseStackOps(quotient3, quotient4, 0.0F)
            .createPoseStackOps(0.0F, 0.0F)
            .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
            .execute();
        poseStackOps
            .createPoseStackOps(quotient3, quotient4 + quotient, 0.0F)
            .createPoseStackOps(0.0F, 1.0F)
            .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
            .execute();
        poseStackOps
            .createPoseStackOps(quotient3 + quotient2, quotient4 + quotient, 0.0F)
            .createPoseStackOps(1.0F, 1.0F)
            .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
            .execute();
        poseStackOps
            .createPoseStackOps(quotient3 + quotient2, quotient4, 0.0F)
            .createPoseStackOps(1.0F, 0.0F)
            .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
            .execute();
        PoseStackProvider.resetState();
        DrawContextHelper.setObject4(value);
        this.dispatch();
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public void execute2() {
    if (Vec3dAccess.getObject10() != null
        && Vec3dAccess.getObject10() instanceof MC_CLASSAJ
        && !this.active) {
      this.active = true;
    }
  }

  @Override
  public void reset2() {
    if (!(Vec3dAccess.getObject10() instanceof MC_CLASSAJ)) {
      int intValue = DrawContextHelper.getInt7();

      try {
        DrawContextHelper.writeInt(33984);
        this.reset4();
        if (super.moduleManager.doomsDay.inputHookManager == null
            || !super.moduleManager.doomsDay.inputHookManager.isActive()) {
          return;
        }

        if (ClientState.isActive()) {
          GlScissorManager.resetState();
        }

        TesselatorHelper.enabled = false;
        this.reset3();
        MC_CLASS6B window;
        int width = (window = this.mcAA.MC_METHODhB()).MC_METHODqG();
        int height = window.MC_METHODrG();
        super.moduleManager.bitmapFontInstance.execute();
        RenderHelper renderHelper3;
        if ((renderHelper3 = super.moduleManager.getRenderHelper()) != null) {
          renderHelper3.updateInt(width, height);
        }

        int intValue2 = 0;
        if (renderHelper3 == null) {
          renderHelper3 = RenderHelper.findRenderHelper(super.moduleManager);
          super.moduleManager.setRenderHelper(renderHelper3);
          intValue2 = 1;
        } else if (renderHelper3 instanceof ImmediateMeshRenderer) {
          renderHelper3.tick();
          renderHelper3 = RenderHelper.findRenderHelper(super.moduleManager);
          super.moduleManager.setRenderHelper(renderHelper3);
          intValue2 = 1;
        }

        if (this.active
            && (Vec3dAccess.getObject10() == null
                || !(Vec3dAccess.getObject10() instanceof MC_CLASSAJ))) {
          if (renderHelper3 != null && intValue2 == 0) {
            renderHelper3.tick();
            renderHelper3 = RenderHelper.findRenderHelper(super.moduleManager);
            super.moduleManager.setRenderHelper(renderHelper3);
            ClientLog.setProtectedCharSeque(StringTable.STR_NEW_MESH);
          }

          this.active = false;
        }

        intValue2 = renderHelper3 != null && this.isActive() ? 1 : 0;

        try {
          if (renderHelper3 != null) {
            this.applyRenderHelper(renderHelper3, width, height, (intValue2 != 0));
          }
        } finally {
          ;
        }
      } finally {
        DrawContextHelper.writeInt(intValue);
        DrawContextHelper.setInt2(0);
      }
    }
  }

  private void applyRenderHelper(
      RenderHelper renderHelper3, int intValue, int intValue2, boolean flag) {
    renderHelper3.updateInt(intValue, intValue2);
    renderHelper3.clearState();
    renderHelper3.execute19();
    renderHelper3.draw();
    renderHelper3.execute6();
    renderHelper3.tesselatorHelper.render();

    try {
      int count = 0;

      for (int index = super.fastArrayList3.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList3.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.setRenderHelper(renderHelper3);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper3);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper3);
    renderHelper3.execute8();
    renderHelper3.execute20();
    if (flag) {
      this.applyRenderHelper(renderHelper3, intValue, intValue2);
    }
  }

  public void reset5() {
    if (this.mcAA.MC_FIELDxB.MC_METHODaH() == MC_CLASS1E.MC_FIELDoD) {
      float floatValue = 1.0F;
      if (this.mcAA.MC_FIELDxB.MC_METHODaH() == MC_CLASS1E.MC_FIELDNK) {
        floatValue = -1.0F;
      }

      RenderHelper.vec3d.append(0.0, 0.0, floatValue);
      if (super.moduleManager.minecraftBridge.inventorySlotFilter != null
          && super.moduleManager.minecraftBridge.inventorySlotFilter.matchesObject(
              this.mcAA.MC_FIELDxB)) {
        this.cameraViewportData.update();
        this.setCameraViewportData(this.cameraViewportData);
        this.cameraViewportData.isActive();
        this.cameraViewportData.createVec3d(floatValue, RenderHelper.vec3d);
      }

      RenderHelper.vec3d.y = -RenderHelper.vec3d.y;
      MC_CLASSHA camera = this.mcAA.MC_METHODDI().MC_FIELD8D;
      RenderHelper.vec3d.setFloat(-((float) MathHelper.createDouble(camera.MC_METHODUK())));
      RenderHelper.vec3d.applyFloat(-((float) MathHelper.createDouble(camera.MC_METHODVK())));
      RenderHelper.vec3d.y = RenderHelper.vec3d.y + RenderHelper.y;
    } else {
      float floatValue2 = 1.0F;
      if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
        floatValue2 = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
      }

      double yo = this.mcAA.MC_METHOD7B().MC_FIELDnB;
      double x = this.mcAA.MC_METHOD7B().MC_METHODIE();
      double doubleValue = yo;
      double doubleValue2 =
          (float) (ModuleFactory.createDouble(doubleValue, x, floatValue2) - RenderHelper.x);
      yo = this.mcAA.MC_METHOD7B().MC_FIELDoB;
      double y = this.mcAA.MC_METHOD7B().MC_METHODKE();
      double doubleValue3 = yo;
      double doubleValue4 =
          (float)
              (ModuleFactory.createDouble(doubleValue3, y, floatValue2)
                  + this.mcAA.MC_METHOD7B().MC_METHOD8F());
      yo = this.mcAA.MC_METHOD7B().MC_FIELDpB;
      double z = this.mcAA.MC_METHOD7B().MC_METHODLE();
      double doubleValue5 =
          (float) (ModuleFactory.createDouble(yo, z, floatValue2) - RenderHelper.z);
      RenderHelper.vec3d.append(doubleValue2, doubleValue4, doubleValue5);
    }
  }

  private void setCameraViewportData(CameraViewportData cameraViewportData2) {
    if (this.mcAA.MC_METHOD7B() instanceof MC_CLASS9B) {
      MC_CLASS9B cameraEntity = (MC_CLASS9B) this.mcAA.MC_METHOD7B();
      float floatValue = 1.0F;
      if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
        floatValue = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
      }

      float floatValue2 = BlockPosAccess.readFloat(cameraEntity, floatValue);
      float floatValue3 = BlockPosAccess.findFloat(cameraEntity, floatValue);
      cameraViewportData2.applyFloat(
          (float) (-(MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue3 * 0.5)),
          MathHelper.parseFloat(
              (float) (MathHelper.getDouble14(floatValue2 * (float) Math.PI) * floatValue3)));
      Vec3f vec3f = Vec3f.vec3f3;
      float floatValue4 =
          (float) (MathHelper.getDouble13(floatValue2 * (float) Math.PI) * floatValue3 * 3.0);
      RenderAngleState renderAngleState2 = this.renderAngleState;
      float floatValue5 = floatValue4;
      Vec3f vec3f2 = vec3f;
      renderAngleState2.applyVec3f(vec3f2, floatValue5);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
      vec3f = Vec3f.vec3f;
      floatValue4 =
          (float)
              (MathHelper.getDouble2(
                      MathHelper.getDouble14(floatValue2 * (float) Math.PI - 0.2F) * floatValue3)
                  * 5.0);
      renderAngleState2 = this.renderAngleState;
      floatValue5 = floatValue4;
      renderAngleState2.applyVec3f(vec3f, floatValue5);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
    }
  }

  @Override
  public void execute() {
    this.refresh();
  }

  private void draw() {
    if (Vec3dAccess.getObject9() instanceof MC_CLASSQC) {
      int capacity;
      if (framebufferTarget != null && (capacity = framebufferTarget.getCapacity()) > 0) {
        MC_CLASS6B window;
        float width = (window = this.mcAA.MC_METHODhB()).MC_METHODqG();
        float height = window.MC_METHODrG();
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateGuard.render(3553);
        TesselatorHelper.setInt(capacity);
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0F, 0.0F);
        GL11.glVertex2f(0.0F, height);
        GL11.glTexCoord2f(1.0F, 0.0F);
        GL11.glVertex2f(width, height);
        GL11.glTexCoord2f(1.0F, 1.0F);
        GL11.glVertex2f(width, 0.0F);
        GL11.glTexCoord2f(0.0F, 1.0F);
        GL11.glVertex2f(0.0F, 0.0F);
        GL11.glEnd();
      }
    }
  }

  @Override
  public void refresh() {
    if (framebufferTarget != null) {
      framebufferTarget.update();
      framebufferTarget = null;
      FramebufferAdapter.onBoolean(false);
    }
  }
}

package com.doomsdayclient.render;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.lib.png.DecodedPngImage;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.CameraViewportData;
import com.doomsdayclient.mc.render.Framebuffer1_13;
import com.doomsdayclient.mc.render.RenderAngleState;
import com.doomsdayclient.mc.render.Vec3f;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.mesh.WorldRenderSubscriber;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASStC;
import net.minecraft.obf.MC_CLASSwC;
import net.minecraft.obf.MC_CLASSzB;
import org.lwjgl.opengl.GL11;

public class GlMatrixHelper1_13 extends GlMatrixHelper {
  public static float[] floats = new float[16];
  public static float[] floats2 = new float[16];
  public static FloatBuffer floatBuffer = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer2 = NativeByteBufferHelper.getFloatBuffer();
  public boolean enabled;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  private static Framebuffer1_13 framebuffer1_13;
  public long address;
  public long handle;
  public CameraViewportData cameraViewportData = new CameraViewportData();
  public RenderAngleState renderAngleState = new RenderAngleState(0.0F);
  public long timestamp;
  public boolean active;

  private RenderHelper getRenderHelper() {
    if (super.moduleManager.getRenderHelper() == null) {
      super.moduleManager.setRenderHelper(RenderHelper.getRenderHelper(super.moduleManager));
    }

    return super.moduleManager.getRenderHelper();
  }

  private RenderHelper readRenderHelper() {
    if (super.moduleManager.getRenderHelper2() != null) {
      super.moduleManager.getRenderHelper2().tick();
      super.moduleManager.setRenderHelper2(null);
    }

    return this.getRenderHelper();
  }

  @Override
  public void clearState() {
    this.enabled = false;
  }

  private void setRenderHelper(RenderHelper renderHelper) {
    try {
      renderHelper.dispatch();
    } catch (Throwable exception) {
    }
  }

  private void render(RenderHelper renderHelper, int count, int intValue) {
    try {
      synchronized (floatBuffer2) {
        GL11.glMatrixMode(5889);
        GL11.glLoadMatrixf(floatBuffer2);
        GL11.glMatrixMode(5888);
        GL11.glLoadMatrixf(floatBuffer);
      }

      renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES);
      renderHelper.render();
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.onRenderHelper(renderHelper);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper);
  }

  private void draw(RenderHelper renderHelper, int count, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count, intValue, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, count, intValue);

    try {
      renderHelper.execute19();
      renderHelper.draw();
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.applyRenderHelper(renderHelper);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }

      renderHelper.execute20();
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper);
  }

  private void bind(RenderHelper renderHelper, int count, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count, intValue, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, count, intValue);

    try {
      renderHelper.execute19();
      renderHelper.draw();
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.writeRenderHelper(renderHelper);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }

      renderHelper.execute20();
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper);
  }

  private void applyRenderState(RenderHelper renderHelper, int count, int intValue) {
    double guiScaleFactor = this.mcAA.MC_FIELDUA.MC_METHODfA();
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count / guiScaleFactor, intValue / guiScaleFactor, 0.0, -1.0, 1.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();

    try {
      renderHelper.execute19();
      renderHelper.draw();
      count = 0;

      for (int index = super.fastArrayList3.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList3.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.setRenderHelper(renderHelper);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }

      renderHelper.execute20();
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper);
  }

  @Override
  public void tick() {}

  private void render() {
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    MC_CLASSOA mainWindow = this.mcAA.MC_FIELDUA;
    int framebufferWidth = this.mcAA.MC_FIELDUA.MC_METHODBE();
    int framebufferHeight = mainWindow.MC_METHODCE();
    double guiScaleFactor = mainWindow.MC_METHODfA();
    GL11.glViewport(0, 0, framebufferWidth, framebufferHeight);
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(
        0.0, framebufferWidth / guiScaleFactor, framebufferHeight / guiScaleFactor, 0.0, -1.0, 1.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    RenderHelper renderHelper;
    if ((renderHelper = this.getRenderHelper()) != null) {
      renderHelper.updateInt(framebufferWidth, framebufferHeight);
    }

    renderHelper.reset2();
    this.bind(renderHelper, framebufferWidth, framebufferHeight);
    this.render(renderHelper, framebufferWidth, framebufferHeight);
    this.draw(renderHelper, framebufferWidth, framebufferHeight);
    this.applyRenderState(renderHelper, framebufferWidth, framebufferHeight);
    GL11.glMatrixMode(5889);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPopMatrix();
    int intValue;
    if ((intValue = TesselatorHelper.getInt()) != 0) {
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_OPENGL_ERROR).appendInt(intValue));
    }
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.enabled = false;
  }

  private void reset3() {
    if (renderSystemSettings != null) {
      renderSystemSettings = null;
    }
  }

  @Override
  public void update() {
    if (super.moduleManager.doomsDay.inputHookManager != null
        && super.moduleManager.doomsDay.inputHookManager.isActive()) {
      GL11.glGetFloatv(2982, floats);
      GL11.glGetFloatv(2983, floats2);
      ((Buffer) floatBuffer2).position(0);
      floatBuffer2.put(floats2);
      ((Buffer) floatBuffer2).position(0);
      ((Buffer) floatBuffer).position(0);
      floatBuffer.put(floats);
      ((Buffer) floatBuffer).position(0);
      this.enabled = true;
      this.reset3();
      RenderHelper renderHelper = this.getRenderHelper();
      int framebufferWidth = this.mcAA.MC_FIELDUA.MC_METHODBE();
      int framebufferHeight = this.mcAA.MC_FIELDUA.MC_METHODCE();
      if (renderHelper != null) {
        renderHelper.updateInt(framebufferWidth, framebufferHeight);
        MC_CLASSzB renderManager;
        RenderHelper.x = (renderManager = this.mcAA.MC_METHODED()).MC_FIELDWC;
        RenderHelper.y = renderManager.MC_FIELDXC;
        RenderHelper.z = renderManager.MC_FIELDYC;
        float renderPartialTicks = this.mcAA.MC_METHODeE();
        MC_CLASS4A vec3d;
        RenderHelper.minX =
            (vec3d = MC_CLASSwC.MC_METHODQF(this.mcAA.MC_METHODvC(), renderPartialTicks))
                .MC_FIELDDC;
        RenderHelper.minY = vec3d.MC_FIELDEC;
        RenderHelper.minZ = vec3d.MC_FIELDFC;
        this.reset5();
      }

      RenderHelper renderHelper2;
      (renderHelper2 = this.readRenderHelper()).clearState();
      if (renderHelper2 != null) {
        renderHelper2.setVertexAttributeModArray(VertexAttributeMode.VALUES);
        renderHelper2.execute19();
        renderHelper2.render();
        renderHelper2.execute6();

        try {
          int count = 0;

          for (int index = super.fastArrayList.getIndex(); count < index; count++) {
            WorldRenderSubscriber worldRenderSubscriber;
            if ((worldRenderSubscriber =
                    (WorldRenderSubscriber) super.fastArrayList.getObject(count))
                .isSupported()) {
              try {
                worldRenderSubscriber.updateRenderHelper(renderHelper2);
              } catch (Throwable exception) {
                this.setRenderHelper(renderHelper2);
                super.eventDispatchGuard.applyModuleFactory(
                    worldRenderSubscriber.configure(), exception);
              }
            }
          }
        } catch (Throwable exception2) {
          super.eventDispatchGuard.applyModuleFactory(null, exception2);
        }

        this.setRenderHelper(renderHelper2);
        renderHelper2.execute8();
        renderHelper2.execute20();
      }

      if (renderHelper != null) {
        this.updateRenderHelper(renderHelper2, framebufferWidth, framebufferHeight);
        this.writeRenderHelper(renderHelper2, framebufferWidth, framebufferHeight);
        this.applyRenderHelper(renderHelper2, framebufferWidth, framebufferHeight);
      }
    }
  }

  private void applyRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count, intValue, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, count, intValue);
    renderHelper.execute19();
    renderHelper.draw();

    try {
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.applyRenderHelper(renderHelper);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper);
    renderHelper.execute20();
    GL11.glMatrixMode(5889);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPopMatrix();
  }

  private void updateRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, count, intValue, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, count, intValue);
    renderHelper.execute19();
    renderHelper.draw();

    try {
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.writeRenderHelper(renderHelper);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper);
    renderHelper.execute20();
    GL11.glMatrixMode(5889);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPopMatrix();
  }

  private void writeRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES);
    renderHelper.execute19();
    renderHelper.render();

    try {
      count = 0;

      for (int index = super.fastArrayList2.getIndex(); count < index; count++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count))
            .isSupported()) {
          try {
            worldRenderSubscriber.onRenderHelper(renderHelper);
          } catch (Throwable exception) {
            this.setRenderHelper(renderHelper);
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
          }
        }
      }
    } catch (Throwable exception2) {
      super.eventDispatchGuard.applyModuleFactory(null, exception2);
    }

    this.setRenderHelper(renderHelper);
    renderHelper.execute20();
  }

  @Override
  public void refresh() {
    if (framebuffer1_13 != null) {
      framebuffer1_13.update();
      framebuffer1_13 = null;
      Framebuffer1_13.resetState();
    }
  }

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
        MC_CLASSPA.MC_METHODuF(1.0F, 1.0F, 1.0F, 1.0F);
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
          MC_CLASSPA.MC_METHODuF(1.0F, 1.0F, 1.0F, 1.0F);
          return;
        }

        MC_CLASSrC instance;
        MC_CLASS_B buffer = (instance = MC_CLASSrC.MC_METHODAF()).MC_METHODBF();
        MC_CLASSOA mainWindow = this.mcAA.MC_FIELDUA;
        float guiScaleFactor = (float) this.mcAA.MC_FIELDUA.MC_METHODfA();
        MC_CLASSPA.MC_METHOD2F();
        MC_CLASSPA.MC_METHOD1F();
        MC_CLASSPA.MC_METHODoF();
        MC_CLASSPA.MC_METHODkI();
        buffer.MC_METHODCF(7, MC_CLASStC.MC_FIELDbI);
        buffer.MC_METHODDF(0.0, 0.0, 0.0).MC_METHODeL(16, 16, 16, 192).MC_METHODFF();
        buffer
            .MC_METHODDF(0.0, mainWindow.MC_METHODqA(), 0.0)
            .MC_METHODeL(16, 16, 16, 192)
            .MC_METHODFF();
        buffer
            .MC_METHODDF(mainWindow.MC_METHODgA(), mainWindow.MC_METHODqA(), 0.0)
            .MC_METHODeL(16, 16, 16, 192)
            .MC_METHODFF();
        buffer
            .MC_METHODDF(mainWindow.MC_METHODgA(), 0.0, 0.0)
            .MC_METHODeL(16, 16, 16, 192)
            .MC_METHODFF();
        instance.MC_METHODGF();
        MC_CLASSPA.MC_METHODrF();
        if (DecodedPngImage.decodedPngImage == null) {
          (DecodedPngImage.decodedPngImage =
                  DecodedPngImage.getDecodedPngImage(DecodedPngImage.bytes))
              .update();
        }

        MC_CLASSPA.MC_METHODVA(DecodedPngImage.decodedPngImage.getIndex());
        if (address2 - this.address > 9000L) {
          float quotient = (float) (10000L - (address2 - this.address)) / 1000.0F;
          MC_CLASSPA.MC_METHODuF(1.0F, 1.0F, 1.0F, quotient);
        } else {
          MC_CLASSPA.MC_METHODuF(1.0F, 1.0F, 1.0F, 1.0F);
        }

        MC_CLASSPA.MC_METHODQE(1.0F / guiScaleFactor, 1.0F / guiScaleFactor, 1.0F);
        int quotient2 = (mainWindow.MC_METHODBE() - 865) / 2;
        int quotient3 = (mainWindow.MC_METHODCE() - 480) / 2;
        buffer.MC_METHODCF(7, MC_CLASStC.MC_FIELDgD);
        buffer.MC_METHODDF(quotient2, quotient3, 0.0).MC_METHODEF(0.0, 0.0).MC_METHODFF();
        buffer.MC_METHODDF(quotient2, quotient3 + 480, 0.0).MC_METHODEF(0.0, 1.0).MC_METHODFF();
        buffer
            .MC_METHODDF(quotient2 + 865, quotient3 + 480, 0.0)
            .MC_METHODEF(1.0, 1.0)
            .MC_METHODFF();
        buffer.MC_METHODDF(quotient2 + 865, quotient3, 0.0).MC_METHODEF(1.0, 0.0).MC_METHODFF();
        instance.MC_METHODGF();
        MC_CLASSPA.MC_METHODQE(guiScaleFactor, guiScaleFactor, 1.0F);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public void reset2() {
    this.reset4();
    if (super.moduleManager.doomsDay.inputHookManager != null
        && super.moduleManager.doomsDay.inputHookManager.isActive()) {
      this.reset3();
      RenderHelper renderHelper;
      if ((renderHelper = this.getRenderHelper()) != null) {
        int framebufferWidth = this.mcAA.MC_FIELDUA.MC_METHODBE();
        int framebufferHeight = this.mcAA.MC_FIELDUA.MC_METHODCE();
        renderHelper.updateInt(framebufferWidth, framebufferHeight);
      }

      super.moduleManager.bitmapFontInstance.execute();
      if (renderHelper != null) {
        renderHelper.clearState();
        renderHelper.execute19();
        renderHelper.draw();

        try {
          int count = 0;

          for (int index = super.fastArrayList3.getIndex(); count < index; count++) {
            WorldRenderSubscriber worldRenderSubscriber;
            if ((worldRenderSubscriber =
                    (WorldRenderSubscriber) super.fastArrayList3.getObject(count))
                .isSupported()) {
              try {
                worldRenderSubscriber.setRenderHelper(renderHelper);
              } catch (Throwable exception) {
                this.setRenderHelper(renderHelper);
                super.eventDispatchGuard.applyModuleFactory(
                    worldRenderSubscriber.configure(), exception);
              }
            }
          }
        } catch (Throwable exception2) {
          super.eventDispatchGuard.applyModuleFactory(null, exception2);
        }

        this.setRenderHelper(renderHelper);
        renderHelper.execute20();
      }
    }
  }

  public void reset5() {
    RenderHelper.vec3d.append(0.0, 0.0, 1.0);
    if (this.mcAA.MC_FIELDEA.MC_FIELD$D && this.mcAA.MC_FIELDEA.MC_FIELDQD == 0) {
      this.cameraViewportData.update();
      this.setCameraViewportData(this.cameraViewportData);
      this.cameraViewportData.isActive();
      this.cameraViewportData.createVec3d(1.0F, RenderHelper.vec3d);
    }

    MC_CLASSHA renderViewEntity = this.mcAA.MC_METHODvC();
    RenderHelper.vec3d.y = -RenderHelper.vec3d.y;
    RenderHelper.vec3d.setFloat(
        -((float) MathHelper.createDouble(this.mcAA.MC_METHODvC().MC_FIELD_D)));
    RenderHelper.vec3d.applyFloat(
        -((float)
            MathHelper.createDouble(this.mcAA.MC_METHODvC().MC_METHODRN(this.mcAA.MC_METHODeE()))));
    RenderHelper.vec3d.y = RenderHelper.vec3d.y + (RenderHelper.y + renderViewEntity.MC_METHOD0F());
  }

  private void setCameraViewportData(CameraViewportData cameraViewportData2) {
    if (this.mcAA.MC_METHODvC() instanceof MC_CLASSKA) {
      MC_CLASSKA renderViewEntity = (MC_CLASSKA) this.mcAA.MC_METHODvC();
      float renderPartialTicks = this.mcAA.MC_METHODeE();
      float difference = renderViewEntity.MC_FIELDBE - renderViewEntity.MC_FIELDCE;
      difference = -(renderViewEntity.MC_FIELDBE + difference * renderPartialTicks);
      float floatValue =
          ModuleFactory.createFloat(
              renderPartialTicks, renderViewEntity.MC_FIELDDE, renderViewEntity.MC_FIELDEE);
      float floatValue2 =
          ModuleFactory.createFloat(
              renderPartialTicks, renderViewEntity.MC_FIELDFE, renderViewEntity.MC_FIELDGE);
      cameraViewportData2.applyFloat(
          -(MC_CLASSgB.MC_METHODKC(difference * (float) Math.PI) * floatValue * 0.5F),
          MathHelper.parseFloat(MC_CLASSgB.MC_METHODLC(difference * (float) Math.PI) * floatValue));
      Vec3f vec3f = Vec3f.vec3f3;
      float product = MC_CLASSgB.MC_METHODKC(difference * (float) Math.PI) * floatValue * 3.0F;
      RenderAngleState renderAngleState2 = this.renderAngleState;
      float floatValue3 = product;
      Vec3f vec3f2 = vec3f;
      renderAngleState2.applyVec3f(vec3f2, floatValue3);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
      vec3f = Vec3f.vec3f;
      product =
          MathHelper.parseFloat(
                  MC_CLASSgB.MC_METHODLC(difference * (float) Math.PI - 0.2F) * floatValue)
              * 5.0F;
      renderAngleState2 = this.renderAngleState;
      floatValue3 = product;
      renderAngleState2.applyVec3f(vec3f, floatValue3);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
      renderAngleState2 = this.renderAngleState;
      Vec3f vec3f3 = Vec3f.vec3f;
      renderAngleState2.applyVec3f(vec3f3, floatValue2);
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
    if (framebuffer1_13 != null && framebuffer1_13.getCapacity() > 0) {
      MC_CLASSOA mainWindow = this.mcAA.MC_FIELDUA;
      float framebufferWidth = this.mcAA.MC_FIELDUA.MC_METHODBE();
      float framebufferHeight = mainWindow.MC_METHODCE();
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glEnable(3553);
      TesselatorHelper.setInt(framebuffer1_13.getCapacity());
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(0.0F, framebufferHeight);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(framebufferWidth, framebufferHeight);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(framebufferWidth, 0.0F);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(0.0F, 0.0F);
      GL11.glEnd();
    }
  }
}

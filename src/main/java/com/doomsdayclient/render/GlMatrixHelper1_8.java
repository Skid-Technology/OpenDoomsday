package com.doomsdayclient.render;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.lib.png.DecodedPngImage;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.CameraViewportData;
import com.doomsdayclient.mc.render.Framebuffer1_8;
import com.doomsdayclient.mc.render.RenderAngleState;
import com.doomsdayclient.mc.render.Vec3f;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.matrix.MatrixStackAdapter;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.mesh.WorldRenderSubscriber;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.FloatBuffer;
import java.util.Map;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSyA;
import org.lwjgl.opengl.GL11;

public class GlMatrixHelper1_8 extends GlMatrixHelper {
  public static FloatBuffer floatBuffer = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer2 = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer3 = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer4 = NativeByteBufferHelper.getFloatBuffer();
  public boolean enabled;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public static double x;
  public static double y;
  public static int index;
  public static int count;
  public static int size;
  public long address;
  public long handle;
  public CameraViewportData cameraViewportData = new CameraViewportData();
  public RenderAngleState renderAngleState = new RenderAngleState(0.0F);
  public Object object;
  public Object object2;
  public Map map;
  public MatrixStackAdapter matrixStackAdapter = new MatrixStackAdapter();
  public boolean active;
  public boolean visible;
  public long timestamp;
  private static Framebuffer1_8 framebuffer1_8;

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
  public void clearState() {}

  @Override
  public void tick() {}

  private void setRenderHelper(RenderHelper renderHelper) {
    try {
      renderHelper.dispatch();
    } catch (Throwable exception) {
    }
  }

  private void onUpdate() {}

  private void render(RenderHelper renderHelper, int count2, int intValue) {
    try {
      GL11.glMatrixMode(5889);
      com.doomsdayclient.render.gl.GlApiCompatibility.loadMatrix(floatBuffer2);
      GL11.glMatrixMode(5888);
      com.doomsdayclient.render.gl.GlApiCompatibility.loadMatrix(floatBuffer);
      renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES);
      renderHelper.render();
      count2 = 0;

      for (int index2 = super.fastArrayList2.getIndex(); count2 < index2; count2++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count2))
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

  private void draw(RenderHelper renderHelper, int count2, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);

    try {
      renderHelper.execute19();
      renderHelper.draw();
      count2 = 0;

      for (int index2 = super.fastArrayList2.getIndex(); count2 < index2; count2++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count2))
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

  private void bind(RenderHelper renderHelper, int count2, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);

    try {
      renderHelper.execute19();
      renderHelper.draw();
      count2 = 0;

      for (int index2 = super.fastArrayList2.getIndex(); count2 < index2; count2++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count2))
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

  private void render(
      RenderHelper renderHelper,
      int count2,
      int intValue,
      double doubleValue,
      double doubleValue2) {
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, doubleValue, doubleValue2, 0.0, -1.0, 1.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glMatrixMode(5889);
    com.doomsdayclient.render.gl.GlApiCompatibility.loadMatrix(floatBuffer4);
    GL11.glMatrixMode(5888);
    com.doomsdayclient.render.gl.GlApiCompatibility.loadMatrix(floatBuffer3);

    try {
      renderHelper.execute19();
      renderHelper.draw();
      count2 = 0;

      for (int index2 = super.fastArrayList3.getIndex(); count2 < index2; count2++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList3.getObject(count2))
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

  private void reset3() {
    index = this.mcAA.MC_FIELDVA;
    count = this.mcAA.MC_FIELDWA;
    size = 1;
    boolean unicode = this.mcAA.MC_METHODTA();
    int guiScale = this.mcAA.MC_FIELDAA.MC_FIELDXA;
    if (this.mcAA.MC_FIELDAA.MC_FIELDXA == 0) {
      guiScale = 1000;
    }

    while (size < guiScale && index / (size + 1) >= 320 && count / (size + 1) >= 240) {
      size++;
    }

    if (unicode && size % 2 != 0 && size != 1) {
      size--;
    }

    x = (double) index / size;
    y = (double) count / size;
    index = MC_CLASSRA.MC_METHODlA(x);
    count = MC_CLASSRA.MC_METHODlA(y);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glMatrixMode(5889);
    GL11.glLoadIdentity();
    this.reset3();
    GL11.glOrtho(0.0, x, y, 0.0, -1.0, 1.0);
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glViewport(0, 0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);
    GL11.glMatrixMode(5889);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPopMatrix();
    int errorCode = TesselatorHelper.getInt();
    if (errorCode != 0) {
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_OPENGL_ERROR).appendInt(errorCode));
    }

    this.enabled = false;
  }

  @Override
  public void update() {
    MC_CLASSIA.MC_METHODyD(2982, floatBuffer);
    MC_CLASSIA.MC_METHODyD(2983, floatBuffer2);
    this.enabled = true;
    this.onUpdate();
    RenderHelper renderHelper;
    if ((renderHelper = this.getRenderHelper()) != null) {
      renderHelper.updateInt(this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);
      MC_CLASSpB renderManager;
      RenderHelper.x = (renderManager = this.mcAA.MC_METHOD4C()).MC_FIELDRC;
      RenderHelper.y = renderManager.MC_FIELDSC;
      RenderHelper.z = renderManager.MC_FIELDTC;
      float floatValue = 1.0F;
      if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
        floatValue = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
      }

      MC_CLASSyA vec3d;
      RenderHelper.minX =
          (vec3d = MC_CLASSMC.MC_METHOD5E(this.mcAA.MC_METHODnC(), floatValue)).MC_FIELDGC;
      RenderHelper.minY = vec3d.MC_FIELDHC;
      RenderHelper.minZ = vec3d.MC_FIELDIC;
      this.reset4();
    }

    RenderHelper renderHelper2;
    if ((renderHelper2 = this.readRenderHelper()) != null) {
      renderHelper2.clearState();
      renderHelper2.setVertexAttributeModArray(VertexAttributeMode.VALUES);
      renderHelper2.execute19();
      renderHelper2.render();
      renderHelper2.execute6();

      try {
        int count2 = 0;

        for (int index2 = super.fastArrayList.getIndex(); count2 < index2; count2++) {
          WorldRenderSubscriber worldRenderSubscriber;
          if ((worldRenderSubscriber =
                  (WorldRenderSubscriber) super.fastArrayList.getObject(count2))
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

    int displayWidth = this.mcAA.MC_FIELDVA;
    int displayHeight = this.mcAA.MC_FIELDWA;
    if (renderHelper != null) {
      renderHelper.clearState();
      this.applyRenderState(renderHelper, displayWidth, displayHeight);
      this.updateRenderHelper(renderHelper, displayWidth, displayHeight);
      this.applyRenderHelper(renderHelper, displayWidth, displayHeight);
    }
  }

  private void applyRenderState(RenderHelper renderHelper, int count2, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);
    renderHelper.execute19();
    renderHelper.draw();

    try {
      count2 = 0;

      for (int index2 = super.fastArrayList2.getIndex(); count2 < index2; count2++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count2))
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

  private void applyRenderHelper(RenderHelper renderHelper, int count2, int intValue) {
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glViewport(0, 0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);
    renderHelper.execute19();
    renderHelper.draw();

    try {
      count2 = 0;

      for (int index2 = super.fastArrayList2.getIndex(); count2 < index2; count2++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count2))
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

  private void updateRenderHelper(RenderHelper renderHelper, int count2, int intValue) {
    renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES);
    renderHelper.execute19();
    renderHelper.render();

    try {
      count2 = 0;

      for (int index2 = super.fastArrayList2.getIndex(); count2 < index2; count2++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(count2))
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

  private void render() {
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
        MC_CLASSIA.MC_METHODUF(1.0F, 1.0F, 1.0F, 1.0F);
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
          MC_CLASSIA.MC_METHODUF(1.0F, 1.0F, 1.0F, 1.0F);
          return;
        }

        this.reset3();
        float size2 = size;
        MC_CLASSIA.MC_METHODaF();
        MC_CLASSIA.MC_METHODZF();
        MC_CLASSIA.MC_METHODOF();
        MC_CLASSIA.MC_METHODDI();
        MC_CLASSIA.MC_METHODUF(16.0F / 255.0F, 16.0F / 255.0F, 16.0F / 255.0F, 192.0F / 255.0F);
        TesselatorHelper.draw(7);
        GL11.glVertex2f(0.0F, 0.0F);
        GL11.glVertex2f(0.0F, this.mcAA.MC_FIELDWA);
        GL11.glVertex2f(this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);
        GL11.glVertex2f(this.mcAA.MC_FIELDVA, 0.0F);
        TesselatorHelper.render4();
        MC_CLASSIA.MC_METHODRF();
        if (DecodedPngImage.decodedPngImage == null) {
          (DecodedPngImage.decodedPngImage =
                  DecodedPngImage.getDecodedPngImage(DecodedPngImage.bytes))
              .update();
        }

        MC_CLASSIA.MC_METHODaA(DecodedPngImage.decodedPngImage.getIndex());
        if (address2 - this.address > 9000L) {
          float quotient = (float) (10000L - (address2 - this.address)) / 1000.0F;
          MC_CLASSIA.MC_METHODUF(1.0F, 1.0F, 1.0F, quotient);
        } else {
          MC_CLASSIA.MC_METHODUF(1.0F, 1.0F, 1.0F, 1.0F);
        }

        MC_CLASSIA.MC_METHOD_D(1.0F / size2, 1.0F / size2, 1.0F);
        int quotient2 = (this.mcAA.MC_FIELDVA - 865) / 2;
        int quotient3 = (this.mcAA.MC_FIELDWA - 480) / 2;
        TesselatorHelper.draw(7);
        GL11.glTexCoord2f(0.0F, 0.0F);
        GL11.glVertex2f(quotient2, quotient3);
        GL11.glTexCoord2f(0.0F, 1.0F);
        GL11.glVertex2f(quotient2, quotient3 + 480);
        GL11.glTexCoord2f(1.0F, 1.0F);
        GL11.glVertex2f(quotient2 + 865, quotient3 + 480);
        GL11.glTexCoord2f(1.0F, 0.0F);
        GL11.glVertex2f(quotient2 + 865, quotient3);
        TesselatorHelper.render4();
        MC_CLASSIA.MC_METHOD_D(size2, size2, 1.0F);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public void reset2() {
    this.render();
    MC_CLASSIA.MC_METHODyD(2982, floatBuffer3);
    MC_CLASSIA.MC_METHODyD(2983, floatBuffer4);
    this.onUpdate();
    RenderHelper renderHelper;
    if ((renderHelper = this.getRenderHelper()) != null) {
      renderHelper.updateInt(this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);
    }

    super.moduleManager.bitmapFontInstance.execute();
    if (renderHelper != null) {
      renderHelper.clearState();
      renderHelper.execute19();
      renderHelper.draw();
      GL11.glPushMatrix();

      try {
        int count2 = 0;

        for (int index2 = super.fastArrayList3.getIndex(); count2 < index2; count2++) {
          WorldRenderSubscriber worldRenderSubscriber;
          if ((worldRenderSubscriber =
                  (WorldRenderSubscriber) super.fastArrayList3.getObject(count2))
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
      GL11.glPopMatrix();
      renderHelper.execute20();
    }
  }

  public void reset4() {
    RenderHelper.vec3d.append(0.0, 0.0, 1.0);
    if (this.mcAA.MC_FIELDAA.MC_FIELD0D && this.mcAA.MC_FIELDAA.MC_FIELDTD == 0) {
      this.cameraViewportData.update();
      this.setCameraViewportData(this.cameraViewportData);
      this.cameraViewportData.isActive();
      this.cameraViewportData.createVec3d(1.0F, RenderHelper.vec3d);
    }

    MC_CLASSJA renderViewEntity = this.mcAA.MC_METHODnC();
    RenderHelper.vec3d.y = -RenderHelper.vec3d.y;
    RenderHelper.vec3d.setFloat(
        -((float) MathHelper.createDouble(this.mcAA.MC_METHODnC().MC_FIELD$D)));
    RenderHelper.vec3d.applyFloat(
        -((float) MathHelper.createDouble(this.mcAA.MC_METHODnC().MC_FIELD_D)));
    RenderHelper.vec3d.y = RenderHelper.vec3d.y + (RenderHelper.y + renderViewEntity.MC_METHODiF());
  }

  private void setCameraViewportData(CameraViewportData cameraViewportData2) {
    if (this.mcAA.MC_METHODnC() instanceof MC_CLASSNA) {
      MC_CLASSNA renderViewEntity = (MC_CLASSNA) this.mcAA.MC_METHODnC();
      float floatValue = 1.0F;
      if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
        floatValue = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
      }

      float difference = renderViewEntity.MC_FIELDDI - renderViewEntity.MC_FIELDEI;
      difference = -(renderViewEntity.MC_FIELDDI + difference * floatValue);
      float floatValue2 =
          ModuleFactory.createFloat(
              floatValue, renderViewEntity.MC_FIELDsG, renderViewEntity.MC_FIELDFI);
      float floatValue3 =
          ModuleFactory.createFloat(
              floatValue, renderViewEntity.MC_FIELDuG, renderViewEntity.MC_FIELDGI);
      cameraViewportData2.applyFloat(
          -(MC_CLASSRA.MC_METHODEC(difference * (float) Math.PI) * floatValue2 * 0.5F),
          MathHelper.parseFloat(
              MC_CLASSRA.MC_METHODFC(difference * (float) Math.PI) * floatValue2));
      Vec3f vec3f = Vec3f.vec3f3;
      float product = MC_CLASSRA.MC_METHODEC(difference * (float) Math.PI) * floatValue2 * 3.0F;
      RenderAngleState renderAngleState2 = this.renderAngleState;
      float floatValue4 = product;
      Vec3f vec3f2 = vec3f;
      renderAngleState2.applyVec3f(vec3f2, floatValue4);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
      vec3f = Vec3f.vec3f;
      product =
          MathHelper.parseFloat(
                  MC_CLASSRA.MC_METHODFC(difference * (float) Math.PI - 0.2F) * floatValue2)
              * 5.0F;
      renderAngleState2 = this.renderAngleState;
      floatValue4 = product;
      renderAngleState2.applyVec3f(vec3f, floatValue4);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
      renderAngleState2 = this.renderAngleState;
      Vec3f vec3f3 = Vec3f.vec3f;
      renderAngleState2.applyVec3f(vec3f3, floatValue3);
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

  @Override
  public void refresh() {
    if (framebuffer1_8 != null) {
      framebuffer1_8.update();
      framebuffer1_8 = null;
      Framebuffer1_8.resetState();
    }
  }

  private void draw() {
    if (framebuffer1_8 != null && framebuffer1_8.getCapacity() > 0) {
      float displayWidth = this.mcAA.MC_FIELDVA;
      float displayHeight = this.mcAA.MC_FIELDWA;
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glEnable(3553);
      TesselatorHelper.setInt(framebuffer1_8.getCapacity());
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(0.0F, displayHeight);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(displayWidth, displayHeight);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(displayWidth, 0.0F);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(0.0F, 0.0F);
      GL11.glEnd();
    }
  }
}

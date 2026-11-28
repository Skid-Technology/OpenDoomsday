package com.doomsdayclient.render;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.lib.png.DecodedPngImage;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.CameraViewportData;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.RenderAngleState;
import com.doomsdayclient.mc.render.Vec3f;
import com.doomsdayclient.mc.window.GameWindowTimer;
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
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSkB;

public class GlMatrixHelper1_14 extends GlMatrixHelper {
  public static float[] floats = new float[16];
  public static float[] floats2 = new float[16];
  public static float[] floats3 = new float[16];
  public static float[] floats4 = new float[16];
  public static FloatBuffer floatBuffer = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer2 = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer3 = NativeByteBufferHelper.getFloatBuffer();
  public static FloatBuffer floatBuffer4 = NativeByteBufferHelper.getFloatBuffer();
  public boolean enabled;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean active =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_15);
  public boolean visible =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4);
  public static MC_CLASSjC mcjC;
  public long address;
  public long handle;
  public CameraViewportData cameraViewportData = new CameraViewportData();
  public RenderAngleState renderAngleState = new RenderAngleState(0.0F);
  public boolean initialized;
  public long timestamp;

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

  private void applyRenderHelper(RenderHelper renderHelper, int y, int z) {
    TesselatorHelper.render(5889);
    TesselatorHelper.cleanup();
    TesselatorHelper.render(0.0, y, z, 0.0, 1000.0, 3000.0);
    TesselatorHelper.render(5888);
    TesselatorHelper.cleanup();
    TesselatorHelper.bind(0.0F, 0.0F, -2000.0F);
    TesselatorHelper.updateInt(0, 0, y, z);

    try {
      renderHelper.execute19();
      renderHelper.draw();
      y = 0;

      for (int index = super.fastArrayList2.getIndex(); y < index; y++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(y))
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

  private void updateRenderHelper(RenderHelper renderHelper, int y, int z) {
    TesselatorHelper.render(5889);
    TesselatorHelper.cleanup();
    TesselatorHelper.render(0.0, y, z, 0.0, 1000.0, 3000.0);
    TesselatorHelper.render(5888);
    TesselatorHelper.cleanup();
    TesselatorHelper.bind(0.0F, 0.0F, -2000.0F);
    TesselatorHelper.updateInt(0, 0, y, z);

    try {
      renderHelper.execute19();
      renderHelper.draw();
      y = 0;

      for (int index = super.fastArrayList2.getIndex(); y < index; y++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(y))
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

  private void writeRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    try {
      synchronized (floatBuffer2) {
        TesselatorHelper.render(5889);
        TesselatorHelper.render(floatBuffer2);
        TesselatorHelper.render(5888);
        TesselatorHelper.render(floatBuffer);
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

  private void processRenderHelper(RenderHelper renderHelper, int count, int intValue) {
    double guiScaleFactor =
        ((MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject())
            .MC_METHODbA();
    TesselatorHelper.render(5889);
    TesselatorHelper.cleanup();
    TesselatorHelper.render(0.0, count / guiScaleFactor, intValue / guiScaleFactor, 0.0, -1.0, 1.0);
    TesselatorHelper.render(5888);
    TesselatorHelper.cleanup();
    TesselatorHelper.render(5889);
    TesselatorHelper.render(floatBuffer4);
    TesselatorHelper.render(5888);
    TesselatorHelper.render(floatBuffer3);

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
            super.eventDispatchGuard.applyModuleFactory(
                worldRenderSubscriber.configure(), exception);
            this.setRenderHelper(renderHelper);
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

  private void onUpdate() {
    TesselatorHelper.render(5889);
    TesselatorHelper.initialize();
    TesselatorHelper.render(5888);
    TesselatorHelper.initialize();
    MC_CLASSEA object;
    int framebufferWidth =
        (object = (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject())
            .MC_METHODdE();
    int framebufferHeight = object.MC_METHODeE();
    double guiScaleFactor = object.MC_METHODbA();
    TesselatorHelper.updateInt(0, 0, framebufferWidth, framebufferHeight);
    TesselatorHelper.render(5889);
    TesselatorHelper.cleanup();
    TesselatorHelper.render(
        0.0, framebufferWidth / guiScaleFactor, framebufferHeight / guiScaleFactor, 0.0, -1.0, 1.0);
    TesselatorHelper.render(5888);
    TesselatorHelper.cleanup();
    RenderHelper renderHelper;
    if ((renderHelper = this.getRenderHelper()) != null) {
      renderHelper.updateInt(framebufferWidth, framebufferHeight);
    }

    renderHelper.reset2();
    this.applyRenderHelper(renderHelper, framebufferWidth, framebufferHeight);
    this.writeRenderHelper(renderHelper, framebufferWidth, framebufferHeight);
    this.updateRenderHelper(renderHelper, framebufferWidth, framebufferHeight);
    this.processRenderHelper(renderHelper, framebufferWidth, framebufferHeight);
    TesselatorHelper.render(5889);
    TesselatorHelper.resetState();
    TesselatorHelper.render(5888);
    TesselatorHelper.resetState();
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
      if (this.active) {
        TesselatorHelper.initialize();
        MC_CLASS1B renderInfo = MC_CLASSQB.MC_FIELDrC.MC_FIELDsC;
        TesselatorHelper.bind(
            MC_CLASSkB.MC_METHODbD(MC_CLASSQB.MC_FIELDrC.MC_FIELDsC.MC_METHODaD()),
            1.0F,
            0.0F,
            0.0F);
        TesselatorHelper.bind(
            MC_CLASSkB.MC_METHODbD(renderInfo.MC_METHODcD() + 180.0F), 0.0F, 1.0F, 0.0F);
      }

      try {
        TesselatorHelper.render(2982, floats);
        TesselatorHelper.render(2983, floats2);
        ((Buffer) floatBuffer2).position(0);
        floatBuffer2.put(floats2);
        ((Buffer) floatBuffer2).position(0);
        ((Buffer) floatBuffer).position(0);
        floatBuffer.put(floats);
        ((Buffer) floatBuffer).position(0);
        this.enabled = true;
        this.reset3();
        MC_CLASSEA object;
        int framebufferWidth =
            (object =
                    (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject())
                .MC_METHODdE();
        int framebufferHeight = object.MC_METHODeE();
        RenderHelper renderHelper;
        if ((renderHelper = this.getRenderHelper()) != null) {
          renderHelper.updateInt(framebufferWidth, framebufferHeight);
          MC_CLASSMA projectedView;
          RenderHelper.x =
              (projectedView = this.mcAA.MC_METHODxE().MC_FIELDBD.MC_METHODMD()).MC_FIELDSA;
          RenderHelper.y = projectedView.MC_FIELDTA;
          RenderHelper.z = projectedView.MC_FIELDUA;
          RenderHelper.minX = projectedView.MC_FIELDSA;
          RenderHelper.minY = projectedView.MC_FIELDTA;
          RenderHelper.minZ = projectedView.MC_FIELDUA;
          this.reset5();
        }

        RenderHelper renderHelper2;
        if ((renderHelper2 = this.readRenderHelper()) != null) {
          renderHelper2.clearState();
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
          renderHelper.clearState();
          this.applyRenderHelper2(renderHelper, framebufferWidth, framebufferHeight);
          this.dispatch(renderHelper, framebufferWidth, framebufferHeight);
          this.applyRenderHelper3(renderHelper, framebufferWidth, framebufferHeight);
        }
      } catch (Throwable exception3) {
        ClientLog.applyThrowable(exception3);
      }

      if (this.active) {
        TesselatorHelper.resetState();
      }
    }
  }

  private void dispatch(RenderHelper renderHelper, int count, int intValue) {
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

  private void applyRenderHelper2(RenderHelper renderHelper, int y, int z) {
    TesselatorHelper.render(5889);
    TesselatorHelper.initialize();
    TesselatorHelper.cleanup();
    TesselatorHelper.render(0.0, y, z, 0.0, 1000.0, 3000.0);
    TesselatorHelper.render(5888);
    TesselatorHelper.initialize();
    TesselatorHelper.cleanup();
    TesselatorHelper.bind(0.0F, 0.0F, -2000.0F);
    TesselatorHelper.updateInt(0, 0, y, z);
    renderHelper.execute19();
    renderHelper.draw();

    try {
      y = 0;

      for (int index = super.fastArrayList2.getIndex(); y < index; y++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(y))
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
    TesselatorHelper.render(5889);
    TesselatorHelper.resetState();
    TesselatorHelper.render(5888);
    TesselatorHelper.resetState();
  }

  private void applyRenderHelper3(RenderHelper renderHelper, int y, int z) {
    TesselatorHelper.render(5889);
    TesselatorHelper.initialize();
    TesselatorHelper.cleanup();
    TesselatorHelper.render(0.0, y, z, 0.0, 1000.0, 3000.0);
    TesselatorHelper.render(5888);
    TesselatorHelper.initialize();
    TesselatorHelper.cleanup();
    TesselatorHelper.bind(0.0F, 0.0F, -2000.0F);
    TesselatorHelper.updateInt(0, 0, y, z);
    renderHelper.execute19();
    renderHelper.draw();

    try {
      y = 0;

      for (int index = super.fastArrayList2.getIndex(); y < index; y++) {
        WorldRenderSubscriber worldRenderSubscriber;
        if ((worldRenderSubscriber = (WorldRenderSubscriber) super.fastArrayList2.getObject(y))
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
    TesselatorHelper.render(5889);
    TesselatorHelper.resetState();
    TesselatorHelper.render(5888);
    TesselatorHelper.resetState();
    FramebufferAdapter.initialize();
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
        MC_CLASSaA.MC_METHODPP(1.0F, 1.0F, 1.0F, 1.0F);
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
          MC_CLASSaA.MC_METHODPP(1.0F, 1.0F, 1.0F, 1.0F);
          return;
        }

        MC_CLASSKD instance;
        MC_CLASSGC buffer = (instance = MC_CLASSKD.MC_METHODeG()).MC_METHODfG();
        if (super.moduleManager.minecraftBridge == null) {
          return;
        }

        GameWindowTimer gameWindowTimer = super.moduleManager.minecraftBridge.gameWindowTimer;
        if (super.moduleManager.minecraftBridge.gameWindowTimer == null) {
          return;
        }

        MC_CLASSEA object;
        float guiScaleFactor =
            (float) (object = (MC_CLASSEA) gameWindowTimer.buildObject()).MC_METHODbA();
        MC_CLASSZC.MC_METHODnG();
        MC_CLASSZC.MC_METHODlG();
        MC_CLASSZC.MC_METHODCN();
        MC_CLASSZC.MC_METHODEN();
        buffer.MC_METHODgG(7, MC_CLASSMD.MC_FIELDLE);
        float floatValue = 0.0F;
        float floatValue2 = 0.0F;
        gameWindowTimer.applyObject(buffer, floatValue2, floatValue, -1072689136);
        float framebufferHeight = object.MC_METHODeE();
        float floatValue3 = 0.0F;
        gameWindowTimer.applyObject(buffer, floatValue3, framebufferHeight, -1072689136);
        float framebufferHeight2 = object.MC_METHODeE();
        float framebufferWidth = object.MC_METHODdE();
        gameWindowTimer.applyObject(buffer, framebufferWidth, framebufferHeight2, -1072689136);
        float framebufferWidth2 = object.MC_METHODdE();
        float floatValue4 = 0.0F;
        float floatValue5 = framebufferWidth2;
        gameWindowTimer.applyObject(buffer, floatValue5, floatValue4, -1072689136);
        instance.MC_METHODhG();
        MC_CLASSZC.MC_METHODJN();
        if (DecodedPngImage.decodedPngImage == null) {
          (DecodedPngImage.decodedPngImage =
                  DecodedPngImage.getDecodedPngImage(DecodedPngImage.bytes))
              .update();
        }

        MC_CLASSZC.MC_METHOD0D(DecodedPngImage.decodedPngImage.getIndex());
        if (address2 - this.address > 9000L) {
          float quotient = (float) (10000L - (address2 - this.address)) / 1000.0F;
          MC_CLASSaA.MC_METHODPP(1.0F, 1.0F, 1.0F, quotient);
        } else {
          MC_CLASSaA.MC_METHODPP(1.0F, 1.0F, 1.0F, 1.0F);
        }

        MC_CLASSZC.MC_METHODrE(1.0F / guiScaleFactor, 1.0F / guiScaleFactor, 1.0F);
        int quotient2 = (object.MC_METHODdE() - 865) / 2;
        int quotient3 = (object.MC_METHODeE() - 480) / 2;
        buffer.MC_METHODgG(7, MC_CLASSMD.MC_FIELD3J);
        framebufferWidth2 = quotient2;
        float floatValue6 = quotient3;
        float floatValue7 = framebufferWidth2;
        gameWindowTimer.applyObject(buffer, floatValue7, floatValue6, 0, 0);
        framebufferWidth2 = quotient2;
        float sum = quotient3 + 480;
        float floatValue8 = framebufferWidth2;
        gameWindowTimer.applyObject(buffer, floatValue8, sum, 0, 1);
        framebufferWidth2 = quotient2 + 865;
        float sum2 = quotient3 + 480;
        float floatValue9 = framebufferWidth2;
        gameWindowTimer.applyObject(buffer, floatValue9, sum2, 1, 1);
        framebufferWidth2 = quotient2 + 865;
        float floatValue10 = quotient3;
        gameWindowTimer.applyObject(buffer, framebufferWidth2, floatValue10, 1, 0);
        instance.MC_METHODhG();
        MC_CLASSZC.MC_METHODrE(guiScaleFactor, guiScaleFactor, 1.0F);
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
      TesselatorHelper.render(2982, floats3);
      TesselatorHelper.render(2983, floats4);
      ((Buffer) floatBuffer4).position(0);
      floatBuffer4.put(floats4);
      ((Buffer) floatBuffer4).position(0);
      ((Buffer) floatBuffer3).position(0);
      floatBuffer3.put(floats3);
      ((Buffer) floatBuffer3).position(0);
      this.reset3();
      RenderHelper renderHelper = this.getRenderHelper();
      MC_CLASSEA object =
          (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject();
      if (renderHelper != null) {
        int framebufferWidth = object.MC_METHODdE();
        int framebufferHeight = object.MC_METHODeE();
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
    if (!super.moduleManager.minecraftBridge.postChainEffectAccess.isActive()) {
      float renderPartialTicks = this.mcAA.MC_METHODKF();
      MC_CLASSMA positionVec = this.mcAA.MC_FIELDZE.MC_METHODmD();
      double x = positionVec.MC_FIELDSA;
      double lastTickPosX = this.mcAA.MC_FIELDZE.MC_FIELDcD;
      double doubleValue =
          (float)
              (ModuleFactory.createDouble(lastTickPosX, x, renderPartialTicks) - RenderHelper.x);
      double y = positionVec.MC_FIELDTA;
      double lastTickPosY = this.mcAA.MC_FIELDZE.MC_FIELDdD;
      double sum =
          (float) ModuleFactory.createDouble(lastTickPosY, y, renderPartialTicks)
              + this.mcAA.MC_FIELDZE.MC_METHODCH();
      double z = positionVec.MC_FIELDUA;
      double lastTickPosZ = this.mcAA.MC_FIELDZE.MC_FIELDeD;
      double doubleValue2 =
          (float)
              (ModuleFactory.createDouble(lastTickPosZ, z, renderPartialTicks) - RenderHelper.z);
      RenderHelper.vec3d.append(doubleValue, sum, doubleValue2);
    } else {
      float floatValue = 1.0F;
      if (super.moduleManager.minecraftBridge.postChainEffectAccess.isReady()) {
        floatValue = -1.0F;
      }

      RenderHelper.vec3d.append(0.0, 0.0, floatValue);
      if (this.mcAA.MC_FIELDAA.MC_FIELDaE) {
        this.cameraViewportData.update();
        this.setCameraViewportData(this.cameraViewportData);
        this.cameraViewportData.isActive();
        this.cameraViewportData.createVec3d(floatValue, RenderHelper.vec3d);
      }

      RenderHelper.vec3d.y = -RenderHelper.vec3d.y;
      MC_CLASS1B info = this.mcAA.MC_METHODxE().MC_FIELDBD;
      RenderHelper.vec3d.setFloat(-((float) MathHelper.createDouble(info.MC_METHODaD())));
      RenderHelper.vec3d.applyFloat(-((float) MathHelper.createDouble(info.MC_METHODcD())));
      RenderHelper.vec3d.y = RenderHelper.vec3d.y + RenderHelper.y;
    }
  }

  private void setCameraViewportData(CameraViewportData cameraViewportData2) {
    if (this.mcAA.MC_METHOD9C() instanceof MC_CLASSGA) {
      MC_CLASSGA renderViewEntity = (MC_CLASSGA) this.mcAA.MC_METHOD9C();
      float renderPartialTicks = this.mcAA.MC_METHODKF();
      float difference = renderViewEntity.MC_FIELDcE - renderViewEntity.MC_FIELDdE;
      difference = -(renderViewEntity.MC_FIELDcE + difference * renderPartialTicks);
      float floatValue =
          MC_CLASSkB.MC_METHOD6G(
              renderPartialTicks, renderViewEntity.MC_FIELDeE, renderViewEntity.MC_FIELDfE);
      cameraViewportData2.applyFloat(
          -(MC_CLASSkB.MC_METHODSC(difference * (float) Math.PI) * floatValue * 0.5F),
          MathHelper.parseFloat(MC_CLASSkB.MC_METHODTC(difference * (float) Math.PI) * floatValue));
      Vec3f vec3f = Vec3f.vec3f3;
      float product = MC_CLASSkB.MC_METHODSC(difference * (float) Math.PI) * floatValue * 3.0F;
      RenderAngleState renderAngleState2 = this.renderAngleState;
      float floatValue2 = product;
      Vec3f vec3f2 = vec3f;
      renderAngleState2.applyVec3f(vec3f2, floatValue2);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
      vec3f = Vec3f.vec3f;
      product =
          MathHelper.parseFloat(
                  MC_CLASSkB.MC_METHODTC(difference * (float) Math.PI - 0.2F) * floatValue)
              * 5.0F;
      renderAngleState2 = this.renderAngleState;
      floatValue2 = product;
      renderAngleState2.applyVec3f(vec3f, floatValue2);
      cameraViewportData2.applyFloat(
          this.renderAngleState.getX(),
          this.renderAngleState.getY(),
          this.renderAngleState.getZ(),
          this.renderAngleState.getWidth());
    }
  }

  @Override
  public void refresh() {
    if (mcjC != null) {
      mcjC.MC_METHODEI();
      mcjC = null;
      FramebufferAdapter.initialize();
    }
  }

  @Override
  public void execute() {
    this.refresh();
  }

  private void dispatch() {
    if (mcjC != null) {
      int intValue = 0;
      if (super.moduleManager.minecraftBridge.screenSlotIndexAccess != null) {
        intValue = super.moduleManager.minecraftBridge.screenSlotIndexAccess.getInt(mcjC);
      }

      if (intValue > 0) {
        MC_CLASSEA object;
        float framebufferWidth =
            (object =
                    (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject())
                .MC_METHODdE();
        float framebufferHeight = object.MC_METHODeE();
        TesselatorHelper.applyRenderState(1.0F, 1.0F, 1.0F, 1.0F);
        TesselatorHelper.applyInt(3553);
        TesselatorHelper.setInt(intValue);
        TesselatorHelper.draw(7);
        TesselatorHelper.draw(0.0F, 0.0F);
        TesselatorHelper.render(0.0F, framebufferHeight);
        TesselatorHelper.draw(1.0F, 0.0F);
        TesselatorHelper.render(framebufferWidth, framebufferHeight);
        TesselatorHelper.draw(1.0F, 1.0F);
        TesselatorHelper.render(framebufferWidth, 0.0F);
        TesselatorHelper.draw(0.0F, 1.0F);
        TesselatorHelper.render(0.0F, 0.0F);
        TesselatorHelper.render4();
      }
    }
  }
}

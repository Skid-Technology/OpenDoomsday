package com.doomsdayclient.render.shader;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.vulkan.VulkanOverlayPassBase;
import java.util.List;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_17 extends BlurShaderPass {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  public final MC_CLASSAA[] mcAAs = new MC_CLASSAA[2];
  public Object object;
  public MC_CLASSAA mcAA;
  public boolean enabled;
  public Object object2;
  public int height;
  public int y;
  public final Matrix4f matrix4f = new Matrix4f();
  public boolean visible;

  public void setInt(int intValue) {}

  @Override
  public void execute() {
    if (ClientState.dirty) {
      this.refresh();
    } else {
      Object object3;
      if ((object3 =
              super.moduleManager.clientSessionStateAdapter.memberAccessorBase43.readObject(
                  this.mcLA.MC_FIELDsA))
          != this.object) {
        this.object = object3;
        this.mcAAs[0] = null;
        this.mcAAs[1] = null;
        if (object3 != null) {
          List<?> shaderPasses =
              (List<?>)
                  super.moduleManager.clientSessionStateAdapter.memberAccessorBase44.readObject(
                      object3);
          if (shaderPasses != null) {
            int count2 = 0;

            for (int shaderPassIndex = 0;
                shaderPassIndex < shaderPasses.size() && count2 < 2;
                shaderPassIndex++) {
              MC_CLASSAA effect = ((A) shaderPasses.get(shaderPassIndex)).MC_METHOD7A();
              if (matchesObject(
                  super.moduleManager.clientSessionStateAdapter.memberAccessorBase46.readObject(
                      effect))) {
                this.mcAAs[count2++] = effect;
              }
            }

            if (count2 < 2 && shaderPasses.size() == 4) {
              this.mcAAs[0] = ((A) shaderPasses.get(1)).MC_METHOD7A();
              this.mcAAs[1] = ((A) shaderPasses.get(2)).MC_METHOD7A();
              count2 = 2;
            }

            if (count2 < 2) {
              this.mcAAs[0] = null;
              this.mcAAs[1] = null;
            }
          }
        }
      }
    }
  }

  private boolean isSupported() {
    if (this.mcAAs[0] != null && this.mcAAs[0].MC_METHOD8A(createString()) == null) {
      this.refresh();
      return (this.mcAA != null);
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.mcAA == null && !this.enabled) {
      this.enabled = true;

      try {
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_20_5)) {
          BoxBlurPass boxBlurPass = (BoxBlurPass) Reflector.getObject(BoxBlurPass.class);
          this.mcAA = (MC_CLASSAA) boxBlurPass.getObject();
          this.enabled = false;
          return;
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  @Override
  public void update() {
    super.update();
    if (this.mcAA != null) {
      this.mcAA.MC_METHOD7G();
      this.mcAA = null;
      this.enabled = false;
    }
  }

  @Override
  public boolean isActive() {
    if (ClientState.dirty) {
      return (this.mcAA != null);
    } else {
      return (this.mcAAs[0] != null && this.mcAAs[1] != null);
    }
  }

  @Override
  public int getInt() {
    return this.mcLA.MC_METHODgC().MC_METHODhC();
  }

  @Override
  public int readInt() {
    return this.mcLA.MC_METHODgC().MC_METHODiC();
  }

  @Override
  public Object getObject() {
    return this.mcLA.MC_METHOD2A();
  }

  @Override
  public int buildInt() {
    if (!ClientState.dirty || !this.visible) {
      return super.buildInt();
    } else {
      return super.framebufferTarget2 != null ? super.framebufferTarget2.getCapacity() : -1;
    }
  }

  @Override
  public boolean isValid() {
    if (ClientState.dirty) {
      return this.canRun();
    } else {
      FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
      FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
      int height2 = super.index;
      int y2 = super.count;
      if (this.object2 == null || height2 != this.height || y2 != this.y) {
        this.object2 = DrawContextHelper.computeObject(height2, y2);
        this.height = height2;
        this.y = y2;
      }

      FramebufferAdapter.onBoolean(false);
      TesselatorHelper.setInt(framebufferTarget3.getCapacity());
      GL11.glCopyTexSubImage2D(
          3553,
          0,
          super.size,
          super.length,
          super.size,
          super.length,
          super.capacity,
          super.offset);
      boolean supported;
      MC_CLASSAA effectInstance = (supported = this.isSupported()) ? this.mcAA : this.mcAAs[0];
      MC_CLASSAA effectInstance2 = supported ? this.mcAA : this.mcAAs[1];
      int frameBufferId = this.mcLA.MC_METHOD2A().MC_FIELDHB;
      MC_CLASS7B.MC_METHODAD();
      MC_CLASS7B.MC_METHODCD();

      try {
        MC_CLASS7B.MC_METHODDD(super.size, super.length, super.capacity, super.offset);

        for (int index2 = 0; index2 < 2; index2++) {
          float floatValue = supported ? 1.0F : 0.0F;
          float floatValue2 = 0.0F;
          this.applyMcAA(
              effectInstance,
              framebufferTarget3,
              framebufferTarget22,
              height2,
              y2,
              floatValue,
              floatValue2);
          float floatValue3 = supported ? 1.0F : 0.0F;
          float floatValue4 = 0.0F;
          this.applyMcAA(
              effectInstance2,
              framebufferTarget22,
              framebufferTarget3,
              height2,
              y2,
              floatValue4,
              floatValue3);
        }

        this.mcLA.MC_METHOD2A().MC_FIELDHB = frameBufferId;
        if (super.active) {
          MC_CLASS7B.MC_METHODED();
          framebufferTarget3.applyBoolean(false);
          TesselatorHelper.setInt(this.mcLA.MC_METHOD2A().MC_METHODBG());
          GL11.glCopyTexSubImage2D(
              3553,
              0,
              super.delay,
              super.ticks,
              super.delay,
              super.ticks,
              super.color,
              super.width);
        } else {
          framebufferTarget3.applyBoolean(false);
          MC_CLASS7B.MC_METHODDD(super.delay, super.ticks, super.color, super.width);
          MC_CLASS7B.MC_METHOD8G(false, false, false, true);
          MC_CLASS7B.MC_METHODVD(0.0F, 0.0F, 0.0F, 1.0F);
          GL11.glClear(16384);
          MC_CLASS7B.MC_METHOD8G(true, true, true, true);
          MC_CLASS7B.MC_METHODED();
        }
      } finally {
        this.mcLA.MC_METHOD2A().MC_FIELDHB = frameBufferId;
        MC_CLASS7B.MC_METHODED();
        if (!supported) {
          setMcAA(this.mcAAs[0]);
          setMcAA(this.mcAAs[1]);
        }

        MC_CLASS7B.MC_METHOD_C();
        FramebufferAdapter.onBoolean(true);
        initialize();
      }

      return true;
    }
  }

  private static void initialize() {
    MC_CLASSzA positionTexShader;
    if ((positionTexShader = MC_CLASS1A.MC_METHODkA()) != null) {
      positionTexShader.MC_METHODmF();
    }
  }

  private void applyMcAA(
      MC_CLASSAA effectInstance,
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      int doubleValue,
      int doubleValue2,
      float floatValue,
      float floatValue2) {
    framebufferAdapter2.applyBoolean(true);
    this.mcLA.MC_METHOD2A().MC_FIELDHB = framebufferAdapter2.getInt();
    MC_CLASS0A uniform;
    if ((uniform = effectInstance.MC_METHOD8A(getString())) != null) {
      super.moduleManager.minecraftBridge.minecraftGameBridge.updateObject(uniform, this.object2);
    }

    MC_CLASS0A uniform2;
    if ((uniform2 = effectInstance.MC_METHOD8A(readString())) != null) {
      uniform2.MC_METHOD9A(doubleValue, doubleValue2);
    }

    MC_CLASS0A uniform3;
    if ((uniform3 = effectInstance.MC_METHOD8A(buildString())) != null) {
      uniform3.MC_METHOD9A(doubleValue, doubleValue2);
    }

    MC_CLASS0A uniform4;
    if ((uniform4 = effectInstance.MC_METHOD8A(createString())) != null) {
      uniform4.MC_METHOD6G(super.x);
    }

    if (floatValue != 0.0F || floatValue2 != 0.0F) {
      MC_CLASS0A uniform5;
      if ((uniform5 = effectInstance.MC_METHOD8A(computeString())) != null) {
        uniform5.MC_METHOD9A(floatValue, floatValue2);
      }

      MC_CLASS0A uniform6;
      if ((uniform6 = effectInstance.MC_METHOD8A(getString2())) != null) {
        uniform6.MC_METHOD6G(1.0F);
      }
    }

    int capacity2 = framebufferAdapter.getCapacity();
    effectInstance.MC_METHOD0A(getString3(), new BlurShaderPassSupplier1_17(this, capacity2));
    effectInstance.MC_METHOD$A();
    PoseStackOps poseStackOps;
    (poseStackOps =
            PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDMB))
        .createPoseStackOps(0.0, 0.0, 500.0)
        .execute();
    poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
    poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
    poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
    PoseStackProvider.cleanup();
    effectInstance.MC_METHOD_A();
    effectInstance.MC_METHOD0A(getString3(), null);
  }

  private boolean canRun() {
    FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
    FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
    MC_CLASSAA mcAA2 = this.mcAA;
    MC_CLASS4A mainRenderTarget = this.mcLA.MC_METHOD2A();
    int index2 = super.index;
    int count2 = super.count;
    this.visible = false;
    this.matrix4f.setOrtho(0.0F, index2, 0.0F, count2, 0.1F, 1000.0F);
    MC_CLASS7B.MC_METHODAD();
    MC_CLASS7B.MC_METHOD$G();
    MC_CLASS7B.MC_METHOD_G(false);
    this.setInt(519);
    MC_CLASS7B.MC_METHODCD();

    try {
      boolean enabled2;
      if (enabled2 = VulkanOverlayPassBase.isEnabled()) {
        MC_CLASS7B.MC_METHODED();
        framebufferTarget3.applyFloat(0.0F, 0.0F, 0.0F, 1.0F);
        framebufferTarget3.tick();
        framebufferTarget22.applyFloat(0.0F, 0.0F, 0.0F, 1.0F);
        framebufferTarget22.tick();
        MC_CLASS7B.MC_METHODCD();
        MC_CLASS7B.MC_METHOD8G(true, true, true, false);
      }

      mainRenderTarget.MC_METHODAH();
      int capacity2 = mainRenderTarget.MC_METHODBG();
      int offset2 = super.offset;
      int capacity3 = super.capacity;
      int length2 = super.length;
      int size2 = super.size;
      float floatValue = 0.0F;
      int intValue = capacity2;
      this.applyMcAA(
          mcAA2,
          intValue,
          framebufferTarget3,
          index2,
          count2,
          floatValue,
          size2,
          length2,
          capacity3,
          offset2,
          true);
      MC_CLASS7B.MC_METHOD8G(true, true, true, true);

      for (int index3 = 0; index3 < 2; index3++) {
        capacity2 = framebufferTarget3.getCapacity();
        int offset3 = super.offset;
        int capacity4 = super.capacity;
        int length3 = super.length;
        int size3 = super.size;
        float floatValue2 = 0.0F;
        float floatValue3 = 1.0F;
        float x2 = super.x;
        int intValue2 = capacity2;
        this.applyMcAA(
            mcAA2,
            intValue2,
            framebufferTarget22,
            index2,
            count2,
            x2,
            floatValue3,
            floatValue2,
            size3,
            length3,
            capacity4,
            offset3,
            true);
        capacity2 = framebufferTarget22.getCapacity();
        int offset4 = super.offset;
        int capacity5 = super.capacity;
        int length4 = super.length;
        int size4 = super.size;
        float floatValue4 = 1.0F;
        float floatValue5 = 0.0F;
        float x3 = super.x;
        int intValue3 = capacity2;
        this.applyMcAA(
            mcAA2,
            intValue3,
            framebufferTarget3,
            index2,
            count2,
            x3,
            floatValue5,
            floatValue4,
            size4,
            length4,
            capacity5,
            offset4,
            true);
      }

      if (super.active) {
        mainRenderTarget.MC_METHOD3A(false);
        MC_CLASS2A.MC_METHODpF(0, count2, index2, -count2);
        MC_CLASS7B.MC_METHODDD(super.delay, super.ticks, super.color, super.width);
        MC_CLASS7B.MC_METHOD8G(true, true, true, enabled2);
        capacity2 = framebufferTarget3.getCapacity();
        float floatValue6 = 0.0F;
        float floatValue7 = 1.0F;
        float floatValue8 = 0.0F;
        int intValue4 = capacity2;
        this.applyMcAA(mcAA2, intValue4, index2, count2, floatValue8, floatValue7, floatValue6);
      } else {
        framebufferTarget22.applyFloat(0.0F, 0.0F, 0.0F, 1.0F);
        framebufferTarget22.tick();
        MC_CLASS7B.MC_METHOD8G(true, true, true, false);
        capacity2 = framebufferTarget3.getCapacity();
        int difference = count2 - super.ticks - super.width;
        int width2 = super.width;
        int color2 = super.color;
        int delay2 = super.delay;
        float floatValue9 = 0.0F;
        float floatValue10 = 1.0F;
        float floatValue11 = 0.0F;
        int intValue5 = capacity2;
        this.applyMcAA(
            mcAA2,
            intValue5,
            framebufferTarget22,
            index2,
            count2,
            floatValue11,
            floatValue10,
            floatValue9,
            delay2,
            difference,
            color2,
            width2,
            false);
        this.visible = true;
      }
    } finally {
      MC_CLASS7B.MC_METHOD8G(true, true, true, true);
      MC_CLASS7B.MC_METHODED();
      this.setInt(515);
      MC_CLASS7B.MC_METHOD_G(true);
      MC_CLASS7B.MC_METHODBH();
      MC_CLASS7B.MC_METHOD_C();
      mainRenderTarget.MC_METHOD3A(true);
      MC_CLASS2A.MC_METHODpF(0, 0, index2, count2);
    }

    return true;
  }

  private void applyMcAA(
      MC_CLASSAA effectInstance,
      int intValue,
      FramebufferAdapter framebufferAdapter,
      int intValue2,
      int intValue3,
      float floatValue,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      boolean flag) {
    float floatValue2 = 0.0F;
    float floatValue3 = 1.0F;
    this.applyMcAA(
        effectInstance,
        intValue,
        framebufferAdapter,
        intValue2,
        intValue3,
        floatValue,
        floatValue3,
        floatValue2,
        intValue4,
        intValue5,
        intValue6,
        intValue7,
        flag);
  }

  private void applyMcAA(
      MC_CLASSAA effectInstance,
      int intValue,
      FramebufferAdapter framebufferAdapter,
      int intValue2,
      int intValue3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      boolean flag) {
    framebufferAdapter.applyBoolean(true);
    if (flag) {
      MC_CLASS2A.MC_METHODpF(0, intValue3, intValue2, -intValue3);
    } else {
      MC_CLASS2A.MC_METHODpF(0, 0, intValue2, intValue3);
    }

    MC_CLASS7B.MC_METHODDD(intValue4, intValue5, intValue6, intValue7);
    this.applyMcAA(
        effectInstance, intValue, intValue2, intValue3, floatValue, floatValue2, floatValue3);
  }

  private void applyMcAA(
      MC_CLASSAA effectInstance,
      int intValue,
      int doubleValue,
      int doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    MC_CLASS0A uniform;
    if ((uniform = effectInstance.MC_METHOD8A(getString())) != null) {
      uniform.MC_METHODUF(this.matrix4f);
    }

    if ((uniform = effectInstance.MC_METHOD8A(readString())) != null) {
      uniform.MC_METHOD9A(doubleValue, doubleValue2);
    }

    if ((uniform = effectInstance.MC_METHOD8A(buildString())) != null) {
      uniform.MC_METHOD9A(doubleValue, doubleValue2);
    }

    if ((uniform = effectInstance.MC_METHOD8A(createString())) != null) {
      uniform.MC_METHOD6G(floatValue);
    }

    MC_CLASS0A uniform2;
    if ((uniform2 = effectInstance.MC_METHOD8A(computeString())) != null) {
      uniform2.MC_METHOD9A(floatValue2, floatValue3);
    }

    MC_CLASS0A uniform3;
    if ((uniform3 = effectInstance.MC_METHOD8A(getString2())) != null) {
      uniform3.MC_METHOD6G(1.0F);
    }

    effectInstance.MC_METHOD0A(getString3(), new BlurShaderPassSupplierAdapter1_17(this, intValue));
    effectInstance.MC_METHOD$A();
    PoseStackOps poseStackOps;
    (poseStackOps =
            PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDMB))
        .createPoseStackOps(0.0, 0.0, 500.0)
        .execute();
    poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
    poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
    poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
    PoseStackProvider.cleanup();
    effectInstance.MC_METHOD_A();
    effectInstance.MC_METHOD0A(getString3(), null);
  }

  private static void setMcAA(MC_CLASSAA mcAA2) {
    MC_CLASS0A uniform;
    if (mcAA2 != null && (uniform = mcAA2.MC_METHOD8A(createString())) != null) {
      uniform.MC_METHOD6G(2.0F);
    }
  }
}

package com.doomsdayclient.render.shader;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.vulkan.VulkanOverlayPassBase;
import java.util.List;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSmC;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_21_4 extends BlurShaderPass {
  private static MC_CLASSgA mcgA;
  private static MC_CLASS7B mc7B;
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();
  public MC_CLASSCB mcCB;
  public Object object;
  public Object object2;
  public int height;
  public int y;
  public final Matrix4f matrix4f = new Matrix4f();
  public boolean enabled;

  private static MC_CLASSgA getMcgA() {
    if (mcgA == null) {
      mcgA = MC_CLASSgA.MC_METHODHC(getString8());
    }

    return mcgA;
  }

  private static MC_CLASS7B getMc7B() {
    if (mc7B == null) {
      mc7B =
          new MC_CLASS7B(
              MC_CLASSgA.MC_METHODHC(getString9()), MC_CLASS3A.MC_FIELDaA, MC_CLASSmC.MC_FIELDqC);
    }

    return mc7B;
  }

  @Override
  public void execute() {
    if (ClientState.dirty) {
      this.mcCB = null;

      try {
        MC_CLASSCB mcCB2;
        if ((mcCB2 = this.mcIA.MC_METHODJC().MC_METHODIE(getMc7B())) != null
            && mcCB2.MC_METHODMC(createString()) != null) {
          this.mcCB = mcCB2;
          return;
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    } else {
      MC_CLASSHB object3;
      if ((object3 = this.mcIA.MC_METHODJC().MC_METHODKC(getMcgA(), MC_CLASSGB.MC_FIELDvA))
          != this.object) {
        this.object = object3;
        this.mcCB = null;

        try {
          this.mcCB = this.mcIA.MC_METHODJC().MC_METHODIE(getMc7B());
        } catch (Throwable exception2) {
          ClientLog.applyThrowable(exception2);
        }

        if (this.mcCB == null || this.mcCB.MC_METHODMC(createString()) == null) {
          this.mcCB = null;
          if (object3 != null) {
            List items;
            if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null) {
              for (int index2 = 0; index2 < items.size(); index2++) {
                MC_CLASSCB mcCB3;
                if ((mcCB3 = ((MC_CLASSIB) items.get(index2)).MC_METHODLC()) != null
                    && mcCB3.MC_METHODMC(computeString()) != null) {
                  this.mcCB = mcCB3;
                  return;
                }
              }
            }
          }
        }
      }
    }
  }

  @Override
  public boolean isActive() {
    return (this.mcCB != null);
  }

  @Override
  public int getInt() {
    return this.mcIA.MC_METHOD8A().MC_METHOD9A();
  }

  @Override
  public int readInt() {
    return this.mcIA.MC_METHOD8A().MC_METHOD0A();
  }

  @Override
  public Object getObject() {
    return this.mcIA.MC_METHOD$A();
  }

  @Override
  public int buildInt() {
    if (!ClientState.dirty || !this.enabled) {
      return super.buildInt();
    } else {
      return super.framebufferTarget2 != null ? super.framebufferTarget2.getCapacity() : -1;
    }
  }

  @Override
  public boolean isValid() {
    if (ClientState.dirty) {
      return this.isSupported();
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
      int frameBufferId = this.mcIA.MC_METHOD$A().MC_FIELDRA;
      MC_CLASSzA.MC_METHODiB();
      MC_CLASSzA.MC_METHODkB();

      try {
        MC_CLASSzA.MC_METHODlB(super.size, super.length, super.capacity, super.offset);

        for (int index2 = 0; index2 < 2; index2++) {
          float floatValue = 0.0F;
          float floatValue2 = 1.0F;
          this.applyFramebufferAdapter(
              framebufferTarget3, framebufferTarget22, height2, y2, floatValue2, floatValue);
          float floatValue3 = 1.0F;
          float floatValue4 = 0.0F;
          this.applyFramebufferAdapter(
              framebufferTarget22, framebufferTarget3, height2, y2, floatValue4, floatValue3);
        }

        this.mcIA.MC_METHOD$A().MC_FIELDRA = frameBufferId;
        if (super.active) {
          MC_CLASSzA.MC_METHODmB();
          framebufferTarget3.applyBoolean(false);
          TesselatorHelper.setInt(this.mcIA.MC_METHOD$A().MC_METHOD6F());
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
          MC_CLASSzA.MC_METHODlB(super.delay, super.ticks, super.color, super.width);
          MC_CLASSzA.MC_METHODpG(false, false, false, true);
          MC_CLASSzA.MC_METHOD4B(0.0F, 0.0F, 0.0F, 1.0F);
          GL11.glClear(16384);
          MC_CLASSzA.MC_METHODpG(true, true, true, true);
          MC_CLASSzA.MC_METHODmB();
        }
      } finally {
        this.mcIA.MC_METHOD$A().MC_FIELDRA = frameBufferId;
        MC_CLASSzA.MC_METHODmB();
        MC_CLASSzA.MC_METHODhB();
        FramebufferAdapter.onBoolean(true);
      }

      return true;
    }
  }

  private void applyFramebufferAdapter(
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      int doubleValue,
      int doubleValue2,
      float floatValue,
      float floatValue2) {
    framebufferAdapter2.applyBoolean(true);
    this.mcIA.MC_METHOD$A().MC_FIELDRA = framebufferAdapter2.getInt();
    MC_CLASSDB uniform;
    if ((uniform = this.mcCB.MC_METHODMC(getString())) != null) {
      super.moduleManager.minecraftBridge.minecraftGameBridge.updateObject(uniform, this.object2);
    }

    MC_CLASSDB uniform2;
    if ((uniform2 = this.mcCB.MC_METHODMC(readString())) != null) {
      uniform2.MC_METHODNC(doubleValue, doubleValue2);
    }

    MC_CLASSDB uniform3;
    if ((uniform3 = this.mcCB.MC_METHODMC(buildString())) != null) {
      uniform3.MC_METHODNC(doubleValue, doubleValue2);
    }

    MC_CLASSDB uniform4;
    if ((uniform4 = this.mcCB.MC_METHODMC(computeString())) != null) {
      uniform4.MC_METHODNC(floatValue, floatValue2);
    }

    MC_CLASSDB uniform5;
    if ((uniform5 = this.mcCB.MC_METHODMC(createString())) != null) {
      uniform5.MC_METHODoG(super.x);
    }

    MC_CLASSDB uniform6;
    if ((uniform6 = this.mcCB.MC_METHODMC(getString2())) != null) {
      uniform6.MC_METHODoG(1.0F);
    }

    this.mcCB.MC_METHODOC(getString4(), framebufferAdapter.getCapacity());
    this.mcCB.MC_METHODPC();
    PoseStackOps poseStackOps;
    (poseStackOps =
            PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDaA))
        .createPoseStackOps(0.0, 0.0, 500.0)
        .execute();
    poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
    poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
    poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
    PoseStackProvider.cleanup();
    this.mcCB.MC_METHODQC();
    this.mcCB.MC_METHODOC(getString4(), 0);
  }

  private boolean isSupported() {
    FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
    FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
    MC_CLASSdA mainRenderTarget = this.mcIA.MC_METHOD$A();
    int index2 = super.index;
    int count2 = super.count;
    this.enabled = false;
    this.matrix4f.setOrtho(0.0F, index2, 0.0F, count2, 0.1F, 1000.0F);
    MC_CLASSCB shader = MC_CLASS4A.MC_METHODyD();
    MC_CLASSzA.MC_METHODiB();
    MC_CLASSzA.MC_METHODrG();
    MC_CLASSzA.MC_METHODsG(false);
    MC_CLASS4A.MC_METHODkG(519);
    MC_CLASSzA.MC_METHODkB();

    try {
      boolean enabled2;
      if (enabled2 = VulkanOverlayPassBase.isEnabled()) {
        MC_CLASSzA.MC_METHODmB();
        framebufferTarget3.applyFloat(0.0F, 0.0F, 0.0F, 1.0F);
        framebufferTarget3.tick();
        framebufferTarget22.applyFloat(0.0F, 0.0F, 0.0F, 1.0F);
        framebufferTarget22.tick();
        MC_CLASSzA.MC_METHODkB();
        MC_CLASSzA.MC_METHODpG(true, true, true, false);
      }

      mainRenderTarget.MC_METHODtG();
      int capacity2 = mainRenderTarget.MC_METHOD6F();
      int offset2 = super.offset;
      int capacity3 = super.capacity;
      int length2 = super.length;
      int size2 = super.size;
      float floatValue = 0.0F;
      float floatValue2 = 1.0F;
      float floatValue3 = 0.0F;
      int intValue = capacity2;
      this.applyInt(
          intValue,
          framebufferTarget3,
          index2,
          count2,
          floatValue3,
          floatValue2,
          floatValue,
          size2,
          length2,
          capacity3,
          offset2,
          true);
      MC_CLASSzA.MC_METHODpG(true, true, true, true);

      for (int index3 = 0; index3 < 2; index3++) {
        capacity2 = framebufferTarget3.getCapacity();
        int offset3 = super.offset;
        int capacity4 = super.capacity;
        int length3 = super.length;
        int size3 = super.size;
        float floatValue4 = 0.0F;
        float floatValue5 = 1.0F;
        float x2 = super.x;
        int intValue2 = capacity2;
        this.applyInt(
            intValue2,
            framebufferTarget22,
            index2,
            count2,
            x2,
            floatValue5,
            floatValue4,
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
        float floatValue6 = 1.0F;
        float floatValue7 = 0.0F;
        float x3 = super.x;
        int intValue3 = capacity2;
        this.applyInt(
            intValue3,
            framebufferTarget3,
            index2,
            count2,
            x3,
            floatValue7,
            floatValue6,
            size4,
            length4,
            capacity5,
            offset4,
            true);
      }

      if (super.active) {
        mainRenderTarget.MC_METHOD9B(false);
        MC_CLASS4A.MC_METHODCE(0, count2, index2, -count2);
        MC_CLASSzA.MC_METHODlB(super.delay, super.ticks, super.color, super.width);
        MC_CLASSzA.MC_METHODpG(true, true, true, enabled2);
        capacity2 = framebufferTarget3.getCapacity();
        float floatValue8 = 0.0F;
        float floatValue9 = 1.0F;
        float floatValue10 = 0.0F;
        int intValue4 = capacity2;
        this.applyInt(intValue4, index2, count2, floatValue10, floatValue9, floatValue8);
      } else {
        framebufferTarget22.applyFloat(0.0F, 0.0F, 0.0F, 1.0F);
        framebufferTarget22.tick();
        MC_CLASSzA.MC_METHODpG(true, true, true, false);
        capacity2 = framebufferTarget3.getCapacity();
        int difference = count2 - super.ticks - super.width;
        int width2 = super.width;
        int color2 = super.color;
        int delay2 = super.delay;
        float floatValue11 = 0.0F;
        float floatValue12 = 1.0F;
        float floatValue13 = 0.0F;
        int intValue5 = capacity2;
        this.applyInt(
            intValue5,
            framebufferTarget22,
            index2,
            count2,
            floatValue13,
            floatValue12,
            floatValue11,
            delay2,
            difference,
            color2,
            width2,
            false);
        this.enabled = true;
      }
    } finally {
      MC_CLASSzA.MC_METHODpG(true, true, true, true);
      MC_CLASSzA.MC_METHODmB();
      MC_CLASS4A.MC_METHODkG(515);
      MC_CLASSzA.MC_METHODsG(true);
      MC_CLASSzA.MC_METHODuG();
      MC_CLASSzA.MC_METHODhB();
      if (shader != null) {
        MC_CLASS4A.MC_METHOD1D(shader);
      } else {
        MC_CLASS4A.MC_METHODvG();
      }

      mainRenderTarget.MC_METHOD9B(true);
      MC_CLASS4A.MC_METHODCE(0, 0, index2, count2);
    }

    return true;
  }

  private void applyInt(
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
      MC_CLASS4A.MC_METHODCE(0, intValue3, intValue2, -intValue3);
    } else {
      MC_CLASS4A.MC_METHODCE(0, 0, intValue2, intValue3);
    }

    MC_CLASSzA.MC_METHODlB(intValue4, intValue5, intValue6, intValue7);
    this.applyInt(intValue, intValue2, intValue3, floatValue, floatValue2, floatValue3);
  }

  private void applyInt(
      int intValue,
      int doubleValue,
      int doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    MC_CLASSDB uniform;
    if ((uniform = this.mcCB.MC_METHODMC(getString())) != null) {
      uniform.MC_METHODvD(this.matrix4f);
    }

    if ((uniform = this.mcCB.MC_METHODMC(readString())) != null) {
      uniform.MC_METHODNC(doubleValue, doubleValue2);
    }

    if ((uniform = this.mcCB.MC_METHODMC(buildString())) != null) {
      uniform.MC_METHODNC(doubleValue, doubleValue2);
    }

    if ((uniform = this.mcCB.MC_METHODMC(computeString())) != null) {
      uniform.MC_METHODNC(floatValue2, floatValue3);
    }

    MC_CLASSDB uniform2;
    if ((uniform2 = this.mcCB.MC_METHODMC(createString())) != null) {
      uniform2.MC_METHODoG(floatValue);
    }

    MC_CLASSDB uniform3;
    if ((uniform3 = this.mcCB.MC_METHODMC(getString2())) != null) {
      uniform3.MC_METHODoG(1.0F);
    }

    this.mcCB.MC_METHODOC(getString4(), intValue);
    MC_CLASS4A.MC_METHOD1D(this.mcCB);
    PoseStackOps poseStackOps;
    (poseStackOps =
            PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDaA))
        .createPoseStackOps(0.0, 0.0, 500.0)
        .execute();
    poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
    poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
    poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
    PoseStackProvider.resetState();
    this.mcCB.MC_METHODOC(getString4(), 0);
  }
}

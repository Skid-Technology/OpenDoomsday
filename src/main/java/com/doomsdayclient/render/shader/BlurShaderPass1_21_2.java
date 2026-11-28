package com.doomsdayclient.render.shader;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSgC;
import net.minecraft.obf.MC_CLASSnA;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_21_2 extends BlurShaderPass {
  private static MC_CLASSHA mcHA;
  private static B b;
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODMA();
  public MC_CLASSWB mcWB;
  public Object object;
  public Object object2;
  public int height;
  public int y;
  public final Matrix4f matrix4f = new Matrix4f();
  public boolean enabled;

  private static MC_CLASSHA getMcHA() {
    if (mcHA == null) {
      mcHA = MC_CLASSHA.MC_METHODxD(getString8());
    }

    return mcHA;
  }

  private static B getB() {
    if (b == null) {
      b = new B(MC_CLASSHA.MC_METHODxD(getString9()), MC_CLASS_A.MC_FIELDfA, MC_CLASSgC.MC_FIELDmC);
    }

    return b;
  }

  @Override
  public void execute() {
    if (ClientState.dirty) {
      this.mcWB = null;

      try {
        MC_CLASSWB mcWB2;
        if ((mcWB2 = this.mcIA.MC_METHODzD().MC_METHODQF(getB())) != null
            && mcWB2.MC_METHOD3D(createString()) != null) {
          this.mcWB = mcWB2;
          return;
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    } else {
      MC_CLASSbB object3;
      if ((object3 = this.mcIA.MC_METHODzD().MC_METHOD1D(getMcHA(), MC_CLASSaB.MC_FIELDZB))
          != this.object) {
        this.object = object3;
        this.mcWB = null;

        try {
          this.mcWB = this.mcIA.MC_METHODzD().MC_METHODQF(getB());
        } catch (Throwable exception2) {
          ClientLog.applyThrowable(exception2);
        }

        if (this.mcWB == null || this.mcWB.MC_METHOD3D(createString()) == null) {
          this.mcWB = null;
          if (object3 != null) {
            List items;
            if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null) {
              for (int index2 = 0; index2 < items.size(); index2++) {
                MC_CLASSWB mcWB3;
                if ((mcWB3 = ((MC_CLASScB) items.get(index2)).MC_METHOD2D()) != null
                    && mcWB3.MC_METHOD3D(computeString()) != null) {
                  this.mcWB = mcWB3;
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
    return (this.mcWB != null);
  }

  @Override
  public int getInt() {
    return this.mcIA.MC_METHODLB().MC_METHODMB();
  }

  @Override
  public int readInt() {
    return this.mcIA.MC_METHODLB().MC_METHODNB();
  }

  @Override
  public Object getObject() {
    return this.mcIA.MC_METHODOB();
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
      int frameBufferId = this.mcIA.MC_METHODOB().MC_FIELDWA;
      MC_CLASS9A.MC_METHODyB();
      MC_CLASS9A.MC_METHOD1B();

      try {
        MC_CLASS9A.MC_METHOD2B(super.size, super.length, super.capacity, super.offset);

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

        this.mcIA.MC_METHODOB().MC_FIELDWA = frameBufferId;
        if (super.active) {
          MC_CLASS9A.MC_METHOD3B();
          framebufferTarget3.applyBoolean(false);
          TesselatorHelper.setInt(this.mcIA.MC_METHODOB().MC_METHODoF());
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
          MC_CLASS9A.MC_METHOD2B(super.delay, super.ticks, super.color, super.width);
          MC_CLASS9A.MC_METHODSG(false, false, false, true);
          MC_CLASS9A.MC_METHODHC(0.0F, 0.0F, 0.0F, 1.0F);
          GL11.glClear(16384);
          MC_CLASS9A.MC_METHODSG(true, true, true, true);
          MC_CLASS9A.MC_METHOD3B();
        }
      } finally {
        this.mcIA.MC_METHODOB().MC_FIELDWA = frameBufferId;
        MC_CLASS9A.MC_METHOD3B();
        MC_CLASS9A.MC_METHODxB();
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
    this.mcIA.MC_METHODOB().MC_FIELDWA = framebufferAdapter2.getInt();
    MC_CLASSXB uniform;
    if ((uniform = this.mcWB.MC_METHOD3D(getString())) != null) {
      super.moduleManager.minecraftBridge.minecraftGameBridge.updateObject(uniform, this.object2);
    }

    MC_CLASSXB uniform2;
    if ((uniform2 = this.mcWB.MC_METHOD3D(readString())) != null) {
      uniform2.MC_METHOD4D(doubleValue, doubleValue2);
    }

    MC_CLASSXB uniform3;
    if ((uniform3 = this.mcWB.MC_METHOD3D(buildString())) != null) {
      uniform3.MC_METHOD4D(doubleValue, doubleValue2);
    }

    MC_CLASSXB uniform4;
    if ((uniform4 = this.mcWB.MC_METHOD3D(computeString())) != null) {
      uniform4.MC_METHOD4D(floatValue, floatValue2);
    }

    MC_CLASSXB uniform5;
    if ((uniform5 = this.mcWB.MC_METHOD3D(createString())) != null) {
      uniform5.MC_METHODRG(super.x);
    }

    MC_CLASSXB uniform6;
    if ((uniform6 = this.mcWB.MC_METHOD3D(getString2())) != null) {
      uniform6.MC_METHODRG(1.0F);
    }

    this.mcWB.MC_METHOD5D(getString4(), framebufferAdapter.getCapacity());
    this.mcWB.MC_METHOD6D();
    PoseStackOps poseStackOps;
    (poseStackOps =
            PoseStackProvider.computePoseStackOps(MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELDfA))
        .createPoseStackOps(0.0, 0.0, 500.0)
        .execute();
    poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
    poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
    poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
    PoseStackProvider.cleanup();
    this.mcWB.MC_METHOD7D();
    this.mcWB.MC_METHOD5D(getString4(), 0);
  }

  private boolean isSupported() {
    FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
    FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
    MC_CLASSnA mainRenderTarget = this.mcIA.MC_METHODOB();
    int index2 = super.index;
    int count2 = super.count;
    this.enabled = false;
    this.matrix4f.setOrtho(0.0F, index2, 0.0F, count2, 0.1F, 1000.0F);
    MC_CLASSWB shader = MC_CLASSAB.MC_METHOD7E();
    MC_CLASS9A.MC_METHODyB();
    MC_CLASS9A.MC_METHODUG();
    MC_CLASS9A.MC_METHODVG(false);
    MC_CLASSAB.MC_METHODWG(519);
    MC_CLASS9A.MC_METHOD1B();

    try {
      mainRenderTarget.MC_METHODXG();
      int capacity2 = mainRenderTarget.MC_METHODoF();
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
        mainRenderTarget.MC_METHODMC(false);
        MC_CLASSAB.MC_METHODKF(0, count2, index2, -count2);
        MC_CLASS9A.MC_METHOD2B(super.delay, super.ticks, super.color, super.width);
        MC_CLASS9A.MC_METHODSG(true, true, true, false);
        capacity2 = framebufferTarget3.getCapacity();
        float floatValue8 = 0.0F;
        float floatValue9 = 1.0F;
        float floatValue10 = 0.0F;
        int intValue4 = capacity2;
        this.applyInt(intValue4, index2, count2, floatValue10, floatValue9, floatValue8);
      } else {
        framebufferTarget22.applyFloat(0.0F, 0.0F, 0.0F, 1.0F);
        framebufferTarget22.tick();
        MC_CLASS9A.MC_METHODSG(true, true, true, false);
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
      MC_CLASS9A.MC_METHODSG(true, true, true, true);
      MC_CLASS9A.MC_METHOD3B();
      MC_CLASSAB.MC_METHODWG(515);
      MC_CLASS9A.MC_METHODVG(true);
      MC_CLASS9A.MC_METHODYG();
      MC_CLASS9A.MC_METHODxB();
      if (shader != null) {
        MC_CLASSAB.MC_METHOD9E(shader);
      } else {
        MC_CLASSAB.MC_METHODZG();
      }

      mainRenderTarget.MC_METHODMC(true);
      MC_CLASSAB.MC_METHODKF(0, 0, index2, count2);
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
      MC_CLASSAB.MC_METHODKF(0, intValue3, intValue2, -intValue3);
    } else {
      MC_CLASSAB.MC_METHODKF(0, 0, intValue2, intValue3);
    }

    MC_CLASS9A.MC_METHOD2B(intValue4, intValue5, intValue6, intValue7);
    this.applyInt(intValue, intValue2, intValue3, floatValue, floatValue2, floatValue3);
  }

  private void applyInt(
      int intValue,
      int doubleValue,
      int doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    MC_CLASSXB uniform;
    if ((uniform = this.mcWB.MC_METHOD3D(getString())) != null) {
      uniform.MC_METHOD4E(this.matrix4f);
    }

    if ((uniform = this.mcWB.MC_METHOD3D(readString())) != null) {
      uniform.MC_METHOD4D(doubleValue, doubleValue2);
    }

    if ((uniform = this.mcWB.MC_METHOD3D(buildString())) != null) {
      uniform.MC_METHOD4D(doubleValue, doubleValue2);
    }

    if ((uniform = this.mcWB.MC_METHOD3D(computeString())) != null) {
      uniform.MC_METHOD4D(floatValue2, floatValue3);
    }

    MC_CLASSXB uniform2;
    if ((uniform2 = this.mcWB.MC_METHOD3D(createString())) != null) {
      uniform2.MC_METHODRG(floatValue);
    }

    MC_CLASSXB uniform3;
    if ((uniform3 = this.mcWB.MC_METHOD3D(getString2())) != null) {
      uniform3.MC_METHODRG(1.0F);
    }

    this.mcWB.MC_METHOD5D(getString4(), intValue);
    MC_CLASSAB.MC_METHOD9E(this.mcWB);
    PoseStackOps poseStackOps;
    (poseStackOps =
            PoseStackProvider.computePoseStackOps(MC_CLASS0A.MC_FIELDeA, MC_CLASS_A.MC_FIELDfA))
        .createPoseStackOps(0.0, 0.0, 500.0)
        .execute();
    poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
    poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
    poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
    PoseStackProvider.resetState();
    this.mcWB.MC_METHOD5D(getString4(), 0);
  }
}

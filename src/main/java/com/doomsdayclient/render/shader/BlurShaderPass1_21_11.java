package com.doomsdayclient.render.shader;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.vulkan.VulkanOverlayPassBase;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSwA;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_21_11 extends BlurShaderPass {
  private static MC_CLASSwA mcwA;
  private static MC_CLASSwA mcwA2;
  private static final int SIZE = new MC_CLASSCC().MC_METHODZD().MC_METHODZD().MC_METHODaD();
  private static final int LENGTH =
      MathHelper.computeInt(16, new MC_CLASSCC().MC_METHODZD().MC_METHODpD().MC_METHODaD());
  private static final int CAPACITY = 130;
  private static final int OFFSET = 36008;
  private static final int DELAY = 36009;
  private static final int TICKS = 36064;
  private static final int COLOR = 3553;
  private static final int WIDTH = 16384;
  private static final int HEIGHT = 9728;
  public int height = -1;
  public int y = -1;
  public MC_CLASSNA mcNA = MC_CLASSNA.MC_METHODEA();
  public MC_CLASSSA mcSA;
  public Object object;
  public Object object2;
  public int z;
  public int keyCode;
  public MC_CLASSAC mcAC;
  public MC_CLASSAC mcAC2;
  public MC_CLASSAC mcAC3;
  public MC_CLASSkB mckB;
  public MC_CLASSkB mckB2;
  public MC_CLASSkA mckA;
  public MC_CLASSkA mckA2;
  private static MC_CLASSSA mcSA2;
  private static MC_CLASSSA mcSA3;
  private static String string17;

  private static MC_CLASSwA getMcwA() {
    if (mcwA == null) {
      mcwA = MC_CLASSwA.MC_METHODoD(getString8());
    }

    return mcwA;
  }

  private static MC_CLASSwA readMcwA() {
    if (mcwA2 == null) {
      mcwA2 = MC_CLASSwA.MC_METHODoD(getString7());
    }

    return mcwA2;
  }

  private static MC_CLASSSA getMcSA() {
    if (mcSA3 == null) {
      if (string17 == null) {
        string17 = StringTable.STR_PIPELINE_BLUR_COPY_ALL.readString();
      }

      mcSA3 =
          MC_CLASSSA
              .MC_METHODFA(new MC_CLASSRA[0])
              .MC_METHODPA(string17)
              .MC_METHODIA(getString10())
              .MC_METHODJA(getString11())
              .MC_METHODKA(getString4())
              .MC_METHOD3D(false)
              .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
              .MC_METHOD4D(true, true)
              .MC_METHODNA(false)
              .MC_METHODMA(MC_CLASSYA.MC_FIELDeB, MC_CLASSZA.MC_FIELDMA)
              .MC_METHODQA();
    }

    return mcSA3;
  }

  @Override
  public void execute() {
    MC_CLASSHC postChain;
    MC_CLASSHC object3;
    if ((object3 =
            (postChain = this.mcNA.MC_METHODqD().MC_METHODrD(readMcwA(), MC_CLASSGC.MC_FIELDdB))
                    != null
                ? postChain
                : this.mcNA.MC_METHODqD().MC_METHODrD(getMcwA(), MC_CLASSGC.MC_FIELDcB))
        != this.object) {
      this.object = object3;
      this.mcSA = null;
      if (object3 != null) {
        List items;
        if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null
            && !items.isEmpty()) {
          if (object3 == postChain) {
            this.mcSA =
                (MC_CLASSSA)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                        items.get(0));
          } else {
            if (items.size() == 4) {
              this.mcSA =
                  (MC_CLASSSA)
                      super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                          items.get(1));
            }
          }
        }
      }
    }
  }

  @Override
  public boolean isActive() {
    return (this.mcSA != null);
  }

  @Override
  public int getInt() {
    return this.mcNA.MC_METHODRA().MC_FIELD8A;
  }

  @Override
  public int readInt() {
    return this.mcNA.MC_METHODRA().MC_FIELD9A;
  }

  @Override
  public Object getObject() {
    return this.mcNA.MC_METHODRA();
  }

  @Override
  public void render(FramebufferTarget framebufferTarget3) {}

  @Override
  public void update() {
    super.update();
    this.clearState();
    this.refresh();
    if (this.mcAC != null) {
      this.mcAC.MC_METHODUD();
      this.mcAC = null;
    }

    if (this.mcAC2 != null) {
      this.mcAC2.MC_METHODUD();
      this.mcAC2 = null;
    }

    if (this.mcAC3 != null) {
      this.mcAC3.MC_METHODUD();
      this.mcAC3 = null;
    }
  }

  @Override
  public boolean isValid() {
    if (ClientState.dirty) {
      return this.isSupported();
    } else {
      ModernFramebufferTarget framebufferTarget3 =
          (ModernFramebufferTarget) super.framebufferTarget;
      ModernFramebufferTarget framebufferTarget22 =
          (ModernFramebufferTarget) super.framebufferTarget2;
      int z2 = super.index;
      int keyCode2 = super.count;
      if (this.object2 == null || z2 != this.z || keyCode2 != this.keyCode) {
        this.object2 = DrawContextHelper.computeObject(z2, keyCode2);
        this.z = z2;
        this.keyCode = keyCode2;
      }

      MC_CLASSkB colorTexture = this.mcNA.MC_METHODRA().MC_METHODZC();
      MC_CLASSkB gpuTexture = (MC_CLASSkB) framebufferTarget3.readObject();
      if (colorTexture != null && gpuTexture != null) {
        if (this.mcAC == null) {
          this.mcAC = new MC_CLASSAC(UnsafeMemory.directBufferUtil, 130, SIZE);
          this.mcAC2 = new MC_CLASSAC(UnsafeMemory.directBufferUtil, 130, LENGTH);
          this.mcAC3 = new MC_CLASSAC(UnsafeMemory.directBufferUtil, 130, LENGTH);
        }

        MC_CLASSjA commandEncoder = MC_CLASScA.MC_METHODiA().MC_METHODjA();
        MC_CLASSeA gpuBuffer = this.mcAC.MC_METHODbD();
        MC_CLASSeA gpuBuffer2 = this.mcAC2.MC_METHODbD();
        MC_CLASSeA gpuBuffer3 = this.mcAC3.MC_METHODbD();
        Throwable exception = null;

        {
          MC_CLASStB mappedView = commandEncoder.MC_METHODlC(gpuBuffer, false, true);

          try {
            MC_CLASSrB.MC_METHODnC(mappedView.MC_METHODmC())
                .MC_METHODoC(z2, keyCode2)
                .MC_METHODoC(z2, keyCode2);
          } finally {
            if (mappedView != null) {
              mappedView.MC_METHODpC();
            }
          }
        }

        exception = null;

        {
          MC_CLASStB mappedView2 = commandEncoder.MC_METHODlC(gpuBuffer2, false, true);

          try {
            MC_CLASSrB.MC_METHODnC(mappedView2.MC_METHODmC())
                .MC_METHODoC(1.0F, 0.0F)
                .MC_METHODsD(super.x);
          } finally {
            if (mappedView2 != null) {
              mappedView2.MC_METHODpC();
            }
          }
        }

        exception = null;

        {
          MC_CLASStB mappedView3 = commandEncoder.MC_METHODlC(gpuBuffer3, false, true);

          try {
            MC_CLASSrB.MC_METHODnC(mappedView3.MC_METHODmC())
                .MC_METHODoC(0.0F, 1.0F)
                .MC_METHODsD(super.x);
          } finally {
            if (mappedView3 != null) {
              mappedView3.MC_METHODpC();
            }
          }
        }

        if (!this.matchesMckB(
            colorTexture, gpuTexture, super.size, super.length, super.capacity, super.offset)) {
          return false;
        } else {
          int intValue = DrawContextHelper.getInt7();
          MC_CLASSdA projectionMatrixBuffer = MC_CLASScA.MC_METHOD5C();
          MC_CLASSiB projectionType = MC_CLASScA.MC_METHOD6C();

          try {
            DrawContextHelper.setObject3(this.object2);

            for (int index2 = 0; index2 < 2; index2++) {
              this.applyModernFramebufferT(
                  framebufferTarget3, framebufferTarget22, gpuBuffer, gpuBuffer2);
              this.applyModernFramebufferT(
                  framebufferTarget22, framebufferTarget3, gpuBuffer, gpuBuffer3);
            }
          } finally {
            MC_CLASScA.MC_METHOD$B(projectionMatrixBuffer, projectionType);
            DrawContextHelper.writeInt(intValue);
            DrawContextHelper.setInt2(0);
          }

          if (super.active) {
            this.matchesMckB(
                gpuTexture, colorTexture, super.delay, super.ticks, super.color, super.width);
          } else {
            this.render(gpuTexture);
          }

          return true;
        }
      } else {
        return false;
      }
    }
  }

  private void applyModernFramebufferT(
      ModernFramebufferTarget modernFramebufferTarget,
      ModernFramebufferTarget modernFramebufferTarget2,
      MC_CLASSeA gpuBuffer,
      MC_CLASSeA gpuBuffer2) {
    MC_CLASSeA object3 = (MC_CLASSeA) DrawContextHelper.buildObject();
    MC_CLASSgA sequentialBuffer;
    MC_CLASSeA buffer =
        (sequentialBuffer = MC_CLASScA.MC_METHODcA(MC_CLASSZA.MC_FIELDGA)).MC_METHODeA(6);
    Throwable exception = null;

    {
      MC_CLASSlA renderPass =
          MC_CLASScA.MC_METHODiA()
              .MC_METHODjA()
              .MC_METHODmA(
                  UnsafeMemory.directBufferUtil,
                  (MC_CLASSkA) modernFramebufferTarget2.createObject(),
                  OptionalInt.empty(),
                  null,
                  OptionalDouble.empty());

      try {
        renderPass.MC_METHODnA(this.mcSA);
        MC_CLASScA.MC_METHODvA(renderPass);
        renderPass.MC_METHODFC(getString5(), gpuBuffer);
        renderPass.MC_METHODFC(getString6(), gpuBuffer2);
        DrawContextHelper.updateObject(
            renderPass, getString4(), modernFramebufferTarget.createObject());
        renderPass.MC_METHODxA(0, object3);
        renderPass.MC_METHODyA(buffer, sequentialBuffer.MC_METHODfA());
        renderPass.MC_METHODzA(0, 0, 6, 1);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD1A();
        }
      }
    }
  }

  private boolean matchesMckB(
      MC_CLASSkB glTexture,
      MC_CLASSkB glTexture2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (glTexture instanceof MC_CLASSoB && glTexture2 instanceof MC_CLASSoB) {
      if (this.height <= 0) {
        this.height = MC_CLASSjB.MC_METHODuD();
        this.y = MC_CLASSjB.MC_METHODuD();
      }

      int frameBuffer = MC_CLASSjB.MC_METHODvD(36008);
      int frameBuffer2 = MC_CLASSjB.MC_METHODvD(36009);

      try {
        MC_CLASSjB.MC_METHODwD();
        MC_CLASSjB.MC_METHOD2C(36008, this.height);
        MC_CLASSjB.MC_METHODxD(36008, 36064, 3553, ((MC_CLASSoB) glTexture).MC_METHODaC(), 0);
        MC_CLASSjB.MC_METHOD2C(36009, this.y);
        MC_CLASSjB.MC_METHODxD(36009, 36064, 3553, ((MC_CLASSoB) glTexture2).MC_METHODaC(), 0);
        MC_CLASSjB.MC_METHODyD(
            intValue,
            intValue2,
            intValue + intValue3,
            intValue2 + intValue4,
            intValue,
            intValue2,
            intValue + intValue3,
            intValue2 + intValue4,
            16384,
            9728);
        MC_CLASSjB.MC_METHODxD(36009, 36064, 3553, 0, 0);
        MC_CLASSjB.MC_METHOD2C(36008, this.height);
        MC_CLASSjB.MC_METHODxD(36008, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSjB.MC_METHOD2C(36008, frameBuffer);
        MC_CLASSjB.MC_METHOD2C(36009, frameBuffer2);
      }

      return true;
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.height > 0) {
      MC_CLASSjB.MC_METHODzD(this.height);
      MC_CLASSjB.MC_METHODzD(this.y);
      this.height = -1;
      this.y = -1;
    }
  }

  private void render(MC_CLASSkB glTexture) {
    if (glTexture instanceof MC_CLASSoB) {
      if (this.height <= 0) {
        this.height = MC_CLASSjB.MC_METHODuD();
        this.y = MC_CLASSjB.MC_METHODuD();
      }

      int frameBuffer = MC_CLASSjB.MC_METHODvD(36009);

      try {
        MC_CLASSjB.MC_METHOD2C(36009, this.y);
        MC_CLASSjB.MC_METHODxD(36009, 36064, 3553, ((MC_CLASSoB) glTexture).MC_METHODaC(), 0);
        MC_CLASSjB.MC_METHOD1D();
        MC_CLASSjB.MC_METHOD2D(super.delay, super.ticks, super.color, super.width);
        MC_CLASSjB.MC_METHODAC(false, false, false, true);
        GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL11.glClear(16384);
        MC_CLASSjB.MC_METHODAC(true, true, true, true);
        MC_CLASSjB.MC_METHODwD();
        MC_CLASSjB.MC_METHODxD(36009, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSjB.MC_METHOD2C(36009, frameBuffer);
      }
    }
  }

  private static MC_CLASSSA readMcSA() {
    if (mcSA2 == null) {
      mcSA2 =
          MC_CLASSSA
              .MC_METHODFA(new MC_CLASSRA[0])
              .MC_METHODPA(getString12())
              .MC_METHODIA(getString10())
              .MC_METHODJA(getString11())
              .MC_METHODKA(getString4())
              .MC_METHOD3D(false)
              .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
              .MC_METHOD4D(true, false)
              .MC_METHODNA(false)
              .MC_METHODMA(MC_CLASSYA.MC_FIELDeB, MC_CLASSZA.MC_FIELDMA)
              .MC_METHODQA();
    }

    return mcSA2;
  }

  @Override
  public boolean matchesInt(int intValue, int intValue2) {
    if (!ClientState.dirty) {
      return super.matchesInt(intValue, intValue2);
    } else {
      if (this.mckB == null
          || this.mckB.MC_METHODSD()
          || this.mckB.MC_METHODgD(0) != intValue
          || this.mckB.MC_METHODhD(0) != intValue2) {
        this.clearState();
        MC_CLASSiA device = MC_CLASScA.MC_METHODiA();
        this.mckB =
            device.MC_METHODlD(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSlB.MC_FIELD7A,
                intValue,
                intValue2,
                1,
                1);
        this.mckB2 =
            device.MC_METHODlD(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSlB.MC_FIELD7A,
                intValue,
                intValue2,
                1,
                1);
        this.mckA = device.MC_METHODBC(this.mckB);
        this.mckA2 = device.MC_METHODBC(this.mckB2);
      }

      return true;
    }
  }

  private void clearState() {
    if (this.mckA != null) {
      this.mckA.MC_METHODiD();
      this.mckA = null;
    }

    if (this.mckA2 != null) {
      this.mckA2.MC_METHODiD();
      this.mckA2 = null;
    }

    if (this.mckB != null) {
      this.mckB.MC_METHODjD();
      this.mckB = null;
    }

    if (this.mckB2 != null) {
      this.mckB2.MC_METHODjD();
      this.mckB2 = null;
    }
  }

  @Override
  public boolean isReady() {
    return ClientState.dirty;
  }

  @Override
  public int buildInt() {
    return ClientState.dirty ? BlurCopyPipeline.getInt(this.mckB) : super.buildInt();
  }

  private boolean isSupported() {
    MC_CLASSkB colorTexture = this.mcNA.MC_METHODRA().MC_METHODZC();
    MC_CLASSkA colorTextureView = this.mcNA.MC_METHODRA().MC_METHODkA();
    if (colorTexture != null
        && colorTextureView != null
        && this.mckB != null
        && this.mckB2 != null) {
      int index2 = super.index;
      int count2 = super.count;
      if (this.mcAC == null) {
        this.mcAC = new MC_CLASSAC(UnsafeMemory.directBufferUtil, 130, SIZE);
        this.mcAC2 = new MC_CLASSAC(UnsafeMemory.directBufferUtil, 130, LENGTH);
        this.mcAC3 = new MC_CLASSAC(UnsafeMemory.directBufferUtil, 130, LENGTH);
      }

      MC_CLASSjA commandEncoder = MC_CLASScA.MC_METHODiA().MC_METHODjA();
      MC_CLASSeA gpuBuffer = this.mcAC.MC_METHODbD();
      MC_CLASSeA gpuBuffer2 = this.mcAC2.MC_METHODbD();
      MC_CLASSeA gpuBuffer3 = this.mcAC3.MC_METHODbD();
      Throwable exception = null;

      {
        MC_CLASStB mappedView = commandEncoder.MC_METHODlC(gpuBuffer, false, true);

        try {
          MC_CLASSrB.MC_METHODnC(mappedView.MC_METHODmC())
              .MC_METHODoC(index2, count2)
              .MC_METHODoC(index2, count2);
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODpC();
          }
        }
      }

      exception = null;

      {
        MC_CLASStB mappedView2 = commandEncoder.MC_METHODlC(gpuBuffer2, false, true);

        try {
          MC_CLASSrB.MC_METHODnC(mappedView2.MC_METHODmC())
              .MC_METHODoC(1.0F, 0.0F)
              .MC_METHODsD(super.x);
        } finally {
          if (mappedView2 != null) {
            mappedView2.MC_METHODpC();
          }
        }
      }

      exception = null;

      {
        MC_CLASStB mappedView3 = commandEncoder.MC_METHODlC(gpuBuffer3, false, true);

        try {
          MC_CLASSrB.MC_METHODnC(mappedView3.MC_METHODmC())
              .MC_METHODoC(0.0F, 1.0F)
              .MC_METHODsD(super.x);
        } finally {
          if (mappedView3 != null) {
            mappedView3.MC_METHODpC();
          }
        }
      }

      if (!BlurCopyPipeline.matchesObject(colorTexture)) {
        return false;
      } else {
        commandEncoder.MC_METHODEC(this.mckB, -16777216);
        commandEncoder.MC_METHODEC(this.mckB2, -16777216);
        MC_CLASSSA mcSA4 = readMcSA();
        int offset2 = super.offset;
        int capacity2 = super.capacity;
        int length2 = super.length;
        int size2 = super.size;
        Object gpuBuffer4 = null;
        Object gpuBuffer5 = null;
        MC_CLASSkA mckA3 = this.mckA;
        this.applyMcSA(
            mcSA4,
            colorTexture,
            colorTextureView,
            mckA3,
            (MC_CLASSeA) gpuBuffer5,
            (MC_CLASSeA) gpuBuffer4,
            false,
            size2,
            length2,
            capacity2,
            offset2);

        for (int index3 = 0; index3 < 2; index3++) {
          int offset3 = super.offset;
          int capacity3 = super.capacity;
          int length3 = super.length;
          int size3 = super.size;
          MC_CLASSkA mckA22 = this.mckA2;
          MC_CLASSkA mckA4 = this.mckA;
          MC_CLASSkB mckB3 = this.mckB;
          MC_CLASSSA mcSA5 = this.mcSA;
          this.applyMcSA(
              mcSA5,
              mckB3,
              mckA4,
              mckA22,
              gpuBuffer,
              gpuBuffer2,
              true,
              size3,
              length3,
              capacity3,
              offset3);
          int offset4 = super.offset;
          int capacity4 = super.capacity;
          int length4 = super.length;
          int size4 = super.size;
          MC_CLASSkA mckA5 = this.mckA;
          MC_CLASSkA mckA23 = this.mckA2;
          MC_CLASSkB mckB22 = this.mckB2;
          MC_CLASSSA mcSA6 = this.mcSA;
          this.applyMcSA(
              mcSA6,
              mckB22,
              mckA23,
              mckA5,
              gpuBuffer,
              gpuBuffer3,
              true,
              size4,
              length4,
              capacity4,
              offset4);
        }

        if (super.active) {
          MC_CLASSSA renderPipeline = VulkanOverlayPassBase.isEnabled() ? getMcSA() : readMcSA();
          int width2 = super.width;
          int color2 = super.color;
          int ticks2 = super.ticks;
          int delay2 = super.delay;
          Object gpuBuffer6 = null;
          Object gpuBuffer7 = null;
          MC_CLASSkA mckA6 = this.mckA;
          MC_CLASSkB mckB4 = this.mckB;
          this.applyMcSA(
              renderPipeline,
              mckB4,
              mckA6,
              colorTextureView,
              (MC_CLASSeA) gpuBuffer7,
              (MC_CLASSeA) gpuBuffer6,
              false,
              delay2,
              ticks2,
              color2,
              width2);
        } else {
          BlurCopyPipeline.matchesObject(this.mckB);
        }

        return true;
      }
    } else {
      return false;
    }
  }

  private void applyMcSA(
      MC_CLASSSA renderPipeline,
      MC_CLASSkB gpuTexture,
      MC_CLASSkA gpuTextureView,
      MC_CLASSkA gpuTextureView2,
      MC_CLASSeA gpuBuffer,
      MC_CLASSeA gpuBuffer2,
      boolean flag,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    BlurCopyPipeline.matchesObject(gpuTexture);
    {
      MC_CLASSlA renderPass =
          MC_CLASScA.MC_METHODiA()
              .MC_METHODjA()
              .MC_METHODcD(UnsafeMemory.directBufferUtil, gpuTextureView2, OptionalInt.empty());

      try {
        renderPass.MC_METHODnA(renderPipeline);
        MC_CLASScA.MC_METHODvA(renderPass);
        if (gpuBuffer != null) {
          renderPass.MC_METHODFC(getString5(), gpuBuffer);
          renderPass.MC_METHODFC(getString6(), gpuBuffer2);
        }

        renderPass.MC_METHODhB(
            getString4(),
            gpuTextureView,
            MC_CLASScA.MC_METHODfB()
                .MC_METHODgB(flag ? MC_CLASSWB.MC_FIELDWB : MC_CLASSWB.MC_FIELDoA));
        renderPass.MC_METHODuA(intValue, intValue2, intValue3, intValue4);
        renderPass.MC_METHODRD(0, 3);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD1A();
        }
      }
    }
  }
}

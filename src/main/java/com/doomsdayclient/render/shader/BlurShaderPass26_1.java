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
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass26_1 extends BlurShaderPass {
  private static MC_CLASSiA mciA;
  private static MC_CLASSiA mciA2;
  private static final int SIZE = new MC_CLASS9A().MC_METHOD5A().MC_METHOD5A().MC_METHOD6A();
  private static final int LENGTH =
      MathHelper.computeInt(16, new MC_CLASS9A().MC_METHOD5A().MC_METHOD4B().MC_METHOD6A());
  private static final int CAPACITY = 130;
  private static final int OFFSET = 36008;
  private static final int DELAY = 36009;
  private static final int TICKS = 36064;
  private static final int COLOR = 3553;
  private static final int WIDTH = 16384;
  private static final int HEIGHT = 9728;
  public int height = -1;
  public int y = -1;
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();
  public MC_CLASSwA mcwA;
  public Object object;
  public Object object2;
  public int z;
  public int keyCode;
  public MC_CLASS7A mc7A;
  public MC_CLASS7A mc7A2;
  public MC_CLASS7A mc7A3;
  public MC_CLASS8A mc8A;
  public MC_CLASS8A mc8A2;
  public MC_CLASSbA mcbA;
  public MC_CLASSbA mcbA2;
  private static MC_CLASSwA mcwA2;
  private static MC_CLASSwA mcwA3;
  private static String string17;

  private static MC_CLASSiA getMciA() {
    if (mciA == null) {
      mciA = MC_CLASSiA.MC_METHOD5B(getString8());
    }

    return mciA;
  }

  private static MC_CLASSiA readMciA() {
    if (mciA2 == null) {
      mciA2 = MC_CLASSiA.MC_METHOD5B(getString7());
    }

    return mciA2;
  }

  private static MC_CLASSwA getMcwA() {
    if (mcwA3 == null) {
      if (string17 == null) {
        string17 = StringTable.STR_PIPELINE_BLUR_COPY_ALL.readString();
      }

      mcwA3 =
          MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[0])
              .MC_METHODKC(string17)
              .MC_METHODLC(getString10())
              .MC_METHODMC(getString11())
              .MC_METHODNC(getString4())
              .MC_METHODOC(new MC_CLASSaB(Optional.empty(), 15))
              .MC_METHODPC(false)
              .MC_METHODQC(MC_CLASSDB.MC_FIELDsA, MC_CLASStA.MC_FIELDtA)
              .MC_METHODRC();
    }

    return mcwA3;
  }

  @Override
  public void execute() {
    MC_CLASSWB postChain;
    MC_CLASSWB object3;
    if ((object3 =
            (postChain = this.mcMA.MC_METHOD6B().MC_METHOD7B(readMciA(), MC_CLASSVB.MC_FIELDqA))
                    != null
                ? postChain
                : this.mcMA.MC_METHOD6B().MC_METHOD7B(getMciA(), MC_CLASSVB.MC_FIELDrA))
        != this.object) {
      this.object = object3;
      this.mcwA = null;
      if (object3 != null) {
        List items;
        if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null
            && !items.isEmpty()) {
          if (object3 == postChain) {
            this.mcwA =
                (MC_CLASSwA)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                        items.get(0));
          } else {
            if (items.size() == 4) {
              this.mcwA =
                  (MC_CLASSwA)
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
    return (this.mcwA != null);
  }

  @Override
  public int getInt() {
    return this.mcMA.MC_METHODJA().MC_FIELDIA;
  }

  @Override
  public int readInt() {
    return this.mcMA.MC_METHODJA().MC_FIELDJA;
  }

  @Override
  public Object getObject() {
    return this.mcMA.MC_METHODJA();
  }

  @Override
  public void render(FramebufferTarget framebufferTarget3) {}

  @Override
  public void update() {
    super.update();
    this.clearState();
    this.refresh();
    if (this.mc7A != null) {
      this.mc7A.MC_METHOD3A();
      this.mc7A = null;
    }

    if (this.mc7A2 != null) {
      this.mc7A2.MC_METHOD3A();
      this.mc7A2 = null;
    }

    if (this.mc7A3 != null) {
      this.mc7A3.MC_METHOD3A();
      this.mc7A3 = null;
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

      MC_CLASS8A colorTexture = this.mcMA.MC_METHODJA().MC_METHOD1B();
      MC_CLASS8A gpuTexture = (MC_CLASS8A) framebufferTarget3.readObject();
      if (colorTexture != null && gpuTexture != null) {
        if (this.mc7A == null) {
          this.mc7A = new MC_CLASS7A(UnsafeMemory.directBufferUtil, 130, SIZE);
          this.mc7A2 = new MC_CLASS7A(UnsafeMemory.directBufferUtil, 130, LENGTH);
          this.mc7A3 = new MC_CLASS7A(UnsafeMemory.directBufferUtil, 130, LENGTH);
        }

        MC_CLASSpA commandEncoder = MC_CLASSoA.MC_METHODWA().MC_METHODXA();
        MC_CLASSqA gpuBuffer = this.mc7A.MC_METHOD7A();
        MC_CLASSqA gpuBuffer2 = this.mc7A2.MC_METHOD7A();
        MC_CLASSqA gpuBuffer3 = this.mc7A3.MC_METHOD7A();
        Throwable exception = null;

        {
          MC_CLASSrA mappedView = commandEncoder.MC_METHODYA(gpuBuffer, false, true);

          try {
            MC_CLASSsA.MC_METHODaA(mappedView.MC_METHODZA())
                .MC_METHODbA(z2, keyCode2)
                .MC_METHODbA(z2, keyCode2);
          } finally {
            if (mappedView != null) {
              mappedView.MC_METHODcA();
            }
          }
        }

        exception = null;

        {
          MC_CLASSrA mappedView2 = commandEncoder.MC_METHODYA(gpuBuffer2, false, true);

          try {
            MC_CLASSsA.MC_METHODaA(mappedView2.MC_METHODZA())
                .MC_METHODbA(1.0F, 0.0F)
                .MC_METHOD8B(super.x);
          } finally {
            if (mappedView2 != null) {
              mappedView2.MC_METHODcA();
            }
          }
        }

        exception = null;

        {
          MC_CLASSrA mappedView3 = commandEncoder.MC_METHODYA(gpuBuffer3, false, true);

          try {
            MC_CLASSsA.MC_METHODaA(mappedView3.MC_METHODZA())
                .MC_METHODbA(0.0F, 1.0F)
                .MC_METHOD8B(super.x);
          } finally {
            if (mappedView3 != null) {
              mappedView3.MC_METHODcA();
            }
          }
        }

        if (!this.matchesMc8A(
            colorTexture, gpuTexture, super.size, super.length, super.capacity, super.offset)) {
          return false;
        } else {
          int intValue = DrawContextHelper.getInt7();
          MC_CLASSJB projectionMatrixBuffer = MC_CLASSoA.MC_METHOD9B();
          MC_CLASSXB projectionType = MC_CLASSoA.MC_METHOD0B();

          try {
            DrawContextHelper.setObject3(this.object2);

            for (int index2 = 0; index2 < 2; index2++) {
              this.applyModernFramebufferT(
                  framebufferTarget3, framebufferTarget22, gpuBuffer, gpuBuffer2);
              this.applyModernFramebufferT(
                  framebufferTarget22, framebufferTarget3, gpuBuffer, gpuBuffer3);
            }
          } finally {
            MC_CLASSoA.MC_METHOD$B(projectionMatrixBuffer, projectionType);
            DrawContextHelper.writeInt(intValue);
            DrawContextHelper.setInt2(0);
          }

          if (super.active) {
            this.matchesMc8A(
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
      MC_CLASSqA gpuBuffer,
      MC_CLASSqA gpuBuffer2) {
    MC_CLASSqA object3 = (MC_CLASSqA) DrawContextHelper.buildObject();
    MC_CLASSuA sequentialBuffer;
    MC_CLASSqA buffer =
        (sequentialBuffer = MC_CLASSoA.MC_METHODeA(MC_CLASStA.MC_FIELDKA)).MC_METHODfA(6);
    Throwable exception = null;

    {
      MC_CLASSvA renderPass =
          MC_CLASSoA.MC_METHODWA()
              .MC_METHODXA()
              .MC_METHODhA(
                  UnsafeMemory.directBufferUtil,
                  (MC_CLASSbA) modernFramebufferTarget2.createObject(),
                  OptionalInt.empty(),
                  null,
                  OptionalDouble.empty());

      try {
        renderPass.MC_METHODiA(this.mcwA);
        MC_CLASSoA.MC_METHODjA(renderPass);
        renderPass.MC_METHODkA(getString5(), gpuBuffer);
        renderPass.MC_METHODkA(getString6(), gpuBuffer2);
        DrawContextHelper.updateObject(
            renderPass, getString4(), modernFramebufferTarget.createObject());
        renderPass.MC_METHODlA(0, object3);
        renderPass.MC_METHODnA(buffer, sequentialBuffer.MC_METHODmA());
        renderPass.MC_METHODoA(0, 0, 6, 1);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODpA();
        }
      }
    }
  }

  private boolean matchesMc8A(
      MC_CLASS8A glTexture,
      MC_CLASS8A glTexture2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (glTexture instanceof MC_CLASSQB && glTexture2 instanceof MC_CLASSQB) {
      if (this.height <= 0) {
        this.height = MC_CLASSOB.MC_METHOD_B();
        this.y = MC_CLASSOB.MC_METHOD_B();
      }

      int frameBuffer = MC_CLASSOB.MC_METHODAC(36008);
      int frameBuffer2 = MC_CLASSOB.MC_METHODAC(36009);

      try {
        MC_CLASSOB.MC_METHODBC();
        MC_CLASSOB.MC_METHODCC(36008, this.height);
        MC_CLASSOB.MC_METHODDC(36008, 36064, 3553, ((MC_CLASSQB) glTexture).MC_METHOD2B(), 0);
        MC_CLASSOB.MC_METHODCC(36009, this.y);
        MC_CLASSOB.MC_METHODDC(36009, 36064, 3553, ((MC_CLASSQB) glTexture2).MC_METHOD2B(), 0);
        MC_CLASSOB.MC_METHODEC(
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
        MC_CLASSOB.MC_METHODDC(36009, 36064, 3553, 0, 0);
        MC_CLASSOB.MC_METHODCC(36008, this.height);
        MC_CLASSOB.MC_METHODDC(36008, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSOB.MC_METHODCC(36008, frameBuffer);
        MC_CLASSOB.MC_METHODCC(36009, frameBuffer2);
      }

      return true;
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.height > 0) {
      MC_CLASSOB.MC_METHODFC(this.height);
      MC_CLASSOB.MC_METHODFC(this.y);
      this.height = -1;
      this.y = -1;
    }
  }

  private void render(MC_CLASS8A glTexture) {
    if (glTexture instanceof MC_CLASSQB) {
      if (this.height <= 0) {
        this.height = MC_CLASSOB.MC_METHOD_B();
        this.y = MC_CLASSOB.MC_METHOD_B();
      }

      int frameBuffer = MC_CLASSOB.MC_METHODAC(36009);

      try {
        MC_CLASSOB.MC_METHODCC(36009, this.y);
        MC_CLASSOB.MC_METHODDC(36009, 36064, 3553, ((MC_CLASSQB) glTexture).MC_METHOD2B(), 0);
        MC_CLASSOB.MC_METHODGC();
        MC_CLASSOB.MC_METHODHC(super.delay, super.ticks, super.color, super.width);
        MC_CLASSOB.MC_METHODIC(8);
        GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL11.glClear(16384);
        MC_CLASSOB.MC_METHODIC(15);
        MC_CLASSOB.MC_METHODBC();
        MC_CLASSOB.MC_METHODDC(36009, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSOB.MC_METHODCC(36009, frameBuffer);
      }
    }
  }

  private static MC_CLASSwA readMcwA() {
    if (mcwA2 == null) {
      mcwA2 =
          MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[0])
              .MC_METHODKC(getString12())
              .MC_METHODLC(getString10())
              .MC_METHODMC(getString11())
              .MC_METHODNC(getString4())
              .MC_METHODOC(new MC_CLASSaB(Optional.empty(), 7))
              .MC_METHODPC(false)
              .MC_METHODQC(MC_CLASSDB.MC_FIELDsA, MC_CLASStA.MC_FIELDtA)
              .MC_METHODRC();
    }

    return mcwA2;
  }

  @Override
  public boolean matchesInt(int intValue, int intValue2) {
    if (!ClientState.dirty) {
      return super.matchesInt(intValue, intValue2);
    } else {
      if (this.mc8A == null
          || this.mc8A.MC_METHODSB()
          || this.mc8A.MC_METHODTB(0) != intValue
          || this.mc8A.MC_METHODUB(0) != intValue2) {
        this.clearState();
        MC_CLASSnA device = MC_CLASSoA.MC_METHODWA();
        this.mc8A =
            device.MC_METHODVB(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSKB.MC_FIELDnA,
                intValue,
                intValue2,
                1,
                1);
        this.mc8A2 =
            device.MC_METHODVB(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSKB.MC_FIELDnA,
                intValue,
                intValue2,
                1,
                1);
        this.mcbA = device.MC_METHODWB(this.mc8A);
        this.mcbA2 = device.MC_METHODWB(this.mc8A2);
      }

      return true;
    }
  }

  private void clearState() {
    if (this.mcbA != null) {
      this.mcbA.MC_METHODXB();
      this.mcbA = null;
    }

    if (this.mcbA2 != null) {
      this.mcbA2.MC_METHODXB();
      this.mcbA2 = null;
    }

    if (this.mc8A != null) {
      this.mc8A.MC_METHODYB();
      this.mc8A = null;
    }

    if (this.mc8A2 != null) {
      this.mc8A2.MC_METHODYB();
      this.mc8A2 = null;
    }
  }

  @Override
  public boolean isReady() {
    return ClientState.dirty;
  }

  @Override
  public int buildInt() {
    return ClientState.dirty ? BlurCopyPipeline.getInt(this.mc8A) : super.buildInt();
  }

  private boolean isSupported() {
    MC_CLASS8A colorTexture = this.mcMA.MC_METHODJA().MC_METHOD1B();
    MC_CLASSbA colorTextureView = this.mcMA.MC_METHODJA().MC_METHODIA();
    if (colorTexture != null
        && colorTextureView != null
        && this.mc8A != null
        && this.mc8A2 != null) {
      int index2 = super.index;
      int count2 = super.count;
      if (this.mc7A == null) {
        this.mc7A = new MC_CLASS7A(UnsafeMemory.directBufferUtil, 130, SIZE);
        this.mc7A2 = new MC_CLASS7A(UnsafeMemory.directBufferUtil, 130, LENGTH);
        this.mc7A3 = new MC_CLASS7A(UnsafeMemory.directBufferUtil, 130, LENGTH);
      }

      MC_CLASSpA commandEncoder = MC_CLASSoA.MC_METHODWA().MC_METHODXA();
      MC_CLASSqA gpuBuffer = this.mc7A.MC_METHOD7A();
      MC_CLASSqA gpuBuffer2 = this.mc7A2.MC_METHOD7A();
      MC_CLASSqA gpuBuffer3 = this.mc7A3.MC_METHOD7A();
      Throwable exception = null;

      {
        MC_CLASSrA mappedView = commandEncoder.MC_METHODYA(gpuBuffer, false, true);

        try {
          MC_CLASSsA.MC_METHODaA(mappedView.MC_METHODZA())
              .MC_METHODbA(index2, count2)
              .MC_METHODbA(index2, count2);
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODcA();
          }
        }
      }

      exception = null;

      {
        MC_CLASSrA mappedView2 = commandEncoder.MC_METHODYA(gpuBuffer2, false, true);

        try {
          MC_CLASSsA.MC_METHODaA(mappedView2.MC_METHODZA())
              .MC_METHODbA(1.0F, 0.0F)
              .MC_METHOD8B(super.x);
        } finally {
          if (mappedView2 != null) {
            mappedView2.MC_METHODcA();
          }
        }
      }

      exception = null;

      {
        MC_CLASSrA mappedView3 = commandEncoder.MC_METHODYA(gpuBuffer3, false, true);

        try {
          MC_CLASSsA.MC_METHODaA(mappedView3.MC_METHODZA())
              .MC_METHODbA(0.0F, 1.0F)
              .MC_METHOD8B(super.x);
        } finally {
          if (mappedView3 != null) {
            mappedView3.MC_METHODcA();
          }
        }
      }

      if (!BlurCopyPipeline.matchesObject(colorTexture)) {
        return false;
      } else {
        commandEncoder.MC_METHODSC(this.mc8A, -16777216);
        commandEncoder.MC_METHODSC(this.mc8A2, -16777216);
        MC_CLASSwA mcwA4 = readMcwA();
        int offset2 = super.offset;
        int capacity2 = super.capacity;
        int length2 = super.length;
        int size2 = super.size;
        Object gpuBuffer4 = null;
        Object gpuBuffer5 = null;
        MC_CLASSbA mcbA3 = this.mcbA;
        this.applyMcwA(
            mcwA4,
            colorTexture,
            colorTextureView,
            mcbA3,
            (MC_CLASSqA) gpuBuffer5,
            (MC_CLASSqA) gpuBuffer4,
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
          MC_CLASSbA mcbA22 = this.mcbA2;
          MC_CLASSbA mcbA4 = this.mcbA;
          MC_CLASS8A mc8A3 = this.mc8A;
          MC_CLASSwA mcwA5 = this.mcwA;
          this.applyMcwA(
              mcwA5,
              mc8A3,
              mcbA4,
              mcbA22,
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
          MC_CLASSbA mcbA5 = this.mcbA;
          MC_CLASSbA mcbA23 = this.mcbA2;
          MC_CLASS8A mc8A22 = this.mc8A2;
          MC_CLASSwA mcwA6 = this.mcwA;
          this.applyMcwA(
              mcwA6,
              mc8A22,
              mcbA23,
              mcbA5,
              gpuBuffer,
              gpuBuffer3,
              true,
              size4,
              length4,
              capacity4,
              offset4);
        }

        if (super.active) {
          MC_CLASSwA renderPipeline = VulkanOverlayPassBase.isEnabled() ? getMcwA() : readMcwA();
          int width2 = super.width;
          int color2 = super.color;
          int ticks2 = super.ticks;
          int delay2 = super.delay;
          Object gpuBuffer6 = null;
          Object gpuBuffer7 = null;
          MC_CLASSbA mcbA6 = this.mcbA;
          MC_CLASS8A mc8A4 = this.mc8A;
          this.applyMcwA(
              renderPipeline,
              mc8A4,
              mcbA6,
              colorTextureView,
              (MC_CLASSqA) gpuBuffer7,
              (MC_CLASSqA) gpuBuffer6,
              false,
              delay2,
              ticks2,
              color2,
              width2);
        } else {
          BlurCopyPipeline.matchesObject(this.mc8A);
        }

        return true;
      }
    } else {
      return false;
    }
  }

  private void applyMcwA(
      MC_CLASSwA renderPipeline,
      MC_CLASS8A gpuTexture,
      MC_CLASSbA gpuTextureView,
      MC_CLASSbA gpuTextureView2,
      MC_CLASSqA gpuBuffer,
      MC_CLASSqA gpuBuffer2,
      boolean flag,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    BlurCopyPipeline.matchesObject(gpuTexture);
    {
      MC_CLASSvA renderPass =
          MC_CLASSoA.MC_METHODWA()
              .MC_METHODXA()
              .MC_METHOD8A(UnsafeMemory.directBufferUtil, gpuTextureView2, OptionalInt.empty());

      try {
        renderPass.MC_METHODiA(renderPipeline);
        MC_CLASSoA.MC_METHODjA(renderPass);
        if (gpuBuffer != null) {
          renderPass.MC_METHODkA(getString5(), gpuBuffer);
          renderPass.MC_METHODkA(getString6(), gpuBuffer2);
        }

        renderPass.MC_METHOD$A(
            getString4(),
            gpuTextureView,
            MC_CLASSoA.MC_METHOD9A().MC_METHOD0A(flag ? A.MC_FIELDuA : A.MC_FIELDdA));
        renderPass.MC_METHODPB(intValue, intValue2, intValue3, intValue4);
        renderPass.MC_METHOD_A(0, 3);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODpA();
        }
      }
    }
  }
}

package com.doomsdayclient.render.shader;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSyA;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_21_9 extends BlurShaderPass {
  private static MC_CLASSQA mcQA;
  private static MC_CLASSQA mcQA2;
  private static final int SIZE = new MC_CLASS5B().MC_METHODZD().MC_METHODZD().MC_METHODaD();
  private static final int LENGTH =
      MathHelper.computeInt(16, new MC_CLASS5B().MC_METHODZD().MC_METHODbD().MC_METHODaD());
  private static final int CAPACITY = 130;
  private static final int OFFSET = 36008;
  private static final int DELAY = 36009;
  private static final int TICKS = 36064;
  private static final int COLOR = 3553;
  private static final int WIDTH = 16384;
  private static final int HEIGHT = 9728;
  public int height = -1;
  public int y = -1;
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODCA();
  public MC_CLASS3A mc3A;
  public Object object;
  public Object object2;
  public int z;
  public int keyCode;
  public MC_CLASS4B mc4B;
  public MC_CLASS4B mc4B2;
  public MC_CLASS4B mc4B3;
  public MC_CLASSjA mcjA;
  public MC_CLASSjA mcjA2;
  public MC_CLASSnA mcnA;
  public MC_CLASSnA mcnA2;
  private static MC_CLASS3A mc3A2;

  private static MC_CLASSQA getMcQA() {
    if (mcQA == null) {
      mcQA = MC_CLASSQA.MC_METHODYD(getString8());
    }

    return mcQA;
  }

  private static MC_CLASSQA readMcQA() {
    if (mcQA2 == null) {
      mcQA2 = MC_CLASSQA.MC_METHODYD(getString7());
    }

    return mcQA2;
  }

  @Override
  public void execute() {
    MC_CLASS8B postChain;
    MC_CLASS8B object3;
    if ((object3 =
            (postChain = this.mcMA.MC_METHODcD().MC_METHODdD(readMcQA(), MC_CLASS7B.MC_FIELDSB))
                    != null
                ? postChain
                : this.mcMA.MC_METHODcD().MC_METHODdD(getMcQA(), MC_CLASS7B.MC_FIELDRB))
        != this.object) {
      this.object = object3;
      this.mc3A = null;
      if (object3 != null) {
        List items;
        if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null
            && !items.isEmpty()) {
          if (object3 == postChain) {
            this.mc3A =
                (MC_CLASS3A)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                        items.get(0));
          } else {
            if (items.size() == 4) {
              this.mc3A =
                  (MC_CLASS3A)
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
    return (this.mc3A != null);
  }

  @Override
  public int getInt() {
    return this.mcMA.MC_METHODyB().MC_FIELDNA;
  }

  @Override
  public int readInt() {
    return this.mcMA.MC_METHODyB().MC_FIELDOA;
  }

  @Override
  public Object getObject() {
    return this.mcMA.MC_METHODyB();
  }

  @Override
  public void render(FramebufferTarget modernFramebufferTarget) {
    Object gpuTexture;
    if (modernFramebufferTarget instanceof ModernFramebufferTarget
        && (gpuTexture = ((ModernFramebufferTarget) modernFramebufferTarget).readObject())
            instanceof MC_CLASSjA) {
      ((MC_CLASSjA) gpuTexture).MC_METHODgA(MC_CLASSqA.MC_FIELDLA);
    }
  }

  @Override
  public void update() {
    super.update();
    this.clearState();
    this.refresh();
    if (this.mc4B != null) {
      this.mc4B.MC_METHODeD();
      this.mc4B = null;
    }

    if (this.mc4B2 != null) {
      this.mc4B2.MC_METHODeD();
      this.mc4B2 = null;
    }

    if (this.mc4B3 != null) {
      this.mc4B3.MC_METHODeD();
      this.mc4B3 = null;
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

      MC_CLASSjA colorTexture = this.mcMA.MC_METHODyB().MC_METHODUB();
      MC_CLASSjA gpuTexture = (MC_CLASSjA) framebufferTarget3.readObject();
      if (colorTexture != null && gpuTexture != null) {
        if (this.mc4B == null) {
          this.mc4B = new MC_CLASS4B(UnsafeMemory.directBufferUtil, 130, SIZE);
          this.mc4B2 = new MC_CLASS4B(UnsafeMemory.directBufferUtil, 130, LENGTH);
          this.mc4B3 = new MC_CLASS4B(UnsafeMemory.directBufferUtil, 130, LENGTH);
        }

        MC_CLASSuA commandEncoder = MC_CLASSJA.MC_METHODeA().MC_METHODqA();
        MC_CLASS4A gpuBuffer = this.mc4B.MC_METHODfD();
        MC_CLASS4A gpuBuffer2 = this.mc4B2.MC_METHODfD();
        MC_CLASS4A gpuBuffer3 = this.mc4B3.MC_METHODfD();
        Throwable exception = null;

        {
          MC_CLASSpB mappedView = commandEncoder.MC_METHODzC(gpuBuffer, false, true);

          try {
            MC_CLASSoB.MC_METHOD2C(mappedView.MC_METHOD1C())
                .MC_METHOD3C(z2, keyCode2)
                .MC_METHOD3C(z2, keyCode2);
          } finally {
            if (mappedView != null) {
              mappedView.MC_METHOD4C();
            }
          }
        }

        exception = null;

        {
          MC_CLASSpB mappedView2 = commandEncoder.MC_METHODzC(gpuBuffer2, false, true);

          try {
            MC_CLASSoB.MC_METHOD2C(mappedView2.MC_METHOD1C())
                .MC_METHOD3C(1.0F, 0.0F)
                .MC_METHODgD(super.x);
          } finally {
            if (mappedView2 != null) {
              mappedView2.MC_METHOD4C();
            }
          }
        }

        exception = null;

        {
          MC_CLASSpB mappedView3 = commandEncoder.MC_METHODzC(gpuBuffer3, false, true);

          try {
            MC_CLASSoB.MC_METHOD2C(mappedView3.MC_METHOD1C())
                .MC_METHOD3C(0.0F, 1.0F)
                .MC_METHODgD(super.x);
          } finally {
            if (mappedView3 != null) {
              mappedView3.MC_METHOD4C();
            }
          }
        }

        if (!this.matchesMcjA(
            colorTexture, gpuTexture, super.size, super.length, super.capacity, super.offset)) {
          return false;
        } else {
          int intValue = DrawContextHelper.getInt7();
          MC_CLASSKA projectionMatrixBuffer = MC_CLASSJA.MC_METHODiD();
          MC_CLASSnB projectionType = MC_CLASSJA.MC_METHODjD();

          try {
            DrawContextHelper.setObject3(this.object2);

            for (int index2 = 0; index2 < 2; index2++) {
              this.applyModernFramebufferT(
                  framebufferTarget3, framebufferTarget22, gpuBuffer, gpuBuffer2);
              this.applyModernFramebufferT(
                  framebufferTarget22, framebufferTarget3, gpuBuffer, gpuBuffer3);
            }
          } finally {
            MC_CLASSJA.MC_METHODpC(projectionMatrixBuffer, projectionType);
            DrawContextHelper.writeInt(intValue);
            DrawContextHelper.setInt2(0);
          }

          if (super.active) {
            this.matchesMcjA(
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
      MC_CLASS4A gpuBuffer,
      MC_CLASS4A gpuBuffer2) {
    MC_CLASS4A object3 = (MC_CLASS4A) DrawContextHelper.buildObject();
    MC_CLASS6A sequentialBuffer;
    MC_CLASS4A buffer =
        (sequentialBuffer = MC_CLASSJA.MC_METHOD$A(MC_CLASSwA.MC_FIELDWA)).MC_METHODAB(6);
    Throwable exception = null;

    {
      MC_CLASS8A renderPass =
          MC_CLASSJA.MC_METHODeA()
              .MC_METHODqA()
              .MC_METHODEB(
                  UnsafeMemory.directBufferUtil,
                  (MC_CLASSnA) modernFramebufferTarget2.createObject(),
                  OptionalInt.empty(),
                  null,
                  OptionalDouble.empty());

      try {
        renderPass.MC_METHODFB(this.mc3A);
        MC_CLASSJA.MC_METHODGB(renderPass);
        renderPass.MC_METHOD5C(getString5(), gpuBuffer);
        renderPass.MC_METHOD5C(getString6(), gpuBuffer2);
        DrawContextHelper.updateObject(
            renderPass, getString4(), modernFramebufferTarget.createObject());
        renderPass.MC_METHODIB(0, object3);
        renderPass.MC_METHODQB(buffer, sequentialBuffer.MC_METHODBB());
        renderPass.MC_METHODRB(0, 0, 6, 1);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODSB();
        }
      }
    }
  }

  private boolean matchesMcjA(
      MC_CLASSjA glTexture,
      MC_CLASSjA glTexture2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (glTexture instanceof MC_CLASSmA && glTexture2 instanceof MC_CLASSmA) {
      if (this.height <= 0) {
        this.height = MC_CLASSkA.MC_METHODkD();
        this.y = MC_CLASSkA.MC_METHODkD();
      }

      int frameBuffer = MC_CLASSkA.MC_METHODlD(36008);
      int frameBuffer2 = MC_CLASSkA.MC_METHODlD(36009);

      try {
        MC_CLASSkA.MC_METHODmD();
        MC_CLASSkA.MC_METHODnD(36008, this.height);
        MC_CLASSkA.MC_METHODoD(36008, 36064, 3553, ((MC_CLASSmA) glTexture).MC_METHODVB(), 0);
        MC_CLASSkA.MC_METHODnD(36009, this.y);
        MC_CLASSkA.MC_METHODoD(36009, 36064, 3553, ((MC_CLASSmA) glTexture2).MC_METHODVB(), 0);
        MC_CLASSkA.MC_METHODpD(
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
        MC_CLASSkA.MC_METHODoD(36009, 36064, 3553, 0, 0);
        MC_CLASSkA.MC_METHODnD(36008, this.height);
        MC_CLASSkA.MC_METHODoD(36008, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSkA.MC_METHODnD(36008, frameBuffer);
        MC_CLASSkA.MC_METHODnD(36009, frameBuffer2);
      }

      return true;
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.height > 0) {
      MC_CLASSkA.MC_METHODqD(this.height);
      MC_CLASSkA.MC_METHODqD(this.y);
      this.height = -1;
      this.y = -1;
    }
  }

  private void render(MC_CLASSjA glTexture) {
    if (glTexture instanceof MC_CLASSmA) {
      if (this.height <= 0) {
        this.height = MC_CLASSkA.MC_METHODkD();
        this.y = MC_CLASSkA.MC_METHODkD();
      }

      int frameBuffer = MC_CLASSkA.MC_METHODlD(36009);

      try {
        MC_CLASSkA.MC_METHODnD(36009, this.y);
        MC_CLASSkA.MC_METHODoD(36009, 36064, 3553, ((MC_CLASSmA) glTexture).MC_METHODVB(), 0);
        MC_CLASSkA.MC_METHODrD();
        MC_CLASSkA.MC_METHODsD(super.delay, super.ticks, super.color, super.width);
        MC_CLASSkA.MC_METHODrC(false, false, false, true);
        GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL11.glClear(16384);
        MC_CLASSkA.MC_METHODrC(true, true, true, true);
        MC_CLASSkA.MC_METHODmD();
        MC_CLASSkA.MC_METHODoD(36009, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSkA.MC_METHODnD(36009, frameBuffer);
      }
    }
  }

  private static MC_CLASS3A getMc3A() {
    if (mc3A2 == null) {
      mc3A2 =
          MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[0])
              .MC_METHODwB(getString12())
              .MC_METHODpB(getString10())
              .MC_METHODqB(getString11())
              .MC_METHODrB(getString4())
              .MC_METHODtD(false)
              .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
              .MC_METHODuD(true, false)
              .MC_METHODuB(false)
              .MC_METHODtB(MC_CLASSyA.MC_FIELDTB, MC_CLASSwA.MC_FIELDkA)
              .MC_METHODxB();
    }

    return mc3A2;
  }

  @Override
  public boolean matchesInt(int intValue, int intValue2) {
    if (!ClientState.dirty) {
      return super.matchesInt(intValue, intValue2);
    } else {
      if (this.mcjA == null
          || this.mcjA.MC_METHODvD()
          || this.mcjA.MC_METHODwD(0) != intValue
          || this.mcjA.MC_METHODxD(0) != intValue2) {
        this.clearState();
        MC_CLASSpA device = MC_CLASSJA.MC_METHODeA();
        this.mcjA =
            device.MC_METHODyD(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSiA.MC_FIELDKA,
                intValue,
                intValue2,
                1,
                1);
        this.mcjA2 =
            device.MC_METHODyD(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSiA.MC_FIELDKA,
                intValue,
                intValue2,
                1,
                1);
        this.mcjA.MC_METHODlA(MC_CLASSrA.MC_FIELDVA, false);
        this.mcjA.MC_METHODgA(MC_CLASSqA.MC_FIELDLA);
        this.mcjA2.MC_METHODlA(MC_CLASSrA.MC_FIELDVA, false);
        this.mcjA2.MC_METHODgA(MC_CLASSqA.MC_FIELDLA);
        this.mcnA = device.MC_METHODfA(this.mcjA);
        this.mcnA2 = device.MC_METHODfA(this.mcjA2);
      }

      return true;
    }
  }

  private void clearState() {
    if (this.mcnA != null) {
      this.mcnA.MC_METHODzD();
      this.mcnA = null;
    }

    if (this.mcnA2 != null) {
      this.mcnA2.MC_METHODzD();
      this.mcnA2 = null;
    }

    if (this.mcjA != null) {
      this.mcjA.MC_METHOD1D();
      this.mcjA = null;
    }

    if (this.mcjA2 != null) {
      this.mcjA2.MC_METHOD1D();
      this.mcjA2 = null;
    }
  }

  @Override
  public boolean isReady() {
    return ClientState.dirty;
  }

  @Override
  public int buildInt() {
    return ClientState.dirty ? BlurCopyPipeline.getInt(this.mcjA) : super.buildInt();
  }

  private boolean isSupported() {
    MC_CLASSjA colorTexture = this.mcMA.MC_METHODyB().MC_METHODUB();
    MC_CLASSnA colorTextureView = this.mcMA.MC_METHODyB().MC_METHODXB();
    if (colorTexture != null
        && colorTextureView != null
        && this.mcjA != null
        && this.mcjA2 != null) {
      int index2 = super.index;
      int count2 = super.count;
      if (this.mc4B == null) {
        this.mc4B = new MC_CLASS4B(UnsafeMemory.directBufferUtil, 130, SIZE);
        this.mc4B2 = new MC_CLASS4B(UnsafeMemory.directBufferUtil, 130, LENGTH);
        this.mc4B3 = new MC_CLASS4B(UnsafeMemory.directBufferUtil, 130, LENGTH);
      }

      MC_CLASSuA commandEncoder = MC_CLASSJA.MC_METHODeA().MC_METHODqA();
      MC_CLASS4A gpuBuffer = this.mc4B.MC_METHODfD();
      MC_CLASS4A gpuBuffer2 = this.mc4B2.MC_METHODfD();
      MC_CLASS4A gpuBuffer3 = this.mc4B3.MC_METHODfD();
      Throwable exception = null;

      {
        MC_CLASSpB mappedView = commandEncoder.MC_METHODzC(gpuBuffer, false, true);

        try {
          MC_CLASSoB.MC_METHOD2C(mappedView.MC_METHOD1C())
              .MC_METHOD3C(index2, count2)
              .MC_METHOD3C(index2, count2);
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHOD4C();
          }
        }
      }

      exception = null;

      {
        MC_CLASSpB mappedView2 = commandEncoder.MC_METHODzC(gpuBuffer2, false, true);

        try {
          MC_CLASSoB.MC_METHOD2C(mappedView2.MC_METHOD1C())
              .MC_METHOD3C(1.0F, 0.0F)
              .MC_METHODgD(super.x);
        } finally {
          if (mappedView2 != null) {
            mappedView2.MC_METHOD4C();
          }
        }
      }

      exception = null;

      {
        MC_CLASSpB mappedView3 = commandEncoder.MC_METHODzC(gpuBuffer3, false, true);

        try {
          MC_CLASSoB.MC_METHOD2C(mappedView3.MC_METHOD1C())
              .MC_METHOD3C(0.0F, 1.0F)
              .MC_METHODgD(super.x);
        } finally {
          if (mappedView3 != null) {
            mappedView3.MC_METHOD4C();
          }
        }
      }

      if (!BlurCopyPipeline.matchesObject(colorTexture)) {
        return false;
      } else {
        commandEncoder.MC_METHODsA(this.mcjA, -16777216);
        commandEncoder.MC_METHODsA(this.mcjA2, -16777216);
        MC_CLASS3A mc3A3 = getMc3A();
        int offset2 = super.offset;
        int capacity2 = super.capacity;
        int length2 = super.length;
        int size2 = super.size;
        Object gpuBuffer4 = null;
        Object gpuBuffer5 = null;
        MC_CLASSnA mcnA3 = this.mcnA;
        MC_CLASS3A renderPipeline = mc3A3;
        this.applyMc3A(
            renderPipeline,
            colorTexture,
            colorTextureView,
            mcnA3,
            (MC_CLASS4A) gpuBuffer5,
            (MC_CLASS4A) gpuBuffer4,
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
          MC_CLASSnA mcnA22 = this.mcnA2;
          MC_CLASSnA mcnA4 = this.mcnA;
          MC_CLASSjA mcjA3 = this.mcjA;
          MC_CLASS3A mc3A4 = this.mc3A;
          this.applyMc3A(
              mc3A4,
              mcjA3,
              mcnA4,
              mcnA22,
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
          MC_CLASSnA mcnA5 = this.mcnA;
          MC_CLASSnA mcnA23 = this.mcnA2;
          MC_CLASSjA mcjA22 = this.mcjA2;
          MC_CLASS3A mc3A5 = this.mc3A;
          this.applyMc3A(
              mc3A5,
              mcjA22,
              mcnA23,
              mcnA5,
              gpuBuffer,
              gpuBuffer3,
              true,
              size4,
              length4,
              capacity4,
              offset4);
        }

        if (super.active) {
          mc3A3 = getMc3A();
          int width2 = super.width;
          int color2 = super.color;
          int ticks2 = super.ticks;
          int delay2 = super.delay;
          Object gpuBuffer6 = null;
          Object gpuBuffer7 = null;
          MC_CLASSnA mcnA6 = this.mcnA;
          MC_CLASSjA mcjA4 = this.mcjA;
          MC_CLASS3A renderPipeline2 = mc3A3;
          this.applyMc3A(
              renderPipeline2,
              mcjA4,
              mcnA6,
              colorTextureView,
              (MC_CLASS4A) gpuBuffer7,
              (MC_CLASS4A) gpuBuffer6,
              false,
              delay2,
              ticks2,
              color2,
              width2);
        } else {
          BlurCopyPipeline.matchesObject(this.mcjA);
        }

        return true;
      }
    } else {
      return false;
    }
  }

  private void applyMc3A(
      MC_CLASS3A renderPipeline,
      MC_CLASSjA gpuTexture,
      MC_CLASSnA gpuTextureView,
      MC_CLASSnA gpuTextureView2,
      MC_CLASS4A gpuBuffer,
      MC_CLASS4A gpuBuffer2,
      boolean flag,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    BlurCopyPipeline.matchesObject(gpuTexture);
    {
      MC_CLASS8A renderPass =
          MC_CLASSJA.MC_METHODeA()
              .MC_METHODqA()
              .MC_METHOD2D(UnsafeMemory.directBufferUtil, gpuTextureView2, OptionalInt.empty());

      try {
        renderPass.MC_METHODFB(renderPipeline);
        MC_CLASSJA.MC_METHODGB(renderPass);
        if (gpuBuffer != null) {
          renderPass.MC_METHOD5C(getString5(), gpuBuffer);
          renderPass.MC_METHOD5C(getString6(), gpuBuffer2);
        }

        renderPass.MC_METHODhB(getString4(), gpuTextureView);
        renderPass.MC_METHODPB(intValue, intValue2, intValue3, intValue4);
        renderPass.MC_METHODUD(0, 3);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODSB();
        }
      }
    }
  }
}

package com.doomsdayclient.render.shader;

import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSUC;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSuB;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_21_6 extends BlurShaderPass {
  private static MC_CLASSDB mcDB;
  private static MC_CLASSDB mcDB2;
  private static final int SIZE = new MC_CLASSRC().MC_METHODPE().MC_METHODPE().MC_METHODQE();
  private static final int LENGTH =
      MathHelper.computeInt(16, new MC_CLASSRC().MC_METHODPE().MC_METHODRE().MC_METHODQE());
  private static final int CAPACITY = 130;
  private static final int OFFSET = 36008;
  private static final int DELAY = 36009;
  private static final int TICKS = 36064;
  private static final int COLOR = 3553;
  private static final int WIDTH = 16384;
  private static final int HEIGHT = 9728;
  public int height = -1;
  public int y = -1;
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODBA();
  public MC_CLASSqB mcqB;
  public Object object;
  public Object object2;
  public int z;
  public int keyCode;
  public MC_CLASSQC mcQC;
  public MC_CLASSQC mcQC2;
  public MC_CLASSQC mcQC3;

  private static MC_CLASSDB getMcDB() {
    if (mcDB == null) {
      mcDB = MC_CLASSDB.MC_METHODOE(getString8());
    }

    return mcDB;
  }

  private static MC_CLASSDB readMcDB() {
    if (mcDB2 == null) {
      mcDB2 = MC_CLASSDB.MC_METHODOE(getString7());
    }

    return mcDB2;
  }

  @Override
  public void execute() {
    MC_CLASSUC postChain;
    MC_CLASSUC object3;
    if ((object3 =
            (postChain = this.mcHA.MC_METHODSE().MC_METHODTE(readMcDB(), MC_CLASSTC.MC_FIELDbC))
                    != null
                ? postChain
                : this.mcHA.MC_METHODSE().MC_METHODTE(getMcDB(), MC_CLASSTC.MC_FIELDaC))
        != this.object) {
      this.object = object3;
      this.mcqB = null;
      if (object3 != null) {
        List items;
        if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null
            && !items.isEmpty()) {
          if (object3 == postChain) {
            this.mcqB =
                (MC_CLASSqB)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                        items.get(0));
          } else {
            if (items.size() == 4) {
              this.mcqB =
                  (MC_CLASSqB)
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
    return (this.mcqB != null);
  }

  @Override
  public int getInt() {
    return this.mcHA.MC_METHODNB().MC_FIELDuB;
  }

  @Override
  public int readInt() {
    return this.mcHA.MC_METHODNB().MC_FIELDvB;
  }

  @Override
  public Object getObject() {
    return this.mcHA.MC_METHODNB();
  }

  @Override
  public void render(FramebufferTarget modernFramebufferTarget) {
    Object gpuTexture;
    if (modernFramebufferTarget instanceof ModernFramebufferTarget
        && (gpuTexture = ((ModernFramebufferTarget) modernFramebufferTarget).readObject())
            instanceof MC_CLASS5A) {
      ((MC_CLASS5A) gpuTexture).MC_METHODBC(MC_CLASSfB.MC_FIELDsB);
    }
  }

  @Override
  public void update() {
    super.update();
    this.refresh();
    if (this.mcQC != null) {
      this.mcQC.MC_METHODUE();
      this.mcQC = null;
    }

    if (this.mcQC2 != null) {
      this.mcQC2.MC_METHODUE();
      this.mcQC2 = null;
    }

    if (this.mcQC3 != null) {
      this.mcQC3.MC_METHODUE();
      this.mcQC3 = null;
    }
  }

  @Override
  public boolean isValid() {
    ModernFramebufferTarget framebufferTarget3 = (ModernFramebufferTarget) super.framebufferTarget;
    ModernFramebufferTarget framebufferTarget22 =
        (ModernFramebufferTarget) super.framebufferTarget2;
    int z2 = super.index;
    int keyCode2 = super.count;
    if (this.object2 == null || z2 != this.z || keyCode2 != this.keyCode) {
      this.object2 = DrawContextHelper.computeObject(z2, keyCode2);
      this.z = z2;
      this.keyCode = keyCode2;
    }

    MC_CLASS5A colorTexture = this.mcHA.MC_METHODNB().MC_METHODMB();
    MC_CLASS5A gpuTexture = (MC_CLASS5A) framebufferTarget3.readObject();
    if (colorTexture != null && gpuTexture != null) {
      if (this.mcQC == null) {
        this.mcQC = new MC_CLASSQC(UnsafeMemory.directBufferUtil, 130, SIZE);
        this.mcQC2 = new MC_CLASSQC(UnsafeMemory.directBufferUtil, 130, LENGTH);
        this.mcQC3 = new MC_CLASSQC(UnsafeMemory.directBufferUtil, 130, LENGTH);
      }

      MC_CLASSjB commandEncoder = MC_CLASSSB.MC_METHOD_B().MC_METHODLC();
      MC_CLASSTB gpuBuffer = this.mcQC.MC_METHODVE();
      MC_CLASSTB gpuBuffer2 = this.mcQC2.MC_METHODVE();
      MC_CLASSTB gpuBuffer3 = this.mcQC3.MC_METHODVE();
      {
        MC_CLASSLC mappedView = commandEncoder.MC_METHODAE(gpuBuffer, false, true);

        try {
          MC_CLASSKC
              .MC_METHODCE(mappedView.MC_METHODBE())
              .MC_METHODDE(z2, keyCode2)
              .MC_METHODDE(z2, keyCode2);
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODEE();
          }
        }
      }
      {
        MC_CLASSLC mappedView2 = commandEncoder.MC_METHODAE(gpuBuffer2, false, true);

        try {
          MC_CLASSKC
              .MC_METHODCE(mappedView2.MC_METHODBE())
              .MC_METHODDE(1.0F, 0.0F)
              .MC_METHODWE(super.x);
        } finally {
          if (mappedView2 != null) {
            mappedView2.MC_METHODEE();
          }
        }
      }
      {
        MC_CLASSLC mappedView3 = commandEncoder.MC_METHODAE(gpuBuffer3, false, true);

        try {
          MC_CLASSKC
              .MC_METHODCE(mappedView3.MC_METHODBE())
              .MC_METHODDE(0.0F, 1.0F)
              .MC_METHODWE(super.x);
        } finally {
          if (mappedView3 != null) {
            mappedView3.MC_METHODEE();
          }
        }
      }

      if (!this.matchesMc5A(
          colorTexture, gpuTexture, super.size, super.length, super.capacity, super.offset)) {
        return false;
      } else {
        int intValue = DrawContextHelper.getInt7();
        MC_CLASSIB projectionMatrixBuffer = MC_CLASSSB.MC_METHODYE();
        MC_CLASSJC projectionType = MC_CLASSSB.MC_METHODZE();

        try {
          DrawContextHelper.setObject3(this.object2);

          for (int index2 = 0; index2 < 2; index2++) {
            this.applyModernFramebufferT(
                framebufferTarget3, framebufferTarget22, gpuBuffer, gpuBuffer2);
            this.applyModernFramebufferT(
                framebufferTarget22, framebufferTarget3, gpuBuffer, gpuBuffer3);
          }
        } finally {
          MC_CLASSSB.MC_METHOD2D(projectionMatrixBuffer, projectionType);
          DrawContextHelper.writeInt(intValue);
          DrawContextHelper.setInt2(0);
        }

        if (super.active) {
          this.matchesMc5A(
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

  private void applyModernFramebufferT(
      ModernFramebufferTarget modernFramebufferTarget,
      ModernFramebufferTarget modernFramebufferTarget2,
      MC_CLASSTB gpuBuffer,
      MC_CLASSTB gpuBuffer2) {
    MC_CLASSTB object3 = (MC_CLASSTB) DrawContextHelper.buildObject();
    MC_CLASSsB sequentialBuffer;
    MC_CLASSTB buffer =
        (sequentialBuffer = MC_CLASSSB.MC_METHODfC(MC_CLASSlB.MC_FIELD4B)).MC_METHODhC(6);
    Throwable exception = null;

    {
      MC_CLASSuB renderPass =
          MC_CLASSSB
              .MC_METHOD_B()
              .MC_METHODLC()
              .MC_METHODlC(
                  UnsafeMemory.directBufferUtil,
                  (MC_CLASSOB) modernFramebufferTarget2.createObject(),
                  OptionalInt.empty(),
                  null,
                  OptionalDouble.empty());

      try {
        renderPass.MC_METHODmC(this.mcqB);
        MC_CLASSSB.MC_METHODnC(renderPass);
        renderPass.MC_METHOD5D(getString5(), gpuBuffer);
        renderPass.MC_METHOD5D(getString6(), gpuBuffer2);
        DrawContextHelper.updateObject(
            renderPass, getString4(), modernFramebufferTarget.createObject());
        renderPass.MC_METHODpC(0, object3);
        renderPass.MC_METHODxC(buffer, sequentialBuffer.MC_METHODiC());
        renderPass.MC_METHODyC(0, 0, 6, 1);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODzC();
        }
      }
    }
  }

  private boolean matchesMc5A(
      MC_CLASS5A glTexture,
      MC_CLASS5A glTexture2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (glTexture instanceof MC_CLASS6A && glTexture2 instanceof MC_CLASS6A) {
      if (this.height <= 0) {
        this.height = MC_CLASSRB.MC_METHODaE();
        this.y = MC_CLASSRB.MC_METHODaE();
      }

      int frameBuffer = MC_CLASSRB.MC_METHODbE(36008);
      int frameBuffer2 = MC_CLASSRB.MC_METHODbE(36009);

      try {
        MC_CLASSRB.MC_METHODcE();
        MC_CLASSRB.MC_METHODdE(36008, this.height);
        MC_CLASSRB.MC_METHODeE(36008, 36064, 3553, ((MC_CLASS6A) glTexture).MC_METHODsA(), 0);
        MC_CLASSRB.MC_METHODdE(36009, this.y);
        MC_CLASSRB.MC_METHODeE(36009, 36064, 3553, ((MC_CLASS6A) glTexture2).MC_METHODsA(), 0);
        MC_CLASSRB.MC_METHODfE(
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
        MC_CLASSRB.MC_METHODeE(36009, 36064, 3553, 0, 0);
        MC_CLASSRB.MC_METHODdE(36008, this.height);
        MC_CLASSRB.MC_METHODeE(36008, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSRB.MC_METHODdE(36008, frameBuffer);
        MC_CLASSRB.MC_METHODdE(36009, frameBuffer2);
      }

      return true;
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.height > 0) {
      MC_CLASSRB.MC_METHODgE(this.height);
      MC_CLASSRB.MC_METHODgE(this.y);
      this.height = -1;
      this.y = -1;
    }
  }

  private void render(MC_CLASS5A glTexture) {
    if (glTexture instanceof MC_CLASS6A) {
      if (this.height <= 0) {
        this.height = MC_CLASSRB.MC_METHODaE();
        this.y = MC_CLASSRB.MC_METHODaE();
      }

      int frameBuffer = MC_CLASSRB.MC_METHODbE(36009);

      try {
        MC_CLASSRB.MC_METHODdE(36009, this.y);
        MC_CLASSRB.MC_METHODeE(36009, 36064, 3553, ((MC_CLASS6A) glTexture).MC_METHODsA(), 0);
        MC_CLASSRB.MC_METHODhE();
        MC_CLASSRB.MC_METHODiE(super.delay, super.ticks, super.color, super.width);
        MC_CLASSRB.MC_METHOD4D(false, false, false, true);
        GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL11.glClear(16384);
        MC_CLASSRB.MC_METHOD4D(true, true, true, true);
        MC_CLASSRB.MC_METHODcE();
        MC_CLASSRB.MC_METHODeE(36009, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSRB.MC_METHODdE(36009, frameBuffer);
      }
    }
  }
}

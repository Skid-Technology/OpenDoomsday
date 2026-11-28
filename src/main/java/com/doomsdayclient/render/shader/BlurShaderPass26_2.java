package com.doomsdayclient.render.shader;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.render.vulkan.VulkanBlitPipeline1_21;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS5C;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSFD;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSdD;
import net.minecraft.obf.MC_CLASSeD;
import net.minecraft.obf.MC_CLASSfD;
import net.minecraft.obf.MC_CLASSiD;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSjD;
import net.minecraft.obf.MC_CLASStC;
import net.minecraft.obf.MC_CLASSxB;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass26_2 extends BlurShaderPass {
  private static MC_CLASSjB mcjB;
  private static MC_CLASSjB mcjB2;
  private static final int SIZE = new MC_CLASSFD().MC_METHODFC().MC_METHODFC().MC_METHODGC();
  private static final int LENGTH =
      MathHelper.computeInt(16, new MC_CLASSFD().MC_METHODFC().MC_METHODBD().MC_METHODGC());
  private static final int CAPACITY = 130;
  private static final int OFFSET = 36008;
  private static final int DELAY = 36009;
  private static final int TICKS = 36064;
  private static final int COLOR = 3553;
  private static final int WIDTH = 16384;
  private static final int HEIGHT = 9728;
  public int height = -1;
  public int y = -1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MC_CLASSWC mcWC;
  public Object object;
  public Object object2;
  public int z;
  public int keyCode;
  public MC_CLASSBD mcBD;
  public MC_CLASSBD mcBD2;
  public MC_CLASSBD mcBD3;
  public MC_CLASSVC mcVC;
  public MC_CLASSVC mcVC2;
  public MC_CLASSZC mcZC;
  public MC_CLASSZC mcZC2;
  private static MC_CLASSWC mcWC2;
  private static MC_CLASSWC mcWC3;
  private static String string17;

  private static MC_CLASSjB getMcjB() {
    if (mcjB == null) {
      mcjB = MC_CLASSjB.MC_METHODCD(getString8());
    }

    return mcjB;
  }

  private static MC_CLASSjB readMcjB() {
    if (mcjB2 == null) {
      mcjB2 = MC_CLASSjB.MC_METHODCD(getString7());
    }

    return mcjB2;
  }

  @Override
  public void execute() {
    MC_CLASSxB postChain;
    MC_CLASSxB object3;
    if ((object3 =
            (postChain = this.mcAA.MC_METHODDD().MC_METHODED(readMcjB(), MC_CLASSdD.MC_FIELD6B))
                    != null
                ? postChain
                : this.mcAA.MC_METHODDD().MC_METHODED(getMcjB(), MC_CLASSdD.MC_FIELD7B))
        != this.object) {
      this.object = object3;
      this.mcWC = null;
      if (object3 != null) {
        List items;
        if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null
            && !items.isEmpty()) {
          if (object3 == postChain) {
            this.mcWC =
                (MC_CLASSWC)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                        items.get(0));
          } else {
            if (items.size() == 4) {
              this.mcWC =
                  (MC_CLASSWC)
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
    return (this.mcWC != null);
  }

  @Override
  public int getInt() {
    return ((MC_CLASSIB) Vec3dAccess.getObject12()).MC_FIELDXB;
  }

  @Override
  public int readInt() {
    return ((MC_CLASSIB) Vec3dAccess.getObject12()).MC_FIELDYB;
  }

  @Override
  public Object getObject() {
    return Vec3dAccess.getObject12();
  }

  @Override
  public void render(FramebufferTarget framebufferTarget3) {}

  @Override
  public void update() {
    super.update();
    this.clearState();
    this.refresh();
    if (this.mcBD != null) {
      this.mcBD.MC_METHODCC();
      this.mcBD = null;
    }

    if (this.mcBD2 != null) {
      this.mcBD2.MC_METHODCC();
      this.mcBD2 = null;
    }

    if (this.mcBD3 != null) {
      this.mcBD3.MC_METHODCC();
      this.mcBD3 = null;
    }
  }

  @Override
  public boolean isValid() {
    if (RenderBackend.isValid()) {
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

      MC_CLASSVC colorTexture = ((MC_CLASSIB) Vec3dAccess.getObject12()).MC_METHOD$C();
      MC_CLASSVC gpuTexture = (MC_CLASSVC) framebufferTarget3.readObject();
      if (colorTexture != null && gpuTexture != null) {
        if (this.mcBD == null) {
          this.mcBD = new MC_CLASSBD(UnsafeMemory.directBufferUtil, 130, SIZE);
          this.mcBD2 = new MC_CLASSBD(UnsafeMemory.directBufferUtil, 130, LENGTH);
          this.mcBD3 = new MC_CLASSBD(UnsafeMemory.directBufferUtil, 130, LENGTH);
        }

        MC_CLASS2C.MC_METHODjB().MC_METHODkB();
        MC_CLASS4C gpuBuffer = this.mcBD.MC_METHODHC();
        MC_CLASS4C gpuBuffer2 = this.mcBD2.MC_METHODHC();
        MC_CLASS4C gpuBuffer3 = this.mcBD3.MC_METHODHC();
        Throwable exception = null;

        {
          MC_CLASS5C mappedView = gpuBuffer.MC_METHODlB(false, true);

          try {
            MC_CLASS6C.MC_METHODnB(mappedView.MC_METHODmB())
                .MC_METHODoB(z2, keyCode2)
                .MC_METHODoB(z2, keyCode2);
          } finally {
            if (mappedView != null) {
              mappedView.MC_METHODpB();
            }
          }
        }

        exception = null;

        {
          MC_CLASS5C mappedView2 = gpuBuffer2.MC_METHODlB(false, true);

          try {
            MC_CLASS6C.MC_METHODnB(mappedView2.MC_METHODmB())
                .MC_METHODoB(1.0F, 0.0F)
                .MC_METHODFD(super.x);
          } finally {
            if (mappedView2 != null) {
              mappedView2.MC_METHODpB();
            }
          }
        }

        exception = null;

        {
          MC_CLASS5C mappedView3 = gpuBuffer3.MC_METHODlB(false, true);

          try {
            MC_CLASS6C.MC_METHODnB(mappedView3.MC_METHODmB())
                .MC_METHODoB(0.0F, 1.0F)
                .MC_METHODFD(super.x);
          } finally {
            if (mappedView3 != null) {
              mappedView3.MC_METHODpB();
            }
          }
        }

        if (!this.matchesMcVC(
            colorTexture, gpuTexture, super.size, super.length, super.capacity, super.offset)) {
          return false;
        } else {
          int intValue = DrawContextHelper.getInt7();
          MC_CLASS0C projectionMatrixBuffer = MC_CLASS2C.MC_METHODGD();
          MC_CLASSeD projectionType = MC_CLASS2C.MC_METHODHD();

          try {
            DrawContextHelper.setObject3(this.object2);

            for (int index2 = 0; index2 < 2; index2++) {
              this.applyModernFramebufferT(
                  framebufferTarget3, framebufferTarget22, gpuBuffer, gpuBuffer2);
              this.applyModernFramebufferT(
                  framebufferTarget22, framebufferTarget3, gpuBuffer, gpuBuffer3);
            }
          } finally {
            MC_CLASS2C.MC_METHODID(projectionMatrixBuffer, projectionType);
            DrawContextHelper.writeInt(intValue);
            DrawContextHelper.setInt2(0);
          }

          if (super.active) {
            this.matchesMcVC(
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
      MC_CLASS4C gpuBuffer,
      MC_CLASS4C gpuBuffer2) {
    MC_CLASS4C object3 = (MC_CLASS4C) DrawContextHelper.buildObject();
    MC_CLASS8C sequentialBuffer;
    MC_CLASS4C buffer =
        (sequentialBuffer = MC_CLASS2C.MC_METHODqB(MC_CLASS7C.MC_FIELDZB)).MC_METHODrB(6);
    Throwable exception = null;

    {
      MC_CLASS9C renderPass =
          MC_CLASS2C.MC_METHODjB()
              .MC_METHODkB()
              .MC_METHODuB(
                  UnsafeMemory.directBufferUtil,
                  (MC_CLASSZC) modernFramebufferTarget2.createObject(),
                  Optional.empty(),
                  null,
                  OptionalDouble.empty());

      try {
        renderPass.MC_METHODvB(this.mcWC);
        MC_CLASS2C.MC_METHODwB(renderPass);
        renderPass.MC_METHODxB(getString5(), gpuBuffer);
        renderPass.MC_METHODxB(getString6(), gpuBuffer2);
        DrawContextHelper.updateObject(
            renderPass, getString4(), modernFramebufferTarget.createObject());
        renderPass.MC_METHODzB(0, object3 == null ? null : object3.MC_METHODyB());
        renderPass.MC_METHOD2B(buffer, sequentialBuffer.MC_METHOD1B());
        renderPass.MC_METHOD3B(6, 1, 0, 0, 0);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD4B();
        }
      }
    }
  }

  private boolean matchesMcVC(
      MC_CLASSVC glTexture,
      MC_CLASSVC glTexture2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (glTexture instanceof MC_CLASSYD && glTexture2 instanceof MC_CLASSYD) {
      if (this.height <= 0) {
        this.height = MC_CLASSWD.MC_METHODJD();
        this.y = MC_CLASSWD.MC_METHODJD();
      }

      int frameBuffer = MC_CLASSWD.MC_METHODKD(36008);
      int frameBuffer2 = MC_CLASSWD.MC_METHODKD(36009);

      try {
        MC_CLASSWD.MC_METHODLD();
        MC_CLASSWD.MC_METHODMD(36008, this.height);
        MC_CLASSWD.MC_METHODND(36008, 36064, 3553, ((MC_CLASSYD) glTexture).MC_METHOD_C(), 0);
        MC_CLASSWD.MC_METHODMD(36009, this.y);
        MC_CLASSWD.MC_METHODND(36009, 36064, 3553, ((MC_CLASSYD) glTexture2).MC_METHOD_C(), 0);
        MC_CLASSWD.MC_METHODOD(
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
        MC_CLASSWD.MC_METHODND(36009, 36064, 3553, 0, 0);
        MC_CLASSWD.MC_METHODMD(36008, this.height);
        MC_CLASSWD.MC_METHODND(36008, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSWD.MC_METHODMD(36008, frameBuffer);
        MC_CLASSWD.MC_METHODMD(36009, frameBuffer2);
      }

      return true;
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.height > 0) {
      MC_CLASSWD.MC_METHODPD(this.height);
      MC_CLASSWD.MC_METHODPD(this.y);
      this.height = -1;
      this.y = -1;
    }
  }

  private void render(MC_CLASSVC glTexture) {
    if (glTexture instanceof MC_CLASSYD) {
      if (this.height <= 0) {
        this.height = MC_CLASSWD.MC_METHODJD();
        this.y = MC_CLASSWD.MC_METHODJD();
      }

      int frameBuffer = MC_CLASSWD.MC_METHODKD(36009);

      try {
        MC_CLASSWD.MC_METHODMD(36009, this.y);
        MC_CLASSWD.MC_METHODND(36009, 36064, 3553, ((MC_CLASSYD) glTexture).MC_METHOD_C(), 0);
        MC_CLASSWD.MC_METHODQD();
        MC_CLASSWD.MC_METHODRD(super.delay, super.ticks, super.color, super.width);
        MC_CLASSWD.MC_METHODSD(8);
        GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL11.glClear(16384);
        MC_CLASSWD.MC_METHODSD(15);
        MC_CLASSWD.MC_METHODLD();
        MC_CLASSWD.MC_METHODND(36009, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSWD.MC_METHODMD(36009, frameBuffer);
      }
    }
  }

  private static MC_CLASSWC getMcWC() {
    if (mcWC2 == null) {
      mcWC2 =
          MC_CLASSWC
              .MC_METHODTD(new MC_CLASSfD[0])
              .MC_METHODUD(getString12())
              .MC_METHODVD(getString10())
              .MC_METHODWD(getString11())
              .MC_METHODaD(MC_CLASSiD.MC_METHODXD().MC_METHODYD(getString4()).MC_METHODZD())
              .MC_METHODbD(new MC_CLASSjD(Optional.empty(), MC_CLASSOD.MC_FIELD5B, 7))
              .MC_METHODcD(false)
              .MC_METHODdD(MC_CLASS7C.MC_FIELD8B)
              .MC_METHODeD();
    }

    return mcWC2;
  }

  private static MC_CLASSWC readMcWC() {
    if (mcWC3 == null) {
      mcWC3 =
          MC_CLASSWC
              .MC_METHODTD(new MC_CLASSfD[0])
              .MC_METHODUD(getString15())
              .MC_METHODVD(getString10())
              .MC_METHODWD(getString11())
              .MC_METHODaD(MC_CLASSiD.MC_METHODXD().MC_METHODYD(getString4()).MC_METHODZD())
              .MC_METHODbD(new MC_CLASSjD(Optional.empty(), MC_CLASSOD.MC_FIELD5B, 15))
              .MC_METHODcD(false)
              .MC_METHODdD(MC_CLASS7C.MC_FIELD8B)
              .MC_METHODeD();
    }

    return mcWC3;
  }

  private static String getString15() {
    if (string17 == null) {
      string17 = StringTable.STR_PIPELINE_BLUR_COPY_ALL.readString();
    }

    return string17;
  }

  @Override
  public boolean matchesInt(int intValue, int intValue2) {
    if (!RenderBackend.isValid()) {
      return super.matchesInt(intValue, intValue2);
    } else {
      if (this.mcVC == null
          || this.mcVC.MC_METHODcC()
          || this.mcVC.MC_METHODdC(0) != intValue
          || this.mcVC.MC_METHODeC(0) != intValue2) {
        this.clearState();
        MC_CLASStC device = MC_CLASS2C.MC_METHODjB();
        this.mcVC =
            device.MC_METHODfC(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSOD.MC_FIELD5B,
                intValue,
                intValue2,
                1,
                1);
        this.mcVC2 =
            device.MC_METHODfC(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSOD.MC_FIELD5B,
                intValue,
                intValue2,
                1,
                1);
        this.mcZC = device.MC_METHODgC(this.mcVC);
        this.mcZC2 = device.MC_METHODgC(this.mcVC2);
      }

      return true;
    }
  }

  private void clearState() {
    if (this.mcZC != null) {
      this.mcZC.MC_METHODhC();
      this.mcZC = null;
    }

    if (this.mcZC2 != null) {
      this.mcZC2.MC_METHODhC();
      this.mcZC2 = null;
    }

    if (this.mcVC != null) {
      this.mcVC.MC_METHODiC();
      this.mcVC = null;
    }

    if (this.mcVC2 != null) {
      this.mcVC2.MC_METHODiC();
      this.mcVC2 = null;
    }
  }

  @Override
  public boolean isReady() {
    return ClientState.dirty;
  }

  @Override
  public int buildInt() {
    if (ClientState.dirty) {
      return BlurCopyPipeline.getInt(this.mcVC);
    } else if (RenderBackend.isValid()) {
      DynamicTexture dynamicTexture;
      return (dynamicTexture = DynamicTexture.getDynamicTexture()) != null
          ? dynamicTexture.getInt(this.mcVC)
          : -1;
    } else {
      return super.buildInt();
    }
  }

  private boolean isSupported() {
    MC_CLASSVC colorTexture = ((MC_CLASSIB) Vec3dAccess.getObject12()).MC_METHOD$C();
    MC_CLASSZC colorTextureView = ((MC_CLASSIB) Vec3dAccess.getObject12()).MC_METHODsB();
    MC_CLASSVC mcVC3 = VulkanBlitPipeline1_21.getMcVC();
    MC_CLASSZC mcZC3 = VulkanBlitPipeline1_21.getMcZC();
    int intValue;
    if ((intValue = mcVC3 != null && mcZC3 != null ? 1 : 0) == 0) {
      mcVC3 = colorTexture;
      mcZC3 = colorTextureView;
    }

    if (colorTexture != null
        && colorTextureView != null
        && this.mcVC != null
        && this.mcVC2 != null) {
      int index2 = super.index;
      int count2 = super.count;
      if (this.mcBD == null) {
        this.mcBD = new MC_CLASSBD(UnsafeMemory.directBufferUtil, 130, SIZE);
        this.mcBD2 = new MC_CLASSBD(UnsafeMemory.directBufferUtil, 130, LENGTH);
        this.mcBD3 = new MC_CLASSBD(UnsafeMemory.directBufferUtil, 130, LENGTH);
      }

      MC_CLASS3C commandEncoder = MC_CLASS2C.MC_METHODjB().MC_METHODkB();
      MC_CLASS4C gpuBuffer = this.mcBD.MC_METHODHC();
      MC_CLASS4C gpuBuffer2 = this.mcBD2.MC_METHODHC();
      MC_CLASS4C gpuBuffer3 = this.mcBD3.MC_METHODHC();
      {
        MC_CLASS5C mappedView = gpuBuffer.MC_METHODlB(false, true);

        try {
          MC_CLASS6C.MC_METHODnB(mappedView.MC_METHODmB())
              .MC_METHODoB(index2, count2)
              .MC_METHODoB(index2, count2);
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODpB();
          }
        }
      }
      {
        MC_CLASS5C mappedView2 = gpuBuffer2.MC_METHODlB(false, true);

        try {
          MC_CLASS6C.MC_METHODnB(mappedView2.MC_METHODmB())
              .MC_METHODoB(1.0F, 0.0F)
              .MC_METHODFD(super.x);
        } finally {
          if (mappedView2 != null) {
            mappedView2.MC_METHODpB();
          }
        }
      }
      {
        MC_CLASS5C mappedView3 = gpuBuffer3.MC_METHODlB(false, true);

        try {
          MC_CLASS6C.MC_METHODnB(mappedView3.MC_METHODmB())
              .MC_METHODoB(0.0F, 1.0F)
              .MC_METHODFD(super.x);
        } finally {
          if (mappedView3 != null) {
            mappedView3.MC_METHODpB();
          }
        }
      }

      if (!BlurCopyPipeline.matchesObject(colorTexture)) {
        return false;
      } else {
        commandEncoder.MC_METHODgD(this.mcVC, MC_CLASSVD.MC_METHODfD(-16777216));
        commandEncoder.MC_METHODgD(this.mcVC2, MC_CLASSVD.MC_METHODfD(-16777216));
        MC_CLASSWC mcWC4 = getMcWC();
        int offset2 = super.offset;
        int capacity2 = super.capacity;
        int length2 = super.length;
        int size2 = super.size;
        Object gpuBuffer4 = null;
        Object gpuBuffer5 = null;
        MC_CLASSZC mcZC4 = this.mcZC;
        MC_CLASSWC renderPipeline = mcWC4;
        this.applyMcWC(
            renderPipeline,
            mcVC3,
            mcZC3,
            mcZC4,
            (MC_CLASS4C) gpuBuffer5,
            (MC_CLASS4C) gpuBuffer4,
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
          MC_CLASSZC mcZC22 = this.mcZC2;
          MC_CLASSZC mcZC5 = this.mcZC;
          MC_CLASSVC mcVC4 = this.mcVC;
          MC_CLASSWC mcWC5 = this.mcWC;
          this.applyMcWC(
              mcWC5,
              mcVC4,
              mcZC5,
              mcZC22,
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
          MC_CLASSZC mcZC6 = this.mcZC;
          MC_CLASSZC mcZC23 = this.mcZC2;
          MC_CLASSVC mcVC22 = this.mcVC2;
          MC_CLASSWC mcWC6 = this.mcWC;
          this.applyMcWC(
              mcWC6,
              mcVC22,
              mcZC23,
              mcZC6,
              gpuBuffer,
              gpuBuffer3,
              true,
              size4,
              length4,
              capacity4,
              offset4);
        }

        if (super.active) {
          mcWC4 = intValue != 0 ? readMcWC() : getMcWC();
          int width2 = super.width;
          int color2 = super.color;
          int ticks2 = super.ticks;
          int delay2 = super.delay;
          Object gpuBuffer6 = null;
          Object gpuBuffer7 = null;
          MC_CLASSZC mcZC7 = this.mcZC;
          MC_CLASSVC mcVC5 = this.mcVC;
          MC_CLASSWC renderPipeline2 = mcWC4;
          this.applyMcWC(
              renderPipeline2,
              mcVC5,
              mcZC7,
              colorTextureView,
              (MC_CLASS4C) gpuBuffer7,
              (MC_CLASS4C) gpuBuffer6,
              false,
              delay2,
              ticks2,
              color2,
              width2);
        } else {
          BlurCopyPipeline.matchesObject(this.mcVC);
        }

        return true;
      }
    } else {
      return false;
    }
  }

  private void applyMcWC(
      MC_CLASSWC renderPipeline,
      MC_CLASSVC gpuTexture,
      MC_CLASSZC gpuTextureView,
      MC_CLASSZC gpuTextureView2,
      MC_CLASS4C gpuBuffer,
      MC_CLASS4C gpuBuffer2,
      boolean flag,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    BlurCopyPipeline.matchesObject(gpuTexture);
    Throwable exception = null;

    {
      MC_CLASS9C renderPass =
          MC_CLASS2C.MC_METHODjB()
              .MC_METHODkB()
              .MC_METHODIC(UnsafeMemory.directBufferUtil, gpuTextureView2, Optional.empty());

      try {
        renderPass.MC_METHODvB(renderPipeline);
        MC_CLASS2C.MC_METHODwB(renderPass);
        if (gpuBuffer != null) {
          renderPass.MC_METHODxB(getString5(), gpuBuffer);
          renderPass.MC_METHODxB(getString6(), gpuBuffer2);
        }

        renderPass.MC_METHODLC(
            getString4(),
            gpuTextureView,
            MC_CLASS2C
                .MC_METHODJC()
                .MC_METHODKC(flag ? MC_CLASSHD.MC_FIELD9B : MC_CLASSHD.MC_FIELDtB));
        renderPass.MC_METHODZC(intValue, intValue2, intValue3, intValue4);
        renderPass.MC_METHODMC(3, 1, 0, 0);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD4B();
        }
      }
    }
  }
}

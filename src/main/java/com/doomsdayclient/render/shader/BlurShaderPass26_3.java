package com.doomsdayclient.render.shader;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.render.vulkan.VulkanBlitPipeline26_1;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS3G;
import net.minecraft.obf.MC_CLASS4G;
import net.minecraft.obf.MC_CLASS5G;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSLF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSNF;
import net.minecraft.obf.MC_CLASSOF;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSQF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSXF;
import net.minecraft.obf.MC_CLASSYF;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSaG;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSdG;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSuC;
import net.minecraft.obf.MC_CLASSxG;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSyG;
import net.minecraft.obf.MC_CLASSzG;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass26_3 extends BlurShaderPass {
  private static MC_CLASSkB mckB;
  private static MC_CLASSkB mckB2;
  private static final int SIZE = new MC_CLASSYF().MC_METHODAJ().MC_METHODAJ().MC_METHODBJ();
  private static final int LENGTH =
      MathHelper.computeInt(16, new MC_CLASSYF().MC_METHODAJ().MC_METHODlM().MC_METHODBJ());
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
  public MC_CLASSXC mcXC;
  public Object object;
  public Object object2;
  public int z;
  public int keyCode;
  public MC_CLASSXF mcXF;
  public MC_CLASSXF mcXF2;
  public MC_CLASSXF mcXF3;
  public MC_CLASSWC mcWC;
  public MC_CLASSWC mcWC2;
  public MC_CLASSaC mcaC;
  public MC_CLASSaC mcaC2;
  private static MC_CLASSXC mcXC2;
  private static MC_CLASSXC mcXC3;
  private static String string17;

  private static MC_CLASSkB getMckB() {
    if (mckB == null) {
      mckB = MC_CLASSkB.MC_METHODmM(getString8());
    }

    return mckB;
  }

  private static MC_CLASSkB readMckB() {
    if (mckB2 == null) {
      mckB2 = MC_CLASSkB.MC_METHODmM(getString7());
    }

    return mckB2;
  }

  @Override
  public void execute() {
    MC_CLASSyB postChain;
    MC_CLASSyB object3;
    if ((object3 =
            (postChain = this.mcAA.MC_METHODnM().MC_METHODoM(readMckB(), MC_CLASSxG.MC_FIELDGG))
                    != null
                ? postChain
                : this.mcAA.MC_METHODnM().MC_METHODoM(getMckB(), MC_CLASSxG.MC_FIELDHG))
        != this.object) {
      this.object = object3;
      this.mcXC = null;
      if (object3 != null) {
        List items;
        if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object3))
                != null
            && !items.isEmpty()) {
          if (object3 == postChain) {
            this.mcXC =
                (MC_CLASSXC)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                        items.get(0));
          } else {
            if (items.size() == 4) {
              this.mcXC =
                  (MC_CLASSXC)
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
    return (this.mcXC != null);
  }

  @Override
  public int getInt() {
    return ((MC_CLASSJB) Vec3dAccess.getObject12()).MC_FIELD0D;
  }

  @Override
  public int readInt() {
    return ((MC_CLASSJB) Vec3dAccess.getObject12()).MC_FIELD$D;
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
    if (this.mcXF != null) {
      this.mcXF.MC_METHODCJ();
      this.mcXF = null;
    }

    if (this.mcXF2 != null) {
      this.mcXF2.MC_METHODCJ();
      this.mcXF2 = null;
    }

    if (this.mcXF3 != null) {
      this.mcXF3.MC_METHODCJ();
      this.mcXF3 = null;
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

      MC_CLASSWC colorTexture = ((MC_CLASSJB) Vec3dAccess.getObject12()).MC_METHODuL();
      MC_CLASSWC gpuTexture = (MC_CLASSWC) framebufferTarget3.readObject();
      if (colorTexture != null && gpuTexture != null) {
        if (this.mcXF == null) {
          this.mcXF = new MC_CLASSXF(UnsafeMemory.directBufferUtil, 130, SIZE);
          this.mcXF2 = new MC_CLASSXF(UnsafeMemory.directBufferUtil, 130, LENGTH);
          this.mcXF3 = new MC_CLASSXF(UnsafeMemory.directBufferUtil, 130, LENGTH);
        }

        MC_CLASSKF.MC_METHODkI().MC_METHODlI();
        MC_CLASSMF gpuBuffer = this.mcXF.MC_METHODFJ();
        MC_CLASSMF gpuBuffer2 = this.mcXF2.MC_METHODFJ();
        MC_CLASSMF gpuBuffer3 = this.mcXF3.MC_METHODFJ();
        Throwable exception = null;

        {
          MC_CLASSNF mappedView = gpuBuffer.MC_METHODmI(false, true);

          try {
            MC_CLASSOF.MC_METHODoI(mappedView.MC_METHODnI())
                .MC_METHODpI(z2, keyCode2)
                .MC_METHODpI(z2, keyCode2);
          } finally {
            if (mappedView != null) {
              mappedView.MC_METHODqI();
            }
          }
        }

        exception = null;

        {
          MC_CLASSNF mappedView2 = gpuBuffer2.MC_METHODmI(false, true);

          try {
            MC_CLASSOF.MC_METHODoI(mappedView2.MC_METHODnI())
                .MC_METHODpI(1.0F, 0.0F)
                .MC_METHODpM(super.x);
          } finally {
            if (mappedView2 != null) {
              mappedView2.MC_METHODqI();
            }
          }
        }

        exception = null;

        {
          MC_CLASSNF mappedView3 = gpuBuffer3.MC_METHODmI(false, true);

          try {
            MC_CLASSOF.MC_METHODoI(mappedView3.MC_METHODnI())
                .MC_METHODpI(0.0F, 1.0F)
                .MC_METHODpM(super.x);
          } finally {
            if (mappedView3 != null) {
              mappedView3.MC_METHODqI();
            }
          }
        }

        if (!this.matchesMcWC(
            colorTexture, gpuTexture, super.size, super.length, super.capacity, super.offset)) {
          return false;
        } else {
          int intValue = DrawContextHelper.getInt7();
          MC_CLASSTF projectionMatrixBuffer = MC_CLASSKF.MC_METHODqM();
          MC_CLASSyG projectionType = MC_CLASSKF.MC_METHODrM();

          try {
            DrawContextHelper.setObject3(this.object2);

            for (int index2 = 0; index2 < 2; index2++) {
              this.applyModernFramebufferT(
                  framebufferTarget3, framebufferTarget22, gpuBuffer, gpuBuffer2);
              this.applyModernFramebufferT(
                  framebufferTarget22, framebufferTarget3, gpuBuffer, gpuBuffer3);
            }
          } finally {
            MC_CLASSKF.MC_METHODsM(projectionMatrixBuffer, projectionType);
            DrawContextHelper.writeInt(intValue);
            DrawContextHelper.setInt2(0);
          }

          if (super.active) {
            this.matchesMcWC(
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
      MC_CLASSMF gpuBuffer,
      MC_CLASSMF gpuBuffer2) {
    MC_CLASSMF object3 = (MC_CLASSMF) DrawContextHelper.buildObject();
    MC_CLASSQF sequentialBuffer;
    MC_CLASSMF buffer =
        (sequentialBuffer = MC_CLASSKF.MC_METHODrI(MC_CLASSPF.MC_FIELD_D)).MC_METHODsI(6);
    Throwable exception = null;

    {
      MC_CLASSRF renderPass =
          MC_CLASSKF.MC_METHODkI()
              .MC_METHODlI()
              .MC_METHODwI(
                  UnsafeMemory.directBufferUtil,
                  (MC_CLASSaC) modernFramebufferTarget2.createObject(),
                  Optional.empty(),
                  null,
                  OptionalDouble.empty());

      try {
        renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(this.mcXC));
        MC_CLASSKF.MC_METHODzI(renderPass);
        renderPass.MC_METHOD1I(getString5(), gpuBuffer);
        renderPass.MC_METHOD1I(getString6(), gpuBuffer2);
        DrawContextHelper.updateObject(
            renderPass, getString4(), modernFramebufferTarget.createObject());
        renderPass.MC_METHOD3I(0, object3 == null ? null : object3.MC_METHOD2I());
        renderPass.MC_METHOD5I(buffer, sequentialBuffer.MC_METHOD4I());
        renderPass.MC_METHOD6I(6, 1, 0, 0, 0);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD7I();
        }
      }
    }
  }

  private boolean matchesMcWC(
      MC_CLASSWC glTexture,
      MC_CLASSWC glTexture2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (glTexture instanceof MC_CLASSdG && glTexture2 instanceof MC_CLASSdG) {
      if (this.height <= 0) {
        this.height = MC_CLASSbG.MC_METHODtM();
        this.y = MC_CLASSbG.MC_METHODtM();
      }

      int frameBuffer = MC_CLASSbG.MC_METHODuM(36008);
      int frameBuffer2 = MC_CLASSbG.MC_METHODuM(36009);

      try {
        MC_CLASSbG.MC_METHODvM();
        MC_CLASSbG.MC_METHODwM(36008, this.height);
        MC_CLASSbG.MC_METHODxM(36008, 36064, 3553, ((MC_CLASSdG) glTexture).MC_METHODvL(), 0);
        MC_CLASSbG.MC_METHODwM(36009, this.y);
        MC_CLASSbG.MC_METHODxM(36009, 36064, 3553, ((MC_CLASSdG) glTexture2).MC_METHODvL(), 0);
        MC_CLASSbG.MC_METHODyM(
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
        MC_CLASSbG.MC_METHODxM(36009, 36064, 3553, 0, 0);
        MC_CLASSbG.MC_METHODwM(36008, this.height);
        MC_CLASSbG.MC_METHODxM(36008, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSbG.MC_METHODwM(36008, frameBuffer);
        MC_CLASSbG.MC_METHODwM(36009, frameBuffer2);
      }

      return true;
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.height > 0) {
      MC_CLASSbG.MC_METHODzM(this.height);
      MC_CLASSbG.MC_METHODzM(this.y);
      this.height = -1;
      this.y = -1;
    }
  }

  private void render(MC_CLASSWC glTexture) {
    if (glTexture instanceof MC_CLASSdG) {
      if (this.height <= 0) {
        this.height = MC_CLASSbG.MC_METHODtM();
        this.y = MC_CLASSbG.MC_METHODtM();
      }

      int frameBuffer = MC_CLASSbG.MC_METHODuM(36009);

      try {
        MC_CLASSbG.MC_METHODwM(36009, this.y);
        MC_CLASSbG.MC_METHODxM(36009, 36064, 3553, ((MC_CLASSdG) glTexture).MC_METHODvL(), 0);
        MC_CLASSbG.MC_METHOD1M();
        MC_CLASSbG.MC_METHOD2M(super.delay, super.ticks, super.color, super.width);
        MC_CLASSbG.MC_METHOD3M(8);
        GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL11.glClear(16384);
        MC_CLASSbG.MC_METHOD3M(15);
        MC_CLASSbG.MC_METHODvM();
        MC_CLASSbG.MC_METHODxM(36009, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSbG.MC_METHODwM(36009, frameBuffer);
      }
    }
  }

  private static MC_CLASSXC getMcXC() {
    if (mcXC2 == null) {
      mcXC2 =
          MC_CLASSXC
              .MC_METHOD4M(new MC_CLASSzG[0])
              .MC_METHOD5M(getString12())
              .MC_METHOD6M(getString10())
              .MC_METHOD7M(getString11())
              .MC_METHOD$M(
                  MC_CLASS3G
                      .MC_METHOD8M()
                      .MC_METHOD9M(getString4(), MC_CLASS4G.MC_FIELDIG)
                      .MC_METHOD0M())
              .MC_METHOD_M(new MC_CLASS5G(Optional.empty(), MC_CLASSjF.MC_FIELDyF, 7))
              .MC_METHODAN(false)
              .MC_METHODBN(MC_CLASSPF.MC_FIELDJG)
              .MC_METHODCN();
    }

    return mcXC2;
  }

  private static MC_CLASSXC readMcXC() {
    if (mcXC3 == null) {
      mcXC3 =
          MC_CLASSXC
              .MC_METHOD4M(new MC_CLASSzG[0])
              .MC_METHOD5M(getString15())
              .MC_METHOD6M(getString10())
              .MC_METHOD7M(getString11())
              .MC_METHOD$M(
                  MC_CLASS3G
                      .MC_METHOD8M()
                      .MC_METHOD9M(getString4(), MC_CLASS4G.MC_FIELDIG)
                      .MC_METHOD0M())
              .MC_METHOD_M(new MC_CLASS5G(Optional.empty(), MC_CLASSjF.MC_FIELDyF, 15))
              .MC_METHODAN(false)
              .MC_METHODBN(MC_CLASSPF.MC_FIELDJG)
              .MC_METHODCN();
    }

    return mcXC3;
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
      if (this.mcWC == null
          || this.mcWC.MC_METHODmJ()
          || this.mcWC.MC_METHODnJ(0) != intValue
          || this.mcWC.MC_METHODoJ(0) != intValue2) {
        this.clearState();
        MC_CLASSuC device = MC_CLASSKF.MC_METHODkI();
        this.mcWC =
            device.MC_METHODpJ(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSjF.MC_FIELDyF,
                intValue,
                intValue2,
                1,
                1);
        this.mcWC2 =
            device.MC_METHODpJ(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSjF.MC_FIELDyF,
                intValue,
                intValue2,
                1,
                1);
        this.mcaC = device.MC_METHODqJ(this.mcWC);
        this.mcaC2 = device.MC_METHODqJ(this.mcWC2);
      }

      return true;
    }
  }

  private void clearState() {
    if (this.mcaC != null) {
      this.mcaC.MC_METHODrJ();
      this.mcaC = null;
    }

    if (this.mcaC2 != null) {
      this.mcaC2.MC_METHODrJ();
      this.mcaC2 = null;
    }

    if (this.mcWC != null) {
      this.mcWC.MC_METHODsJ();
      this.mcWC = null;
    }

    if (this.mcWC2 != null) {
      this.mcWC2.MC_METHODsJ();
      this.mcWC2 = null;
    }
  }

  @Override
  public boolean isReady() {
    return ClientState.dirty;
  }

  @Override
  public int buildInt() {
    if (ClientState.dirty) {
      return BlurCopyPipeline.getInt(this.mcWC);
    } else if (RenderBackend.isValid()) {
      DynamicTexture dynamicTexture;
      return (dynamicTexture = DynamicTexture.getDynamicTexture()) != null
          ? dynamicTexture.getInt(this.mcWC)
          : -1;
    } else {
      return super.buildInt();
    }
  }

  private boolean isSupported() {
    MC_CLASSWC colorTexture = ((MC_CLASSJB) Vec3dAccess.getObject12()).MC_METHODuL();
    MC_CLASSaC colorTextureView = ((MC_CLASSJB) Vec3dAccess.getObject12()).MC_METHODtI();
    MC_CLASSWC mcWC3 = VulkanBlitPipeline26_1.getMcWC();
    MC_CLASSaC mcaC3 = VulkanBlitPipeline26_1.getMcaC();
    int intValue;
    if ((intValue = mcWC3 != null && mcaC3 != null ? 1 : 0) == 0) {
      mcWC3 = colorTexture;
      mcaC3 = colorTextureView;
    }

    if (colorTexture != null
        && colorTextureView != null
        && this.mcWC != null
        && this.mcWC2 != null) {
      int index2 = super.index;
      int count2 = super.count;
      if (this.mcXF == null) {
        this.mcXF = new MC_CLASSXF(UnsafeMemory.directBufferUtil, 130, SIZE);
        this.mcXF2 = new MC_CLASSXF(UnsafeMemory.directBufferUtil, 130, LENGTH);
        this.mcXF3 = new MC_CLASSXF(UnsafeMemory.directBufferUtil, 130, LENGTH);
      }

      MC_CLASSLF commandEncoder = MC_CLASSKF.MC_METHODkI().MC_METHODlI();
      MC_CLASSMF gpuBuffer = this.mcXF.MC_METHODFJ();
      MC_CLASSMF gpuBuffer2 = this.mcXF2.MC_METHODFJ();
      MC_CLASSMF gpuBuffer3 = this.mcXF3.MC_METHODFJ();
      {
        MC_CLASSNF mappedView = gpuBuffer.MC_METHODmI(false, true);

        try {
          MC_CLASSOF.MC_METHODoI(mappedView.MC_METHODnI())
              .MC_METHODpI(index2, count2)
              .MC_METHODpI(index2, count2);
        } finally {
          if (mappedView != null) {
            mappedView.MC_METHODqI();
          }
        }
      }
      {
        MC_CLASSNF mappedView2 = gpuBuffer2.MC_METHODmI(false, true);

        try {
          MC_CLASSOF.MC_METHODoI(mappedView2.MC_METHODnI())
              .MC_METHODpI(1.0F, 0.0F)
              .MC_METHODpM(super.x);
        } finally {
          if (mappedView2 != null) {
            mappedView2.MC_METHODqI();
          }
        }
      }
      {
        MC_CLASSNF mappedView3 = gpuBuffer3.MC_METHODmI(false, true);

        try {
          MC_CLASSOF.MC_METHODoI(mappedView3.MC_METHODnI())
              .MC_METHODpI(0.0F, 1.0F)
              .MC_METHODpM(super.x);
        } finally {
          if (mappedView3 != null) {
            mappedView3.MC_METHODqI();
          }
        }
      }

      if (!BlurCopyPipeline.matchesObject(colorTexture)) {
        return false;
      } else {
        commandEncoder.MC_METHODEN(this.mcWC, MC_CLASSaG.MC_METHODDN(-16777216));
        commandEncoder.MC_METHODEN(this.mcWC2, MC_CLASSaG.MC_METHODDN(-16777216));
        MC_CLASSXC mcXC4 = getMcXC();
        int offset2 = super.offset;
        int capacity2 = super.capacity;
        int length2 = super.length;
        int size2 = super.size;
        Object gpuBuffer4 = null;
        Object gpuBuffer5 = null;
        MC_CLASSaC mcaC4 = this.mcaC;
        MC_CLASSXC renderPipeline = mcXC4;
        this.applyMcXC(
            renderPipeline,
            mcWC3,
            mcaC3,
            mcaC4,
            (MC_CLASSMF) gpuBuffer5,
            (MC_CLASSMF) gpuBuffer4,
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
          MC_CLASSaC mcaC22 = this.mcaC2;
          MC_CLASSaC mcaC5 = this.mcaC;
          MC_CLASSWC mcWC4 = this.mcWC;
          MC_CLASSXC mcXC5 = this.mcXC;
          this.applyMcXC(
              mcXC5,
              mcWC4,
              mcaC5,
              mcaC22,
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
          MC_CLASSaC mcaC6 = this.mcaC;
          MC_CLASSaC mcaC23 = this.mcaC2;
          MC_CLASSWC mcWC22 = this.mcWC2;
          MC_CLASSXC mcXC6 = this.mcXC;
          this.applyMcXC(
              mcXC6,
              mcWC22,
              mcaC23,
              mcaC6,
              gpuBuffer,
              gpuBuffer3,
              true,
              size4,
              length4,
              capacity4,
              offset4);
        }

        if (super.active) {
          mcXC4 = intValue != 0 ? readMcXC() : getMcXC();
          int width2 = super.width;
          int color2 = super.color;
          int ticks2 = super.ticks;
          int delay2 = super.delay;
          Object gpuBuffer6 = null;
          Object gpuBuffer7 = null;
          MC_CLASSaC mcaC7 = this.mcaC;
          MC_CLASSWC mcWC5 = this.mcWC;
          MC_CLASSXC renderPipeline2 = mcXC4;
          this.applyMcXC(
              renderPipeline2,
              mcWC5,
              mcaC7,
              colorTextureView,
              (MC_CLASSMF) gpuBuffer7,
              (MC_CLASSMF) gpuBuffer6,
              false,
              delay2,
              ticks2,
              color2,
              width2);
        } else {
          BlurCopyPipeline.matchesObject(this.mcWC);
        }

        return true;
      }
    } else {
      return false;
    }
  }

  private void applyMcXC(
      MC_CLASSXC renderPipeline,
      MC_CLASSWC gpuTexture,
      MC_CLASSaC gpuTextureView,
      MC_CLASSaC gpuTextureView2,
      MC_CLASSMF gpuBuffer,
      MC_CLASSMF gpuBuffer2,
      boolean flag,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    BlurCopyPipeline.matchesObject(gpuTexture);
    Throwable exception = null;

    {
      MC_CLASSRF renderPass =
          MC_CLASSKF.MC_METHODkI()
              .MC_METHODlI()
              .MC_METHODSJ(UnsafeMemory.directBufferUtil, gpuTextureView2, Optional.empty());

      try {
        renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(renderPipeline));
        MC_CLASSKF.MC_METHODzI(renderPass);
        if (gpuBuffer != null) {
          renderPass.MC_METHOD1I(getString5(), gpuBuffer);
          renderPass.MC_METHOD1I(getString6(), gpuBuffer2);
        }

        renderPass.MC_METHODVJ(
            getString4(),
            gpuTextureView,
            MC_CLASSKF
                .MC_METHODTJ()
                .MC_METHODUJ(flag ? MC_CLASSdF.MC_FIELDKG : MC_CLASSdF.MC_FIELDOE));
        renderPass.MC_METHODjJ(intValue, intValue2, intValue3, intValue4);
        renderPass.MC_METHODWJ(3, 1, 0, 0);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHOD7I();
        }
      }
    }
  }
}

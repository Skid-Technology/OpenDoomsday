package com.doomsdayclient.render.shader;

import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSlC;
import net.minecraft.obf.MC_CLASSmC;
import net.minecraft.obf.MC_CLASSsB;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_21_5 extends BlurShaderPass {
  private static MC_CLASSsB mcsB;
  private static MC_CLASSsB mcsB2;
  private static final int SIZE = 36008;
  private static final int LENGTH = 36009;
  private static final int CAPACITY = 36064;
  private static final int OFFSET = 3553;
  private static final int DELAY = 16384;
  private static final int TICKS = 9728;
  public int height = -1;
  public int y = -1;
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();
  public MC_CLASSDA mcDA;
  public Object object;
  public final Matrix4f matrix4f = new Matrix4f();
  public final Matrix4f matrix4f2 = new Matrix4f();
  public final Matrix4f matrix4f3 = new Matrix4f();

  private static MC_CLASSsB getMcsB() {
    if (mcsB == null) {
      mcsB = MC_CLASSsB.MC_METHODCG(getString8());
    }

    return mcsB;
  }

  private static MC_CLASSsB readMcsB() {
    if (mcsB2 == null) {
      mcsB2 = MC_CLASSsB.MC_METHODCG(getString7());
    }

    return mcsB2;
  }

  @Override
  public void execute() {
    MC_CLASSmC postChain;
    MC_CLASSmC object2;
    if ((object2 =
            (postChain = this.mcMA.MC_METHODDG().MC_METHODEG(readMcsB(), MC_CLASSlC.MC_FIELDQD))
                    != null
                ? postChain
                : this.mcMA.MC_METHODDG().MC_METHODEG(getMcsB(), MC_CLASSlC.MC_FIELDPD))
        != this.object) {
      this.object = object2;
      this.mcDA = null;
      if (object2 != null) {
        List items;
        if ((items =
                    (List)
                        super.moduleManager.clientSessionStateAdapter.memberAccessorBase44
                            .readObject(object2))
                != null
            && !items.isEmpty()) {
          if (object2 == postChain) {
            this.mcDA =
                (MC_CLASSDA)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase45.readObject(
                        items.get(0));
          } else {
            if (items.size() == 4) {
              this.mcDA =
                  (MC_CLASSDA)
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
    return (this.mcDA != null);
  }

  @Override
  public int getInt() {
    return this.mcMA.MC_METHODQA().MC_FIELDRA;
  }

  @Override
  public int readInt() {
    return this.mcMA.MC_METHODQA().MC_FIELDSA;
  }

  @Override
  public Object getObject() {
    return this.mcMA.MC_METHODQA();
  }

  @Override
  public void render(FramebufferTarget modernFramebufferTarget) {
    Object gpuTexture;
    if (modernFramebufferTarget instanceof ModernFramebufferTarget
        && (gpuTexture = ((ModernFramebufferTarget) modernFramebufferTarget).readObject())
            instanceof MC_CLASSQA) {
      ((MC_CLASSQA) gpuTexture).MC_METHODdB(MC_CLASSXA.MC_FIELDNA);
    }
  }

  @Override
  public void update() {
    super.update();
    this.refresh();
  }

  @Override
  public boolean isValid() {
    ModernFramebufferTarget framebufferTarget3 = (ModernFramebufferTarget) super.framebufferTarget;
    ModernFramebufferTarget framebufferTarget22 =
        (ModernFramebufferTarget) super.framebufferTarget2;
    int index2 = super.index;
    int count2 = super.count;
    this.matrix4f.setOrtho(0.0F, index2, 0.0F, count2, 0.1F, 1000.0F);
    MC_CLASSQA colorTexture = this.mcMA.MC_METHODQA().MC_METHODTA();
    MC_CLASSQA gpuTexture = (MC_CLASSQA) framebufferTarget3.readObject();
    if (colorTexture == null || gpuTexture == null) {
      return false;
    } else if (!this.matchesMcQA(
        colorTexture, gpuTexture, super.size, super.length, super.capacity, super.offset)) {
      return false;
    } else {
      int intValue = DrawContextHelper.getInt7();
      this.matrix4f3.set(MC_CLASSKA.MC_METHODHE());
      this.matrix4f2.set(MC_CLASSKA.MC_METHODxA());

      try {
        MC_CLASSKA.MC_METHODxA().set(this.matrix4f);

        for (int index3 = 0; index3 < 2; index3++) {
          float floatValue = 0.0F;
          float floatValue2 = 1.0F;
          this.applyModernFramebufferT(
              framebufferTarget3, framebufferTarget22, index2, count2, floatValue2, floatValue);
          float floatValue3 = 1.0F;
          float floatValue4 = 0.0F;
          this.applyModernFramebufferT(
              framebufferTarget22, framebufferTarget3, index2, count2, floatValue4, floatValue3);
        }
      } finally {
        MC_CLASSKA.MC_METHODxA().set(this.matrix4f2);
        MC_CLASSKA.MC_METHODHE().set(this.matrix4f3);
        DrawContextHelper.writeInt(intValue);
        DrawContextHelper.setInt2(0);
      }

      if (super.active) {
        this.matchesMcQA(
            gpuTexture, colorTexture, super.delay, super.ticks, super.color, super.width);
      } else {
        this.render(gpuTexture);
      }

      return true;
    }
  }

  private void applyModernFramebufferT(
      ModernFramebufferTarget modernFramebufferTarget,
      ModernFramebufferTarget renderTarget,
      int intValue,
      int intValue2,
      float floatValue,
      float floatValue2) {
    MC_CLASSNA renderTarget2 = (MC_CLASSNA) renderTarget;
    MC_CLASSHA quadVertexBuffer = MC_CLASSKA.MC_METHODQE();
    MC_CLASSJA sequentialBuffer;
    MC_CLASSHA buffer =
        (sequentialBuffer = MC_CLASSKA.MC_METHODJA(MC_CLASSEA.MC_FIELDCA)).MC_METHODLA(6);
    {
      MC_CLASSRA renderPass =
          MC_CLASSKA
              .MC_METHODRA()
              .MC_METHODSA()
              .MC_METHODVA(
                  renderTarget2.MC_METHODTA(), OptionalInt.empty(), null, OptionalDouble.empty());

      try {
        renderPass.MC_METHODWA(this.mcDA);
        renderPass.MC_METHOD2A(buildString(), new float[] {intValue, intValue2});
        renderPass.MC_METHOD2A(readString(), new float[] {intValue, intValue2});
        renderPass.MC_METHOD2A(computeString(), new float[] {floatValue, floatValue2});
        renderPass.MC_METHOD2A(createString(), new float[] {super.x});
        renderPass.MC_METHODbA(getString4(), (MC_CLASSQA) modernFramebufferTarget.readObject());
        renderPass.MC_METHODXA(0, quadVertexBuffer);
        renderPass.MC_METHODcA(buffer, sequentialBuffer.MC_METHODMA());
        renderPass.MC_METHODdA(0, 6);
      } finally {
        if (renderPass != null) {
          renderPass.MC_METHODeA();
        }
      }
    }
  }

  private boolean matchesMcQA(
      MC_CLASSQA glTexture,
      MC_CLASSQA glTexture2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (glTexture instanceof MC_CLASSVA && glTexture2 instanceof MC_CLASSVA) {
      if (this.height <= 0) {
        this.height = MC_CLASSaA.MC_METHODGG();
        this.y = MC_CLASSaA.MC_METHODGG();
      }

      int frameBuffer = MC_CLASSaA.MC_METHODHG(36008);
      int frameBuffer2 = MC_CLASSaA.MC_METHODHG(36009);

      try {
        MC_CLASSaA.MC_METHODIG();
        MC_CLASSaA.MC_METHOD6E(36008, this.height);
        MC_CLASSaA.MC_METHODJG(36008, 36064, 3553, ((MC_CLASSVA) glTexture).MC_METHODtB(), 0);
        MC_CLASSaA.MC_METHOD6E(36009, this.y);
        MC_CLASSaA.MC_METHODJG(36009, 36064, 3553, ((MC_CLASSVA) glTexture2).MC_METHODtB(), 0);
        MC_CLASSaA.MC_METHODKG(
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
        MC_CLASSaA.MC_METHODJG(36009, 36064, 3553, 0, 0);
        MC_CLASSaA.MC_METHOD6E(36008, this.height);
        MC_CLASSaA.MC_METHODJG(36008, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSaA.MC_METHOD6E(36008, frameBuffer);
        MC_CLASSaA.MC_METHOD6E(36009, frameBuffer2);
      }

      return true;
    } else {
      return false;
    }
  }

  private void refresh() {
    if (this.height > 0) {
      MC_CLASSaA.MC_METHODLG(this.height);
      MC_CLASSaA.MC_METHODLG(this.y);
      this.height = -1;
      this.y = -1;
    }
  }

  private void render(MC_CLASSQA glTexture) {
    if (glTexture instanceof MC_CLASSVA) {
      if (this.height <= 0) {
        this.height = MC_CLASSaA.MC_METHODGG();
        this.y = MC_CLASSaA.MC_METHODGG();
      }

      int frameBuffer = MC_CLASSaA.MC_METHODHG(36009);

      try {
        MC_CLASSaA.MC_METHOD6E(36009, this.y);
        MC_CLASSaA.MC_METHODJG(36009, 36064, 3553, ((MC_CLASSVA) glTexture).MC_METHODtB(), 0);
        MC_CLASSaA.MC_METHODMG();
        MC_CLASSaA.MC_METHODNG(super.delay, super.ticks, super.color, super.width);
        MC_CLASSaA.MC_METHODKB(false, false, false, true);
        GL11.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL11.glClear(16384);
        MC_CLASSaA.MC_METHODKB(true, true, true, true);
        MC_CLASSaA.MC_METHODIG();
        MC_CLASSaA.MC_METHODJG(36009, 36064, 3553, 0, 0);
      } finally {
        MC_CLASSaA.MC_METHOD6E(36009, frameBuffer);
      }
    }
  }
}

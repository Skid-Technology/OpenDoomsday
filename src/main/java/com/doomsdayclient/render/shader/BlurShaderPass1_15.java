package com.doomsdayclient.render.shader;

import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASS1F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSiC;
import net.minecraft.obf.MC_CLASSyF;
import net.minecraft.obf.MC_CLASSzF;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_15 extends BlurShaderPass {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public final MC_CLASSyF[] mcyFs = new MC_CLASSyF[2];
  public Object object;
  public MC_CLASSiC mciC;
  public int height;
  public int y;

  @Override
  public void execute() {
    Object object2;
    if ((object2 =
            super.moduleManager.worldStateAdapter.memberAccessorBase69.readObject(
                this.mcAA.MC_FIELDKB))
        != this.object) {
      this.object = object2;
      this.mcyFs[0] = null;
      this.mcyFs[1] = null;
      if (object2 != null) {
        List<?> shaderPasses =
            (List<?>)
                super.moduleManager.worldStateAdapter.memberAccessorBase70.readObject(object2);
        if (shaderPasses != null) {
          int count2 = 0;

          for (int shaderPassIndex = 0;
              shaderPassIndex < shaderPasses.size() && count2 < 2;
              shaderPassIndex++) {
            MC_CLASSyF shaderManager =
                ((MC_CLASS1F) shaderPasses.get(shaderPassIndex)).MC_METHODDO();
            if (matchesObject(
                super.moduleManager.worldStateAdapter.memberAccessorBase71.readObject(
                    shaderManager))) {
              this.mcyFs[count2++] = shaderManager;
            }
          }

          if (count2 < 2) {
            this.mcyFs[0] = null;
            this.mcyFs[1] = null;
          }
        }
      }
    }
  }

  @Override
  public boolean isActive() {
    return (this.mcyFs[0] != null && this.mcyFs[1] != null);
  }

  @Override
  public int getInt() {
    return this.getMcEA().MC_METHODdE();
  }

  @Override
  public int readInt() {
    return this.getMcEA().MC_METHODeE();
  }

  @Override
  public Object getObject() {
    return this.mcAA.MC_METHODhE();
  }

  private MC_CLASSEA getMcEA() {
    return (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject();
  }

  @Override
  public boolean isValid() {
    FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
    FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
    int height2 = super.index;
    int y2 = super.count;
    if (this.mciC == null || height2 != this.height || y2 != this.y) {
      this.mciC = MC_CLASSiC.MC_METHODFO(height2, y2, 0.1F, 1000.0F);
      this.height = height2;
      this.y = y2;
    }

    FramebufferAdapter.onBoolean(false);
    TesselatorHelper.setInt(framebufferTarget3.getCapacity());
    GL11.glCopyTexSubImage2D(
        3553, 0, super.size, super.length, super.size, super.length, super.capacity, super.offset);
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, height2, y2, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glTexEnvi(8960, 8704, 8448);
    MC_CLASSZC.MC_METHODbF();
    MC_CLASSZC.MC_METHODoG();
    MC_CLASSZC.MC_METHODlE();
    MC_CLASSZC.MC_METHODJN();
    MC_CLASSZC.MC_METHODBO(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glEnable(3089);

    try {
      GL11.glScissor(super.size, super.length, super.capacity, super.offset);

      for (int index2 = 0; index2 < 2; index2++) {
        this.applyMcyF(this.mcyFs[0], framebufferTarget3, framebufferTarget22, height2, y2);
        this.applyMcyF(this.mcyFs[1], framebufferTarget22, framebufferTarget3, height2, y2);
      }

      if (super.active) {
        FramebufferAdapter.onBoolean(true);
        GL11.glScissor(super.delay, super.ticks, super.color, super.width);
        MC_CLASSZC.MC_METHODJN();
        framebufferTarget3.applyInt(255, 255, 255, 255);
      } else {
        this.render(framebufferTarget3, height2, y2);
      }
    } finally {
      GL11.glDisable(3089);
      setMcyF(this.mcyFs[0]);
      setMcyF(this.mcyFs[1]);
      GL11.glMatrixMode(5889);
      GL11.glPopMatrix();
      GL11.glMatrixMode(5888);
      GL11.glPopMatrix();
      MC_CLASSZC.MC_METHODlG();
      MC_CLASSZC.MC_METHODBO(1.0F, 1.0F, 1.0F, 1.0F);
      FramebufferAdapter.onBoolean(true);
    }

    return true;
  }

  private void applyMcyF(
      MC_CLASSyF shaderInstance,
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      int intValue,
      int intValue2) {
    framebufferAdapter2.applyBoolean(true);
    MC_CLASSzF shaderUniform;
    if ((shaderUniform = (MC_CLASSzF) shaderInstance.MC_METHODEO(getString())) != null) {
      shaderUniform.MC_METHODGO(this.mciC);
    }

    MC_CLASSzF shaderUniform2;
    if ((shaderUniform2 = (MC_CLASSzF) shaderInstance.MC_METHODEO(readString())) != null) {
      shaderUniform2.MC_METHODHO(intValue, intValue2);
    }

    MC_CLASSzF shaderUniform3;
    if ((shaderUniform3 = (MC_CLASSzF) shaderInstance.MC_METHODEO(buildString())) != null) {
      shaderUniform3.MC_METHODHO(intValue, intValue2);
    }

    MC_CLASSzF shaderUniform4;
    if ((shaderUniform4 = (MC_CLASSzF) shaderInstance.MC_METHODEO(createString())) != null) {
      shaderUniform4.MC_METHODCT(super.x);
    }

    super.moduleManager.minecraftBridge.postChainEffectAccess.applyObject(
        shaderInstance, framebufferAdapter.getCapacity());
    shaderInstance.MC_METHODPO();
    MC_CLASSKD instance;
    MC_CLASSGC buffer;
    (buffer = (instance = MC_CLASSKD.MC_METHODeG()).MC_METHODfG())
        .MC_METHODgG(7, MC_CLASSMD.MC_FIELDLE);
    buffer.MC_METHOD_H(0.0, 0.0, 0.0).MC_METHODAI(255, 255, 255, 255).MC_METHODBI();
    buffer.MC_METHOD_H(intValue, 0.0, 0.0).MC_METHODAI(255, 255, 255, 255).MC_METHODBI();
    buffer.MC_METHOD_H(intValue, intValue2, 0.0).MC_METHODAI(255, 255, 255, 255).MC_METHODBI();
    buffer.MC_METHOD_H(0.0, intValue2, 0.0).MC_METHODAI(255, 255, 255, 255).MC_METHODBI();
    instance.MC_METHODhG();
    shaderInstance.MC_METHODQO();
    super.moduleManager.minecraftBridge.postChainEffectAccess.setObject(shaderInstance);
  }

  private static void setMcyF(MC_CLASSyF mcyF) {
    MC_CLASSzF shaderUniform;
    if (mcyF != null && (shaderUniform = (MC_CLASSzF) mcyF.MC_METHODEO(createString())) != null) {
      shaderUniform.MC_METHODCT(2.0F);
    }
  }

  private void render(FramebufferAdapter framebufferAdapter, int intValue, int intValue2) {
    framebufferAdapter.applyBoolean(true);
    GL11.glScissor(super.delay, super.ticks, super.color, super.width);
    MC_CLASSZC.MC_METHODIP(false, false, false, true);
    MC_CLASSZC.MC_METHODEN();
    MC_CLASSZC.MC_METHODBO(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glBegin(7);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, intValue2);
    GL11.glVertex2f(intValue, intValue2);
    GL11.glVertex2f(intValue, 0.0F);
    GL11.glEnd();
    MC_CLASSZC.MC_METHODJN();
    MC_CLASSZC.MC_METHODIP(true, true, true, true);
  }
}
